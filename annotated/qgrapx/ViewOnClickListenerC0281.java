package qgrapx;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.view.View;
import com.careerwillapp.ABhi.SettingsActivity;
import com.google.android.material.snackbar.Snackbar;

/* JADX INFO: renamed from: qgrapx.ۦۥۧ, reason: contains not printable characters */
/* JADX INFO: compiled from: SettingsActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0281 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۘ۠ۥ, reason: contains not printable characters */
    final /* synthetic */ SettingsActivity f994;

    public ViewOnClickListenerC0281(SettingsActivity settingsActivity) {
        this.f994 = settingsActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SettingsActivity settingsActivity = this.f994;
        settingsActivity.getApplicationContext();
        ((ClipboardManager) settingsActivity.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("clipboard", this.f994.f367.getString("tok", "").concat(this.f994.f367.getString("tag", "")).replace("Bearer ", "")));
        Snackbar.make(this.f994.f382, "Token Copied Successfully..!! :)", -1).setAction("OK", new ViewOnClickListenerC0282(this)).show();
    }
}
