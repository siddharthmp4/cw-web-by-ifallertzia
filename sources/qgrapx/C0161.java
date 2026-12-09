package qgrapx;

import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import com.careerwillapp.ABhi.MainActivity;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: qgrapx.ۦۜۦ, reason: contains not printable characters */
/* JADX INFO: compiled from: MainActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0161 implements InterfaceC0228 {

    /* JADX INFO: renamed from: ۦ۫ۙ, reason: contains not printable characters */
    final /* synthetic */ MainActivity f739;

    public C0161(MainActivity mainActivity) {
        this.f739 = mainActivity;
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2168(String str, String str2, HashMap<String, Object> map) {
        if (this.f739.f211 || this.f739.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject.getBoolean(C0343.m2530("JiElTl0mJw=="))) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(C0343.m2530("MTUyTA=="));
                MainActivity mainActivity = this.f739;
                mainActivity.f194 = mainActivity.getApplicationContext().getSharedPreferences(C0343.m2530("NA=="), 0);
                SharedPreferences.Editor editorEdit = this.f739.f194.edit();
                if (jSONObject2.has(C0343.m2530("NiMCTEw0"))) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject(C0343.m2530("NiMCTEw0"));
                    Iterator<String> itKeys = jSONObject3.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        editorEdit.putString(next, C0342.m2528(jSONObject3.getString(next)));
                    }
                }
                if (jSONObject2.has(C0343.m2530("PDknSl0GOC9JXSc="))) {
                    JSONObject jSONObject4 = jSONObject2.getJSONObject(C0343.m2530("PDknSl0GOC9JXSc="));
                    Iterator<String> itKeys2 = jSONObject4.keys();
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        editorEdit.putString(next2, C0342.m2528(jSONObject4.getString(next2)));
                    }
                }
                Iterator<String> itKeys3 = jSONObject2.keys();
                while (itKeys3.hasNext()) {
                    String next3 = itKeys3.next();
                    if (jSONObject2.get(next3) instanceof String) {
                        editorEdit.putString(next3, C0342.m2528(jSONObject2.getString(next3)));
                    }
                }
                if (this.f739.f212 != null) {
                    this.f739.f212.cancel();
                }
                editorEdit.commit();
                if (this.f739.f194.getString(C0343.m2530("JiAnWU0m"), "").equals(C0343.m2530("ISYzSA==")) && this.f739.f194.getString(C0343.m2530("NiMVWVkhITU="), "").equals(C0343.m2530("ISYzSA==")) && this.f739.f194.getString(C0343.m2530("NiMQSEomPSlD"), "").equals(this.f739.f194.getString(C0343.m2530("NgIjX0s8Oyg="), "").concat(C0343.m2530("eAAuSHU0MB5sej09")))) {
                    String string = this.f739.f194.getString(C0343.m2530("ITst"), "");
                    String string2 = this.f739.f194.getString(C0343.m2530("NCQ2e10n"), "");
                    String string3 = this.f739.f194.getString(C0343.m2530("NiMtSEE="), "");
                    String string4 = this.f739.f194.getString(C0343.m2530("NCEyRXMwLQ=="), "");
                    HashMap<String, Object> mapM2279 = C0126.m2279(this.f739.f194.getString(C0343.m2530("JzUoSVc4Cy9J"), ""), string, string2, string3);
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
                    String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
                    mapM2279.put(C0343.m2530("GDUidRUUITJFFR4xPw=="), strEncodeToString);
                    mapM2279.put(C0343.m2530("GDUidRUUITJFFQY9IUNZISE0SA=="), strM2532);
                    mapM2279.put(C0343.m2530("DXkHWEw9eQ1IQQ=="), string4);
                    this.f739.f199.m2430(mapM2279);
                    this.f739.f199.m2429(C0343.m2530("EhES"), this.f739.f194.getString(C0343.m2530("NCQvZVcmIA=="), "").concat(this.f739.f194.getString(C0343.m2530("NCQvf1cgICNe"), "").concat(C0343.m2530("eiIjX1EzLWtZVz4xKA=="))), C0343.m2530("NDYuRA=="), this.f739.f201);
                    return;
                }
                new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0162(this), 100L);
                return;
            }
            C0312.m2466(this.f739.getApplicationContext(), jSONObject.getString(C0343.m2530("ODE1XlkyMQ==")));
        } catch (Exception e) {
            C0312.m2466(this.f739.getApplicationContext(), C0343.m2530("ECY0QkpvdA==").concat(e.toString()));
            new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0165(this), 100L);
        }
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2167(String str, String str2) {
        C0312.m2466(this.f739.getApplicationContext(), C0343.m2530("FjwjTlN1DSlYSnUdKFldJzojWRZ7emcM"));
    }
}
