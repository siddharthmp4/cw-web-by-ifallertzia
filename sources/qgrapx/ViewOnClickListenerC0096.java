package qgrapx;

import android.view.View;
import com.careerwillapp.ABhi.PhysicsActivity;
import com.google.gson.Gson;

/* JADX INFO: renamed from: qgrapx.ۦۙۘ, reason: contains not printable characters */
/* JADX INFO: compiled from: FreeBatchesFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0096 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۥۖ, reason: contains not printable characters */
    private final /* synthetic */ int f609;

    /* JADX INFO: renamed from: ۦۥۜ, reason: contains not printable characters */
    final /* synthetic */ C0094 f610;

    ViewOnClickListenerC0096(C0094 c0094, int i) {
        this.f610 = c0094;
        this.f609 = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            this.f610.f604.f618 = this.f610.f605.get(this.f609);
            this.f610.f604.f623.edit().putString(C0343.m2530("PTsrSGgnMTBEVyAnAkxMNA=="), new Gson().toJson(this.f610.f604.f618)).commit();
            this.f610.f604.f623.edit().putString(C0343.m2530("PCcWTFEx"), C0343.m2530("ZQ==")).commit();
            this.f610.f604.f617.setClass(this.f610.f604.getContext().getApplicationContext(), PhysicsActivity.class);
            this.f610.f604.startActivity(this.f610.f604.f617);
        } catch (Exception e) {
            C0312.m2466(this.f610.f604.getContext().getApplicationContext(), e.toString());
        }
    }
}
