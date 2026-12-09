package qgrapx;

import com.careerwillapp.ABhi.SigninActivity;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: qgrapx.ۦۘۥ, reason: contains not printable characters */
/* JADX INFO: compiled from: DppPdfFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class C0088 implements InterfaceC0228 {

    /* JADX INFO: renamed from: ۦ۟ۡ, reason: contains not printable characters */
    final /* synthetic */ C0087 f588;

    C0088(C0087 c0087) {
        this.f588 = c0087;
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
                    this.f588.f580.add(map2);
                }
                this.f588.f568.setVisibility(8);
                this.f588.f577.setVisibility(8);
                if (this.f588.f580.isEmpty()) {
                    this.f588.f577.setVisibility(0);
                    this.f588.f567.setText(C0343.m2530("Gjs2Xhl1GikNfAUEZn18EydmS1cgOiID"));
                    return;
                }
                return;
            }
            if (!jSONObject.getString(C0343.m2530("JzE1XVc7JyNuVzEx")).equals(C0343.m2530("YWR3")) || jSONObject.getString(C0343.m2530("JzE1XVc7JyNuVzEx")).equals(C0343.m2530("Z2R2"))) {
                return;
            }
            this.f588.f570.setClass(this.f588.getContext().getApplicationContext(), SigninActivity.class);
            this.f588.f570.setFlags(67108864);
            C0087 c0087 = this.f588;
            c0087.startActivity(c0087.f570);
        } catch (Exception e) {
            this.f588.f568.setVisibility(8);
            this.f588.f577.setVisibility(0);
            this.f588.f567.setText(C0343.m2530("ECY0QkpvdA==").concat(e.toString()));
        }
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2167(String str, String str2) {
        this.f588.f568.setVisibility(8);
        this.f588.f577.setVisibility(0);
        this.f588.f567.setText(C0343.m2530("FjwjTlN1LSlYSnUdKFldJzojWRZ7emc="));
    }
}
