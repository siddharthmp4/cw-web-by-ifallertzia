package qgrapx;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: qgrapx.ۦۗۘ, reason: contains not printable characters */
/* JADX INFO: compiled from: DppFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class RunnableC0060 implements Runnable {

    /* JADX INFO: renamed from: ۥۡۧۥ, reason: contains not printable characters */
    private final /* synthetic */ String f507;

    /* JADX INFO: renamed from: ۦ۟ۖ, reason: contains not printable characters */
    final /* synthetic */ RunnableC0059 f508;

    /* JADX INFO: renamed from: ۦ۠ۖ, reason: contains not printable characters */
    private final /* synthetic */ String f509;

    /* JADX INFO: renamed from: ۦ۠ۘ, reason: contains not printable characters */
    private final /* synthetic */ ProgressDialog f510;

    /* JADX INFO: renamed from: ۦ۠ۙ, reason: contains not printable characters */
    private final /* synthetic */ int f511;

    RunnableC0060(RunnableC0059 runnableC0059, ProgressDialog progressDialog, int i, String str, String str2) {
        this.f508 = runnableC0059;
        this.f510 = progressDialog;
        this.f511 = i;
        this.f509 = str;
        this.f507 = str2;
    }

    @Override // java.lang.Runnable
    public void run() throws XmlPullParserException, IOException {
        if (this.f510.isShowing()) {
            this.f510.setIndeterminate(false);
            this.f510.setProgress(this.f511);
            this.f510.setMessage(C0343.m2530("ETsxQ1Q6NSJEVjJ6aAMZdHQ=") + this.f509 + C0343.m2530("X14WX1cyJiNeS3V0") + this.f511 + C0343.m2530("cA=="));
            if (this.f511 == 100 && this.f510.isShowing()) {
                this.f510.dismiss();
                Context applicationContext = this.f508.f502.getContext().getApplicationContext();
                Uri uriForFile = FileProvider.getUriForFile(applicationContext, String.valueOf(applicationContext.getPackageName()) + C0343.m2530("eyQ0Qk48MCNf"), new File(this.f507));
                Intent intent = new Intent(C0343.m2530("NDoiX1c8MGhEViExKFkWNDcyRFc7ehBkfQI="));
                intent.setDataAndType(uriForFile, C0343.m2530("NCQ2QVE2NTJEVzt7Nkle"));
                intent.addFlags(1);
                this.f508.f502.startActivity(intent);
            }
        }
    }
}
