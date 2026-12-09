package qgrapx;

import android.content.Intent;
import android.net.Uri;
import com.careerwillapp.ABhi.AuthVerifyActivity;
import com.google.android.material.snackbar.Snackbar;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: qgrapx.ۦۖۛ, reason: contains not printable characters */
/* JADX INFO: compiled from: AuthVerifyActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0045 implements InterfaceC0228 {

    /* JADX INFO: renamed from: ۦۙۥ, reason: contains not printable characters */
    final /* synthetic */ AuthVerifyActivity f485;

    public C0045(AuthVerifyActivity authVerifyActivity) {
        this.f485 = authVerifyActivity;
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public void mo2168(String str, String str2, HashMap<String, Object> map) {
        if (str.equals("generate")) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                if (jSONObject.getBoolean("success")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                    if (jSONObject2.has("shortenedUrl")) {
                        Intent intent = new Intent();
                        intent.setAction("android.intent.action.VIEW");
                        intent.setData(Uri.parse(jSONObject2.getString("shortenedUrl")));
                        this.f485.startActivity(intent);
                    } else {
                        Snackbar.make(this.f485.f32, "Contact to MadXABhi...!!", -1).setAction("OK", new ViewOnClickListenerC0042(this)).show();
                    }
                } else {
                    Snackbar.make(this.f485.f32, jSONObject.getString("message"), -1).setAction("OK", new ViewOnClickListenerC0214(this)).show();
                }
            } catch (Exception e) {
                C0312.m2466(this.f485.getApplicationContext(), "Error: ".concat(e.toString()));
            }
        } else {
            try {
                JSONObject jSONObject3 = new JSONObject(str2);
                if (jSONObject3.getBoolean("success")) {
                    this.f485.f24.edit().putString("authKey", this.f485.f10.getText().toString().trim()).commit();
                    this.f485.f28 = new C0043(this);
                    this.f485.f4.schedule(this.f485.f28, 500L);
                } else {
                    Snackbar.make(this.f485.f32, jSONObject3.getString("message"), -1).setAction("OK", new ViewOnClickListenerC0264(this)).show();
                }
            } catch (Exception e2) {
                C0312.m2466(this.f485.getApplicationContext(), "Error: ".concat(e2.toString()));
            }
        }
        this.f485.m374(false);
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public void mo2167(String str, String str2) {
        C0312.m2466(this.f485.getApplicationContext(), str2);
    }
}
