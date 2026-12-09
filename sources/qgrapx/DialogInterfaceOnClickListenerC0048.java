package qgrapx;

import android.content.DialogInterface;
import com.careerwillapp.ABhi.AuthVerifyActivity;

/* JADX INFO: renamed from: qgrapx.ۦۖ۠, reason: contains not printable characters */
/* JADX INFO: compiled from: AuthVerifyActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class DialogInterfaceOnClickListenerC0048 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: ۦۘۘ, reason: contains not printable characters */
    final /* synthetic */ AuthVerifyActivity f488;

    public DialogInterfaceOnClickListenerC0048(AuthVerifyActivity authVerifyActivity) {
        this.f488 = authVerifyActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f488.f0.vibrate(80L);
        this.f488.finishAffinity();
    }
}
