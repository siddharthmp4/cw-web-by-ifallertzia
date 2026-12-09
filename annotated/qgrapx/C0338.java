package qgrapx;

import androidx.media3.common.C;
import com.careerwillapp.ABhi.AuthVerifyActivity;
import com.careerwillapp.ABhi.PlayerActivity;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: qgrapx.ۦۨ۬, reason: contains not printable characters */
/* JADX INFO: compiled from: TopiclecFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class C0338 implements InterfaceC0228 {

    /* JADX INFO: renamed from: ۥۖۢۥ, reason: contains not printable characters */
    final /* synthetic */ C0317 f1114;

    C0338(C0317 c0317) {
        this.f1114 = c0317;
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2168(String str, String str2, HashMap<String, Object> map) {
        boolean z;
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject.getInt("status") == 403) {
                this.f1114.f1048.setFlags(C.BUFFER_FLAG_LAST_SAMPLE);
                this.f1114.f1048.setClass(this.f1114.getContext().getApplicationContext(), AuthVerifyActivity.class);
                C0317 c0317 = this.f1114;
                c0317.startActivity(c0317.f1048);
            }
            if (jSONObject.getBoolean("success")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                boolean zIsEmpty = jSONObject2.optString("clearkeys", "").isEmpty();
                this.f1114.f1047.edit().putString("link", jSONObject2.getString("link")).commit();
                this.f1114.f1047.edit().putString("clearkeys", jSONObject2.optString("clearkeys", "")).commit();
                if (!zIsEmpty) {
                    this.f1114.f1050.putExtra("useragent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36");
                    this.f1114.f1050.putExtra("title", this.f1114.f1044.get("lessonName").toString());
                    this.f1114.f1050.putExtra("url", jSONObject2.getString("link"));
                    this.f1114.f1050.putExtra("referer", "");
                    this.f1114.f1050.putExtra("origin", "");
                    this.f1114.f1050.putExtra("cookie", "");
                    this.f1114.f1050.putExtra("key", jSONObject2.optString("clearkeys", ""));
                    this.f1114.f1050.putExtra("scheme", "widevine");
                    this.f1114.f1050.putExtra("videoType", "DASH");
                    this.f1114.f1050.putExtra("jsonExtraHeaders", "");
                    this.f1114.f1050.putExtra("downloadType", this.f1114.f1041.getString("downloadType", ""));
                    this.f1114.f1050.putExtra("dl_url_idm", jSONObject2.getString("link"));
                    this.f1114.f1050.setClass(this.f1114.getContext().getApplicationContext(), PlayerActivity.class);
                    C0317 c0318 = this.f1114;
                    c0318.startActivity(c0318.f1050);
                } else {
                    this.f1114.f1050.putExtra("useragent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36");
                    this.f1114.f1050.putExtra("title", this.f1114.f1044.get("lessonName").toString());
                    this.f1114.f1050.putExtra("url", jSONObject2.getString("link"));
                    this.f1114.f1050.putExtra("referer", "");
                    this.f1114.f1050.putExtra("origin", "");
                    this.f1114.f1050.putExtra("cookie", "");
                    this.f1114.f1050.putExtra("key", "");
                    this.f1114.f1050.putExtra("scheme", "widevine");
                    this.f1114.f1050.putExtra("videoType", "HLS");
                    this.f1114.f1050.putExtra("jsonExtraHeaders", "");
                    this.f1114.f1050.putExtra("dl_url_idm", jSONObject2.getString("link"));
                    this.f1114.f1050.putExtra("downloadType", this.f1114.f1041.getString("downloadType", ""));
                    this.f1114.f1050.setClass(this.f1114.getContext().getApplicationContext(), PlayerActivity.class);
                    C0317 c0319 = this.f1114;
                    c0319.startActivity(c0319.f1050);
                }
            } else {
                C0312.m2466(this.f1114.getContext().getApplicationContext(), jSONObject.getString("message"));
            }
            z = false;
        } catch (Exception e) {
            C0312.m2466(this.f1114.getContext().getApplicationContext(), e.toString());
            z = false;
            this.f1114.m2495(false);
        }
        this.f1114.m2495(z);
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2167(String str, String str2) {
        C0312.m2466(this.f1114.getContext().getApplicationContext(), "Check Your Internet...!!");
        this.f1114.m2495(false);
    }
}
