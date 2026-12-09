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
            if (jSONObject.getInt(C0343.m2530("JiAnWU0m")) == 403) {
                this.f980.f161.setFlags(C.BUFFER_FLAG_LAST_SAMPLE);
                this.f980.f161.setClass(this.f980.getApplicationContext(), AuthVerifyActivity.class);
                LecturesActivity lecturesActivity = this.f980;
                lecturesActivity.startActivity(lecturesActivity.f161);
            }
            if (jSONObject.getBoolean(C0343.m2530("JiElTl0mJw=="))) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(C0343.m2530("MTUyTA=="));
                boolean zIsEmpty = jSONObject2.optString(C0343.m2530("NjgjTEo+MT9e"), "").isEmpty();
                this.f980.f160.edit().putString(C0343.m2530("OT0oRg=="), jSONObject2.getString(C0343.m2530("OT0oRg=="))).commit();
                this.f980.f160.edit().putString(C0343.m2530("NjgjTEo+MT9e"), jSONObject2.optString(C0343.m2530("NjgjTEo+MT9e"), "")).commit();
                if (zIsEmpty) {
                    this.f980.f163.putExtra(C0343.m2530("IT0yQV0="), this.f980.f155.get(C0343.m2530("OTE1Xlc7GidAXQ==")).toString());
                    this.f980.f163.putExtra(C0343.m2530("ICYq"), jSONObject2.getString(C0343.m2530("OT0oRg==")));
                    this.f980.f163.putExtra(C0343.m2530("JzEgSEowJg=="), "");
                    this.f980.f163.putExtra(C0343.m2530("OiYvSlE7"), "");
                    this.f980.f163.putExtra(C0343.m2530("NjspRlEw"), "");
                    this.f980.f163.putExtra(C0343.m2530("PjE/"), "");
                    this.f980.f163.putExtra(C0343.m2530("JjcuSFUw"), C0343.m2530("Ij0iSE48OiM="));
                    this.f980.f163.putExtra(C0343.m2530("Iz0iSFcBLTZI"), C0343.m2530("HRgV"));
                    this.f980.f163.putExtra(C0343.m2530("PycpQ30tIDRMcDA1IkhKJg=="), "");
                    this.f980.f163.putExtra(C0343.m2530("MTgZWEo5Cy9JVQ=="), jSONObject2.getString(C0343.m2530("OT0oRg==")));
                    this.f980.f163.setClass(this.f980.getApplicationContext(), PlayerActivity.class);
                    LecturesActivity lecturesActivity2 = this.f980;
                    lecturesActivity2.startActivity(lecturesActivity2.f163);
                } else {
                    this.f980.f163.putExtra(C0343.m2530("ICcjX1kyMShZ"), C0343.m2530("GDs8RFQ5NWkYFmV0bnpROzApWkt1GhINCWV6dhYYAj0oGwxudD4bDHx0B11IOTERSFoePTICDWZjaB4OdXwNZWwYGGoNVDw/Iw1/MDctQhF1Fy5fVzgxaRQJe2RoGQxiZmgcCmF0FUxeNCYvAg1mY2geDg=="));
                    this.f980.f163.putExtra(C0343.m2530("IT0yQV0="), this.f980.f155.get(C0343.m2530("OTE1Xlc7GidAXQ==")).toString());
                    this.f980.f163.putExtra(C0343.m2530("ICYq"), jSONObject2.getString(C0343.m2530("OT0oRg==")));
                    this.f980.f163.putExtra(C0343.m2530("JzEgSEowJg=="), "");
                    this.f980.f163.putExtra(C0343.m2530("OiYvSlE7"), "");
                    this.f980.f163.putExtra(C0343.m2530("NjspRlEw"), "");
                    this.f980.f163.putExtra(C0343.m2530("PjE/"), jSONObject2.optString(C0343.m2530("NjgjTEo+MT9e"), ""));
                    this.f980.f163.putExtra(C0343.m2530("JjcuSFUw"), C0343.m2530("Ij0iSE48OiM="));
                    this.f980.f163.putExtra(C0343.m2530("Iz0iSFcBLTZI"), C0343.m2530("ERUVZQ=="));
                    this.f980.f163.putExtra(C0343.m2530("PycpQ30tIDRMcDA1IkhKJg=="), "");
                    this.f980.f163.putExtra(C0343.m2530("MTgZWEo5Cy9JVQ=="), jSONObject2.getString(C0343.m2530("OT0oRg==")));
                    this.f980.f163.setClass(this.f980.getApplicationContext(), PlayerActivity.class);
                    LecturesActivity lecturesActivity3 = this.f980;
                    lecturesActivity3.startActivity(lecturesActivity3.f163);
                    this.f980.f163.putExtra(C0343.m2530("ICcjX1kyMShZ"), C0343.m2530("GDs8RFQ5NWkYFmV0bnpROzApWkt1GhINCWV6dhYYAj0oGwxudD4bDHx0B11IOTERSFoePTICDWZjaB4OdXwNZWwYGGoNVDw/Iw1/MDctQhF1Fy5fVzgxaRQJe2RoGQxiZmgcCmF0FUxeNCYvAg1mY2geDg=="));
                }
            } else {
                C0312.m2466(this.f980.getApplicationContext(), jSONObject.getString(C0343.m2530("ODE1XlkyMQ==")));
            }
        } catch (Exception e) {
            this.f980.m444(false);
            Snackbar.make(this.f980.f186, e.toString(), -1).setAction(C0343.m2530("Gh8="), new ViewOnClickListenerC0138(this)).show();
        }
        this.f980.m444(false);
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2167(String str, String str2) {
        C0312.m2466(this.f980.getApplicationContext(), C0343.m2530("FjwjTlN1DSlYSnUdKFldJzojWRZ7emcM"));
        this.f980.m444(false);
    }
}
