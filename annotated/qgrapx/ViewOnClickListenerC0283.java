package qgrapx;

import android.content.DialogInterface;
import android.view.View;
import com.careerwillapp.ABhi.R;
import com.careerwillapp.ABhi.SettingsActivity;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

/* JADX INFO: renamed from: qgrapx.ۦۥ۫, reason: contains not printable characters */
/* JADX INFO: compiled from: SettingsActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0283 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۘۢۥ, reason: contains not printable characters */
    final /* synthetic */ SettingsActivity f996;

    public ViewOnClickListenerC0283(SettingsActivity settingsActivity) {
        this.f996 = settingsActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f996.f329.vibrate(80L);
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(this.f996);
        materialAlertDialogBuilder.setTitle((CharSequence) "Support our Journey...?");
        materialAlertDialogBuilder.setMessage((CharSequence) "Your support means the world to me. A small donation can make a big difference in keeping Career Will App running smoothly and bringing you even more amazing features. Every contribution helps—whether it’s a coffee’s worth or more.\n\nClick below to Donate Now and be a part of our journey. Thank you for your support!\"");
        materialAlertDialogBuilder.setIcon(R.drawable.volunteer_activism_40px);
        materialAlertDialogBuilder.setCancelable(false);
        materialAlertDialogBuilder.setPositiveButton((CharSequence) "Donate Now", (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC0284(this));
        materialAlertDialogBuilder.setNegativeButton((CharSequence) "Cancel", (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC0276(this));
        materialAlertDialogBuilder.show();
    }
}
