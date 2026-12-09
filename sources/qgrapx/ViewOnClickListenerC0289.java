package qgrapx;

import android.content.DialogInterface;
import android.view.View;
import com.careerwillapp.ABhi.R;
import com.careerwillapp.ABhi.SettingsActivity;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

/* JADX INFO: renamed from: qgrapx.ۦۦۚ, reason: contains not printable characters */
/* JADX INFO: compiled from: SettingsActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0289 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۘۨۥ, reason: contains not printable characters */
    final /* synthetic */ SettingsActivity f1002;

    public ViewOnClickListenerC0289(SettingsActivity settingsActivity) {
        this.f1002 = settingsActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(this.f1002);
        materialAlertDialogBuilder.setTitle((CharSequence) C0343.m2530("BzEnSUF1ICkNdDozZmJNIXpoAwc="));
        materialAlertDialogBuilder.setMessage((CharSequence) C0343.m2530("AjGkraE5OGZAUSYnZlRXIHVmbEowdD9CTXUnM19ddS0pWBgiNShZGCE7ZkFXMnQpWEx7emgS"));
        materialAlertDialogBuilder.setIcon(R.drawable.logout_40px);
        materialAlertDialogBuilder.setCancelable(false);
        materialAlertDialogBuilder.setPositiveButton((CharSequence) C0343.m2530("DDE1ARgZOyFCTSF0CEJP"), (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC0290(this));
        materialAlertDialogBuilder.setNegativeButton((CharSequence) C0343.m2530("FjUoTl05"), (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC0287(this));
        materialAlertDialogBuilder.show();
    }
}
