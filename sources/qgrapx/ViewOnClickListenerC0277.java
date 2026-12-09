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
        materialAlertDialogBuilder.setTitle((CharSequence) C0343.m2530("FjgjTEp1AydZWz10DkRLITs0VBZ7enk="));
        materialAlertDialogBuilder.setMessage((CharSequence) C0343.m2530("FCYjDUE6IWZeTScxZlRXIHQxTFYhdDJCGDY4I0xKdS0pWEp1IydZWz10LkRLITs0VBZ7enk="));
        materialAlertDialogBuilder.setIcon(R.drawable.history_40px);
        materialAlertDialogBuilder.setCancelable(false);
        materialAlertDialogBuilder.setPositiveButton((CharSequence) C0343.m2530("DDE1ARgWOCNMSnUaKVo="), (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC0246(this));
        materialAlertDialogBuilder.setNegativeButton((CharSequence) C0343.m2530("FjUoTl05"), (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC0274(this));
        materialAlertDialogBuilder.show();
    }
}
