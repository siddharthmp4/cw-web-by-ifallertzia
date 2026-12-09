package qgrapx;

import android.net.Uri;
import android.view.View;
import com.careerwillapp.ABhi.DebugActivity;

/* JADX INFO: renamed from: qgrapx.ۦۗۧ, reason: contains not printable characters */
/* JADX INFO: compiled from: DebugActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0072 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۥۗۥ, reason: contains not printable characters */
    final /* synthetic */ DebugActivity f550;

    public ViewOnClickListenerC0072(DebugActivity debugActivity) {
        this.f550 = debugActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f550.f72.setAction(C0343.m2530("NDoiX1c8MGhEViExKFkWNDcyRFc7ehBkfQI="));
        this.f550.f72.setData(Uri.parse(this.f550.f71.getString(C0343.m2530("ITM="), "")));
        DebugActivity debugActivity = this.f550;
        debugActivity.startActivity(debugActivity.f72);
    }
}
