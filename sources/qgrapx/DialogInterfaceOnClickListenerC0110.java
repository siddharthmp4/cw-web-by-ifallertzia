package qgrapx;

import android.content.DialogInterface;
import com.careerwillapp.ABhi.ExtractBatchesActivity;

/* JADX INFO: renamed from: qgrapx.ۦۙ۫, reason: contains not printable characters */
/* JADX INFO: compiled from: ExtractBatchesActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class DialogInterfaceOnClickListenerC0110 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: ۦۡۛ, reason: contains not printable characters */
    final /* synthetic */ ExtractBatchesActivity f655;

    public DialogInterfaceOnClickListenerC0110(ExtractBatchesActivity extractBatchesActivity) {
        this.f655 = extractBatchesActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f655.f89.vibrate(80L);
        C0109.m2273();
        C0109.m2264(C0343.m2530("ECwyX1k2IC9CVnUnMkJIJTEiDA=="), this.f655.f104, this.f655.f101);
        this.f655.finish();
    }
}
