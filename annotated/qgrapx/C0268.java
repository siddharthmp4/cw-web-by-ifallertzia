package qgrapx;

import androidx.media3.common.C;
import com.careerwillapp.ABhi.AuthVerifyActivity;
import com.careerwillapp.ABhi.LecturesActivity;
import com.careerwillapp.ABhi.PlayerActivity;
import com.google.android.material.snackbar.Snackbar;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: qgrapx.ۦۥۗۥ, reason: contains not printable characters */
/* JADX INFO: compiled from: LecturesActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0268 implements InterfaceC0228 {

    /* JADX INFO: renamed from: ۦۧ۬, reason: contains not printable characters */
    final /* synthetic */ LecturesActivity f980;

    public C0268(LecturesActivity lecturesActivity) {
        this.f980 = lecturesActivity;
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2168(String str, String str2, HashMap<String, Object> map) {
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject.getInt("status") == 403) {
                this.f980.f161.setFlags(C.BUFFER_FLAG_LAST_SAMPLE);
                this.f980.f161.setClass(this.f980.getApplicationContext(), AuthVerifyActivity.class);
                LecturesActivity lecturesActivity = this.f980;
                lecturesActivity.startActivity(lecturesActivity.f161);
            }
            if (jSONObject.getBoolean("success")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                boolean zIsEmpty = jSONObject2.optString("clearkeys", "").isEmpty();
                this.f980.f160.edit().putString("link", jSONObject2.getString("link")).commit();
                this.f980.f160.edit().putString("clearkeys", jSONObject2.optString("clearkeys", "")).commit();
                if (zIsEmpty) {
                    this.f980.f163.putExtra("title", this.f980.f155.get("lessonName").toString());
                    this.f980.f163.putExtra("url", jSONObject2.getString("link"));
                    this.f980.f163.putExtra("referer", "");
                    this.f980.f163.putExtra("origin", "");
                    this.f980.f163.putExtra("cookie", "");
                    this.f980.f163.putExtra("key", "");
                    this.f980.f163.putExtra("scheme", "widevine");
                    this.f980.f163.putExtra("videoType", "HLS");
                    this.f980.f163.putExtra("jsonExtraHeaders", "");
                    this.f980.f163.putExtra("dl_url_idm", jSONObject2.getString("link"));
                    this.f980.f163.setClass(this.f980.getApplicationContext(), PlayerActivity.class);
                    LecturesActivity lecturesActivity2 = this.f980;
                    lecturesActivity2.startActivity(lecturesActivity2.f163);
                } else {
                    this.f980.f163.putExtra("useragent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36");
                    this.f980.f163.putExtra("title", this.f980.f155.get("lessonName").toString());
                    this.f980.f163.putExtra("url", jSONObject2.getString("link"));
                    this.f980.f163.putExtra("referer", "");
                    this.f980.f163.putExtra("origin", "");
                    this.f980.f163.putExtra("cookie", "");
                    this.f980.f163.putExtra("key", jSONObject2.optString("clearkeys", ""));
                    this.f980.f163.putExtra("scheme", "widevine");
                    this.f980.f163.putExtra("videoType", "DASH");
                    this.f980.f163.putExtra("jsonExtraHeaders", "");
                    this.f980.f163.putExtra("dl_url_idm", jSONObject2.getString("link"));
                    this.f980.f163.setClass(this.f980.getApplicationContext(), PlayerActivity.class);
                    LecturesActivity lecturesActivity3 = this.f980;
                    lecturesActivity3.startActivity(lecturesActivity3.f163);
                    this.f980.f163.putExtra("useragent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36");
                }
            } else {
                C0312.m2466(this.f980.getApplicationContext(), jSONObject.getString("message"));
            }
        } catch (Exception e) {
            this.f980.m444(false);
            Snackbar.make(this.f980.f186, e.toString(), -1).setAction("OK", new ViewOnClickListenerC0138(this)).show();
        }
        this.f980.m444(false);
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2167(String str, String str2) {
        C0312.m2466(this.f980.getApplicationContext(), "Check Your Internet...!!");
        this.f980.m444(false);
    }
}
