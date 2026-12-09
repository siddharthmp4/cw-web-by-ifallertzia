package qgrapx;

import android.util.Base64;
import android.view.View;
import com.careerwillapp.ABhi.AuthVerifyActivity;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

/* JADX INFO: renamed from: qgrapx.ۦۖۥ, reason: contains not printable characters */
/* JADX INFO: compiled from: AuthVerifyActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0052 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۙ۫, reason: contains not printable characters */
    final /* synthetic */ AuthVerifyActivity f492;

    public ViewOnClickListenerC0052(AuthVerifyActivity authVerifyActivity) {
        this.f492 = authVerifyActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f492.m374(true);
        this.f492.f24.edit().putString("authKey", this.f492.f10.getText().toString().trim()).commit();
        String string = this.f492.f24.getString("tok", "");
        String string2 = this.f492.f24.getString("appVer", "");
        String string3 = this.f492.f24.getString("cwkey", "");
        String string4 = this.f492.f24.getString("authKey", "");
        HashMap<String, Object> mapM2279 = C0126.m2279(this.f492.f24.getString("random_id", ""), string, string2, string3);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
        String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
        mapM2279.put("MadX-Auth-Key", strEncodeToString);
        mapM2279.put("MadX-Auth-Signature", strM2532);
        mapM2279.put("X-Auth-Key", string4);
        this.f492.f25.m2430(mapM2279);
        this.f492.f25.m2429("GET", this.f492.f24.getString("apiHost", "").concat(this.f492.f24.getString("genRoutes", "").concat("/generate")), "generate", this.f492.f23);
    }
}
