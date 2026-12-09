package qgrapx;

import android.view.View;
import com.careerwillapp.ABhi.PhysicsActivity;
import com.google.gson.Gson;

/* JADX INFO: renamed from: qgrapx.ۦۤ۫, reason: contains not printable characters */
/* JADX INFO: compiled from: SearchActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0260 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۥۦۚۥ, reason: contains not printable characters */
    final /* synthetic */ C0258 f968;

    /* JADX INFO: renamed from: ۦۘۛۥ, reason: contains not printable characters */
    private final /* synthetic */ int f969;

    ViewOnClickListenerC0260(C0258 c0258, int i) {
        this.f968 = c0258;
        this.f969 = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            this.f968.f963.f305 = this.f968.f964.get(this.f969);
            this.f968.f963.f307.edit().putString(C0343.m2530("PTsrSGgnMTBEVyAnAkxMNA=="), new Gson().toJson(this.f968.f963.f305)).commit();
            this.f968.f963.f307.edit().putString(C0343.m2530("PCcWTFEx"), C0343.m2530("ZQ==")).commit();
            this.f968.f963.f304.setClass(this.f968.f963.getApplicationContext(), PhysicsActivity.class);
            this.f968.f963.startActivity(this.f968.f963.f304);
        } catch (Exception e) {
            C0312.m2466(this.f968.f963.getApplicationContext(), e.toString());
        }
    }
}
