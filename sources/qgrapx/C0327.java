package qgrapx;

import com.careerwillapp.ABhi.SigninActivity;
import com.google.android.material.snackbar.Snackbar;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: qgrapx.ۦۨۜ, reason: contains not printable characters */
/* JADX INFO: compiled from: SigninActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0327 implements InterfaceC0228 {

    /* JADX INFO: renamed from: ۥۖۧۥ, reason: contains not printable characters */
    final /* synthetic */ SigninActivity f1080;

    public C0327(SigninActivity signinActivity) {
        this.f1080 = signinActivity;
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2168(String str, String str2, HashMap<String, Object> map) {
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (!jSONObject.has(C0343.m2530("MTUyTA==")) || (jSONObject.has(C0343.m2530("JzE1XVc7JyNuVzEx")) && !jSONObject.getString(C0343.m2530("JzE1XVc7JyNuVzEx")).equals(C0343.m2530("Z2R2")))) {
                Snackbar.make(this.f1080.f404, jSONObject.optString(C0343.m2530("JzE1XVc7JyNgXSYnJ0pd"), jSONObject.optString(C0343.m2530("ODE1XlkyMQ=="))), -1).setAction(C0343.m2530("Gh8="), new ViewOnClickListenerC0325(this)).show();
            } else {
                JSONObject jSONObject2 = jSONObject.getJSONObject(C0343.m2530("MTUyTA=="));
                if (!jSONObject2.getString(C0343.m2530("ITstSFY=")).contains(this.f1080.f416.getString(C0343.m2530("ITUh"), ""))) {
                    this.f1080.f416.edit().putString(C0343.m2530("ITst"), jSONObject2.getString(C0343.m2530("ITstSFY="))).commit();
                } else {
                    this.f1080.f416.edit().putString(C0343.m2530("ITst"), jSONObject2.getString(C0343.m2530("ITstSFY=")).replace(this.f1080.f416.getString(C0343.m2530("ITUh"), ""), "")).commit();
                }
                this.f1080.f416.edit().putString(C0343.m2530("JTU1Xk86JiI="), this.f1080.f403.getText().toString()).commit();
                this.f1080.f416.edit().putString(C0343.m2530("OyErT10n"), this.f1080.f431.getText().toString()).commit();
                this.f1080.f419 = new C0326(this);
                this.f1080.f412.schedule(this.f1080.f419, 1000L);
            }
        } catch (Exception e) {
            C0312.m2466(this.f1080.getApplicationContext(), e.toString());
        }
        this.f1080.m551(false);
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2167(String str, String str2) {
        this.f1080.m551(false);
        Snackbar.make(this.f1080.f404, C0343.m2530("FjwjTlN1DSlYSnUdKFldJzojWRZ7emcM"), -1).setAction(C0343.m2530("Gh8="), new ViewOnClickListenerC0330(this)).show();
    }
}
