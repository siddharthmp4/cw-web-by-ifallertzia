package qgrapx;

import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.careerwillapp.ABhi.BatchChaptersActivity;
import com.careerwillapp.ABhi.SigninActivity;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: qgrapx.ۦۗ۫, reason: contains not printable characters */
/* JADX INFO: compiled from: BatchChaptersActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0074 implements InterfaceC0228 {

    /* JADX INFO: renamed from: ۦۛۥ, reason: contains not printable characters */
    final /* synthetic */ BatchChaptersActivity f552;

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2167(String str, String str2) {
    }

    public C0074(BatchChaptersActivity batchChaptersActivity) {
        this.f552 = batchChaptersActivity;
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2168(String str, String str2, HashMap<String, Object> map) {
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject.has(C0343.m2530("MTUyTA==")) && (!jSONObject.has(C0343.m2530("JzE1XVc7JyNuVzEx")) || jSONObject.getString(C0343.m2530("JzE1XVc7JyNuVzEx")).equals(C0343.m2530("Z2R2")))) {
                JSONArray jSONArray = jSONObject.getJSONObject(C0343.m2530("MTUyTA==")).getJSONArray(C0343.m2530("NjwnXUwwJgpESyE="));
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    HashMap map2 = new HashMap();
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map2.put(next, jSONObject2.getString(next));
                    }
                    map2.put(C0343.m2530("NzUyTlAbNStI"), this.f552.f57.get(C0343.m2530("NzUyTlAbNStI")).toString());
                    map2.put(C0343.m2530("NzUyTlAcMA=="), this.f552.f57.get(C0343.m2530("NzUyTlAcMA==")).toString());
                    map2.put(C0343.m2530("JiEkR102IA9J"), this.f552.f57.get(C0343.m2530("PDA=")).toString());
                    map2.put(C0343.m2530("NjwnXUwwJg9J"), map2.get(C0343.m2530("PDA=")).toString());
                    this.f552.f62.add(map2);
                }
                this.f552.f53.setVisibility(8);
                this.f552.f56.setVisibility(8);
                ListView listView = this.f552.f52;
                BatchChaptersActivity batchChaptersActivity = this.f552;
                listView.setAdapter((ListAdapter) new C0279(batchChaptersActivity, batchChaptersActivity.f62));
                ((BaseAdapter) this.f552.f52.getAdapter()).notifyDataSetChanged();
                if (this.f552.f62.isEmpty()) {
                    this.f552.f56.setVisibility(0);
                    this.f552.f35.setText(C0343.m2530("Gjs2Xhl1GikNezk1NV5dJnQgQk07MGg="));
                    return;
                }
                return;
            }
            if (!jSONObject.getString(C0343.m2530("JzE1XVc7JyNuVzEx")).equals(C0343.m2530("YWR3")) || jSONObject.getString(C0343.m2530("JzE1XVc7JyNuVzEx")).equals(C0343.m2530("Z2R2"))) {
                return;
            }
            this.f552.f37.setClass(this.f552.getApplicationContext(), SigninActivity.class);
            this.f552.f37.setFlags(67108864);
            BatchChaptersActivity batchChaptersActivity2 = this.f552;
            batchChaptersActivity2.startActivity(batchChaptersActivity2.f37);
        } catch (Exception e) {
            this.f552.f53.setVisibility(8);
            this.f552.f56.setVisibility(0);
            this.f552.f35.setText(C0343.m2530("ECY0QkpvdA==").concat(e.toString()));
        }
    }
}
