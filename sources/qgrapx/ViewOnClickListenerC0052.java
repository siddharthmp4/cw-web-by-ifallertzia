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
        this.f492.f24.edit().putString(C0343.m2530("NCEyRXMwLQ=="), this.f492.f10.getText().toString().trim()).commit();
        String string = this.f492.f24.getString(C0343.m2530("ITst"), "");
        String string2 = this.f492.f24.getString(C0343.m2530("NCQ2e10n"), "");
        String string3 = this.f492.f24.getString(C0343.m2530("NiMtSEE="), "");
        String string4 = this.f492.f24.getString(C0343.m2530("NCEyRXMwLQ=="), "");
        HashMap<String, Object> mapM2279 = C0126.m2279(this.f492.f24.getString(C0343.m2530("JzUoSVc4Cy9J"), ""), string, string2, string3);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
        String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
        mapM2279.put(C0343.m2530("GDUidRUUITJFFR4xPw=="), strEncodeToString);
        mapM2279.put(C0343.m2530("GDUidRUUITJFFQY9IUNZISE0SA=="), strM2532);
        mapM2279.put(C0343.m2530("DXkHWEw9eQ1IQQ=="), string4);
        this.f492.f25.m2430(mapM2279);
        this.f492.f25.m2429(C0343.m2530("EhES"), this.f492.f24.getString(C0343.m2530("NCQvZVcmIA=="), "").concat(this.f492.f24.getString(C0343.m2530("MjEof1cgICNe"), "").concat(C0343.m2530("ejMjQ10nNTJI"))), C0343.m2530("MjEoSEo0ICM="), this.f492.f23);
    }
}
