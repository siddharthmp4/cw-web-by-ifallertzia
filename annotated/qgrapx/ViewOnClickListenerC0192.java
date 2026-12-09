package qgrapx;

import android.view.View;
import com.careerwillapp.ABhi.PhysicsActivity;
import com.google.android.material.snackbar.Snackbar;

/* JADX INFO: renamed from: qgrapx.ۦ۠۠, reason: contains not printable characters */
/* JADX INFO: compiled from: PhysicsActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0192 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۥۢۜۥ, reason: contains not printable characters */
    final /* synthetic */ PhysicsActivity f828;

    public ViewOnClickListenerC0192(PhysicsActivity physicsActivity) {
        this.f828 = physicsActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f828.f274.size() == 0) {
            Snackbar.make(this.f828.f264, "Oops! No schedule added for this batch...!", -1).setAction("OK", new ViewOnClickListenerC0193(this)).show();
        } else {
            C0225.m2424(this.f828.f274).show(this.f828.getSupportFragmentManager(), "BatchBottomSheet");
        }
    }
}
