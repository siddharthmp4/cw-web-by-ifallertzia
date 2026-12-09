package qgrapx;

import android.net.Uri;
import android.view.View;
import com.careerwillapp.ABhi.SettingsActivity;

/* JADX INFO: renamed from: qgrapx.ۦۤۡ, reason: contains not printable characters */
/* JADX INFO: compiled from: SettingsActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0249 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۥۧۖۥ, reason: contains not printable characters */
    final /* synthetic */ SettingsActivity f954;

    public ViewOnClickListenerC0249(SettingsActivity settingsActivity) {
        this.f954 = settingsActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f954.f327.setAction(C0343.m2530("NDoiX1c8MGhEViExKFkWNDcyRFc7ehBkfQI="));
        this.f954.f327.setData(Uri.parse(this.f954.f367.getString(C0343.m2530("IiQ="), "")));
        SettingsActivity settingsActivity = this.f954;
        settingsActivity.startActivity(settingsActivity.f327);
    }
}
