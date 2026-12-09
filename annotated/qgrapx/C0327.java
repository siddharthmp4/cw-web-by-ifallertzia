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
            if (!jSONObject.has("data") || (jSONObject.has("responseCode") && !jSONObject.getString("responseCode").equals("200"))) {
                Snackbar.make(this.f1080.f404, jSONObject.optString("responseMessage", jSONObject.optString("message")), -1).setAction("OK", new ViewOnClickListenerC0325(this)).show();
            } else {
                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                if (!jSONObject2.getString("token").contains(this.f1080.f416.getString("tag", ""))) {
                    this.f1080.f416.edit().putString("tok", jSONObject2.getString("token")).commit();
                } else {
                    this.f1080.f416.edit().putString("tok", jSONObject2.getString("token").replace(this.f1080.f416.getString("tag", ""), "")).commit();
                }
                this.f1080.f416.edit().putString("password", this.f1080.f403.getText().toString()).commit();
                this.f1080.f416.edit().putString("number", this.f1080.f431.getText().toString()).commit();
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
        Snackbar.make(this.f1080.f404, "Check Your Internet...!!", -1).setAction("OK", new ViewOnClickListenerC0330(this)).show();
    }
}
