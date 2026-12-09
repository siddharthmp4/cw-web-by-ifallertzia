package qgrapx;

import android.os.Handler;
import android.os.Looper;
import com.careerwillapp.ABhi.MainActivity;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: qgrapx.ۦۜ۠, reason: contains not printable characters */
/* JADX INFO: compiled from: MainActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0156 implements InterfaceC0228 {

    /* JADX INFO: renamed from: ۦ۬۠, reason: contains not printable characters */
    final /* synthetic */ MainActivity f734;

    public C0156(MainActivity mainActivity) {
        this.f734 = mainActivity;
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2168(String str, String str2, HashMap<String, Object> map) {
        if (this.f734.f211 || this.f734.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject.getBoolean("success")) {
                this.f734.f194.edit().putString("homeApi", jSONObject.getJSONObject("data").getString("api")).commit();
                this.f734.m460();
                return;
            }
            C0312.m2466(this.f734.getApplicationContext(), jSONObject.getString("message"));
        } catch (Exception e) {
            C0312.m2466(this.f734.getApplicationContext(), "Error: ".concat(e.toString()));
            new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0157(this), 100L);
        }
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2167(String str, String str2) {
        C0312.m2466(this.f734.getApplicationContext(), "No Internet Connection...!");
    }
}
