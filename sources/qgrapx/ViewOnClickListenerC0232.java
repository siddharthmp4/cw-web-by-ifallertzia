package qgrapx;

import android.net.Uri;
import android.view.View;
import com.careerwillapp.ABhi.AuthVerifyActivity;

/* JADX INFO: renamed from: qgrapx.ۦۢۥ, reason: contains not printable characters */
/* JADX INFO: compiled from: AuthVerifyActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0232 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۘۜ, reason: contains not printable characters */
    final /* synthetic */ AuthVerifyActivity f925;

    public ViewOnClickListenerC0232(AuthVerifyActivity authVerifyActivity) {
        this.f925 = authVerifyActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f925.f26.setAction(C0343.m2530("NDoiX1c8MGhEViExKFkWNDcyRFc7ehBkfQI="));
        this.f925.f26.setData(Uri.parse(this.f925.f24.getString(C0343.m2530("LCA="), "")));
        AuthVerifyActivity authVerifyActivity = this.f925;
        authVerifyActivity.startActivity(authVerifyActivity.f26);
    }
}
