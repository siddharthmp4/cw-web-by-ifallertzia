package qgrapx;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: qgrapx.ۦ۫ۗ, reason: contains not printable characters */
/* JADX INFO: compiled from: TopicnotesFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0340 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۛۖۥ, reason: contains not printable characters */
    private final /* synthetic */ int f1115;

    /* JADX INFO: renamed from: ۦ۬ۘۥ, reason: contains not printable characters */
    final /* synthetic */ C0348 f1116;

    ViewOnClickListenerC0340(C0348 c0348, int i) {
        this.f1116 = c0348;
        this.f1115 = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws XmlPullParserException, IOException {
        File file = new File(this.f1116.f1142.getContext().getApplicationContext().getExternalFilesDir(null), "AS-MULTIVERSE");
        if (!file.exists()) {
            file.mkdirs();
        }
        this.f1116.f1142.f1106 = this.f1116.f1141.get(this.f1115).get("docTitle").toString().concat("_".concat(this.f1116.f1141.get(this.f1115).get("id").toString()));
        this.f1116.f1142.f1110 = C0339.m2521(this.f1116.f1142.f1106);
        this.f1116.f1142.f1108 = new File(file, this.f1116.f1142.f1110).getPath();
        if (!C0104.m2247(this.f1116.f1142.f1108)) {
            this.f1116.f1142.m2519(this.f1116.f1141.get(this.f1115).get("docUrl").toString(), this.f1116.f1142.f1106, this.f1116.f1142.f1110);
            return;
        }
        Context applicationContext = this.f1116.f1142.getContext().getApplicationContext();
        Uri uriForFile = FileProvider.getUriForFile(applicationContext, String.valueOf(applicationContext.getPackageName()) + ".provider", new File(this.f1116.f1142.f1108));
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(uriForFile, "application/pdf");
        intent.addFlags(1);
        this.f1116.f1142.startActivity(intent);
    }
}
