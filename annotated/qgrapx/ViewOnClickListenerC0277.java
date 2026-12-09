package qgrapx;

import android.content.DialogInterface;
import android.view.View;
import com.careerwillapp.ABhi.R;
import com.careerwillapp.ABhi.SettingsActivity;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

/* JADX INFO: renamed from: qgrapx.ۦۥۢ, reason: contains not printable characters */
/* JADX INFO: compiled from: SettingsActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0277 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۘۤۥ, reason: contains not printable characters */
    final /* synthetic */ SettingsActivity f989;

    public ViewOnClickListenerC0277(SettingsActivity settingsActivity) {
        this.f989 = settingsActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(this.f989);
        materialAlertDialogBuilder.setTitle((CharSequence) "Clear Watch History...?");
        materialAlertDialogBuilder.setMessage((CharSequence) "Are you sure you want to clear your watch history...?");
        materialAlertDialogBuilder.setIcon(R.drawable.history_40px);
        materialAlertDialogBuilder.setCancelable(false);
        materialAlertDialogBuilder.setPositiveButton((CharSequence) "Yes, Clear Now", (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC0246(this));
        materialAlertDialogBuilder.setNegativeButton((CharSequence) "Cancel", (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC0274(this));
        materialAlertDialogBuilder.show();
    }
}
