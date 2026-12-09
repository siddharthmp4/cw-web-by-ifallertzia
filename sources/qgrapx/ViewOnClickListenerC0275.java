package qgrapx;

import android.net.Uri;
import android.view.View;
import com.careerwillapp.ABhi.SettingsActivity;

/* JADX INFO: renamed from: qgrapx.ۦۥ۠, reason: contains not printable characters */
/* JADX INFO: compiled from: SettingsActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0275 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۘۦۥ, reason: contains not printable characters */
    final /* synthetic */ SettingsActivity f987;

    public ViewOnClickListenerC0275(SettingsActivity settingsActivity) {
        this.f987 = settingsActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f987.f380.setAction(C0343.m2530("NDoiX1c8MGhEViExKFkWNDcyRFc7ehBkfQI="));
        this.f987.f380.setData(Uri.parse(this.f987.f367.getString(C0343.m2530("NDgqbEgl"), "")));
        SettingsActivity settingsActivity = this.f987;
        settingsActivity.startActivity(settingsActivity.f380);
    }
}
