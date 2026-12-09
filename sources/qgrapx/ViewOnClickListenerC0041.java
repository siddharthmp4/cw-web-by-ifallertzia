package qgrapx;

import android.view.View;
import com.careerwillapp.ABhi.BatchChaptersActivity;

/* JADX INFO: renamed from: qgrapx.ۦۖۗ, reason: contains not printable characters */
/* JADX INFO: compiled from: BatchChaptersActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0041 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۛۨ, reason: contains not printable characters */
    final /* synthetic */ BatchChaptersActivity f481;

    public ViewOnClickListenerC0041(BatchChaptersActivity batchChaptersActivity) {
        this.f481 = batchChaptersActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f481.onBackPressed();
    }
}
