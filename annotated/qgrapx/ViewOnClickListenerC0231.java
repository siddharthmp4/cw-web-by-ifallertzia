package qgrapx;

import android.util.Base64;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.snackbar.Snackbar;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

/* JADX INFO: renamed from: qgrapx.ۦۢۤ, reason: contains not printable characters */
/* JADX INFO: compiled from: ProfileFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0231 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۥۥۘۥ, reason: contains not printable characters */
    private final /* synthetic */ TextView f922;

    /* JADX INFO: renamed from: ۦۗۖۥ, reason: contains not printable characters */
    final /* synthetic */ C0261 f923;

    /* JADX INFO: renamed from: ۦۗۚۥ, reason: contains not printable characters */
    private final /* synthetic */ int f924;

    ViewOnClickListenerC0231(C0261 c0261, int i, TextView textView) {
        this.f923 = c0261;
        this.f924 = i;
        this.f922 = textView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            String string = this.f923.f970.f862.getString("tok", "");
            String string2 = this.f923.f970.f862.getString("appVer", "");
            String string3 = this.f923.f970.f862.getString("cwkey", "");
            String string4 = this.f923.f970.f862.getString("authKey", "");
            HashMap<String, Object> mapM2279 = C0126.m2279(this.f923.f970.f862.getString("random_id", ""), string, string2, string3);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
            String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
            mapM2279.put("MadX-Auth-Key", strEncodeToString);
            mapM2279.put("MadX-Auth-Signature", strM2532);
            mapM2279.put("X-Auth-Key", string4);
            this.f923.f970.f864 = (HashMap) this.f923.f970.f874.get(this.f924);
            if (this.f923.f970.f866.getString("isPaid", "").equals("0")) {
                this.f923.f970.f882.m2430(mapM2279);
                this.f923.f970.f882.m2429("GET", this.f923.f970.f862.getString("apiHost", "").concat(this.f923.f970.f862.getString("apiRoutes", "").concat("/class-detail/".concat(this.f923.f970.f864.get("id").toString().concat("?batchId=".concat(this.f923.f970.f864.get("batchId").toString()))))), "abhi", this.f923.f970.f883);
            } else {
                this.f923.f970.f882.m2430(mapM2279);
                this.f923.f970.f882.m2429("GET", this.f923.f970.f862.getString("apiHost", "").concat(this.f923.f970.f862.getString("apiRoutes", "").concat("/api/".concat(this.f923.f970.f862.getString("apiVersion", "").concat("/class-detail/".concat(this.f923.f970.f864.get("id").toString().concat("?batchId=".concat(this.f923.f970.f864.get("batchId").toString()))))))), "abhi", this.f923.f970.f883);
            }
            this.f923.f970.m2414(true);
        } catch (Exception e) {
            this.f923.f970.m2414(false);
            Snackbar.make(this.f922, e.toString(), -1).setAction("OK", new ViewOnClickListenerC0236(this)).show();
        }
    }
}
