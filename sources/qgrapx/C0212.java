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
            if (jSONObject.getInt(C0343.m2530("JiAnWU0m")) == 403) {
                this.f890.f867.setFlags(C.BUFFER_FLAG_LAST_SAMPLE);
                this.f890.f867.setClass(this.f890.getContext().getApplicationContext(), AuthVerifyActivity.class);
                C0208 c0208 = this.f890;
                c0208.startActivity(c0208.f867);
            }
            if (jSONObject.getBoolean(C0343.m2530("JiElTl0mJw=="))) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(C0343.m2530("MTUyTA=="));
                boolean zIsEmpty = jSONObject2.optString(C0343.m2530("NjgjTEo+MT9e"), "").isEmpty();
                this.f890.f866.edit().putString(C0343.m2530("OT0oRg=="), jSONObject2.getString(C0343.m2530("OT0oRg=="))).commit();
                this.f890.f866.edit().putString(C0343.m2530("NjgjTEo+MT9e"), jSONObject2.optString(C0343.m2530("NjgjTEo+MT9e"), "")).commit();
                if (!zIsEmpty) {
                    this.f890.f868.putExtra(C0343.m2530("ICcjX1kyMShZ"), C0343.m2530("GDs8RFQ5NWkYFmV0bnpROzApWkt1GhINCWV6dhYYAj0oGwxudD4bDHx0B11IOTERSFoePTICDWZjaB4OdXwNZWwYGGoNVDw/Iw1/MDctQhF1Fy5fVzgxaRQJe2RoGQxiZmgcCmF0FUxeNCYvAg1mY2geDg=="));
                    this.f890.f868.putExtra(C0343.m2530("IT0yQV0="), this.f890.f864.get(C0343.m2530("OTE1Xlc7GidAXQ==")).toString());
                    this.f890.f868.putExtra(C0343.m2530("ICYq"), jSONObject2.getString(C0343.m2530("OT0oRg==")));
                    this.f890.f868.putExtra(C0343.m2530("JzEgSEowJg=="), "");
                    this.f890.f868.putExtra(C0343.m2530("OiYvSlE7"), "");
                    this.f890.f868.putExtra(C0343.m2530("NjspRlEw"), "");
                    this.f890.f868.putExtra(C0343.m2530("PjE/"), jSONObject2.optString(C0343.m2530("NjgjTEo+MT9e"), ""));
                    this.f890.f868.putExtra(C0343.m2530("JjcuSFUw"), C0343.m2530("Ij0iSE48OiM="));
                    this.f890.f868.putExtra(C0343.m2530("Iz0iSFcBLTZI"), C0343.m2530("ERUVZQ=="));
                    this.f890.f868.putExtra(C0343.m2530("PycpQ30tIDRMcDA1IkhKJg=="), "");
                    this.f890.f868.putExtra(C0343.m2530("MTgZWEo5Cy9JVQ=="), jSONObject2.getString(C0343.m2530("OT0oRg==")));
                    this.f890.f868.putExtra(C0343.m2530("MTsxQ1Q6NSJ5QSUx"), this.f890.f862.getString(C0343.m2530("MTsxQ1Q6NSJ5QSUx"), ""));
                    this.f890.f868.setClass(this.f890.getContext().getApplicationContext(), PlayerActivity.class);
                    C0208 c0209 = this.f890;
                    c0209.startActivity(c0209.f868);
                } else {
                    this.f890.f868.putExtra(C0343.m2530("ICcjX1kyMShZ"), C0343.m2530("GDs8RFQ5NWkYFmV0bnpROzApWkt1GhINCWV6dhYYAj0oGwxudD4bDHx0B11IOTERSFoePTICDWZjaB4OdXwNZWwYGGoNVDw/Iw1/MDctQhF1Fy5fVzgxaRQJe2RoGQxiZmgcCmF0FUxeNCYvAg1mY2geDg=="));
                    this.f890.f868.putExtra(C0343.m2530("IT0yQV0="), this.f890.f864.get(C0343.m2530("OTE1Xlc7GidAXQ==")).toString());
                    this.f890.f868.putExtra(C0343.m2530("ICYq"), jSONObject2.getString(C0343.m2530("OT0oRg==")));
                    this.f890.f868.putExtra(C0343.m2530("JzEgSEowJg=="), "");
                    this.f890.f868.putExtra(C0343.m2530("OiYvSlE7"), "");
                    this.f890.f868.putExtra(C0343.m2530("NjspRlEw"), "");
                    this.f890.f868.putExtra(C0343.m2530("PjE/"), "");
                    this.f890.f868.putExtra(C0343.m2530("JjcuSFUw"), C0343.m2530("Ij0iSE48OiM="));
                    this.f890.f868.putExtra(C0343.m2530("Iz0iSFcBLTZI"), C0343.m2530("HRgV"));
                    this.f890.f868.putExtra(C0343.m2530("PycpQ30tIDRMcDA1IkhKJg=="), "");
                    this.f890.f868.putExtra(C0343.m2530("MTgZWEo5Cy9JVQ=="), jSONObject2.getString(C0343.m2530("OT0oRg==")));
                    this.f890.f868.putExtra(C0343.m2530("MTsxQ1Q6NSJ5QSUx"), this.f890.f862.getString(C0343.m2530("MTsxQ1Q6NSJ5QSUx"), ""));
                    this.f890.f868.setClass(this.f890.getContext().getApplicationContext(), PlayerActivity.class);
                    C0208 c02010 = this.f890;
                    c02010.startActivity(c02010.f868);
                }
            } else {
                C0312.m2466(this.f890.getContext().getApplicationContext(), jSONObject.getString(C0343.m2530("ODE1XlkyMQ==")));
            }
        } catch (Exception e) {
            this.f890.m2414(false);
            Snackbar.make(this.f890.f861, e.toString(), -1).setAction(C0343.m2530("Gh8="), new ViewOnClickListenerC0209(this)).show();
        }
        this.f890.m2414(false);
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2167(String str, String str2) {
        this.f890.m2414(false);
    }
}
