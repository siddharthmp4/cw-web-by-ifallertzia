package qgrapx;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.careerwillapp.ABhi.AuthVerifyActivity;

/* JADX INFO: renamed from: qgrapx.ۦۖۚ, reason: contains not printable characters */
/* JADX INFO: compiled from: AuthVerifyActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0044 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۙ۬, reason: contains not printable characters */
    final /* synthetic */ AuthVerifyActivity f484;

    public ViewOnClickListenerC0044(AuthVerifyActivity authVerifyActivity) {
        this.f484 = authVerifyActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            Intent intent = new Intent();
            intent.setAction(C0343.m2530("NDoiX1c8MGhEViExKFkWNDcyRFc7ehBkfQI="));
            intent.setData(Uri.parse(this.f484.f24.getString(C0343.m2530("PTsxeVcaJCND"), "")));
            this.f484.startActivity(intent);
        } catch (Exception unused) {
            Intent intent2 = new Intent();
            intent2.setAction(C0343.m2530("NDoiX1c8MGhEViExKFkWNDcyRFc7ehBkfQI="));
            intent2.setData(Uri.parse(this.f484.f24.getString(C0343.m2530("ITM="), "")));
            this.f484.startActivity(intent2);
        }
    }
}
