package qgrapx;

import android.os.Handler;
import android.os.Looper;
import com.careerwillapp.ABhi.MainActivity;
import com.google.android.material.snackbar.Snackbar;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: qgrapx.ۦۛۜ, reason: contains not printable characters */
/* JADX INFO: compiled from: MainActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0136 implements InterfaceC0228 {

    /* JADX INFO: renamed from: ۦ۫ۗ, reason: contains not printable characters */
    final /* synthetic */ MainActivity f684;

    public C0136(MainActivity mainActivity) {
        this.f684 = mainActivity;
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2168(String str, String str2, HashMap<String, Object> map) {
        if (this.f684.f211 || this.f684.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject.getBoolean("success")) {
                if (this.f684.f212 != null) {
                    this.f684.f212.cancel();
                }
                new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0133(this), 100L);
            } else {
                Snackbar.make(this.f684.f192, jSONObject.getString("message"), -1).setAction("OK", new ViewOnClickListenerC0134(this)).show();
                new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0027(this), 100L);
            }
        } catch (Exception unused) {
            new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0163(this), 100L);
        }
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2167(String str, String str2) {
        C0312.m2466(this.f684.getApplicationContext(), "Check Your Internet...!!");
    }
}
