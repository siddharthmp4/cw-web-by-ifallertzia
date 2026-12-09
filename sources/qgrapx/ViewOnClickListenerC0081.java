package qgrapx;

import android.net.Uri;
import android.view.View;
import com.careerwillapp.ABhi.ExpiredActivity;

/* JADX INFO: renamed from: qgrapx.ۦۘۛ, reason: contains not printable characters */
/* JADX INFO: compiled from: ExpiredActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0081 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦ۠ۜ, reason: contains not printable characters */
    final /* synthetic */ ExpiredActivity f561;

    public ViewOnClickListenerC0081(ExpiredActivity expiredActivity) {
        this.f561 = expiredActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f561.f86.setAction(C0343.m2530("NDoiX1c8MGhEViExKFkWNDcyRFc7ehBkfQI="));
        this.f561.f86.setData(Uri.parse(this.f561.f83.getString(C0343.m2530("ICQiTEwwGC9DUw=="), "")));
        ExpiredActivity expiredActivity = this.f561;
        expiredActivity.startActivity(expiredActivity.f86);
    }
}
