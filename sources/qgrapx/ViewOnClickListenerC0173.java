package qgrapx;

import android.net.Uri;
import android.view.View;

/* JADX INFO: renamed from: qgrapx.ۦ۟۟, reason: contains not printable characters */
/* JADX INFO: compiled from: MybatchFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0173 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۦ, reason: contains not printable characters */
    final /* synthetic */ C0179 f789;

    ViewOnClickListenerC0173(C0179 c0179) {
        this.f789 = c0179;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f789.f812.f750.setAction(C0343.m2530("NDoiX1c8MGhEViExKFkWNDcyRFc7ehBkfQI="));
        this.f789.f812.f750.setData(Uri.parse(this.f789.f812.f757.getString(C0343.m2530("OT0oRg0="), "")));
        this.f789.f812.startActivity(this.f789.f812.f750);
    }
}
