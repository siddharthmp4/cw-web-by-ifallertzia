package qgrapx;

import android.view.View;
import com.careerwillapp.ABhi.PhysicsActivity;
import com.google.gson.Gson;

/* JADX INFO: renamed from: qgrapx.ۦۡۘ, reason: contains not printable characters */
/* JADX INFO: compiled from: MyfavouriteFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0204 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۥۢ۟ۥ, reason: contains not printable characters */
    private final /* synthetic */ int f855;

    /* JADX INFO: renamed from: ۥۢ۠ۥ, reason: contains not printable characters */
    final /* synthetic */ C0205 f856;

    ViewOnClickListenerC0204(C0205 c0205, int i) {
        this.f856 = c0205;
        this.f855 = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            this.f856.f857.f793 = this.f856.f858.get(this.f855);
            this.f856.f857.f795.edit().putString(C0343.m2530("PTsrSGgnMTBEVyAnAkxMNA=="), new Gson().toJson(this.f856.f857.f793)).commit();
            this.f856.f857.f795.edit().putString(C0343.m2530("PCcWTFEx"), C0343.m2530("ZQ==")).commit();
            this.f856.f857.f792.setClass(this.f856.f857.getContext().getApplicationContext(), PhysicsActivity.class);
            this.f856.f857.startActivity(this.f856.f857.f792);
        } catch (Exception e) {
            C0312.m2466(this.f856.f857.getContext().getApplicationContext(), e.toString());
        }
    }
}
