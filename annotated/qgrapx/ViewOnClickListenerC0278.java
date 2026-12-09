package qgrapx;

import android.net.Uri;
import android.view.View;
import com.careerwillapp.ABhi.SettingsActivity;

/* JADX INFO: renamed from: qgrapx.ۦۥۤ, reason: contains not printable characters */
/* JADX INFO: compiled from: SettingsActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0278 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۘۥۥ, reason: contains not printable characters */
    final /* synthetic */ SettingsActivity f990;

    public ViewOnClickListenerC0278(SettingsActivity settingsActivity) {
        this.f990 = settingsActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f990.f351.setAction("android.intent.action.VIEW");
        this.f990.f351.setData(Uri.parse(this.f990.f367.getString("tg", "")));
        SettingsActivity settingsActivity = this.f990;
        settingsActivity.startActivity(settingsActivity.f351);
    }
}
