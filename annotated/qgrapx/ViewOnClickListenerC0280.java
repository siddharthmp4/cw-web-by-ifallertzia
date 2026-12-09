package qgrapx;

import android.net.Uri;
import android.view.View;
import com.careerwillapp.ABhi.SettingsActivity;

/* JADX INFO: renamed from: qgrapx.ۦۥۦ, reason: contains not printable characters */
/* JADX INFO: compiled from: SettingsActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0280 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۥۦۤۥ, reason: contains not printable characters */
    final /* synthetic */ SettingsActivity f993;

    public ViewOnClickListenerC0280(SettingsActivity settingsActivity) {
        this.f993 = settingsActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f993.f368.setAction("android.intent.action.VIEW");
        this.f993.f368.setData(Uri.parse(this.f993.f367.getString("dc", "")));
        SettingsActivity settingsActivity = this.f993;
        settingsActivity.startActivity(settingsActivity.f368);
    }
}
