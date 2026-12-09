package qgrapx;

import android.content.DialogInterface;
import com.careerwillapp.ABhi.HomeActivity;

/* JADX INFO: renamed from: qgrapx.ۦۚۛ, reason: contains not printable characters */
/* JADX INFO: compiled from: HomeActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class DialogInterfaceOnClickListenerC0117 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: ۦۧۘ, reason: contains not printable characters */
    final /* synthetic */ HomeActivity f664;

    public DialogInterfaceOnClickListenerC0117(HomeActivity homeActivity) {
        this.f664 = homeActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f664.f124.vibrate(80L);
        this.f664.f130.edit().putString(this.f664.f130.getString(C0343.m2530("NgIjX0s8Oyg="), ""), C0343.m2530("ISYzSA==")).commit();
    }
}
