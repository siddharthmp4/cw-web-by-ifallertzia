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
                    if (this.f1024.f416.getString(C0343.m2530("IjEkYVcyPSg="), "").equals(C0343.m2530("ISYzSA=="))) {
                        String string = this.f1024.f416.getString(C0343.m2530("ITst"), "");
                        String string2 = this.f1024.f416.getString(C0343.m2530("NCQ2e10n"), "");
                        String string3 = this.f1024.f416.getString(C0343.m2530("NiMtSEE="), "");
                        String string4 = this.f1024.f416.getString(C0343.m2530("NCEyRXMwLQ=="), "");
                        HashMap<String, Object> mapM2279 = C0126.m2279(this.f1024.f416.getString(C0343.m2530("JzUoSVc4Cy9J"), ""), string, string2, string3);
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
                        String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
                        mapM2279.put(C0343.m2530("GDUidRUUITJFFR4xPw=="), strEncodeToString);
                        mapM2279.put(C0343.m2530("GDUidRUUITJFFQY9IUNZISE0SA=="), strM2532);
                        mapM2279.put(C0343.m2530("DXkHWEw9eQ1IQQ=="), string4);
                        this.f1024.f408 = new HashMap();
                        this.f1024.f408.put(C0343.m2530("ICcjX1Ex"), this.f1024.f431.getText().toString());
                        this.f1024.f408.put(C0343.m2530("JTU1Xk86JiI="), this.f1024.f403.getText().toString());
                        this.f1024.f409.m2431(this.f1024.f408, 1);
                        this.f1024.f409.m2430(mapM2279);
                        this.f1024.f409.m2429(C0343.m2530("BRsVeQ=="), this.f1024.f416.getString(C0343.m2530("NCQvZVcmIA=="), "").concat(this.f1024.f416.getString(C0343.m2530("NCQvf1cgICNe"), "").concat(C0343.m2530("ejgpSlE7eSlZUDAm"))), C0343.m2530("ODUiVVk3PC8="), this.f1024.f425);
                        this.f1024.m551(true);
                        return;
                    }
                    this.f1024.f428 = new HashMap();
                    this.f1024.f428.put(C0343.m2530("HTs1WQ=="), this.f1024.f416.getString(C0343.m2530("NCQvZVcmIA=="), ""));
                    this.f1024.f428.put(C0343.m2530("ITstSFY="), "");
                    this.f1024.f428.put(C0343.m2530("ICcjX0wsJCM="), "");
                    this.f1024.f428.put(C0343.m2530("NCQ2WUElMQ=="), C0343.m2530("NDoiX1c8MA=="));
                    this.f1024.f428.put(C0343.m2530("NCQ2W10n"), this.f1024.f416.getString(C0343.m2530("NCQ2e10n"), ""));
                    this.f1024.f428.put(C0343.m2530("NiMtSEE="), this.f1024.f416.getString(C0343.m2530("NiMtSEE="), ""));
                    this.f1024.f428.put(C0343.m2530("ICcjXxU0MyNDTA=="), C0343.m2530("Oj8uWUwle3MDCHtka0xUJTwnAwo="));
                    this.f1024.f402 = new HashMap();
                    this.f1024.f402.put(C0343.m2530("MDknRFQ="), this.f1024.f431.getText().toString());
                    this.f1024.f402.put(C0343.m2530("JTU1Xk86JiI="), this.f1024.f403.getText().toString());
                    this.f1024.f402.put(C0343.m2530("MTEwRFswHQtocQ=="), this.f1024.f416.getString(C0343.m2530("NDoiX1c8MA9p"), ""));
                    this.f1024.f402.put(C0343.m2530("MTEwRFswAD9dXQ=="), C0343.m2530("NDoiX1c8MA=="));
                    this.f1024.f402.put(C0343.m2530("MTEwRFswGSlJXTk="), this.f1024.f416.getString(C0343.m2530("MTEwRFswGSlJXTk="), ""));
                    this.f1024.f402.put(C0343.m2530("MTEwRFswAiNfSzw7KA=="), this.f1024.f416.getString(C0343.m2530("MTEwRFswAiNfSzw7KA=="), ""));
                    this.f1024.f402.put(C0343.m2530("MTEwRFswAClGXTs="), this.f1024.f416.getString(C0343.m2530("MTEwRFswAClGXTs="), ""));
                    this.f1024.f409.m2431(this.f1024.f402, 1);
                    this.f1024.f409.m2430(this.f1024.f428);
                    this.f1024.f409.m2429(C0343.m2530("BRsVeQ=="), C0343.m2530("PSAyXUtve2k=").concat(this.f1024.f416.getString(C0343.m2530("NCQvZVcmIA=="), "").concat(C0343.m2530("ejU2RBc=").concat(this.f1024.f416.getString(C0343.m2530("NCQve10nJy9CVg=="), "").concat(C0343.m2530("ejgpSlE7eSlZUDAm"))))), C0343.m2530("NDYuRA=="), this.f1024.f425);
                    this.f1024.m551(true);
                    return;
                }
                Snackbar.make(this.f1024.f404, C0343.m2530("FjwjTlN1DSlYSnUdKFldJzojWRZ7emcM"), -1).setAction(C0343.m2530("Gh8="), new ViewOnClickListenerC0310(this)).show();
                return;
            }
            Snackbar.make(this.f1024.f403, C0343.m2530("BTgjTEswdDVYWjg9Mg1BOiE0DUg0JzVaVycwaAMWdA=="), -1).setAction(C0343.m2530("Gh8="), new ViewOnClickListenerC0311(this)).show();
            return;
        }
        Snackbar.make(this.f1024.f431, C0343.m2530("BTgjTEswdDVYWjg9Mg1BOiE0DV04NS9BFnt6Zw=="), -1).setAction(C0343.m2530("Gh8="), new ViewOnClickListenerC0304(this)).show();
    }
}
