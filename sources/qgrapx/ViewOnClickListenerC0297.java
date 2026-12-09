package qgrapx;

import android.view.View;
import com.careerwillapp.ABhi.GetchapterActivity;

/* JADX INFO: renamed from: qgrapx.ۦۦۥ, reason: contains not printable characters */
/* JADX INFO: compiled from: GetchapterActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0297 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۤ۫, reason: contains not printable characters */
    final /* synthetic */ GetchapterActivity f1013;

    public ViewOnClickListenerC0297(GetchapterActivity getchapterActivity) {
        this.f1013 = getchapterActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f1013.onBackPressed();
    }
}
