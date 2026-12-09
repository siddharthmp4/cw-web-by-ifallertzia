package qgrapx;

import android.content.DialogInterface;

/* JADX INFO: renamed from: qgrapx.ۦۤ۟ۥ, reason: contains not printable characters */
/* JADX INFO: compiled from: SettingsActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class DialogInterfaceOnClickListenerC0246 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: ۥۦۢۥ, reason: contains not printable characters */
    final /* synthetic */ ViewOnClickListenerC0277 f950;

    DialogInterfaceOnClickListenerC0246(ViewOnClickListenerC0277 viewOnClickListenerC0277) {
        this.f950 = viewOnClickListenerC0277;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f950.f989.f386.edit().putString(C0343.m2530("PT01WVcnLQpESyECL0hP"), C0343.m2530("Dgk=")).commit();
    }
}
