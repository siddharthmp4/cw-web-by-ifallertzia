package qgrapx;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.view.View;
import com.careerwillapp.ABhi.DebugActivity;
import com.google.android.material.snackbar.Snackbar;

/* JADX INFO: renamed from: qgrapx.ۦۗۥ, reason: contains not printable characters */
/* JADX INFO: compiled from: DebugActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0070 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۜۦ, reason: contains not printable characters */
    final /* synthetic */ DebugActivity f548;

    public ViewOnClickListenerC0070(DebugActivity debugActivity) {
        this.f548 = debugActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        DebugActivity debugActivity = this.f548;
        debugActivity.getApplicationContext();
        ((ClipboardManager) debugActivity.getSystemService(C0343.m2530("NjgvXVo6NTRJ"))).setPrimaryClip(ClipData.newPlainText(C0343.m2530("NjgvXVo6NTRJ"), this.f548.f77.getText().toString()));
        Snackbar.make(this.f548.f77, C0343.m2530("ECY0Qkp1FyldUTAwZn5NNjcjXkszISpBQXt6aAwZ"), -1).setAction(C0343.m2530("Gh8="), new O(this)).show();
    }
}
