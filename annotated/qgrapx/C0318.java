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
            if (jSONObject.has("data") && (!jSONObject.has("responseCode") || jSONObject.getString("responseCode").equals("200"))) {
                JSONArray jSONArray = jSONObject.getJSONObject("data").getJSONArray("classList");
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
                    this.f1070.f1039.setText("Oops! No Classes found.");
                    this.f1070.f1040.setVisibility(8);
                    return;
                }
                return;
            }
            if (!jSONObject.getString("responseCode").equals("401") || jSONObject.getString("responseCode").equals("200")) {
                return;
            }
            Snackbar.make(this.f1070.f1068, jSONObject.getString("responseMessage"), -1).setAction("Login Now", new ViewOnClickListenerC0250(this)).show();
        } catch (Exception e) {
            this.f1070.f1040.setVisibility(8);
            this.f1070.f1053.setVisibility(0);
            this.f1070.f1039.setText("Error: ".concat(e.toString()));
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
