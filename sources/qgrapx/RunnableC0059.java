package qgrapx;

import android.app.DownloadManager;
import android.app.ProgressDialog;
import android.database.Cursor;

/* JADX INFO: renamed from: qgrapx.ۦۗۗ, reason: contains not printable characters */
/* JADX INFO: compiled from: DppFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class RunnableC0059 implements Runnable {

    /* JADX INFO: renamed from: ۥۡۤۥ, reason: contains not printable characters */
    private final /* synthetic */ DownloadManager f500;

    /* JADX INFO: renamed from: ۥۡۥۥ, reason: contains not printable characters */
    private final /* synthetic */ boolean[] f501;

    /* JADX INFO: renamed from: ۦۜۛ, reason: contains not printable characters */
    final /* synthetic */ C0061 f502;

    /* JADX INFO: renamed from: ۦ۟ۗ, reason: contains not printable characters */
    private final /* synthetic */ String f503;

    /* JADX INFO: renamed from: ۦ۟ۘ, reason: contains not printable characters */
    private final /* synthetic */ String f504;

    /* JADX INFO: renamed from: ۦۤۧۥ, reason: contains not printable characters */
    private final /* synthetic */ ProgressDialog f505;

    /* JADX INFO: renamed from: ۦۤۨۥ, reason: contains not printable characters */
    private final /* synthetic */ long f506;

    RunnableC0059(C0061 c0061, boolean[] zArr, long j, DownloadManager downloadManager, ProgressDialog progressDialog, String str, String str2) {
        this.f502 = c0061;
        this.f501 = zArr;
        this.f506 = j;
        this.f500 = downloadManager;
        this.f505 = progressDialog;
        this.f503 = str;
        this.f504 = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        while (this.f501[0]) {
            DownloadManager.Query query = new DownloadManager.Query();
            query.setFilterById(this.f506);
            Cursor cursorQuery = this.f500.query(query);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        int i = cursorQuery.getInt(cursorQuery.getColumnIndex(C0343.m2530("Ny0ySEsKJylyXjQm")));
                        int i2 = cursorQuery.getInt(cursorQuery.getColumnIndex(C0343.m2530("ITsyTFQKJy9XXQ==")));
                        if (cursorQuery.getInt(cursorQuery.getColumnIndex(C0343.m2530("JiAnWU0m"))) == 8) {
                            this.f501[0] = false;
                        }
                        this.f502.getActivity().runOnUiThread(new RunnableC0060(this, this.f505, (int) ((((long) i) * 100) / ((long) i2)), this.f503, this.f504));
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
