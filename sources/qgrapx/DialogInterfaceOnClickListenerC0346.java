package qgrapx;

import android.app.DownloadManager;
import android.app.ProgressDialog;
import android.content.DialogInterface;

/* JADX INFO: renamed from: qgrapx.ۦ۫۟, reason: contains not printable characters */
/* JADX INFO: compiled from: TopicnotesFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class DialogInterfaceOnClickListenerC0346 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: ۥۘۚۥ, reason: contains not printable characters */
    final /* synthetic */ C0335 f1129;

    /* JADX INFO: renamed from: ۥۘۜۥ, reason: contains not printable characters */
    private final /* synthetic */ DownloadManager f1130;

    /* JADX INFO: renamed from: ۦۛ۟ۥ, reason: contains not printable characters */
    private final /* synthetic */ long f1131;

    /* JADX INFO: renamed from: ۦۛ۠ۥ, reason: contains not printable characters */
    private final /* synthetic */ boolean[] f1132;

    /* JADX INFO: renamed from: ۦ۬ۡۥ, reason: contains not printable characters */
    private final /* synthetic */ ProgressDialog f1133;

    DialogInterfaceOnClickListenerC0346(C0335 c0335, boolean[] zArr, ProgressDialog progressDialog, DownloadManager downloadManager, long j) {
        this.f1129 = c0335;
        this.f1132 = zArr;
        this.f1133 = progressDialog;
        this.f1130 = downloadManager;
        this.f1131 = j;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f1132[0] = false;
        if (this.f1133.isShowing()) {
            this.f1133.dismiss();
        }
        this.f1130.remove(this.f1131);
    }
}
