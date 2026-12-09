package qgrapx;

import android.app.DownloadManager;
import android.app.ProgressDialog;
import android.content.DialogInterface;

/* JADX INFO: renamed from: qgrapx.ۦۘۨ, reason: contains not printable characters */
/* JADX INFO: compiled from: DppPdfFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class DialogInterfaceOnClickListenerC0091 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: ۦ۟ۛ, reason: contains not printable characters */
    private final /* synthetic */ long f596;

    /* JADX INFO: renamed from: ۦ۟ۥ, reason: contains not printable characters */
    private final /* synthetic */ ProgressDialog f597;

    /* JADX INFO: renamed from: ۦ۟ۦ, reason: contains not printable characters */
    private final /* synthetic */ DownloadManager f598;

    /* JADX INFO: renamed from: ۦ۟ۧ, reason: contains not printable characters */
    final /* synthetic */ C0087 f599;

    /* JADX INFO: renamed from: ۦ۟ۨ, reason: contains not printable characters */
    private final /* synthetic */ boolean[] f600;

    DialogInterfaceOnClickListenerC0091(C0087 c0087, boolean[] zArr, ProgressDialog progressDialog, DownloadManager downloadManager, long j) {
        this.f599 = c0087;
        this.f600 = zArr;
        this.f597 = progressDialog;
        this.f598 = downloadManager;
        this.f596 = j;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f600[0] = false;
        if (this.f597.isShowing()) {
            this.f597.dismiss();
        }
        this.f598.remove(this.f596);
    }
}
