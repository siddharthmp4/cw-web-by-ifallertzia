package qgrapx;

import android.view.View;
import com.careerwillapp.ABhi.LecturesActivity;

/* JADX INFO: renamed from: qgrapx.ۦۚۙ, reason: contains not printable characters */
/* JADX INFO: compiled from: LecturesActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0115 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۨۛ, reason: contains not printable characters */
    final /* synthetic */ LecturesActivity f662;

    public ViewOnClickListenerC0115(LecturesActivity lecturesActivity) {
        this.f662 = lecturesActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f662.onBackPressed();
    }
}
