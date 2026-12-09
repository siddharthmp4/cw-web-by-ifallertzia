package qgrapx;

import androidx.media3.common.C;
import com.careerwillapp.ABhi.AuthVerifyActivity;
import com.careerwillapp.ABhi.PlayerActivity;
import com.google.android.material.snackbar.Snackbar;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: qgrapx.ۦۡۢ, reason: contains not printable characters */
/* JADX INFO: compiled from: ProfileFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class C0212 implements InterfaceC0228 {

    /* JADX INFO: renamed from: ۦۦ۠ۥ, reason: contains not printable characters */
    final /* synthetic */ C0208 f890;

    C0212(C0208 c0208) {
        this.f890 = c0208;
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2168(String str, String str2, HashMap<String, Object> map) {
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject.getInt("status") == 403) {
                this.f890.f867.setFlags(C.BUFFER_FLAG_LAST_SAMPLE);
                this.f890.f867.setClass(this.f890.getContext().getApplicationContext(), AuthVerifyActivity.class);
                C0208 c0208 = this.f890;
                c0208.startActivity(c0208.f867);
            }
            if (jSONObject.getBoolean("success")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                boolean zIsEmpty = jSONObject2.optString("clearkeys", "").isEmpty();
                this.f890.f866.edit().putString("link", jSONObject2.getString("link")).commit();
                this.f890.f866.edit().putString("clearkeys", jSONObject2.optString("clearkeys", "")).commit();
                if (!zIsEmpty) {
                    this.f890.f868.putExtra("useragent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36");
                    this.f890.f868.putExtra("title", this.f890.f864.get("lessonName").toString());
                    this.f890.f868.putExtra("url", jSONObject2.getString("link"));
                    this.f890.f868.putExtra("referer", "");
                    this.f890.f868.putExtra("origin", "");
                    this.f890.f868.putExtra("cookie", "");
                    this.f890.f868.putExtra("key", jSONObject2.optString("clearkeys", ""));
                    this.f890.f868.putExtra("scheme", "widevine");
                    this.f890.f868.putExtra("videoType", "DASH");
                    this.f890.f868.putExtra("jsonExtraHeaders", "");
                    this.f890.f868.putExtra("dl_url_idm", jSONObject2.getString("link"));
                    this.f890.f868.putExtra("downloadType", this.f890.f862.getString("downloadType", ""));
                    this.f890.f868.setClass(this.f890.getContext().getApplicationContext(), PlayerActivity.class);
                    C0208 c0209 = this.f890;
                    c0209.startActivity(c0209.f868);
                } else {
                    this.f890.f868.putExtra("useragent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36");
                    this.f890.f868.putExtra("title", this.f890.f864.get("lessonName").toString());
                    this.f890.f868.putExtra("url", jSONObject2.getString("link"));
                    this.f890.f868.putExtra("referer", "");
                    this.f890.f868.putExtra("origin", "");
                    this.f890.f868.putExtra("cookie", "");
                    this.f890.f868.putExtra("key", "");
                    this.f890.f868.putExtra("scheme", "widevine");
                    this.f890.f868.putExtra("videoType", "HLS");
                    this.f890.f868.putExtra("jsonExtraHeaders", "");
                    this.f890.f868.putExtra("dl_url_idm", jSONObject2.getString("link"));
                    this.f890.f868.putExtra("downloadType", this.f890.f862.getString("downloadType", ""));
                    this.f890.f868.setClass(this.f890.getContext().getApplicationContext(), PlayerActivity.class);
                    C0208 c02010 = this.f890;
                    c02010.startActivity(c02010.f868);
                }
            } else {
                C0312.m2466(this.f890.getContext().getApplicationContext(), jSONObject.getString("message"));
            }
        } catch (Exception e) {
            this.f890.m2414(false);
            Snackbar.make(this.f890.f861, e.toString(), -1).setAction("OK", new ViewOnClickListenerC0209(this)).show();
        }
        this.f890.m2414(false);
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2167(String str, String str2) {
        this.f890.m2414(false);
    }
}
