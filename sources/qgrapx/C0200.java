package qgrapx;

import com.careerwillapp.ABhi.NotesActivity;
import com.google.android.material.snackbar.Snackbar;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: qgrapx.ۦ۠۫, reason: contains not printable characters */
/* JADX INFO: compiled from: NotesActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0200 implements InterfaceC0228 {

    /* JADX INFO: renamed from: ۥۦۥ, reason: contains not printable characters */
    final /* synthetic */ NotesActivity f851;

    public C0200(NotesActivity notesActivity) {
        this.f851 = notesActivity;
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2168(String str, String str2, HashMap<String, Object> map) {
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject.has(C0343.m2530("MTUyTA==")) && (!jSONObject.has(C0343.m2530("JzE1XVc7JyNuVzEx")) || jSONObject.getString(C0343.m2530("JzE1XVc7JyNuVzEx")).equals(C0343.m2530("Z2R2")))) {
                JSONArray jSONArray = jSONObject.getJSONObject(C0343.m2530("MTUyTA==")).getJSONArray(C0343.m2530("OzsySEsRMTJMUTkn"));
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    HashMap map2 = new HashMap();
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map2.put(next, jSONObject2.getString(next));
                    }
                    this.f851.f235.add(map2);
                }
                this.f851.f218.setVisibility(8);
                this.f851.f231.setVisibility(8);
                if (this.f851.f235.isEmpty()) {
                    this.f851.f231.setVisibility(0);
                    this.f851.f217.setText(C0343.m2530("Gjs2Xhl1GikNdjogI14YMzszQ1x7"));
                    this.f851.f218.setVisibility(8);
                    return;
                }
                return;
            }
            if (!jSONObject.getString(C0343.m2530("JzE1XVc7JyNuVzEx")).equals(C0343.m2530("YWR3")) || jSONObject.getString(C0343.m2530("JzE1XVc7JyNuVzEx")).equals(C0343.m2530("Z2R2"))) {
                return;
            }
            Snackbar.make(this.f851.f244, jSONObject.getString(C0343.m2530("JzE1XVc7JyNgXSYnJ0pd")), -1).setAction(C0343.m2530("GTshRFZ1Gila"), new ViewOnClickListenerC0195(this)).show();
        } catch (Exception e) {
            this.f851.f218.setVisibility(8);
            this.f851.f231.setVisibility(0);
            this.f851.f217.setText(C0343.m2530("ECY0QkpvdA==").concat(e.toString()));
        }
    }

    @Override // qgrapx.InterfaceC0228
    /* JADX INFO: renamed from: ۥ */
    public void mo2167(String str, String str2) {
        this.f851.f218.setVisibility(8);
        this.f851.f231.setVisibility(0);
        this.f851.f217.setText(str2);
    }
}
