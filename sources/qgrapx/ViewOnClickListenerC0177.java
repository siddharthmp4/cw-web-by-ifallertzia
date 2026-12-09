package qgrapx;

import android.view.View;
import com.careerwillapp.ABhi.PhysicsActivity;
import com.google.gson.Gson;

/* JADX INFO: renamed from: qgrapx.ۦ۟ۤ, reason: contains not printable characters */
/* JADX INFO: compiled from: MybatchFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0177 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۥ۠, reason: contains not printable characters */
    private final /* synthetic */ int f807;

    /* JADX INFO: renamed from: ۥ۫, reason: contains not printable characters */
    final /* synthetic */ C0185 f808;

    ViewOnClickListenerC0177(C0185 c0185, int i) {
        this.f808 = c0185;
        this.f807 = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            this.f808.f819.f760 = this.f808.f820.get(this.f807);
            this.f808.f819.f763.edit().putString(C0343.m2530("PTsrSGgnMTBEVyAnAkxMNA=="), new Gson().toJson(this.f808.f819.f760)).commit();
            this.f808.f819.f763.edit().putString(C0343.m2530("PCcWTFEx"), C0343.m2530("ZA==")).commit();
            this.f808.f819.f758.setClass(this.f808.f819.getContext().getApplicationContext(), PhysicsActivity.class);
            this.f808.f819.startActivity(this.f808.f819.f758);
        } catch (Exception e) {
            C0312.m2466(this.f808.f819.getContext().getApplicationContext(), e.toString());
        }
    }
}
