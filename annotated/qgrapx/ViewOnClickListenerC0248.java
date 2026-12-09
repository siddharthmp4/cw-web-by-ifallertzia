package qgrapx;

import android.util.Base64;
import android.view.View;
import android.widget.Toast;
import com.google.gson.Gson;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

/* JADX INFO: renamed from: qgrapx.ۦۤ۠ۥ, reason: contains not printable characters */
/* JADX INFO: compiled from: TopiclecFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0248 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۥۖۤۥ, reason: contains not printable characters */
    final /* synthetic */ C0332 f952;

    /* JADX INFO: renamed from: ۥۧۥۥ, reason: contains not printable characters */
    private final /* synthetic */ int f953;

    ViewOnClickListenerC0248(C0332 c0332, int i) {
        this.f952 = c0332;
        this.f953 = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str = "OTE1Xlc7ET5Z";
        String str2 = "IT0rSHwgJidZUTo6";
        String str3 = "OTE1Xlc7GidAXQ==";
        String str4 = "Njg1fkw0IDNe";
        String str5 = "JTs1WV0nATRB";
        try {
            String string = this.f952.f1085.f1041.getString("tok", "");
            String string2 = this.f952.f1085.f1041.getString("appVer", "");
            String string3 = this.f952.f1085.f1041.getString("cwkey", "");
            String string4 = this.f952.f1085.f1041.getString("authKey", "");
            HashMap<String, Object> mapM2279 = C0126.m2279(this.f952.f1085.f1041.getString("random_id", ""), string, string2, string3);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
            String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
            mapM2279.put("MadX-Auth-Key", strEncodeToString);
            mapM2279.put("MadX-Auth-Signature", strM2532);
            mapM2279.put("X-Auth-Key", string4);
            this.f952.f1085.f1044 = this.f952.f1086.get(this.f953);
            if (!this.f952.f1085.f1044.get("clsStatus").toString().equals("0")) {
                if (this.f952.f1085.f1047.getString("isPaid", "").equals("0")) {
                    this.f952.f1085.f1064.m2430(mapM2279);
                    this.f952.f1085.f1064.m2429("GET", this.f952.f1085.f1041.getString("apiHost", "").concat(this.f952.f1085.f1041.getString("apiRoutes", "").concat("/class-detail/".concat(this.f952.f1085.f1044.get("id").toString().concat("?batchId=".concat(this.f952.f1085.f1054.get("batchId").toString()))))), "abhi", this.f952.f1085.f1065);
                } else {
                    this.f952.f1085.f1064.m2430(mapM2279);
                    this.f952.f1085.f1064.m2429("GET", this.f952.f1085.f1041.getString("apiHost", "").concat(this.f952.f1085.f1041.getString("apiRoutes", "").concat("/api/".concat(this.f952.f1085.f1041.getString("apiVersion", "").concat("/class-detail/".concat(this.f952.f1085.f1044.get("id").toString().concat("?batchId=".concat(this.f952.f1085.f1054.get("batchId").toString()))))))), "abhi", this.f952.f1085.f1065);
                }
                this.f952.f1085.m2495(true);
            } else {
                Toast.makeText(this.f952.f1085.requireContext(), "Class Start Time: " + this.f952.f1085.f1044.get("startDateTime").toString(), 0).show();
                str = "OTE1Xlc7ET5Z";
                str2 = "IT0rSHwgJidZUTo6";
                str3 = "OTE1Xlc7GidAXQ==";
                str4 = "Njg1fkw0IDNe";
                str5 = "JTs1WV0nATRB";
            }
            if (!this.f952.f1085.f1066.contains(this.f952.f1085.f1044.get("id").toString())) {
                this.f952.f1085.f1062 = new HashMap();
                this.f952.f1085.f1062.put("id", this.f952.f1085.f1044.get("id").toString());
                this.f952.f1085.f1062.put(C0343.m2530(str3), this.f952.f1085.f1044.get(C0343.m2530(str3)).toString());
                this.f952.f1085.f1062.put(C0343.m2530(str5), this.f952.f1085.f1044.get(C0343.m2530(str5)).toString());
                this.f952.f1085.f1062.put(C0343.m2530(str2), this.f952.f1085.f1044.get(C0343.m2530(str2)).toString());
                this.f952.f1085.f1062.put(C0343.m2530(str5), this.f952.f1085.f1044.get(C0343.m2530(str5)).toString());
                this.f952.f1085.f1062.put("startDateTime", this.f952.f1085.f1044.get("startDateTime").toString());
                this.f952.f1085.f1062.put(C0343.m2530(str), this.f952.f1085.f1044.get(C0343.m2530(str)).toString());
                this.f952.f1085.f1062.put(C0343.m2530(str4), this.f952.f1085.f1044.get(C0343.m2530(str4)).toString());
                this.f952.f1085.f1062.put("isPaid", this.f952.f1085.f1044.get("isPaid").toString());
                this.f952.f1085.f1062.put("batchId", this.f952.f1085.f1054.get("batchId").toString());
                this.f952.f1085.f1062.put("topicId", this.f952.f1085.f1054.get("id").toString());
                this.f952.f1085.f1036.add(this.f952.f1085.f1062);
                this.f952.f1085.f1066.edit().putString(this.f952.f1085.f1044.get("id").toString(), "Liked").commit();
            }
            this.f952.f1085.f1066.edit().putString("historyListView", new Gson().toJson(this.f952.f1085.f1036)).commit();
        } catch (Exception e) {
            this.f952.f1085.m2495(false);
            this.f952.f1085.f1040.setVisibility(8);
            this.f952.f1085.f1053.setVisibility(0);
            this.f952.f1085.f1039.setText(e.toString());
        }
    }
}
