package qgrapx;

import android.net.Uri;
import android.view.View;
import com.careerwillapp.ABhi.SettingsActivity;

/* JADX INFO: renamed from: qgrapx.ۦۤۤ, reason: contains not printable characters */
/* JADX INFO: compiled from: SettingsActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0252 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۙۖۥ, reason: contains not printable characters */
    final /* synthetic */ SettingsActivity f957;

    public ViewOnClickListenerC0252(SettingsActivity settingsActivity) {
        this.f957 = settingsActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f957.f383.setAction(C0343.m2530("NDoiX1c8MGhEViExKFkWNDcyRFc7ehBkfQI="));
        this.f957.f383.setData(Uri.parse(this.f957.f367.getString(C0343.m2530("LCA="), "")));
        SettingsActivity settingsActivity = this.f957;
        settingsActivity.startActivity(settingsActivity.f383);
    }
}
