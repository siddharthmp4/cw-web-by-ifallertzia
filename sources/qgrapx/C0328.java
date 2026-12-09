package qgrapx;

import com.careerwillapp.ABhi.HomeActivity;
import com.careerwillapp.ABhi.SigninActivity;
import com.google.android.material.snackbar.Snackbar;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: qgrapx.ۦۨ۟, reason: contains not printable characters */
/* JADX INFO: compiled from: SigninActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0328 implements InterfaceC0228 {

    /* JADX INFO: renamed from: ۦۙ۫ۥ, reason: contains not printable characters */
    final /* synthetic */ SigninActivity f1081;

    public C0328(SigninActivity signinActivity) {
        this.f1081 = signinActivity;
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2168(String str, String str2, HashMap<String, Object> map) {
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (!jSONObject.has(C0343.m2530("JzE1XVc7JyNuVzEx")) || jSONObject.getString(C0343.m2530("JzE1XVc7JyNuVzEx")).equals(C0343.m2530("Z2R2"))) {
                this.f1081.f427.setClass(this.f1081.getApplicationContext(), HomeActivity.class);
                this.f1081.f427.setFlags(67108864);
                SigninActivity signinActivity = this.f1081;
                signinActivity.startActivity(signinActivity.f427);
            } else {
                Snackbar.make(this.f1081.f410, jSONObject.getString(C0343.m2530("JzE1XVc7JyNgXSYnJ0pd")), -1).setAction(C0343.m2530("Gh8="), new ViewOnClickListenerC0323(this)).show();
            }
        } catch (Exception e) {
            Snackbar.make(this.f1081.f410, e.toString(), -1).setAction(C0343.m2530("Gh8="), new ViewOnClickListenerC0324(this)).show();
        }
        this.f1081.m551(false);
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2167(String str, String str2) {
        C0312.m2466(this.f1081.getApplicationContext(), C0343.m2530("FjwjTlN1DSlYSnUdKFldJzojWRZ7emcM"));
        this.f1081.m551(false);
    }
}
