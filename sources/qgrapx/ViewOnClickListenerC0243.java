package qgrapx;

import android.view.View;
import com.careerwillapp.ABhi.SearchActivity;

/* JADX INFO: renamed from: qgrapx.ۦۤۛ, reason: contains not printable characters */
/* JADX INFO: compiled from: SearchActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0243 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۧ۠ۥ, reason: contains not printable characters */
    final /* synthetic */ SearchActivity f943;

    public ViewOnClickListenerC0243(SearchActivity searchActivity) {
        this.f943 = searchActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f943.f320.setText("");
        this.f943.f296.setVisibility(8);
        this.f943.f309.setVisibility(0);
    }
}
