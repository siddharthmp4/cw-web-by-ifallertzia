package qgrapx;

import android.view.View;
import com.careerwillapp.ABhi.SigninActivity;

/* JADX INFO: renamed from: qgrapx.ۦۛ۫, reason: contains not printable characters */
/* JADX INFO: compiled from: LecturesActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0146 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۨۙ, reason: contains not printable characters */
    final /* synthetic */ C0143 f695;

    ViewOnClickListenerC0146(C0143 c0143) {
        this.f695 = c0143;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f695.f692.f161.setClass(this.f695.f692.getApplicationContext(), SigninActivity.class);
        this.f695.f692.f161.setFlags(67108864);
        this.f695.f692.startActivity(this.f695.f692.f161);
    }
}
