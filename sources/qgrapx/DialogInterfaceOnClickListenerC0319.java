package qgrapx;

import android.content.DialogInterface;
import com.careerwillapp.ABhi.SigninActivity;

/* JADX INFO: renamed from: qgrapx.ۦۧ۫, reason: contains not printable characters */
/* JADX INFO: compiled from: SigninActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class DialogInterfaceOnClickListenerC0319 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: ۦۙۢۥ, reason: contains not printable characters */
    final /* synthetic */ SigninActivity f1071;

    public DialogInterfaceOnClickListenerC0319(SigninActivity signinActivity) {
        this.f1071 = signinActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f1071.f406.vibrate(80L);
        this.f1071.finishAffinity();
    }
}
