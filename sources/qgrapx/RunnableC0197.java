package qgrapx;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: qgrapx.ۦ۠ۦ, reason: contains not printable characters */
/* JADX INFO: compiled from: NotesActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class RunnableC0197 implements Runnable {

    /* JADX INFO: renamed from: ۥۛۥ, reason: contains not printable characters */
    private final /* synthetic */ String f837;

    /* JADX INFO: renamed from: ۥۜۥ, reason: contains not printable characters */
    final /* synthetic */ RunnableC0199 f838;

    /* JADX INFO: renamed from: ۥۢۗۥ, reason: contains not printable characters */
    private final /* synthetic */ String f839;

    /* JADX INFO: renamed from: ۥۢۘۥ, reason: contains not printable characters */
    private final /* synthetic */ int f840;

    /* JADX INFO: renamed from: ۦۥۛۥ, reason: contains not printable characters */
    private final /* synthetic */ ProgressDialog f841;

    RunnableC0197(RunnableC0199 runnableC0199, ProgressDialog progressDialog, int i, String str, String str2) {
        this.f838 = runnableC0199;
        this.f841 = progressDialog;
        this.f840 = i;
        this.f837 = str;
        this.f839 = str2;
    }

    @Override // java.lang.Runnable
    public void run() throws XmlPullParserException, IOException {
        if (this.f841.isShowing()) {
            this.f841.setIndeterminate(false);
            this.f841.setProgress(this.f840);
            this.f841.setMessage(C0343.m2530("ETsxQ1Q6NSJEVjJ6aAMZdHQ=") + this.f837 + C0343.m2530("X14WX1cyJiNeS3V0") + this.f840 + C0343.m2530("cA=="));
            if (this.f840 == 100 && this.f841.isShowing()) {
                this.f841.dismiss();
                Context applicationContext = this.f838.f850.getApplicationContext();
                Uri uriForFile = FileProvider.getUriForFile(applicationContext, String.valueOf(applicationContext.getPackageName()) + C0343.m2530("eyQ0Qk48MCNf"), new File(this.f839));
                Intent intent = new Intent(C0343.m2530("NDoiX1c8MGhEViExKFkWNDcyRFc7ehBkfQI="));
                intent.setDataAndType(uriForFile, C0343.m2530("NCQ2QVE2NTJEVzt7Nkle"));
                intent.addFlags(1);
                this.f838.f850.startActivity(intent);
            }
        }
    }
}
