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
            String string = this.f696.f153.getString("tok", "");
            String string2 = this.f696.f153.getString("appVer", "");
            String string3 = this.f696.f153.getString("cwkey", "");
            String string4 = this.f696.f153.getString("authKey", "");
            HashMap<String, Object> mapM2279 = C0126.m2279(this.f696.f153.getString("random_id", ""), string, string2, string3);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
            String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
            mapM2279.put("MadX-Auth-Key", strEncodeToString);
            mapM2279.put("MadX-Auth-Signature", strM2532);
            mapM2279.put("X-Auth-Key", string4);
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject.has("data") && (!jSONObject.has("responseCode") || jSONObject.getString("responseCode").equals("200"))) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("data").getJSONObject("class_detail");
                if (jSONObject2.getString("lessonExt").equals("vdocrypt")) {
                    this.f696.f160.edit().putString("lessonUrl", jSONObject2.getString("lessonUrl")).commit();
                    if (jSONObject2.getString("clsStatus").equals("1")) {
                        this.f696.f160.edit().putString("isLive", "1").commit();
                    } else {
                        this.f696.f160.edit().putString("isLive", "0").commit();
                    }
                    this.f696.f174 = new HashMap();
                    this.f696.f174.put("flag", "1");
                    this.f696.f174.put("name", jSONObject2.getString("lessonUrl"));
                    this.f696.f177.m2431(this.f696.f174, 1);
                    this.f696.f177.m2430(mapM2279);
                    this.f696.f177.m2429("POST", this.f696.f153.getString("apiHost", "").concat(this.f696.f153.getString("apiRoutes", "").concat("/getVideoDetailsDrm")), "abhi", this.f696.f185);
                    return;
                }
                this.f696.m444(false);
                this.f696.f161.setAction("android.intent.action.VIEW");
                this.f696.f161.setData(Uri.parse("https://youtu.be/".concat(jSONObject2.getString("lessonUrl"))));
                LecturesActivity lecturesActivity = this.f696;
                lecturesActivity.startActivity(lecturesActivity.f161);
                return;
            }
            if (!jSONObject.getString("responseCode").equals("401") || jSONObject.getString("responseCode").equals("200")) {
                return;
            }
            Snackbar.make(this.f696.f186, jSONObject.getString("responseMessage"), -1).setAction("Login Now", new ViewOnClickListenerC0028(this)).show();
        } catch (Exception e) {
            this.f696.m444(false);
            Snackbar.make(this.f696.f186, e.toString(), -1).setAction("OK", new ViewOnClickListenerC0137(this)).show();
        }
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2167(String str, String str2) {
        C0312.m2466(this.f696.getApplicationContext(), "Check Your Internet...!!");
        this.f696.m444(false);
    }
}
