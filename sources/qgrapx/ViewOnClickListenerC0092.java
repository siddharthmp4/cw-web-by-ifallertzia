package qgrapx;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: qgrapx.ۦۘ۫, reason: contains not printable characters */
/* JADX INFO: compiled from: DppFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0092 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦ۟ۤ, reason: contains not printable characters */
    private final /* synthetic */ int f601;

    /* JADX INFO: renamed from: ۦ۟۬, reason: contains not printable characters */
    final /* synthetic */ C0058 f602;

    ViewOnClickListenerC0092(C0058 c0058, int i) {
        this.f602 = c0058;
        this.f601 = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws XmlPullParserException, IOException {
        File file = new File(this.f602.f499.getContext().getApplicationContext().getExternalFilesDir(null), C0343.m2530("FAdrYG0ZAA97fQcHAw=="));
        if (!file.exists()) {
            file.mkdirs();
        }
        this.f602.f499.f529 = this.f602.f498.get(this.f601).get(C0343.m2530("MTsleVEhOCM=")).toString().concat(C0343.m2530("Cg==").concat(this.f602.f498.get(this.f601).get(C0343.m2530("PDA=")).toString()));
        this.f602.f499.f533 = C0339.m2521(this.f602.f499.f529);
        this.f602.f499.f531 = new File(file, this.f602.f499.f533).getPath();
        if (!C0104.m2247(this.f602.f499.f531)) {
            this.f602.f499.m2190(this.f602.f498.get(this.f601).get(C0343.m2530("MTsleEo5")).toString(), this.f602.f499.f529, this.f602.f499.f533);
            return;
        }
        Context applicationContext = this.f602.f499.getContext().getApplicationContext();
        Uri uriForFile = FileProvider.getUriForFile(applicationContext, String.valueOf(applicationContext.getPackageName()) + C0343.m2530("eyQ0Qk48MCNf"), new File(this.f602.f499.f531));
        Intent intent = new Intent(C0343.m2530("NDoiX1c8MGhEViExKFkWNDcyRFc7ehBkfQI="));
        intent.setDataAndType(uriForFile, C0343.m2530("NCQ2QVE2NTJEVzt7Nkle"));
        intent.addFlags(1);
        this.f602.f499.startActivity(intent);
    }
}
