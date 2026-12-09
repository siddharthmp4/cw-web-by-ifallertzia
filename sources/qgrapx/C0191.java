package qgrapx;

import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.careerwillapp.ABhi.PhysicsActivity;
import com.careerwillapp.ABhi.SigninActivity;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: qgrapx.ۦ۠۟, reason: contains not printable characters */
/* JADX INFO: compiled from: PhysicsActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0191 implements InterfaceC0228 {

    /* JADX INFO: renamed from: ۥۢۛۥ, reason: contains not printable characters */
    final /* synthetic */ PhysicsActivity f827;

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2167(String str, String str2) {
    }

    public C0191(PhysicsActivity physicsActivity) {
        this.f827 = physicsActivity;
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2168(String str, String str2, HashMap<String, Object> map) {
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject.has(C0343.m2530("MTUyTA==")) && (!jSONObject.has(C0343.m2530("JzE1XVc7JyNuVzEx")) || jSONObject.getString(C0343.m2530("JzE1XVc7JyNuVzEx")).equals(C0343.m2530("Z2R2")))) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(C0343.m2530("MTUyTA=="));
                JSONArray jSONArray = jSONObject2.getJSONArray(C0343.m2530("JiEkR102IApESyE="));
                JSONArray jSONArray2 = jSONObject2.getJSONArray(C0343.m2530("NzUyTlARMTVOSjwkMkRXOw=="));
                for (int i = 0; i < jSONArray2.length(); i++) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i);
                    HashMap map2 = new HashMap();
                    Iterator<String> itKeys = jSONObject3.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map2.put(next, jSONObject3.getString(next));
                    }
                    this.f827.f274.add(map2);
                }
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject4 = jSONArray.getJSONObject(i2);
                    HashMap map3 = new HashMap();
                    Iterator<String> itKeys2 = jSONObject4.keys();
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        map3.put(next2, jSONObject4.getString(next2));
                    }
                    map3.put(C0343.m2530("NzUyTlAbNStI"), this.f827.f269.get(C0343.m2530("NzUyTlAbNStI")).toString());
                    map3.put(C0343.m2530("NzUyTlAcMA=="), this.f827.f269.get(C0343.m2530("PDA=")).toString());
                    map3.put(C0343.m2530("JiEkR102IA9J"), map3.get(C0343.m2530("PDA=")).toString());
                    map3.put(C0343.m2530("NjwnXUwwJg9J"), C0343.m2530("ZQ=="));
                    this.f827.f278.add(map3);
                }
                this.f827.f265.setVisibility(8);
                this.f827.f268.setVisibility(8);
                ListView listView = this.f827.f264;
                PhysicsActivity physicsActivity = this.f827;
                listView.setAdapter((ListAdapter) new C0223(physicsActivity, physicsActivity.f278));
                ((BaseAdapter) this.f827.f264.getAdapter()).notifyDataSetChanged();
                if (this.f827.f278.isEmpty()) {
                    this.f827.f268.setVisibility(0);
                    this.f827.f247.setText(C0343.m2530("Gjs2Xhl1GikNezk1NV5dJnQgQk07MGg="));
                    return;
                }
                return;
            }
            if (!jSONObject.getString(C0343.m2530("JzE1XVc7JyNuVzEx")).equals(C0343.m2530("YWR3")) || jSONObject.getString(C0343.m2530("JzE1XVc7JyNuVzEx")).equals(C0343.m2530("Z2R2"))) {
                return;
            }
            this.f827.f249.setClass(this.f827.getApplicationContext(), SigninActivity.class);
            this.f827.f249.setFlags(67108864);
            PhysicsActivity physicsActivity2 = this.f827;
            physicsActivity2.startActivity(physicsActivity2.f249);
        } catch (Exception e) {
            this.f827.f265.setVisibility(8);
            this.f827.f268.setVisibility(0);
            this.f827.f247.setText(C0343.m2530("ECY0QkpvdA==").concat(e.toString()));
        }
    }
}
