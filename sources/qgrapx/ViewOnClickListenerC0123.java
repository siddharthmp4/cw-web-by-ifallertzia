package qgrapx;

import android.view.View;
import com.careerwillapp.ABhi.HomeActivity;
import com.careerwillapp.ABhi.SettingsActivity;

/* JADX INFO: renamed from: qgrapx.ۦۚۤ, reason: contains not printable characters */
/* JADX INFO: compiled from: HomeActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0123 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۥۢ, reason: contains not printable characters */
    final /* synthetic */ HomeActivity f670;

    public ViewOnClickListenerC0123(HomeActivity homeActivity) {
        this.f670 = homeActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f670.f123.setClass(this.f670.getApplicationContext(), SettingsActivity.class);
        HomeActivity homeActivity = this.f670;
        homeActivity.startActivity(homeActivity.f123);
    }
}
