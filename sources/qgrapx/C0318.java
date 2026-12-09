package qgrapx;

import com.google.android.material.snackbar.Snackbar;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: qgrapx.ۦۧۨ, reason: contains not printable characters */
/* JADX INFO: compiled from: TopiclecFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class C0318 implements InterfaceC0228 {

    /* JADX INFO: renamed from: ۥۧۡۥ, reason: contains not printable characters */
    final /* synthetic */ C0317 f1070;

    C0318(C0317 c0317) {
        this.f1070 = c0317;
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2168(String str, String str2, HashMap<String, Object> map) {
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject.has(C0343.m2530("MTUyTA==")) && (!jSONObject.has(C0343.m2530("JzE1XVc7JyNuVzEx")) || jSONObject.getString(C0343.m2530("JzE1XVc7JyNuVzEx")).equals(C0343.m2530("Z2R2")))) {
                JSONArray jSONArray = jSONObject.getJSONObject(C0343.m2530("MTUyTA==")).getJSONArray(C0343.m2530("NjgnXksZPTVZ"));
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    HashMap map2 = new HashMap();
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map2.put(next, jSONObject2.getString(next));
                    }
                    this.f1070.f1057.add(map2);
                }
                this.f1070.f1040.setVisibility(8);
                this.f1070.f1053.setVisibility(8);
                if (this.f1070.f1057.isEmpty()) {
                    this.f1070.f1053.setVisibility(0);
                    this.f1070.f1039.setText(C0343.m2530("Gjs2Xhl1GikNezk1NV5dJnQgQk07MGg="));
                    this.f1070.f1040.setVisibility(8);
                    return;
                }
                return;
            }
            if (!jSONObject.getString(C0343.m2530("JzE1XVc7JyNuVzEx")).equals(C0343.m2530("YWR3")) || jSONObject.getString(C0343.m2530("JzE1XVc7JyNuVzEx")).equals(C0343.m2530("Z2R2"))) {
                return;
            }
            Snackbar.make(this.f1070.f1068, jSONObject.getString(C0343.m2530("JzE1XVc7JyNgXSYnJ0pd")), -1).setAction(C0343.m2530("GTshRFZ1Gila"), new ViewOnClickListenerC0250(this)).show();
        } catch (Exception e) {
            this.f1070.f1040.setVisibility(8);
            this.f1070.f1053.setVisibility(0);
            this.f1070.f1039.setText(C0343.m2530("ECY0QkpvdA==").concat(e.toString()));
        }
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2167(String str, String str2) {
        this.f1070.f1040.setVisibility(8);
        this.f1070.f1053.setVisibility(0);
        this.f1070.f1039.setText(str2);
    }
}
