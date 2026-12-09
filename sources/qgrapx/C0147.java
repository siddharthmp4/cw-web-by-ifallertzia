package qgrapx;

import android.net.Uri;
import android.util.Base64;
import com.careerwillapp.ABhi.LecturesActivity;
import com.google.android.material.snackbar.Snackbar;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: qgrapx.ۦۛ۬, reason: contains not printable characters */
/* JADX INFO: compiled from: LecturesActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0147 implements InterfaceC0228 {

    /* JADX INFO: renamed from: ۦۨۖ, reason: contains not printable characters */
    final /* synthetic */ LecturesActivity f696;

    public C0147(LecturesActivity lecturesActivity) {
        this.f696 = lecturesActivity;
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2168(String str, String str2, HashMap<String, Object> map) {
        try {
            String string = this.f696.f153.getString(C0343.m2530("ITst"), "");
            String string2 = this.f696.f153.getString(C0343.m2530("NCQ2e10n"), "");
            String string3 = this.f696.f153.getString(C0343.m2530("NiMtSEE="), "");
            String string4 = this.f696.f153.getString(C0343.m2530("NCEyRXMwLQ=="), "");
            HashMap<String, Object> mapM2279 = C0126.m2279(this.f696.f153.getString(C0343.m2530("JzUoSVc4Cy9J"), ""), string, string2, string3);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
            String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
            mapM2279.put(C0343.m2530("GDUidRUUITJFFR4xPw=="), strEncodeToString);
            mapM2279.put(C0343.m2530("GDUidRUUITJFFQY9IUNZISE0SA=="), strM2532);
            mapM2279.put(C0343.m2530("DXkHWEw9eQ1IQQ=="), string4);
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject.has(C0343.m2530("MTUyTA==")) && (!jSONObject.has(C0343.m2530("JzE1XVc7JyNuVzEx")) || jSONObject.getString(C0343.m2530("JzE1XVc7JyNuVzEx")).equals(C0343.m2530("Z2R2")))) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(C0343.m2530("MTUyTA==")).getJSONObject(C0343.m2530("NjgnXksKMCNZWTw4"));
                if (jSONObject2.getString(C0343.m2530("OTE1Xlc7ET5Z")).equals(C0343.m2530("IzApTkosJDI="))) {
                    this.f696.f160.edit().putString(C0343.m2530("OTE1Xlc7ATRB"), jSONObject2.getString(C0343.m2530("OTE1Xlc7ATRB"))).commit();
                    if (jSONObject2.getString(C0343.m2530("Njg1fkw0IDNe")).equals(C0343.m2530("ZA=="))) {
                        this.f696.f160.edit().putString(C0343.m2530("PCcKRE4w"), C0343.m2530("ZA==")).commit();
                    } else {
                        this.f696.f160.edit().putString(C0343.m2530("PCcKRE4w"), C0343.m2530("ZQ==")).commit();
                    }
                    this.f696.f174 = new HashMap();
                    this.f696.f174.put(C0343.m2530("MzgnSg=="), C0343.m2530("ZA=="));
                    this.f696.f174.put(C0343.m2530("OzUrSA=="), jSONObject2.getString(C0343.m2530("OTE1Xlc7ATRB")));
                    this.f696.f177.m2431(this.f696.f174, 1);
                    this.f696.f177.m2430(mapM2279);
                    this.f696.f177.m2429(C0343.m2530("BRsVeQ=="), this.f696.f153.getString(C0343.m2530("NCQvZVcmIA=="), "").concat(this.f696.f153.getString(C0343.m2530("NCQvf1cgICNe"), "").concat(C0343.m2530("ejMjWW48MCNCfDAgJ0RUJhA0QA=="))), C0343.m2530("NDYuRA=="), this.f696.f185);
                    return;
                }
                this.f696.m444(false);
                this.f696.f161.setAction(C0343.m2530("NDoiX1c8MGhEViExKFkWNDcyRFc7ehBkfQI="));
                this.f696.f161.setData(Uri.parse(C0343.m2530("PSAyXUtve2lUVyAgMwNaMHs=").concat(jSONObject2.getString(C0343.m2530("OTE1Xlc7ATRB")))));
                LecturesActivity lecturesActivity = this.f696;
                lecturesActivity.startActivity(lecturesActivity.f161);
                return;
            }
            if (!jSONObject.getString(C0343.m2530("JzE1XVc7JyNuVzEx")).equals(C0343.m2530("YWR3")) || jSONObject.getString(C0343.m2530("JzE1XVc7JyNuVzEx")).equals(C0343.m2530("Z2R2"))) {
                return;
            }
            Snackbar.make(this.f696.f186, jSONObject.getString(C0343.m2530("JzE1XVc7JyNgXSYnJ0pd")), -1).setAction(C0343.m2530("GTshRFZ1Gila"), new ViewOnClickListenerC0028(this)).show();
        } catch (Exception e) {
            this.f696.m444(false);
            Snackbar.make(this.f696.f186, e.toString(), -1).setAction(C0343.m2530("Gh8="), new ViewOnClickListenerC0137(this)).show();
        }
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2167(String str, String str2) {
        C0312.m2466(this.f696.getApplicationContext(), C0343.m2530("FjwjTlN1DSlYSnUdKFldJzojWRZ7emcM"));
        this.f696.m444(false);
    }
}
