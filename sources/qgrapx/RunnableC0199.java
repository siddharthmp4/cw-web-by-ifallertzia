package qgrapx;

import android.app.DownloadManager;
import android.app.ProgressDialog;
import android.database.Cursor;
import com.careerwillapp.ABhi.NotesActivity;

/* JADX INFO: renamed from: qgrapx.ۦ۠ۨ, reason: contains not printable characters */
/* JADX INFO: compiled from: NotesActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class RunnableC0199 implements Runnable {

    /* JADX INFO: renamed from: ۥۙۥ, reason: contains not printable characters */
    private final /* synthetic */ String f844;

    /* JADX INFO: renamed from: ۥۚۥ, reason: contains not printable characters */
    private final /* synthetic */ long f845;

    /* JADX INFO: renamed from: ۥۢۖۥ, reason: contains not printable characters */
    private final /* synthetic */ DownloadManager f846;

    /* JADX INFO: renamed from: ۥۢۤۥ, reason: contains not printable characters */
    private final /* synthetic */ boolean[] f847;

    /* JADX INFO: renamed from: ۦۥۘۥ, reason: contains not printable characters */
    private final /* synthetic */ String f848;

    /* JADX INFO: renamed from: ۦۥۙۥ, reason: contains not printable characters */
    private final /* synthetic */ ProgressDialog f849;

    /* JADX INFO: renamed from: ۦۥۧۥ, reason: contains not printable characters */
    final /* synthetic */ NotesActivity f850;

    public RunnableC0199(NotesActivity notesActivity, boolean[] zArr, long j, DownloadManager downloadManager, ProgressDialog progressDialog, String str, String str2) {
        this.f850 = notesActivity;
        this.f847 = zArr;
        this.f845 = j;
        this.f846 = downloadManager;
        this.f849 = progressDialog;
        this.f844 = str;
        this.f848 = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        while (this.f847[0]) {
            DownloadManager.Query query = new DownloadManager.Query();
            query.setFilterById(this.f845);
            Cursor cursorQuery = this.f846.query(query);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        int i = cursorQuery.getInt(cursorQuery.getColumnIndex(C0343.m2530("Ny0ySEsKJylyXjQm")));
                        int i2 = cursorQuery.getInt(cursorQuery.getColumnIndex(C0343.m2530("ITsyTFQKJy9XXQ==")));
                        if (cursorQuery.getInt(cursorQuery.getColumnIndex(C0343.m2530("JiAnWU0m"))) == 8) {
                            this.f847[0] = false;
                        }
                        this.f850.runOnUiThread(new RunnableC0197(this, this.f849, (int) ((((long) i) * 100) / ((long) i2)), this.f844, this.f848));
                    }
                    cursorQuery.close();
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
            try {
                Thread.sleep(500L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
