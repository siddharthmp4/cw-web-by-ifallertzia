package qgrapx;

import android.view.View;
import com.careerwillapp.ABhi.SigninActivity;

/* JADX INFO: renamed from: qgrapx.ۦۤۡۥ, reason: contains not printable characters */
/* JADX INFO: compiled from: TopiclecFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0250 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۙۦۥ, reason: contains not printable characters */
    final /* synthetic */ C0318 f955;

    ViewOnClickListenerC0250(C0318 c0318) {
        this.f955 = c0318;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f955.f1070.f1048.setClass(this.f955.f1070.getContext().getApplicationContext(), SigninActivity.class);
        this.f955.f1070.f1048.setFlags(67108864);
        this.f955.f1070.startActivity(this.f955.f1070.f1048);
    }
}
