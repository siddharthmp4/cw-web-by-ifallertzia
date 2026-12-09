package qgrapx;

import android.net.Uri;
import android.util.Base64;
import com.careerwillapp.ABhi.SigninActivity;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: qgrapx.ۦۧۦ, reason: contains not printable characters */
/* JADX INFO: compiled from: TopiclecFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class C0316 implements InterfaceC0228 {

    /* JADX INFO: renamed from: ۥۧۤۥ, reason: contains not printable characters */
    final /* synthetic */ C0317 f1035;

    C0316(C0317 c0317) {
        this.f1035 = c0317;
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2168(String str, String str2, HashMap<String, Object> map) {
        try {
            String string = this.f1035.f1041.getString("tok", "");
            String string2 = this.f1035.f1041.getString("appVer", "");
            String string3 = this.f1035.f1041.getString("cwkey", "");
            String string4 = this.f1035.f1041.getString("authKey", "");
            HashMap<String, Object> mapM2279 = C0126.m2279(this.f1035.f1041.getString("random_id", ""), string, string2, string3);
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
                    this.f1035.f1047.edit().putString("lessonUrl", jSONObject2.getString("lessonUrl")).commit();
                    if (jSONObject2.getString("clsStatus").equals("1")) {
                        this.f1035.f1047.edit().putString("isLive", "1").commit();
                    } else {
                        this.f1035.f1047.edit().putString("isLive", "0").commit();
                    }
                    this.f1035.f1061 = new HashMap();
                    this.f1035.f1061.put("flag", "1");
                    this.f1035.f1061.put("name", jSONObject2.getString("lessonUrl"));
                    this.f1035.f1063.m2431(this.f1035.f1061, 1);
                    this.f1035.f1063.m2430(mapM2279);
                    this.f1035.f1063.m2429("POST", this.f1035.f1041.getString("apiHost", "").concat(this.f1035.f1041.getString("apiRoutes", "").concat("/getVideoDetailsDrm")), "abhi", this.f1035.f1067);
                    return;
                }
                this.f1035.m2495(false);
                this.f1035.f1048.setAction("android.intent.action.VIEW");
                this.f1035.f1048.setData(Uri.parse("https://youtu.be/".concat(jSONObject2.getString("lessonUrl"))));
                C0317 c0317 = this.f1035;
                c0317.startActivity(c0317.f1048);
                return;
            }
            if (!jSONObject.getString("responseCode").equals("401") || jSONObject.getString("responseCode").equals("200")) {
                return;
            }
            this.f1035.f1048.setClass(this.f1035.getContext().getApplicationContext(), SigninActivity.class);
            this.f1035.f1048.setFlags(67108864);
            C0317 c0318 = this.f1035;
            c0318.startActivity(c0318.f1048);
        } catch (Exception e) {
            this.f1035.m2495(false);
            C0312.m2466(this.f1035.getContext().getApplicationContext(), e.toString());
        }
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2167(String str, String str2) {
        C0312.m2466(this.f1035.getContext().getApplicationContext(), "Check Your Internet...!!");
        this.f1035.m2495(false);
    }
}
