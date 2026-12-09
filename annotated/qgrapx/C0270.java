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
            this.f982.f302.setText("Please write at least 3 characters to search...!!");
            return;
        }
        String string2 = this.f982.f303.getString("tok", "");
        String string3 = this.f982.f303.getString("appVer", "");
        String string4 = this.f982.f303.getString("cwkey", "");
        String string5 = this.f982.f303.getString("authKey", "");
        HashMap<String, Object> mapM2279 = C0126.m2279(this.f982.f303.getString("random_id", ""), string2, string3, string4);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
        String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
        mapM2279.put("MadX-Auth-Key", strEncodeToString);
        mapM2279.put("MadX-Auth-Signature", strM2532);
        mapM2279.put("X-Auth-Key", string5);
        this.f982.f301.m2430(mapM2279);
        this.f982.f301.m2429("GET", this.f982.f303.getString("apiHost", "").concat(this.f982.f303.getString("apiRoutes", "").concat("/batches/search?search=\n".concat(string))), "abhi", this.f982.f321);
        this.f982.f296.setVisibility(0);
    }
}
