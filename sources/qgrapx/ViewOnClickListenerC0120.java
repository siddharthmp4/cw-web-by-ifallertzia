package qgrapx;

import android.view.View;
import com.careerwillapp.ABhi.HomeActivity;
import com.careerwillapp.ABhi.SearchActivity;

/* JADX INFO: renamed from: qgrapx.ۦۚ۠, reason: contains not printable characters */
/* JADX INFO: compiled from: HomeActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0120 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۧۜ, reason: contains not printable characters */
    final /* synthetic */ HomeActivity f667;

    public ViewOnClickListenerC0120(HomeActivity homeActivity) {
        this.f667 = homeActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f667.f136.setClass(this.f667.getApplicationContext(), SearchActivity.class);
        this.f667.f136.setFlags(67108864);
        HomeActivity homeActivity = this.f667;
        homeActivity.startActivity(homeActivity.f136);
    }
}
