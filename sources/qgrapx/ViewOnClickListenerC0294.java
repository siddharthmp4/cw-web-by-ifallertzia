package qgrapx;

import android.util.Base64;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

/* JADX INFO: renamed from: qgrapx.ۦۦۡ, reason: contains not printable characters */
/* JADX INFO: compiled from: SigninActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0294 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۥۨۘۥ, reason: contains not printable characters */
    private final /* synthetic */ TextInputEditText f1008;

    /* JADX INFO: renamed from: ۦۚۚۥ, reason: contains not printable characters */
    final /* synthetic */ ViewOnClickListenerC0305 f1009;

    /* JADX INFO: renamed from: ۦ۫ۛۥ, reason: contains not printable characters */
    private final /* synthetic */ BottomSheetDialog f1010;

    ViewOnClickListenerC0294(ViewOnClickListenerC0305 viewOnClickListenerC0305, TextInputEditText textInputEditText, BottomSheetDialog bottomSheetDialog) {
        this.f1009 = viewOnClickListenerC0305;
        this.f1008 = textInputEditText;
        this.f1010 = bottomSheetDialog;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String strTrim = this.f1008.getText().toString().trim();
        String strTrim2 = this.f1009.f1022.f416.getString(C0343.m2530("ITUh"), "").trim();
        if (!strTrim.isEmpty() && strTrim.split(C0343.m2530("CXo=")).length == 3 && strTrim.contains(strTrim2)) {
            this.f1009.f1022.f416.edit().putString(C0343.m2530("ITst"), strTrim.replace(strTrim2, "")).commit();
            String string = this.f1009.f1022.f416.getString(C0343.m2530("ITst"), "");
            String string2 = this.f1009.f1022.f416.getString(C0343.m2530("NCQ2e10n"), "");
            String string3 = this.f1009.f1022.f416.getString(C0343.m2530("NiMtSEE="), "");
            String string4 = this.f1009.f1022.f416.getString(C0343.m2530("NCEyRXMwLQ=="), "");
            HashMap<String, Object> mapM2279 = C0126.m2279(this.f1009.f1022.f416.getString(C0343.m2530("JzUoSVc4Cy9J"), ""), string, string2, string3);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
            String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
            mapM2279.put(C0343.m2530("GDUidRUUITJFFR4xPw=="), strEncodeToString);
            mapM2279.put(C0343.m2530("GDUidRUUITJFFQY9IUNZISE0SA=="), strM2532);
            mapM2279.put(C0343.m2530("DXkHWEw9eQ1IQQ=="), string4);
            this.f1009.f1022.f405.m2430(mapM2279);
            this.f1009.f1022.f405.m2429(C0343.m2530("EhES"), this.f1009.f1022.f416.getString(C0343.m2530("NCQvZVcmIA=="), "").concat(this.f1009.f1022.f416.getString(C0343.m2530("NCQvf1cgICNe"), "").concat(C0343.m2530("ejgpSlE7eTJCUzA6"))), C0343.m2530("NDYuRA=="), this.f1009.f1022.f424);
            this.f1010.dismiss();
            this.f1009.f1022.m551(true);
            return;
        }
        if (strTrim.isEmpty()) {
            Snackbar.make(this.f1008, C0343.m2530("BTgjTEswdCNDTDAmZkwYIzUqRFx1IClGXTt6aAMZ"), -1).setAction(C0343.m2530("Gh8="), new ViewOnClickListenerC0029(this)).show();
        } else {
            Snackbar.make(this.f1008, C0343.m2530("HDowTFQ8MGZZVz4xKA1eOiYrTEx7dBZBXTQnIw1dOyAjXxg0dCVCSicxJVkYHwMSDUw6PyNDFg=="), -1).setAction(C0343.m2530("Gh8="), new ViewOnClickListenerC0298(this)).show();
        }
    }
}
