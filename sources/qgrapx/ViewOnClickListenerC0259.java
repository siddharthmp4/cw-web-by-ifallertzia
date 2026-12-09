package qgrapx;

import android.view.View;
import android.widget.ImageButton;
import com.careerwillapp.ABhi.R;

/* JADX INFO: renamed from: qgrapx.ۦۤۨۥ, reason: contains not printable characters */
/* JADX INFO: compiled from: Media3Helper.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0259 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۥۡۙۥ, reason: contains not printable characters */
    private boolean f965 = false;

    /* JADX INFO: renamed from: ۦۤۜۥ, reason: contains not printable characters */
    final /* synthetic */ C0150 f966;

    /* JADX INFO: renamed from: ۦۦۗۥ, reason: contains not printable characters */
    private final /* synthetic */ ImageButton f967;

    ViewOnClickListenerC0259(C0150 c0150, ImageButton imageButton) {
        this.f966 = c0150;
        this.f967 = imageButton;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f965) {
            this.f966.m2332(false);
            this.f967.setImageResource(R.drawable.ic_volume_down_white);
        } else {
            this.f966.m2332(true);
            this.f967.setImageResource(R.drawable.ic_volume_off_white);
        }
        this.f965 = !this.f965;
    }
}
