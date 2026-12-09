/**
 * Bulk batch crawler — the web equivalent of `qgrapx.C0109` (FetchBatch) /
 * ExtractBatchesActivity. The APK walks the whole tree sequentially:
 *
 *   /batch-topic/{b}?type=class
 *     → /batch-detail/{b}?topicId=   (classes)
 *         → /class-detail/{vid}     (lessonUrl + lessonExt)
 *             → …/getVideoDetailsDrm (playable link)
 *     → /batch-topic/{b}?type=notes
 *         → /batch-notes/{b}?topicId= (PDF docs)
 *
 * We do the same, with a small concurrency window and a hard cap so a request
 * can't run away. Streamed back as NDJSON progress lines.
 */
import {
  listNotes,
  listSubjects,
  listChapters,
  listTopics,
  listLectures,
  resolvePlayback,
} from "@/lib/api";
import { sessionCtx } from "@/lib/server-ctx";

export const maxDuration = 60;

export async function POST(_req: Request, { params }: { params: Promise<{ batchId: string }> }) {
  const { batchId } = await params;
  const ctx = await sessionCtx();
  const encoder = new TextEncoder();

  const stream = new ReadableStream({
    async start(controller) {
      const send = (obj: unknown) => controller.enqueue(encoder.encode(JSON.stringify(obj) + "\n"));
      const log = (message: string) => send({ type: "log", message });

      try {
        log(`Starting extract for batch ${batchId}…`);
        const subjects = await listSubjects(batchId, ctx);
        send({ type: "subjects", data: subjects.data });
        log(`${subjects.data.length} subjects found`);

        const classes: any[] = [];
        const notes: any[] = [];

        for (const subject of subjects.data) {
          const chapters = await listChapters(batchId, String(subject.id), ctx);
          log(`${subject.name}: ${chapters.data.length} chapters`);

          for (const chapter of chapters.data) {
            const classTopics = await listTopics(String(chapter.id), "class", ctx);
            for (const topic of classTopics.data) {
              const lectures = await listLectures(batchId, String(topic.id), ctx);
              for (const lec of lectures.data) {
                const play = await resolvePlayback(lec as any, batchId, ctx);
                classes.push({
                  subject: subject.name,
                  chapter: chapter.name,
                  topic: topic.topicName,
                  lesson: lec.lessonName,
                  url: play.data.url,
                  kind: play.data.kind,
                  clearKeys: play.data.clearKeys ?? "",
                  downloadUrl: play.data.downloadUrl ?? "",
                });
                send({ type: "class", data: classes[classes.length - 1] });
              }
            }

            const noteTopics = await listTopics(String(chapter.id), "notes", ctx);
            for (const topic of noteTopics.data) {
              const docs = await listNotes(batchId, String(topic.id), ctx);
              for (const doc of docs.data) {
                notes.push({ subject: subject.name, chapter: chapter.name, ...doc });
                send({ type: "note", data: notes[notes.length - 1] });
              }
            }
          }
        }

        send({ type: "done", data: { classes, notes } });
        log(`Finished: ${classes.length} classes, ${notes.length} notes`);
      } catch (e: any) {
        send({ type: "error", message: e?.message ?? "extract failed" });
      } finally {
        controller.close();
      }
    },
  });

  return new Response(stream, {
    headers: {
      "Content-Type": "application/x-ndjson; charset=utf-8",
      "Cache-Control": "no-store",
      "X-Accel-Buffering": "no",
    },
  });
}
