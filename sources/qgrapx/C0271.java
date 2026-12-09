package qgrapx;

import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.careerwillapp.ABhi.SearchActivity;
import com.google.android.material.snackbar.Snackbar;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: qgrapx.ۦۥۚ, reason: contains not printable characters */
/* JADX INFO: compiled from: SearchActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0271 implements InterfaceC0228 {

    /* JADX INFO: renamed from: ۦۖۡۥ, reason: contains not printable characters */
    final /* synthetic */ SearchActivity f983;

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2167(String str, String str2) {
    }

    public C0271(SearchActivity searchActivity) {
        this.f983 = searchActivity;
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2168(String str, String str2, HashMap<String, Object> map) {
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject.getBoolean(C0343.m2530("JiElTl0mJw=="))) {
                JSONArray jSONArray = jSONObject.getJSONArray(C0343.m2530("MTUyTA=="));
                this.f983.f313.clear();
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    HashMap map2 = new HashMap();
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map2.put(next, jSONObject2.getString(next));
                    }
                    this.f983.f313.add(map2);
                }
                this.f983.f309.setVisibility(8);
                this.f983.f296.setVisibility(0);
                if (this.f983.f313.isEmpty()) {
                    this.f983.f309.setVisibility(0);
                    this.f983.f296.setVisibility(8);
                }
                ListView listView = this.f983.f296;
                SearchActivity searchActivity = this.f983;
                listView.setAdapter((ListAdapter) new C0258(searchActivity, searchActivity.f313));
                ((BaseAdapter) this.f983.f296.getAdapter()).notifyDataSetChanged();
                return;
            }
            Snackbar.make(this.f983.f302, jSONObject.getString(C0343.m2530("ODE1XlkyMQ==")), -1).setAction(C0343.m2530("Gh8="), new ViewOnClickListenerC0267(this)).show();
        } catch (Exception e) {
            this.f983.f309.setVisibility(0);
            this.f983.f296.setVisibility(8);
            Snackbar.make(this.f983.f302, C0343.m2530("ECY0QkpvdA==").concat(e.toString()), -1).setAction(C0343.m2530("Gh8="), new ViewOnClickListenerC0269(this)).show();
        }
    }
}
