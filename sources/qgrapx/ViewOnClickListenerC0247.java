package qgrapx;

import android.view.View;
import com.careerwillapp.ABhi.SettingsActivity;

/* JADX INFO: renamed from: qgrapx.ۦۤ۠, reason: contains not printable characters */
/* JADX INFO: compiled from: SettingsActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0247 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۥۖۜۥ, reason: contains not printable characters */
    final /* synthetic */ SettingsActivity f951;

    public ViewOnClickListenerC0247(SettingsActivity settingsActivity) {
        this.f951 = settingsActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f951.onBackPressed();
    }
}
