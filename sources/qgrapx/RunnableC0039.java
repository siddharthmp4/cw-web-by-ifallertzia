package qgrapx;

import android.app.DownloadManager;
import android.app.ProgressDialog;
import android.database.Cursor;

/* JADX INFO: renamed from: qgrapx.ۥۥ, reason: contains not printable characters */
/* JADX INFO: compiled from: DppPdfFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class RunnableC0039 implements Runnable {

    /* JADX INFO: renamed from: ۦ۟ۙ, reason: contains not printable characters */
    private final /* synthetic */ boolean[] f473;

    /* JADX INFO: renamed from: ۦ۟ۚ, reason: contains not printable characters */
    private final /* synthetic */ long f474;

    /* JADX INFO: renamed from: ۦ۟ۜ, reason: contains not printable characters */
    final /* synthetic */ C0087 f475;

    /* JADX INFO: renamed from: ۦ۟۟, reason: contains not printable characters */
    private final /* synthetic */ DownloadManager f476;

    /* JADX INFO: renamed from: ۦ۟۠, reason: contains not printable characters */
    private final /* synthetic */ ProgressDialog f477;

    /* JADX INFO: renamed from: ۦۡۖ, reason: contains not printable characters */
    private final /* synthetic */ String f478;

    /* JADX INFO: renamed from: ۦۡۙ, reason: contains not printable characters */
    private final /* synthetic */ String f479;

    RunnableC0039(C0087 c0087, boolean[] zArr, long j, DownloadManager downloadManager, ProgressDialog progressDialog, String str, String str2) {
        this.f475 = c0087;
        this.f473 = zArr;
        this.f474 = j;
        this.f476 = downloadManager;
        this.f477 = progressDialog;
        this.f478 = str;
        this.f479 = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        while (this.f473[0]) {
            DownloadManager.Query query = new DownloadManager.Query();
            query.setFilterById(this.f474);
            Cursor cursorQuery = this.f476.query(query);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        int i = cursorQuery.getInt(cursorQuery.getColumnIndex(C0343.m2530("Ny0ySEsKJylyXjQm")));
                        int i2 = cursorQuery.getInt(cursorQuery.getColumnIndex(C0343.m2530("ITsyTFQKJy9XXQ==")));
                        if (cursorQuery.getInt(cursorQuery.getColumnIndex(C0343.m2530("JiAnWU0m"))) == 8) {
                            this.f473[0] = false;
                        }
                        this.f475.getActivity().runOnUiThread(new RunnableC0089(this, this.f477, (int) ((((long) i) * 100) / ((long) i2)), this.f478, this.f479));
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
