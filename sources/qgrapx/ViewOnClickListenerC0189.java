package qgrapx;

import android.view.View;
import com.careerwillapp.ABhi.PhysicsActivity;

/* JADX INFO: renamed from: qgrapx.ۦ۠ۛ, reason: contains not printable characters */
/* JADX INFO: compiled from: PhysicsActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0189 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۥ۟ۥ, reason: contains not printable characters */
    final /* synthetic */ PhysicsActivity f825;

    public ViewOnClickListenerC0189(PhysicsActivity physicsActivity) {
        this.f825 = physicsActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f825.onBackPressed();
    }
}
