package qgrapx;

import android.content.DialogInterface;

/* JADX INFO: renamed from: qgrapx.ۦۥۡ, reason: contains not printable characters */
/* JADX INFO: compiled from: SettingsActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class DialogInterfaceOnClickListenerC0276 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: ۦۘۡۥ, reason: contains not printable characters */
    final /* synthetic */ ViewOnClickListenerC0283 f988;

    DialogInterfaceOnClickListenerC0276(ViewOnClickListenerC0283 viewOnClickListenerC0283) {
        this.f988 = viewOnClickListenerC0283;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }
}
