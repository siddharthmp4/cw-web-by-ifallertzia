package qgrapx;

import android.content.Intent;
import android.view.View;

/* JADX INFO: renamed from: qgrapx.ۦ۟ۨ, reason: contains not printable characters */
/* JADX INFO: compiled from: MybatchFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0181 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۥۢ, reason: contains not printable characters */
    final /* synthetic */ C0175 f814;

    /* JADX INFO: renamed from: ۦۧ, reason: contains not printable characters */
    private final /* synthetic */ int f815;

    ViewOnClickListenerC0181(C0175 c0175, int i) {
        this.f814 = c0175;
        this.f815 = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Intent intent = new Intent(C0343.m2530("NjsrA1wlOCdUFhYcCGp9CgcKZHwQ"));
        intent.putExtra(C0343.m2530("JTs1"), String.valueOf(this.f815));
        view.getContext().sendBroadcast(intent);
    }
}
