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
            String string = this.f889.f862.getString("tok", "");
            String string2 = this.f889.f862.getString("appVer", "");
            String string3 = this.f889.f862.getString("cwkey", "");
            String string4 = this.f889.f862.getString("authKey", "");
            HashMap<String, Object> mapM2279 = C0126.m2279(this.f889.f862.getString("random_id", ""), string, string2, string3);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
            String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
            mapM2279.put("MadX-Auth-Key", strEncodeToString);
            mapM2279.put("MadX-Auth-Signature", strM2532);
            mapM2279.put("X-Auth-Key", string4);
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject.has("data") && (!jSONObject.has("responseCode") || jSONObject.getString("responseCode").equals("200"))) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("data").getJSONObject("classDetail");
                if (jSONObject2.getString("lessonExt").equals("vdocrypt")) {
                    this.f889.f866.edit().putString("lessonUrl", jSONObject2.getString("lessonUrl")).commit();
                    if (jSONObject2.getString("clsStatus").equals("1")) {
                        this.f889.f866.edit().putString("isLive", "1").commit();
                    } else {
                        this.f889.f866.edit().putString("isLive", "0").commit();
                    }
                    this.f889.f879 = new HashMap();
                    this.f889.f879.put("flag", "1");
                    this.f889.f879.put("name", jSONObject2.getString("lessonUrl"));
                    this.f889.f881.m2431(this.f889.f879, 1);
                    this.f889.f881.m2430(mapM2279);
                    this.f889.f881.m2429("POST", this.f889.f862.getString("apiHost", "").concat(this.f889.f862.getString("apiRoutes", "").concat("/getVideoDetailsDrm")), "abhi", this.f889.f886);
                    return;
                }
                this.f889.m2414(false);
                this.f889.f867.setAction("android.intent.action.VIEW");
                this.f889.f867.setData(Uri.parse("https://youtu.be/".concat(jSONObject2.getString("lessonUrl"))));
                C0208 c0208 = this.f889;
                c0208.startActivity(c0208.f867);
                return;
            }
            if (!jSONObject.getString("responseCode").equals("401") || jSONObject.getString("responseCode").equals("200")) {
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
        C0312.m2466(this.f889.getContext().getApplicationContext(), "Check Your Internet...!!");
        this.f889.m2414(false);
    }
}
