package qgrapx;

import android.content.DialogInterface;
import com.careerwillapp.ABhi.SigninActivity;

/* JADX INFO: renamed from: qgrapx.ۦۦۛ, reason: contains not printable characters */
/* JADX INFO: compiled from: SettingsActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class DialogInterfaceOnClickListenerC0290 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: ۥۦۦۥ, reason: contains not printable characters */
    final /* synthetic */ ViewOnClickListenerC0289 f1003;

    DialogInterfaceOnClickListenerC0290(ViewOnClickListenerC0289 viewOnClickListenerC0289) {
        this.f1003 = viewOnClickListenerC0289;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f1003.f1002.f326.setClass(this.f1003.f1002.getApplicationContext(), SigninActivity.class);
        this.f1003.f1002.f367.edit().remove(C0343.m2530("ITst")).commit();
        this.f1003.f1002.startActivity(this.f1003.f1002.f326);
    }
}
