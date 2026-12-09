package qgrapx;

import android.util.Base64;
import android.view.View;
import android.widget.Toast;
import com.google.gson.Gson;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

/* JADX INFO: renamed from: qgrapx.ۦۤ۠ۥ, reason: contains not printable characters */
/* JADX INFO: compiled from: TopiclecFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0248 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۥۖۤۥ, reason: contains not printable characters */
    final /* synthetic */ C0332 f952;

    /* JADX INFO: renamed from: ۥۧۥۥ, reason: contains not printable characters */
    private final /* synthetic */ int f953;

    ViewOnClickListenerC0248(C0332 c0332, int i) {
        this.f952 = c0332;
        this.f953 = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str = "OTE1Xlc7ET5Z";
        String str2 = "IT0rSHwgJidZUTo6";
        String str3 = "OTE1Xlc7GidAXQ==";
        String str4 = "Njg1fkw0IDNe";
        String str5 = "JTs1WV0nATRB";
        try {
            String string = this.f952.f1085.f1041.getString(C0343.m2530("ITst"), "");
            String string2 = this.f952.f1085.f1041.getString(C0343.m2530("NCQ2e10n"), "");
            String string3 = this.f952.f1085.f1041.getString(C0343.m2530("NiMtSEE="), "");
            String string4 = this.f952.f1085.f1041.getString(C0343.m2530("NCEyRXMwLQ=="), "");
            HashMap<String, Object> mapM2279 = C0126.m2279(this.f952.f1085.f1041.getString(C0343.m2530("JzUoSVc4Cy9J"), ""), string, string2, string3);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
            String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
            mapM2279.put(C0343.m2530("GDUidRUUITJFFR4xPw=="), strEncodeToString);
            mapM2279.put(C0343.m2530("GDUidRUUITJFFQY9IUNZISE0SA=="), strM2532);
            mapM2279.put(C0343.m2530("DXkHWEw9eQ1IQQ=="), string4);
            this.f952.f1085.f1044 = this.f952.f1086.get(this.f953);
            if (!this.f952.f1085.f1044.get(C0343.m2530("Njg1fkw0IDNe")).toString().equals(C0343.m2530("ZQ=="))) {
                if (this.f952.f1085.f1047.getString(C0343.m2530("PCcWTFEx"), "").equals(C0343.m2530("ZQ=="))) {
                    this.f952.f1085.f1064.m2430(mapM2279);
                    this.f952.f1085.f1064.m2429(C0343.m2530("EhES"), this.f952.f1085.f1041.getString(C0343.m2530("NCQvZVcmIA=="), "").concat(this.f952.f1085.f1041.getString(C0343.m2530("NCQvf1cgICNe"), "").concat(C0343.m2530("ejcqTEsmeSJITDQ9KgI=").concat(this.f952.f1085.f1044.get(C0343.m2530("PDA=")).toString().concat(C0343.m2530("ajYnWVs9HSIQ").concat(this.f952.f1085.f1054.get(C0343.m2530("NzUyTlAcMA==")).toString()))))), C0343.m2530("NDYuRA=="), this.f952.f1085.f1065);
                } else {
                    this.f952.f1085.f1064.m2430(mapM2279);
                    this.f952.f1085.f1064.m2429(C0343.m2530("EhES"), this.f952.f1085.f1041.getString(C0343.m2530("NCQvZVcmIA=="), "").concat(this.f952.f1085.f1041.getString(C0343.m2530("NCQvf1cgICNe"), "").concat(C0343.m2530("ejU2RBc=").concat(this.f952.f1085.f1041.getString(C0343.m2530("NCQve10nJy9CVg=="), "").concat(C0343.m2530("ejcqTEsmeSJITDQ9KgI=").concat(this.f952.f1085.f1044.get(C0343.m2530("PDA=")).toString().concat(C0343.m2530("ajYnWVs9HSIQ").concat(this.f952.f1085.f1054.get(C0343.m2530("NzUyTlAcMA==")).toString()))))))), C0343.m2530("NDYuRA=="), this.f952.f1085.f1065);
                }
                this.f952.f1085.m2495(true);
            } else {
                Toast.makeText(this.f952.f1085.requireContext(), C0343.m2530("FjgnXkt1BzJMSiF0EkRVMG5m") + this.f952.f1085.f1044.get(C0343.m2530("JiAnX0wRNTJIbDw5Iw==")).toString(), 0).show();
                str = "OTE1Xlc7ET5Z";
                str2 = "IT0rSHwgJidZUTo6";
                str3 = "OTE1Xlc7GidAXQ==";
                str4 = "Njg1fkw0IDNe";
                str5 = "JTs1WV0nATRB";
            }
            if (!this.f952.f1085.f1066.contains(this.f952.f1085.f1044.get(C0343.m2530("PDA=")).toString())) {
                this.f952.f1085.f1062 = new HashMap();
                this.f952.f1085.f1062.put(C0343.m2530("PDA="), this.f952.f1085.f1044.get(C0343.m2530("PDA=")).toString());
                this.f952.f1085.f1062.put(C0343.m2530(str3), this.f952.f1085.f1044.get(C0343.m2530(str3)).toString());
                this.f952.f1085.f1062.put(C0343.m2530(str5), this.f952.f1085.f1044.get(C0343.m2530(str5)).toString());
                this.f952.f1085.f1062.put(C0343.m2530(str2), this.f952.f1085.f1044.get(C0343.m2530(str2)).toString());
                this.f952.f1085.f1062.put(C0343.m2530(str5), this.f952.f1085.f1044.get(C0343.m2530(str5)).toString());
                this.f952.f1085.f1062.put(C0343.m2530("JiAnX0wRNTJIbDw5Iw=="), this.f952.f1085.f1044.get(C0343.m2530("JiAnX0wRNTJIbDw5Iw==")).toString());
                this.f952.f1085.f1062.put(C0343.m2530(str), this.f952.f1085.f1044.get(C0343.m2530(str)).toString());
                this.f952.f1085.f1062.put(C0343.m2530(str4), this.f952.f1085.f1044.get(C0343.m2530(str4)).toString());
                this.f952.f1085.f1062.put(C0343.m2530("PCcWTFEx"), this.f952.f1085.f1044.get(C0343.m2530("PCcWTFEx")).toString());
                this.f952.f1085.f1062.put(C0343.m2530("NzUyTlAcMA=="), this.f952.f1085.f1054.get(C0343.m2530("NzUyTlAcMA==")).toString());
                this.f952.f1085.f1062.put(C0343.m2530("ITs2RFscMA=="), this.f952.f1085.f1054.get(C0343.m2530("PDA=")).toString());
                this.f952.f1085.f1036.add(this.f952.f1085.f1062);
                this.f952.f1085.f1066.edit().putString(this.f952.f1085.f1044.get(C0343.m2530("PDA=")).toString(), C0343.m2530("GT0tSFw=")).commit();
            }
            this.f952.f1085.f1066.edit().putString(C0343.m2530("PT01WVcnLQpESyECL0hP"), new Gson().toJson(this.f952.f1085.f1036)).commit();
        } catch (Exception e) {
            this.f952.f1085.m2495(false);
            this.f952.f1085.f1040.setVisibility(8);
            this.f952.f1085.f1053.setVisibility(0);
            this.f952.f1085.f1039.setText(e.toString());
        }
    }
}
