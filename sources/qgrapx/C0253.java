package qgrapx;

import com.careerwillapp.ABhi.SigninActivity;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: qgrapx.ۦۤۤۥ, reason: contains not printable characters */
/* JADX INFO: compiled from: TopicnotesFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class C0253 implements InterfaceC0228 {

    /* JADX INFO: renamed from: ۥۘۛۥ, reason: contains not printable characters */
    final /* synthetic */ C0335 f958;

    C0253(C0335 c0335) {
        this.f958 = c0335;
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2168(String str, String str2, HashMap<String, Object> map) {
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject.has(C0343.m2530("MTUyTA==")) && (!jSONObject.has(C0343.m2530("JzE1XVc7JyNuVzEx")) || jSONObject.getString(C0343.m2530("JzE1XVc7JyNuVzEx")).equals(C0343.m2530("Z2R2")))) {
                JSONArray jSONArray = jSONObject.getJSONObject(C0343.m2530("MTUyTA==")).getJSONArray(C0343.m2530("OzsySEsZPTVZ"));
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    HashMap map2 = new HashMap();
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map2.put(next, jSONObject2.getString(next));
                    }
                    this.f958.f1104.add(map2);
                }
                this.f958.f1090.setVisibility(8);
                this.f958.f1100.setVisibility(8);
                if (this.f958.f1104.isEmpty()) {
                    this.f958.f1100.setVisibility(0);
                    this.f958.f1089.setText(C0343.m2530("Gjs2Xhl1GikNdjogI14YMzszQ1x7"));
                    return;
                }
                return;
            }
            if (!jSONObject.getString(C0343.m2530("JzE1XVc7JyNuVzEx")).equals(C0343.m2530("YWR3")) || jSONObject.getString(C0343.m2530("JzE1XVc7JyNuVzEx")).equals(C0343.m2530("Z2R2"))) {
                return;
            }
            this.f958.f1092.setClass(this.f958.getContext().getApplicationContext(), SigninActivity.class);
            this.f958.f1092.setFlags(67108864);
            C0335 c0335 = this.f958;
            c0335.startActivity(c0335.f1092);
        } catch (Exception e) {
            this.f958.f1090.setVisibility(8);
            this.f958.f1100.setVisibility(0);
            this.f958.f1089.setText(C0343.m2530("ECY0QkpvdA==").concat(e.toString()));
        }
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2167(String str, String str2) {
        this.f958.f1090.setVisibility(8);
        this.f958.f1100.setVisibility(0);
        this.f958.f1089.setText(str2);
    }
}
