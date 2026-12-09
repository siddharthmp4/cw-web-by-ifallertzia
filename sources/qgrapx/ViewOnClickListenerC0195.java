package qgrapx;

import android.view.View;
import com.careerwillapp.ABhi.SigninActivity;

/* JADX INFO: renamed from: qgrapx.ۦ۠ۤ, reason: contains not printable characters */
/* JADX INFO: compiled from: NotesActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0195 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۥۢۢۥ, reason: contains not printable characters */
    final /* synthetic */ C0200 f835;

    ViewOnClickListenerC0195(C0200 c0200) {
        this.f835 = c0200;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f835.f851.f220.setClass(this.f835.f851.getApplicationContext(), SigninActivity.class);
        this.f835.f851.f220.setFlags(67108864);
        this.f835.f851.startActivity(this.f835.f851.f220);
    }
}
