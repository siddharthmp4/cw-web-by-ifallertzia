package qgrapx;

import android.net.Uri;
import android.view.View;
import com.careerwillapp.ABhi.HomeActivity;

/* JADX INFO: renamed from: qgrapx.ۦۚۢ, reason: contains not printable characters */
/* JADX INFO: compiled from: HomeActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0122 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۧۛ, reason: contains not printable characters */
    final /* synthetic */ HomeActivity f669;

    public ViewOnClickListenerC0122(HomeActivity homeActivity) {
        this.f669 = homeActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f669.f131.setAction("android.intent.action.VIEW");
        this.f669.f131.setData(Uri.parse(this.f669.f130.getString("yt", "")));
        HomeActivity homeActivity = this.f669;
        homeActivity.startActivity(homeActivity.f131);
    }
}
