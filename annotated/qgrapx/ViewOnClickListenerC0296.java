package qgrapx;

import android.net.Uri;
import android.view.View;
import com.careerwillapp.ABhi.SigninActivity;

/* JADX INFO: renamed from: qgrapx.ۦۦۤ, reason: contains not printable characters */
/* JADX INFO: compiled from: SigninActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0296 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۚۘۥ, reason: contains not printable characters */
    final /* synthetic */ SigninActivity f1012;

    public ViewOnClickListenerC0296(SigninActivity signinActivity) {
        this.f1012 = signinActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f1012.f422.setAction("android.intent.action.VIEW");
        this.f1012.f422.setData(Uri.parse("https://web.careerwill.com/register"));
        SigninActivity signinActivity = this.f1012;
        signinActivity.startActivity(signinActivity.f422);
    }
}
