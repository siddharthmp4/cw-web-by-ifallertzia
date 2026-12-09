package qgrapx;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: qgrapx.ۦۘۦ, reason: contains not printable characters */
/* JADX INFO: compiled from: DppPdfFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class RunnableC0089 implements Runnable {

    /* JADX INFO: renamed from: ۥۡۦۥ, reason: contains not printable characters */
    private final /* synthetic */ int f589;

    /* JADX INFO: renamed from: ۦ۠۬, reason: contains not printable characters */
    private final /* synthetic */ String f590;

    /* JADX INFO: renamed from: ۦۡۗ, reason: contains not printable characters */
    private final /* synthetic */ ProgressDialog f591;

    /* JADX INFO: renamed from: ۦۡۘ, reason: contains not printable characters */
    private final /* synthetic */ String f592;

    /* JADX INFO: renamed from: ۦۡۚ, reason: contains not printable characters */
    final /* synthetic */ RunnableC0039 f593;

    RunnableC0089(RunnableC0039 runnableC0039, ProgressDialog progressDialog, int i, String str, String str2) {
        this.f593 = runnableC0039;
        this.f591 = progressDialog;
        this.f589 = i;
        this.f592 = str;
        this.f590 = str2;
    }

    @Override // java.lang.Runnable
    public void run() throws XmlPullParserException, IOException {
        if (this.f591.isShowing()) {
            this.f591.setIndeterminate(false);
            this.f591.setProgress(this.f589);
            this.f591.setMessage(C0343.m2530("ETsxQ1Q6NSJEVjJ6aAMZdHQ=") + this.f592 + C0343.m2530("X14WX1cyJiNeS3V0") + this.f589 + C0343.m2530("cA=="));
            if (this.f589 == 100 && this.f591.isShowing()) {
                this.f591.dismiss();
                Context applicationContext = this.f593.f475.getContext().getApplicationContext();
                Uri uriForFile = FileProvider.getUriForFile(applicationContext, String.valueOf(applicationContext.getPackageName()) + C0343.m2530("eyQ0Qk48MCNf"), new File(this.f590));
                Intent intent = new Intent(C0343.m2530("NDoiX1c8MGhEViExKFkWNDcyRFc7ehBkfQI="));
                intent.setDataAndType(uriForFile, C0343.m2530("NCQ2QVE2NTJEVzt7Nkle"));
                intent.addFlags(1);
                this.f593.f475.startActivity(intent);
            }
        }
    }
}
