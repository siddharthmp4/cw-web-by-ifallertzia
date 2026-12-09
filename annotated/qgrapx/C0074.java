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
            if (jSONObject.has("data") && (!jSONObject.has("responseCode") || jSONObject.getString("responseCode").equals("200"))) {
                JSONArray jSONArray = jSONObject.getJSONObject("data").getJSONArray("chapterList");
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    HashMap map2 = new HashMap();
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map2.put(next, jSONObject2.getString(next));
                    }
                    map2.put("batchName", this.f552.f57.get("batchName").toString());
                    map2.put("batchId", this.f552.f57.get("batchId").toString());
                    map2.put("subjectId", this.f552.f57.get("id").toString());
                    map2.put("chapterId", map2.get("id").toString());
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
                    this.f552.f35.setText("Oops! No Classes found.");
                    return;
                }
                return;
            }
            if (!jSONObject.getString("responseCode").equals("401") || jSONObject.getString("responseCode").equals("200")) {
                return;
            }
            this.f552.f37.setClass(this.f552.getApplicationContext(), SigninActivity.class);
            this.f552.f37.setFlags(67108864);
            BatchChaptersActivity batchChaptersActivity2 = this.f552;
            batchChaptersActivity2.startActivity(batchChaptersActivity2.f37);
        } catch (Exception e) {
            this.f552.f53.setVisibility(8);
            this.f552.f56.setVisibility(0);
            this.f552.f35.setText("Error: ".concat(e.toString()));
        }
    }
}
