package qgrapx;

import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
import com.careerwillapp.ABhi.SearchActivity;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

/* JADX INFO: renamed from: qgrapx.ۦۥۙ, reason: contains not printable characters */
/* JADX INFO: compiled from: SearchActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0270 implements TextWatcher {

    /* JADX INFO: renamed from: ۥۤ۠ۥ, reason: contains not printable characters */
    final /* synthetic */ SearchActivity f982;

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public C0270(SearchActivity searchActivity) {
        this.f982 = searchActivity;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String string = charSequence.toString();
        if (string.length() <= 3) {
            this.f982.f296.setVisibility(8);
            this.f982.f302.setText(C0343.m2530("BTgjTEswdDFfUSExZkxMdTgjTEshdHUNWz01NExbITE0XhghO2ZeXTQmJUUWe3pnDA=="));
            return;
        }
        String string2 = this.f982.f303.getString(C0343.m2530("ITst"), "");
        String string3 = this.f982.f303.getString(C0343.m2530("NCQ2e10n"), "");
        String string4 = this.f982.f303.getString(C0343.m2530("NiMtSEE="), "");
        String string5 = this.f982.f303.getString(C0343.m2530("NCEyRXMwLQ=="), "");
        HashMap<String, Object> mapM2279 = C0126.m2279(this.f982.f303.getString(C0343.m2530("JzUoSVc4Cy9J"), ""), string2, string3, string4);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
        String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
        mapM2279.put(C0343.m2530("GDUidRUUITJFFR4xPw=="), strEncodeToString);
        mapM2279.put(C0343.m2530("GDUidRUUITJFFQY9IUNZISE0SA=="), strM2532);
        mapM2279.put(C0343.m2530("DXkHWEw9eQ1IQQ=="), string5);
        this.f982.f301.m2430(mapM2279);
        this.f982.f301.m2429(C0343.m2530("EhES"), this.f982.f303.getString(C0343.m2530("NCQvZVcmIA=="), "").concat(this.f982.f303.getString(C0343.m2530("NCQvf1cgICNe"), "").concat(C0343.m2530("ejYnWVs9MTUCSzA1NE5QaicjTEo2PHsn").concat(string))), C0343.m2530("NDYuRA=="), this.f982.f321);
        this.f982.f296.setVisibility(0);
    }
}
