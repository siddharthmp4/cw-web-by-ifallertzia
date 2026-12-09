package qgrapx;

import android.view.View;
import com.careerwillapp.ABhi.DebugActivity;

/* JADX INFO: renamed from: qgrapx.ۦۗۨ, reason: contains not printable characters */
/* JADX INFO: compiled from: DebugActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0073 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۜۨ, reason: contains not printable characters */
    final /* synthetic */ DebugActivity f551;

    public ViewOnClickListenerC0073(DebugActivity debugActivity) {
        this.f551 = debugActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f551.finishAffinity();
    }
}
