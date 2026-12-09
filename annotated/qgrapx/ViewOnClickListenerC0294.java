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
        String strTrim2 = this.f1009.f1022.f416.getString("tag", "").trim();
        if (!strTrim.isEmpty() && strTrim.split("\.").length == 3 && strTrim.contains(strTrim2)) {
            this.f1009.f1022.f416.edit().putString("tok", strTrim.replace(strTrim2, "")).commit();
            String string = this.f1009.f1022.f416.getString("tok", "");
            String string2 = this.f1009.f1022.f416.getString("appVer", "");
            String string3 = this.f1009.f1022.f416.getString("cwkey", "");
            String string4 = this.f1009.f1022.f416.getString("authKey", "");
            HashMap<String, Object> mapM2279 = C0126.m2279(this.f1009.f1022.f416.getString("random_id", ""), string, string2, string3);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
            String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
            mapM2279.put("MadX-Auth-Key", strEncodeToString);
            mapM2279.put("MadX-Auth-Signature", strM2532);
            mapM2279.put("X-Auth-Key", string4);
            this.f1009.f1022.f405.m2430(mapM2279);
            this.f1009.f1022.f405.m2429("GET", this.f1009.f1022.f416.getString("apiHost", "").concat(this.f1009.f1022.f416.getString("apiRoutes", "").concat("/login-token")), "abhi", this.f1009.f1022.f424);
            this.f1010.dismiss();
            this.f1009.f1022.m551(true);
            return;
        }
        if (strTrim.isEmpty()) {
            Snackbar.make(this.f1008, "Please enter a valid token...!", -1).setAction("OK", new ViewOnClickListenerC0029(this)).show();
        } else {
            Snackbar.make(this.f1008, "Invalid token format. Please enter a correct JWT token.", -1).setAction("OK", new ViewOnClickListenerC0298(this)).show();
        }
    }
}
