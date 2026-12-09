package qgrapx;

import android.net.Uri;
import android.util.Base64;
import com.careerwillapp.ABhi.SigninActivity;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: qgrapx.ۦۡۡ, reason: contains not printable characters */
/* JADX INFO: compiled from: ProfileFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class C0211 implements InterfaceC0228 {

    /* JADX INFO: renamed from: ۦۦۡۥ, reason: contains not printable characters */
    final /* synthetic */ C0208 f889;

    C0211(C0208 c0208) {
        this.f889 = c0208;
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2168(String str, String str2, HashMap<String, Object> map) {
        try {
            String string = this.f889.f862.getString(C0343.m2530("ITst"), "");
            String string2 = this.f889.f862.getString(C0343.m2530("NCQ2e10n"), "");
            String string3 = this.f889.f862.getString(C0343.m2530("NiMtSEE="), "");
            String string4 = this.f889.f862.getString(C0343.m2530("NCEyRXMwLQ=="), "");
            HashMap<String, Object> mapM2279 = C0126.m2279(this.f889.f862.getString(C0343.m2530("JzUoSVc4Cy9J"), ""), string, string2, string3);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
            String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
            mapM2279.put(C0343.m2530("GDUidRUUITJFFR4xPw=="), strEncodeToString);
            mapM2279.put(C0343.m2530("GDUidRUUITJFFQY9IUNZISE0SA=="), strM2532);
            mapM2279.put(C0343.m2530("DXkHWEw9eQ1IQQ=="), string4);
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject.has(C0343.m2530("MTUyTA==")) && (!jSONObject.has(C0343.m2530("JzE1XVc7JyNuVzEx")) || jSONObject.getString(C0343.m2530("JzE1XVc7JyNuVzEx")).equals(C0343.m2530("Z2R2")))) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(C0343.m2530("MTUyTA==")).getJSONObject(C0343.m2530("NjgnXksRMTJMUTk="));
                if (jSONObject2.getString(C0343.m2530("OTE1Xlc7ET5Z")).equals(C0343.m2530("IzApTkosJDI="))) {
                    this.f889.f866.edit().putString(C0343.m2530("OTE1Xlc7ATRB"), jSONObject2.getString(C0343.m2530("OTE1Xlc7ATRB"))).commit();
                    if (jSONObject2.getString(C0343.m2530("Njg1fkw0IDNe")).equals(C0343.m2530("ZA=="))) {
                        this.f889.f866.edit().putString(C0343.m2530("PCcKRE4w"), C0343.m2530("ZA==")).commit();
                    } else {
                        this.f889.f866.edit().putString(C0343.m2530("PCcKRE4w"), C0343.m2530("ZQ==")).commit();
                    }
                    this.f889.f879 = new HashMap();
                    this.f889.f879.put(C0343.m2530("MzgnSg=="), C0343.m2530("ZA=="));
                    this.f889.f879.put(C0343.m2530("OzUrSA=="), jSONObject2.getString(C0343.m2530("OTE1Xlc7ATRB")));
                    this.f889.f881.m2431(this.f889.f879, 1);
                    this.f889.f881.m2430(mapM2279);
                    this.f889.f881.m2429(C0343.m2530("BRsVeQ=="), this.f889.f862.getString(C0343.m2530("NCQvZVcmIA=="), "").concat(this.f889.f862.getString(C0343.m2530("NCQvf1cgICNe"), "").concat(C0343.m2530("ejMjWW48MCNCfDAgJ0RUJhA0QA=="))), C0343.m2530("NDYuRA=="), this.f889.f886);
                    return;
                }
                this.f889.m2414(false);
                this.f889.f867.setAction(C0343.m2530("NDoiX1c8MGhEViExKFkWNDcyRFc7ehBkfQI="));
                this.f889.f867.setData(Uri.parse(C0343.m2530("PSAyXUtve2lUVyAgMwNaMHs=").concat(jSONObject2.getString(C0343.m2530("OTE1Xlc7ATRB")))));
                C0208 c0208 = this.f889;
                c0208.startActivity(c0208.f867);
                return;
            }
            if (!jSONObject.getString(C0343.m2530("JzE1XVc7JyNuVzEx")).equals(C0343.m2530("YWR3")) || jSONObject.getString(C0343.m2530("JzE1XVc7JyNuVzEx")).equals(C0343.m2530("Z2R2"))) {
                return;
            }
            this.f889.f867.setClass(this.f889.getContext().getApplicationContext(), SigninActivity.class);
            this.f889.f867.setFlags(67108864);
            C0208 c0209 = this.f889;
            c0209.startActivity(c0209.f867);
        } catch (Exception e) {
            this.f889.m2414(false);
            C0312.m2466(this.f889.getContext().getApplicationContext(), e.toString());
        }
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2167(String str, String str2) {
        C0312.m2466(this.f889.getContext().getApplicationContext(), C0343.m2530("FjwjTlN1DSlYSnUdKFldJzojWRZ7emcM"));
        this.f889.m2414(false);
    }
}
