package qgrapx;

import android.content.DialogInterface;
import android.net.Uri;

/* JADX INFO: renamed from: qgrapx.ۦۥ۬, reason: contains not printable characters */
/* JADX INFO: compiled from: SettingsActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class DialogInterfaceOnClickListenerC0284 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: ۥۦ۠ۥ, reason: contains not printable characters */
    final /* synthetic */ ViewOnClickListenerC0283 f997;

    DialogInterfaceOnClickListenerC0284(ViewOnClickListenerC0283 viewOnClickListenerC0283) {
        this.f997 = viewOnClickListenerC0283;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f997.f996.f329.vibrate(80L);
        this.f997.f996.f348.setAction("android.intent.action.VIEW");
        this.f997.f996.f348.setData(Uri.parse(this.f997.f996.f367.getString("donate", "")));
        this.f997.f996.startActivity(this.f997.f996.f348);
    }
}
