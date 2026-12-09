package qgrapx;

import android.app.Activity;
import android.view.View;

/* JADX INFO: renamed from: qgrapx.ۦۜۗ, reason: contains not printable characters */
/* JADX INFO: compiled from: Media3Helper.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0149 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۥ۬ۥ, reason: contains not printable characters */
    final /* synthetic */ C0150 f698;

    ViewOnClickListenerC0149(C0150 c0150) {
        this.f698 = c0150;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ((Activity) view.getContext()).finish();
    }
}
