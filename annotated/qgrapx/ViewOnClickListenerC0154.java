package qgrapx;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;

/* JADX INFO: renamed from: qgrapx.ۦۜۜ, reason: contains not printable characters */
/* JADX INFO: compiled from: Media3Helper.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0154 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۤۚۥ, reason: contains not printable characters */
    final /* synthetic */ C0150 f732;

    ViewOnClickListenerC0154(C0150 c0150) {
        this.f732 = c0150;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String[] strArr = {"idm.internet.download.manager.plus", "idm.internet.download.manager", "idm.internet.download.manager.adm.lite", "com.leavjenn.m3u8downloader"};
        Context context = view.getContext();
        for (int i = 0; i < 4; i++) {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(strArr[i]);
            if (launchIntentForPackage != null) {
                launchIntentForPackage.setAction("android.intent.action.VIEW");
                launchIntentForPackage.setData(Uri.parse(this.f732.f709));
                context.startActivity(launchIntentForPackage);
                return;
            }
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=idm.internet.download.manager"));
        C0312.m2466(context, "Download 1DM App..!!");
        context.startActivity(intent);
    }
}
