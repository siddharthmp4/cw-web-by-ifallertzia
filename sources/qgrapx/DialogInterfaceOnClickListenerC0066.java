package qgrapx;

import android.app.DownloadManager;
import android.app.ProgressDialog;
import android.content.DialogInterface;

/* JADX INFO: renamed from: qgrapx.ۦۗ۠, reason: contains not printable characters */
/* JADX INFO: compiled from: DppFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class DialogInterfaceOnClickListenerC0066 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: ۦۜۖ, reason: contains not printable characters */
    private final /* synthetic */ boolean[] f539;

    /* JADX INFO: renamed from: ۦۜۗ, reason: contains not printable characters */
    private final /* synthetic */ ProgressDialog f540;

    /* JADX INFO: renamed from: ۦۜۙ, reason: contains not printable characters */
    final /* synthetic */ C0061 f541;

    /* JADX INFO: renamed from: ۦۜۚ, reason: contains not printable characters */
    private final /* synthetic */ long f542;

    /* JADX INFO: renamed from: ۦۜۜ, reason: contains not printable characters */
    private final /* synthetic */ DownloadManager f543;

    DialogInterfaceOnClickListenerC0066(C0061 c0061, boolean[] zArr, ProgressDialog progressDialog, DownloadManager downloadManager, long j) {
        this.f541 = c0061;
        this.f539 = zArr;
        this.f540 = progressDialog;
        this.f543 = downloadManager;
        this.f542 = j;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f539[0] = false;
        if (this.f540.isShowing()) {
            this.f540.dismiss();
        }
        this.f543.remove(this.f542);
    }
}
