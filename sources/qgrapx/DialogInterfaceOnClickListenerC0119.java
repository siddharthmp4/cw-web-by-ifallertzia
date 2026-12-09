package qgrapx;

import android.content.DialogInterface;
import com.careerwillapp.ABhi.HomeActivity;

/* JADX INFO: renamed from: qgrapx.ۦۚ۟, reason: contains not printable characters */
/* JADX INFO: compiled from: HomeActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class DialogInterfaceOnClickListenerC0119 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: ۦۥۦ, reason: contains not printable characters */
    final /* synthetic */ HomeActivity f666;

    public DialogInterfaceOnClickListenerC0119(HomeActivity homeActivity) {
        this.f666 = homeActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f666.f124.vibrate(80L);
        this.f666.finishAffinity();
    }
}
