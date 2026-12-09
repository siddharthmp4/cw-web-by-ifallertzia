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
            String string = this.f923.f970.f862.getString(C0343.m2530("ITst"), "");
            String string2 = this.f923.f970.f862.getString(C0343.m2530("NCQ2e10n"), "");
            String string3 = this.f923.f970.f862.getString(C0343.m2530("NiMtSEE="), "");
            String string4 = this.f923.f970.f862.getString(C0343.m2530("NCEyRXMwLQ=="), "");
            HashMap<String, Object> mapM2279 = C0126.m2279(this.f923.f970.f862.getString(C0343.m2530("JzUoSVc4Cy9J"), ""), string, string2, string3);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
            String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
            mapM2279.put(C0343.m2530("GDUidRUUITJFFR4xPw=="), strEncodeToString);
            mapM2279.put(C0343.m2530("GDUidRUUITJFFQY9IUNZISE0SA=="), strM2532);
            mapM2279.put(C0343.m2530("DXkHWEw9eQ1IQQ=="), string4);
            this.f923.f970.f864 = (HashMap) this.f923.f970.f874.get(this.f924);
            if (this.f923.f970.f866.getString(C0343.m2530("PCcWTFEx"), "").equals(C0343.m2530("ZQ=="))) {
                this.f923.f970.f882.m2430(mapM2279);
                this.f923.f970.f882.m2429(C0343.m2530("EhES"), this.f923.f970.f862.getString(C0343.m2530("NCQvZVcmIA=="), "").concat(this.f923.f970.f862.getString(C0343.m2530("NCQvf1cgICNe"), "").concat(C0343.m2530("ejcqTEsmeSJITDQ9KgI=").concat(this.f923.f970.f864.get(C0343.m2530("PDA=")).toString().concat(C0343.m2530("ajYnWVs9HSIQ").concat(this.f923.f970.f864.get(C0343.m2530("NzUyTlAcMA==")).toString()))))), C0343.m2530("NDYuRA=="), this.f923.f970.f883);
            } else {
                this.f923.f970.f882.m2430(mapM2279);
                this.f923.f970.f882.m2429(C0343.m2530("EhES"), this.f923.f970.f862.getString(C0343.m2530("NCQvZVcmIA=="), "").concat(this.f923.f970.f862.getString(C0343.m2530("NCQvf1cgICNe"), "").concat(C0343.m2530("ejU2RBc=").concat(this.f923.f970.f862.getString(C0343.m2530("NCQve10nJy9CVg=="), "").concat(C0343.m2530("ejcqTEsmeSJITDQ9KgI=").concat(this.f923.f970.f864.get(C0343.m2530("PDA=")).toString().concat(C0343.m2530("ajYnWVs9HSIQ").concat(this.f923.f970.f864.get(C0343.m2530("NzUyTlAcMA==")).toString()))))))), C0343.m2530("NDYuRA=="), this.f923.f970.f883);
            }
            this.f923.f970.m2414(true);
        } catch (Exception e) {
            this.f923.f970.m2414(false);
            Snackbar.make(this.f922, e.toString(), -1).setAction(C0343.m2530("Gh8="), new ViewOnClickListenerC0236(this)).show();
        }
    }
}
