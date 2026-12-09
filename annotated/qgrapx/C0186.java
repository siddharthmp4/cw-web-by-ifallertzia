package qgrapx;

import android.view.View;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import com.careerwillapp.ABhi.NonScrollListView;
import com.careerwillapp.ABhi.SigninActivity;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: qgrapx.ۦ۠ۘ, reason: contains not printable characters */
/* JADX INFO: compiled from: MybatchFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class C0186 implements InterfaceC0228 {

    /* JADX INFO: renamed from: ۦۛ, reason: contains not printable characters */
    final /* synthetic */ C0167 f821;

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2167(String str, String str2) {
    }

    C0186(C0167 c0167) {
        this.f821 = c0167;
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2168(String str, String str2, HashMap<String, Object> map) {
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject.has("data") && (!jSONObject.has("responseCode") || jSONObject.getString("responseCode").equals("200"))) {
                JSONArray jSONArray = jSONObject.getJSONObject("data").getJSONArray("batchList");
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    HashMap map2 = new HashMap();
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map2.put(next, jSONObject2.getString(next));
                    }
                    this.f821.f773.add(map2);
                }
                this.f821.f763.edit().putString("myBatchList", new Gson().toJson(this.f821.f773)).commit();
                this.f821.f765.setVisibility(8);
                this.f821.f767.setVisibility(8);
                if (this.f821.f773.isEmpty()) {
                    this.f821.f756.setText("You haven't Purchased Any Batch Yet..!! :(");
                    this.f821.f767.setVisibility(0);
                }
                C0167 c0167 = this.f821;
                C0185 c0185 = new C0185(c0167, c0167.f773);
                this.f821.f746.setAdapter((ListAdapter) c0185);
                c0185.notifyDataSetChanged();
                int measuredHeight = 0;
                for (int i2 = 0; i2 < c0185.getCount(); i2++) {
                    View view = c0185.getView(i2, null, this.f821.f746);
                    view.measure(0, 0);
                    measuredHeight += view.getMeasuredHeight();
                }
                this.f821.f746.setLayoutParams(new LinearLayout.LayoutParams(-1, measuredHeight));
                NonScrollListView nonScrollListView = this.f821.f746;
                C0167 c0168 = this.f821;
                nonScrollListView.setAdapter((ListAdapter) new C0185(c0168, c0168.f773));
                ((BaseAdapter) this.f821.f746.getAdapter()).notifyDataSetChanged();
                return;
            }
            if (!jSONObject.getString("responseCode").equals("401") || jSONObject.getString("responseCode").equals("200")) {
                return;
            }
            this.f821.f758.setClass(this.f821.getContext().getApplicationContext(), SigninActivity.class);
            this.f821.f758.setFlags(67108864);
            C0167 c0169 = this.f821;
            c0169.startActivity(c0169.f758);
        } catch (Exception unused) {
        }
    }
}
