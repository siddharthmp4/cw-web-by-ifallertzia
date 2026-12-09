package qgrapx;

import android.app.DownloadManager;
import android.app.ProgressDialog;
import android.database.Cursor;

/* JADX INFO: renamed from: qgrapx.ۦ۫۠, reason: contains not printable characters */
/* JADX INFO: compiled from: TopicnotesFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class RunnableC0347 implements Runnable {

    /* JADX INFO: renamed from: ۥۘ۟ۥ, reason: contains not printable characters */
    private final /* synthetic */ boolean[] f1134;

    /* JADX INFO: renamed from: ۥۘۡۥ, reason: contains not printable characters */
    private final /* synthetic */ String f1135;

    /* JADX INFO: renamed from: ۦۛۡۥ, reason: contains not printable characters */
    private final /* synthetic */ DownloadManager f1136;

    /* JADX INFO: renamed from: ۦۛۢۥ, reason: contains not printable characters */
    private final /* synthetic */ long f1137;

    /* JADX INFO: renamed from: ۦۛۤۥ, reason: contains not printable characters */
    private final /* synthetic */ String f1138;

    /* JADX INFO: renamed from: ۦ۬۠ۥ, reason: contains not printable characters */
    final /* synthetic */ C0335 f1139;

    /* JADX INFO: renamed from: ۦ۬ۢۥ, reason: contains not printable characters */
    private final /* synthetic */ ProgressDialog f1140;

    RunnableC0347(C0335 c0335, boolean[] zArr, long j, DownloadManager downloadManager, ProgressDialog progressDialog, String str, String str2) {
        this.f1139 = c0335;
        this.f1134 = zArr;
        this.f1137 = j;
        this.f1136 = downloadManager;
        this.f1140 = progressDialog;
        this.f1135 = str;
        this.f1138 = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        while (this.f1134[0]) {
            DownloadManager.Query query = new DownloadManager.Query();
            query.setFilterById(this.f1137);
            Cursor cursorQuery = this.f1136.query(query);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        int i = cursorQuery.getInt(cursorQuery.getColumnIndex(C0343.m2530("Ny0ySEsKJylyXjQm")));
                        int i2 = cursorQuery.getInt(cursorQuery.getColumnIndex(C0343.m2530("ITsyTFQKJy9XXQ==")));
                        if (cursorQuery.getInt(cursorQuery.getColumnIndex(C0343.m2530("JiAnWU0m"))) == 8) {
                            this.f1134[0] = false;
                        }
                        this.f1139.getActivity().runOnUiThread(new RunnableC0350(this, this.f1140, (int) ((((long) i) * 100) / ((long) i2)), this.f1135, this.f1138));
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
