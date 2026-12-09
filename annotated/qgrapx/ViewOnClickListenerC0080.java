package qgrapx;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: qgrapx.ۦۘۚ, reason: contains not printable characters */
/* JADX INFO: compiled from: DppPdfFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0080 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦ۠ۢ, reason: contains not printable characters */
    private final /* synthetic */ int f559;

    /* JADX INFO: renamed from: ۦ۠ۥ, reason: contains not printable characters */
    final /* synthetic */ C0090 f560;

    ViewOnClickListenerC0080(C0090 c0090, int i) {
        this.f560 = c0090;
        this.f559 = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws XmlPullParserException, IOException {
        File file = new File(this.f560.f595.getContext().getApplicationContext().getExternalFilesDir(null), "AS-MULTIVERSE");
        if (!file.exists()) {
            file.mkdirs();
        }
        this.f560.f595.f582 = this.f560.f594.get(this.f559).get("docTitle").toString();
        this.f560.f595.f586 = C0339.m2521(this.f560.f595.f582);
        this.f560.f595.f584 = new File(file, this.f560.f595.f586).getPath();
        if (!C0104.m2247(this.f560.f595.f584)) {
            this.f560.f595.m2212(this.f560.f594.get(this.f559).get("docUrl").toString(), this.f560.f595.f582, this.f560.f595.f586);
            return;
        }
        Context applicationContext = this.f560.f595.getContext().getApplicationContext();
        Uri uriForFile = FileProvider.getUriForFile(applicationContext, String.valueOf(applicationContext.getPackageName()) + ".provider", new File(this.f560.f595.f584));
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(uriForFile, "application/pdf");
        intent.addFlags(1);
        this.f560.f595.startActivity(intent);
    }
}
