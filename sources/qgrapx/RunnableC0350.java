package qgrapx;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: qgrapx.ۦ۫ۤ, reason: contains not printable characters */
/* JADX INFO: compiled from: TopicnotesFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class RunnableC0350 implements Runnable {

    /* JADX INFO: renamed from: ۥۘ۠ۥ, reason: contains not printable characters */
    private final /* synthetic */ ProgressDialog f1144;

    /* JADX INFO: renamed from: ۦ۬ۖۥ, reason: contains not printable characters */
    private final /* synthetic */ String f1145;

    /* JADX INFO: renamed from: ۦ۬ۗۥ, reason: contains not printable characters */
    private final /* synthetic */ String f1146;

    /* JADX INFO: renamed from: ۦ۬ۤۥ, reason: contains not printable characters */
    private final /* synthetic */ int f1147;

    /* JADX INFO: renamed from: ۦ۬ۥۥ, reason: contains not printable characters */
    final /* synthetic */ RunnableC0347 f1148;

    RunnableC0350(RunnableC0347 runnableC0347, ProgressDialog progressDialog, int i, String str, String str2) {
        this.f1148 = runnableC0347;
        this.f1144 = progressDialog;
        this.f1147 = i;
        this.f1146 = str;
        this.f1145 = str2;
    }

    @Override // java.lang.Runnable
    public void run() throws XmlPullParserException, IOException {
        if (this.f1144.isShowing()) {
            this.f1144.setIndeterminate(false);
            this.f1144.setProgress(this.f1147);
            this.f1144.setMessage(C0343.m2530("ETsxQ1Q6NSJEVjJ6aAMZdHQ=") + this.f1146 + C0343.m2530("X14WX1cyJiNeS3V0") + this.f1147 + C0343.m2530("cA=="));
            if (this.f1147 == 100 && this.f1144.isShowing()) {
                this.f1144.dismiss();
                Context applicationContext = this.f1148.f1139.getContext().getApplicationContext();
                Uri uriForFile = FileProvider.getUriForFile(applicationContext, String.valueOf(applicationContext.getPackageName()) + C0343.m2530("eyQ0Qk48MCNf"), new File(this.f1145));
                Intent intent = new Intent(C0343.m2530("NDoiX1c8MGhEViExKFkWNDcyRFc7ehBkfQI="));
                intent.setDataAndType(uriForFile, C0343.m2530("NCQ2QVE2NTJEVzt7Nkle"));
                intent.addFlags(1);
                this.f1148.f1139.startActivity(intent);
            }
        }
    }
}
