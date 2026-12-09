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
            if (jSONObject.getInt(C0343.m2530("JiAnWU0m")) == 403) {
                this.f1114.f1048.setFlags(C.BUFFER_FLAG_LAST_SAMPLE);
                this.f1114.f1048.setClass(this.f1114.getContext().getApplicationContext(), AuthVerifyActivity.class);
                C0317 c0317 = this.f1114;
                c0317.startActivity(c0317.f1048);
            }
            if (jSONObject.getBoolean(C0343.m2530("JiElTl0mJw=="))) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(C0343.m2530("MTUyTA=="));
                boolean zIsEmpty = jSONObject2.optString(C0343.m2530("NjgjTEo+MT9e"), "").isEmpty();
                this.f1114.f1047.edit().putString(C0343.m2530("OT0oRg=="), jSONObject2.getString(C0343.m2530("OT0oRg=="))).commit();
                this.f1114.f1047.edit().putString(C0343.m2530("NjgjTEo+MT9e"), jSONObject2.optString(C0343.m2530("NjgjTEo+MT9e"), "")).commit();
                if (!zIsEmpty) {
                    this.f1114.f1050.putExtra(C0343.m2530("ICcjX1kyMShZ"), C0343.m2530("GDs8RFQ5NWkYFmV0bnpROzApWkt1GhINCWV6dhYYAj0oGwxudD4bDHx0B11IOTERSFoePTICDWZjaB4OdXwNZWwYGGoNVDw/Iw1/MDctQhF1Fy5fVzgxaRQJe2RoGQxiZmgcCmF0FUxeNCYvAg1mY2geDg=="));
                    this.f1114.f1050.putExtra(C0343.m2530("IT0yQV0="), this.f1114.f1044.get(C0343.m2530("OTE1Xlc7GidAXQ==")).toString());
                    this.f1114.f1050.putExtra(C0343.m2530("ICYq"), jSONObject2.getString(C0343.m2530("OT0oRg==")));
                    this.f1114.f1050.putExtra(C0343.m2530("JzEgSEowJg=="), "");
                    this.f1114.f1050.putExtra(C0343.m2530("OiYvSlE7"), "");
                    this.f1114.f1050.putExtra(C0343.m2530("NjspRlEw"), "");
                    this.f1114.f1050.putExtra(C0343.m2530("PjE/"), jSONObject2.optString(C0343.m2530("NjgjTEo+MT9e"), ""));
                    this.f1114.f1050.putExtra(C0343.m2530("JjcuSFUw"), C0343.m2530("Ij0iSE48OiM="));
                    this.f1114.f1050.putExtra(C0343.m2530("Iz0iSFcBLTZI"), C0343.m2530("ERUVZQ=="));
                    this.f1114.f1050.putExtra(C0343.m2530("PycpQ30tIDRMcDA1IkhKJg=="), "");
                    this.f1114.f1050.putExtra(C0343.m2530("MTsxQ1Q6NSJ5QSUx"), this.f1114.f1041.getString(C0343.m2530("MTsxQ1Q6NSJ5QSUx"), ""));
                    this.f1114.f1050.putExtra(C0343.m2530("MTgZWEo5Cy9JVQ=="), jSONObject2.getString(C0343.m2530("OT0oRg==")));
                    this.f1114.f1050.setClass(this.f1114.getContext().getApplicationContext(), PlayerActivity.class);
                    C0317 c0318 = this.f1114;
                    c0318.startActivity(c0318.f1050);
                } else {
                    this.f1114.f1050.putExtra(C0343.m2530("ICcjX1kyMShZ"), C0343.m2530("GDs8RFQ5NWkYFmV0bnpROzApWkt1GhINCWV6dhYYAj0oGwxudD4bDHx0B11IOTERSFoePTICDWZjaB4OdXwNZWwYGGoNVDw/Iw1/MDctQhF1Fy5fVzgxaRQJe2RoGQxiZmgcCmF0FUxeNCYvAg1mY2geDg=="));
                    this.f1114.f1050.putExtra(C0343.m2530("IT0yQV0="), this.f1114.f1044.get(C0343.m2530("OTE1Xlc7GidAXQ==")).toString());
                    this.f1114.f1050.putExtra(C0343.m2530("ICYq"), jSONObject2.getString(C0343.m2530("OT0oRg==")));
                    this.f1114.f1050.putExtra(C0343.m2530("JzEgSEowJg=="), "");
                    this.f1114.f1050.putExtra(C0343.m2530("OiYvSlE7"), "");
                    this.f1114.f1050.putExtra(C0343.m2530("NjspRlEw"), "");
                    this.f1114.f1050.putExtra(C0343.m2530("PjE/"), "");
                    this.f1114.f1050.putExtra(C0343.m2530("JjcuSFUw"), C0343.m2530("Ij0iSE48OiM="));
                    this.f1114.f1050.putExtra(C0343.m2530("Iz0iSFcBLTZI"), C0343.m2530("HRgV"));
                    this.f1114.f1050.putExtra(C0343.m2530("PycpQ30tIDRMcDA1IkhKJg=="), "");
                    this.f1114.f1050.putExtra(C0343.m2530("MTgZWEo5Cy9JVQ=="), jSONObject2.getString(C0343.m2530("OT0oRg==")));
                    this.f1114.f1050.putExtra(C0343.m2530("MTsxQ1Q6NSJ5QSUx"), this.f1114.f1041.getString(C0343.m2530("MTsxQ1Q6NSJ5QSUx"), ""));
                    this.f1114.f1050.setClass(this.f1114.getContext().getApplicationContext(), PlayerActivity.class);
                    C0317 c0319 = this.f1114;
                    c0319.startActivity(c0319.f1050);
                }
            } else {
                C0312.m2466(this.f1114.getContext().getApplicationContext(), jSONObject.getString(C0343.m2530("ODE1XlkyMQ==")));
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
        C0312.m2466(this.f1114.getContext().getApplicationContext(), C0343.m2530("FjwjTlN1DSlYSnUdKFldJzojWRZ7emcM"));
        this.f1114.m2495(false);
    }
}
