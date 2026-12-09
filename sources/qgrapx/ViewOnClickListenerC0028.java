package qgrapx;

import android.view.View;
import com.careerwillapp.ABhi.SigninActivity;

/* JADX INFO: renamed from: qgrapx.ۥۘۥ, reason: contains not printable characters */
/* JADX INFO: compiled from: LecturesActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0028 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۨۗ, reason: contains not printable characters */
    final /* synthetic */ C0147 f458;

    ViewOnClickListenerC0028(C0147 c0147) {
        this.f458 = c0147;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f458.f696.f161.setClass(this.f458.f696.getApplicationContext(), SigninActivity.class);
        this.f458.f696.f161.setFlags(67108864);
        this.f458.f696.startActivity(this.f458.f696.f161);
    }
}
