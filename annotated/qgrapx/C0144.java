package qgrapx;

import android.util.Base64;
import android.view.View;
import android.widget.AdapterView;
import com.careerwillapp.ABhi.LecturesActivity;
import com.google.android.material.snackbar.Snackbar;
import com.google.gson.Gson;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

/* JADX INFO: renamed from: qgrapx.ۦۛۧ, reason: contains not printable characters */
/* JADX INFO: compiled from: LecturesActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0144 implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: ۦۨ۠, reason: contains not printable characters */
    final /* synthetic */ LecturesActivity f693;

    public C0144(LecturesActivity lecturesActivity) {
        this.f693 = lecturesActivity;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        String str = "OTE1Xlc7ET5Z";
        String str2 = "IT0rSHwgJidZUTo6";
        String str3 = "OTE1Xlc7GidAXQ==";
        String str4 = "Gh8=";
        String str5 = "Njg1fkw0IDNe";
        String string = this.f693.f153.getString("tok", "");
        String string2 = this.f693.f153.getString("appVer", "");
        String string3 = this.f693.f153.getString("cwkey", "");
        String string4 = this.f693.f153.getString("authKey", "");
        HashMap<String, Object> mapM2279 = C0126.m2279(this.f693.f153.getString("random_id", ""), string, string2, string3);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
        String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
        mapM2279.put("MadX-Auth-Key", strEncodeToString);
        mapM2279.put("MadX-Auth-Signature", strM2532);
        mapM2279.put("X-Auth-Key", string4);
        try {
            LecturesActivity lecturesActivity = this.f693;
            lecturesActivity.f155 = (HashMap) lecturesActivity.f170.get(i);
            try {
                if (!this.f693.f155.get("clsStatus").toString().equals("0")) {
                    if (this.f693.f160.getString("isPaid", "").equals("0")) {
                        this.f693.f178.m2430(mapM2279);
                        this.f693.f178.m2429("GET", this.f693.f153.getString("apiHost", "").concat(this.f693.f153.getString("apiRoutes", "").concat("/cw-batch-detail/".concat(this.f693.f167.get("batchId").toString().concat("?videoId=".concat(this.f693.f155.get("id").toString()))))), "abhi", this.f693.f179);
                    } else {
                        this.f693.f178.m2430(mapM2279);
                        this.f693.f178.m2429("GET", this.f693.f153.getString("apiHost", "").concat(this.f693.f153.getString("apiRoutes", "").concat("/api/".concat(this.f693.f153.getString("apiVersion", "").concat("/class-detail/".concat(this.f693.f155.get("id").toString()))))), "abhi", this.f693.f179);
                    }
                    this.f693.m444(true);
                } else {
                    Snackbar.make(this.f693.f186, "Class Start Time: ".concat(this.f693.f155.get("startDateTime").toString()), -1).setAction("OK", new ViewOnClickListenerC0145(this)).show();
                    str = "OTE1Xlc7ET5Z";
                    str2 = "IT0rSHwgJidZUTo6";
                    str3 = "OTE1Xlc7GidAXQ==";
                    str4 = "Gh8=";
                    str5 = "Njg1fkw0IDNe";
                }
                if (!this.f693.f184.contains(this.f693.f155.get("id").toString())) {
                    this.f693.f176 = new HashMap();
                    this.f693.f176.put("id", this.f693.f155.get("id").toString());
                    this.f693.f176.put(C0343.m2530(str3), this.f693.f155.get(C0343.m2530(str3)).toString());
                    this.f693.f176.put("posterUrl", this.f693.f155.get("posterUrl").toString());
                    this.f693.f176.put(C0343.m2530(str2), this.f693.f155.get(C0343.m2530(str2)).toString());
                    this.f693.f176.put("posterUrl", this.f693.f155.get("posterUrl").toString());
                    this.f693.f176.put("startDateTime", this.f693.f155.get("startDateTime").toString());
                    this.f693.f176.put(C0343.m2530(str), this.f693.f155.get(C0343.m2530(str)).toString());
                    this.f693.f176.put(C0343.m2530(str5), this.f693.f155.get(C0343.m2530(str5)).toString());
                    this.f693.f176.put("isPaid", this.f693.f155.get("isPaid").toString());
                    this.f693.f176.put("batchId", this.f693.f167.get("batchId").toString());
                    this.f693.f176.put("topicId", this.f693.f167.get("id").toString());
                    this.f693.f150.add(this.f693.f176);
                    this.f693.f184.edit().putString(this.f693.f155.get("id").toString(), "Liked").commit();
                }
                this.f693.f184.edit().putString("historyListView", new Gson().toJson(this.f693.f150)).commit();
            } catch (Exception e) {
                e = e;
                this.f693.m444(false);
                Snackbar.make(this.f693.f186, e.toString(), -1).setAction(C0343.m2530(str4), new ViewOnClickListenerC0142(this)).show();
            }
        } catch (Exception e2) {
            e = e2;
            str4 = "Gh8=";
        }
    }
}
