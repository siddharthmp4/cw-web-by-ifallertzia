package qgrapx;

import android.net.Uri;
import android.view.View;

/* JADX INFO: renamed from: qgrapx.ۦ۟ۚ, reason: contains not printable characters */
/* JADX INFO: compiled from: MybatchFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0170 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦ۠, reason: contains not printable characters */
    final /* synthetic */ C0179 f786;

    ViewOnClickListenerC0170(C0179 c0179) {
        this.f786 = c0179;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f786.f812.f750.setAction(C0343.m2530("NDoiX1c8MGhEViExKFkWNDcyRFc7ehBkfQI="));
        this.f786.f812.f750.setData(Uri.parse(this.f786.f812.f757.getString(C0343.m2530("OT0oRgw="), "")));
        this.f786.f812.startActivity(this.f786.f812.f750);
    }
}
