package qgrapx;

import android.app.DownloadManager;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import com.careerwillapp.ABhi.NotesActivity;

/* JADX INFO: renamed from: qgrapx.ۦ۠ۢ, reason: contains not printable characters */
/* JADX INFO: compiled from: NotesActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class DialogInterfaceOnClickListenerC0194 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: ۥۢۡۥ, reason: contains not printable characters */
    private final /* synthetic */ boolean[] f830;

    /* JADX INFO: renamed from: ۥۢۥۥ, reason: contains not printable characters */
    private final /* synthetic */ DownloadManager f831;

    /* JADX INFO: renamed from: ۥۥۥ, reason: contains not printable characters */
    final /* synthetic */ NotesActivity f832;

    /* JADX INFO: renamed from: ۦۥۤۥ, reason: contains not printable characters */
    private final /* synthetic */ ProgressDialog f833;

    /* JADX INFO: renamed from: ۦۥۨۥ, reason: contains not printable characters */
    private final /* synthetic */ long f834;

    public DialogInterfaceOnClickListenerC0194(NotesActivity notesActivity, boolean[] zArr, ProgressDialog progressDialog, DownloadManager downloadManager, long j) {
        this.f832 = notesActivity;
        this.f830 = zArr;
        this.f833 = progressDialog;
        this.f831 = downloadManager;
        this.f834 = j;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f830[0] = false;
        if (this.f833.isShowing()) {
            this.f833.dismiss();
        }
        this.f831.remove(this.f834);
    }
}
