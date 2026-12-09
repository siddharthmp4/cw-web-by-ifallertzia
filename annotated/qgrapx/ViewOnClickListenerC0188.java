package qgrapx;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: qgrapx.ۦ۠ۚ, reason: contains not printable characters */
/* JADX INFO: compiled from: NotesActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0188 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۥۢۙۥ, reason: contains not printable characters */
    final /* synthetic */ C0198 f823;

    /* JADX INFO: renamed from: ۦۥۜۥ, reason: contains not printable characters */
    private final /* synthetic */ int f824;

    ViewOnClickListenerC0188(C0198 c0198, int i) {
        this.f823 = c0198;
        this.f824 = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws XmlPullParserException, IOException {
        File file = new File(this.f823.f843.getApplicationContext().getExternalFilesDir(null), "AS-MULTIVERSE");
        if (!file.exists()) {
            file.mkdirs();
        }
        this.f823.f843.f237 = this.f823.f842.get(this.f824).get("docTitle").toString();
        this.f823.f843.f241 = C0339.m2521(this.f823.f843.f237);
        this.f823.f843.f238 = new File(file, this.f823.f843.f241).getPath();
        if (!C0104.m2247(this.f823.f843.f238)) {
            this.f823.f843.m475(this.f823.f842.get(this.f824).get("docUrl").toString(), this.f823.f843.f237, this.f823.f843.f241);
            return;
        }
        Context applicationContext = this.f823.f843.getApplicationContext();
        Uri uriForFile = FileProvider.getUriForFile(applicationContext, String.valueOf(applicationContext.getPackageName()) + ".provider", new File(this.f823.f843.f238));
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(uriForFile, "application/pdf");
        intent.addFlags(1);
        this.f823.f843.startActivity(intent);
    }
}
