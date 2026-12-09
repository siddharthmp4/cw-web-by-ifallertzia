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
        if (str.equals(C0343.m2530("MjEoSEo0ICM="))) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                if (jSONObject.getBoolean(C0343.m2530("JiElTl0mJw=="))) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(C0343.m2530("MTUyTA=="));
                    if (jSONObject2.has(C0343.m2530("JjwpX0wwOiNJbSc4"))) {
                        Intent intent = new Intent();
                        intent.setAction(C0343.m2530("NDoiX1c8MGhEViExKFkWNDcyRFc7ehBkfQI="));
                        intent.setData(Uri.parse(jSONObject2.getString(C0343.m2530("JjwpX0wwOiNJbSc4"))));
                        this.f485.startActivity(intent);
                    } else {
                        Snackbar.make(this.f485.f32, C0343.m2530("FjsoWVk2IGZZV3UZJ0lgFBYuRBZ7emcM"), -1).setAction(C0343.m2530("Gh8="), new ViewOnClickListenerC0042(this)).show();
                    }
                } else {
                    Snackbar.make(this.f485.f32, jSONObject.getString(C0343.m2530("ODE1XlkyMQ==")), -1).setAction(C0343.m2530("Gh8="), new ViewOnClickListenerC0214(this)).show();
                }
            } catch (Exception e) {
                C0312.m2466(this.f485.getApplicationContext(), C0343.m2530("ECY0QkpvdA==").concat(e.toString()));
            }
        } else {
            try {
                JSONObject jSONObject3 = new JSONObject(str2);
                if (jSONObject3.getBoolean(C0343.m2530("JiElTl0mJw=="))) {
                    this.f485.f24.edit().putString(C0343.m2530("NCEyRXMwLQ=="), this.f485.f10.getText().toString().trim()).commit();
                    this.f485.f28 = new C0043(this);
                    this.f485.f4.schedule(this.f485.f28, 500L);
                } else {
                    Snackbar.make(this.f485.f32, jSONObject3.getString(C0343.m2530("ODE1XlkyMQ==")), -1).setAction(C0343.m2530("Gh8="), new ViewOnClickListenerC0264(this)).show();
                }
            } catch (Exception e2) {
                C0312.m2466(this.f485.getApplicationContext(), C0343.m2530("ECY0QkpvdA==").concat(e2.toString()));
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
