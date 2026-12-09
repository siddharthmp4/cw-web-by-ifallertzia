package qgrapx;

import android.util.Base64;
import android.view.View;
import com.careerwillapp.ABhi.AuthVerifyActivity;
import com.google.android.material.snackbar.Snackbar;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

/* JADX INFO: renamed from: qgrapx.ۦۖۧ, reason: contains not printable characters */
/* JADX INFO: compiled from: AuthVerifyActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0054 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۘۗ, reason: contains not printable characters */
    final /* synthetic */ AuthVerifyActivity f494;

    public ViewOnClickListenerC0054(AuthVerifyActivity authVerifyActivity) {
        this.f494 = authVerifyActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String strTrim = this.f494.f10.getText().toString().trim();
        if (strTrim.isEmpty() || strTrim.length() != 16) {
            Snackbar.make(this.f494.f10, C0343.m2530("HDowTFQ8MGZmXSx1Zn1UMDU1SBgwOjJISnUCJ0FRMXQHWEw9dA1IQXs="), -1).setAction(C0343.m2530("Gh8="), new ViewOnClickListenerC0051(this)).show();
            return;
        }
        this.f494.m374(true);
        String string = this.f494.f24.getString(C0343.m2530("ITst"), "");
        String string2 = this.f494.f24.getString(C0343.m2530("NCQ2e10n"), "");
        String string3 = this.f494.f24.getString(C0343.m2530("NiMtSEE="), "");
        this.f494.f24.getString(C0343.m2530("NCEyRXMwLQ=="), "");
        HashMap<String, Object> mapM2279 = C0126.m2279(this.f494.f24.getString(C0343.m2530("JzUoSVc4Cy9J"), ""), string, string2, string3);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
        String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
        mapM2279.put(C0343.m2530("GDUidRUUITJFFR4xPw=="), strEncodeToString);
        mapM2279.put(C0343.m2530("GDUidRUUITJFFQY9IUNZISE0SA=="), strM2532);
        mapM2279.put(C0343.m2530("DXkHWEw9eQ1IQQ=="), strTrim);
        this.f494.f25.m2430(mapM2279);
        this.f494.f25.m2429(C0343.m2530("EhES"), this.f494.f24.getString(C0343.m2530("NCQvZVcmIA=="), "").concat(this.f494.f24.getString(C0343.m2530("MjEof1cgICNe"), "").concat(C0343.m2530("eiIjX1EzLQ=="))), C0343.m2530("NDYuRA=="), this.f494.f23);
    }
}
