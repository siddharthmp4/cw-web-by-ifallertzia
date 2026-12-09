package qgrapx;

import android.content.DialogInterface;
import android.net.Uri;
import com.careerwillapp.ABhi.HomeActivity;

/* JADX INFO: renamed from: qgrapx.ۦۚۗ, reason: contains not printable characters */
/* JADX INFO: compiled from: HomeActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class DialogInterfaceOnClickListenerC0113 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: ۦۧ۠, reason: contains not printable characters */
    final /* synthetic */ HomeActivity f658;

    public DialogInterfaceOnClickListenerC0113(HomeActivity homeActivity) {
        this.f658 = homeActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f658.f131.setAction(C0343.m2530("NDoiX1c8MGhEViExKFkWNDcyRFc7ehBkfQI="));
        this.f658.f131.setData(Uri.parse(this.f658.f130.getString(C0343.m2530("NDooQk07NyNAXTsgCkRWPg=="), "")));
        HomeActivity homeActivity = this.f658;
        homeActivity.startActivity(homeActivity.f131);
    }
}
