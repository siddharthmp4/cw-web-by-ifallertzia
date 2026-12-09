package qgrapx;

import android.util.Base64;
import android.view.View;
import com.careerwillapp.ABhi.SigninActivity;
import com.google.android.material.snackbar.Snackbar;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

/* JADX INFO: renamed from: qgrapx.ۦۧۚ, reason: contains not printable characters */
/* JADX INFO: compiled from: SigninActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0307 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۚۢۥ, reason: contains not printable characters */
    final /* synthetic */ SigninActivity f1024;

    public ViewOnClickListenerC0307(SigninActivity signinActivity) {
        this.f1024 = signinActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!this.f1024.f431.getText().toString().isEmpty()) {
            if (!this.f1024.f403.getText().toString().isEmpty()) {
                if (C0312.m2467(this.f1024.getApplicationContext())) {
                    if (this.f1024.f416.getString("webLogin", "").equals("true")) {
                        String string = this.f1024.f416.getString("tok", "");
                        String string2 = this.f1024.f416.getString("appVer", "");
                        String string3 = this.f1024.f416.getString("cwkey", "");
                        String string4 = this.f1024.f416.getString("authKey", "");
                        HashMap<String, Object> mapM2279 = C0126.m2279(this.f1024.f416.getString("random_id", ""), string, string2, string3);
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
                        String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
                        mapM2279.put("MadX-Auth-Key", strEncodeToString);
                        mapM2279.put("MadX-Auth-Signature", strM2532);
                        mapM2279.put("X-Auth-Key", string4);
                        this.f1024.f408 = new HashMap();
                        this.f1024.f408.put("userid", this.f1024.f431.getText().toString());
                        this.f1024.f408.put("password", this.f1024.f403.getText().toString());
                        this.f1024.f409.m2431(this.f1024.f408, 1);
                        this.f1024.f409.m2430(mapM2279);
                        this.f1024.f409.m2429("POST", this.f1024.f416.getString("apiHost", "").concat(this.f1024.f416.getString("apiRoutes", "").concat("/login-other")), "madxabhi", this.f1024.f425);
                        this.f1024.m551(true);
                        return;
                    }
                    this.f1024.f428 = new HashMap();
                    this.f1024.f428.put("Host", this.f1024.f416.getString("apiHost", ""));
                    this.f1024.f428.put("token", "");
                    this.f1024.f428.put("usertype", "");
                    this.f1024.f428.put("apptype", "android");
                    this.f1024.f428.put("appver", this.f1024.f416.getString("appVer", ""));
                    this.f1024.f428.put("cwkey", this.f1024.f416.getString("cwkey", ""));
                    this.f1024.f428.put("user-agent", "okhttp/5.0.0-alpha.2");
                    this.f1024.f402 = new HashMap();
                    this.f1024.f402.put("email", this.f1024.f431.getText().toString());
                    this.f1024.f402.put("password", this.f1024.f403.getText().toString());
                    this.f1024.f402.put("deviceIMEI", this.f1024.f416.getString("androidID", ""));
                    this.f1024.f402.put("deviceType", "android");
                    this.f1024.f402.put("deviceModel", this.f1024.f416.getString("deviceModel", ""));
                    this.f1024.f402.put("deviceVersion", this.f1024.f416.getString("deviceVersion", ""));
                    this.f1024.f402.put("deviceToken", this.f1024.f416.getString("deviceToken", ""));
                    this.f1024.f409.m2431(this.f1024.f402, 1);
                    this.f1024.f409.m2430(this.f1024.f428);
                    this.f1024.f409.m2429("POST", "https://".concat(this.f1024.f416.getString("apiHost", "").concat("/api/".concat(this.f1024.f416.getString("apiVersion", "").concat("/login-other")))), "abhi", this.f1024.f425);
                    this.f1024.m551(true);
                    return;
                }
                Snackbar.make(this.f1024.f404, "Check Your Internet...!!", -1).setAction("OK", new ViewOnClickListenerC0310(this)).show();
                return;
            }
            Snackbar.make(this.f1024.f403, "Please submit your password...!", -1).setAction("OK", new ViewOnClickListenerC0311(this)).show();
            return;
        }
        Snackbar.make(this.f1024.f431, "Please submit your email...!", -1).setAction("OK", new ViewOnClickListenerC0304(this)).show();
    }
}
