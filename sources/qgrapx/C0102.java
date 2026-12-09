package qgrapx;

import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: qgrapx.ۦۙ۠, reason: contains not printable characters */
/* JADX INFO: compiled from: FreeBatchesFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class C0102 implements InterfaceC0228 {

    /* JADX INFO: renamed from: ۦۤۚ, reason: contains not printable characters */
    final /* synthetic */ C0101 f646;

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2167(String str, String str2) {
    }

    C0102(C0101 c0101) {
        this.f646 = c0101;
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2168(String str, String str2, HashMap<String, Object> map) {
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject.getBoolean(C0343.m2530("JiElTl0mJw=="))) {
                JSONArray jSONArray = jSONObject.getJSONArray(C0343.m2530("MTUyTA=="));
                if (jSONArray.length() < 1) {
                    this.f646.f637 = true;
                }
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    HashMap map2 = new HashMap();
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map2.put(next, jSONObject2.getString(next));
                    }
                    this.f646.f634.add(map2);
                }
                this.f646.f625.setVisibility(8);
                this.f646.f627.setVisibility(8);
                if (this.f646.f634.isEmpty()) {
                    this.f646.f615.setText(C0343.m2530("Gjs2Xhl1GikNWzo6MkhWIXQnW1k8OCdPVDB0NERfPSBmQ1cieg=="));
                    this.f646.f627.setVisibility(0);
                }
            } else {
                C0312.m2466(this.f646.getContext().getApplicationContext(), jSONObject.getString(C0343.m2530("ODE1XlkyMQ==")));
            }
        } catch (Exception e) {
            this.f646.f625.setVisibility(8);
            this.f646.f627.setVisibility(0);
            this.f646.f615.setText(C0343.m2530("ECY0QkpvdA==").concat(e.toString()));
        }
        this.f646.f642.setVisibility(8);
        this.f646.f620 = false;
    }
}
