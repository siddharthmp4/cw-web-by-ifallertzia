package qgrapx;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import androidx.core.content.FileProvider;
import com.careerwillapp.ABhi.ExtractBatchesActivity;
import java.io.File;

/* JADX INFO: renamed from: qgrapx.ۦۙۥ, reason: contains not printable characters */
/* JADX INFO: compiled from: ExtractBatchesActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class DialogInterfaceOnClickListenerC0106 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: ۦۡۡ, reason: contains not printable characters */
    final /* synthetic */ ExtractBatchesActivity f648;

    /* JADX INFO: renamed from: ۦۡۢ, reason: contains not printable characters */
    private final /* synthetic */ String f649;

    public DialogInterfaceOnClickListenerC0106(ExtractBatchesActivity extractBatchesActivity, String str) {
        this.f648 = extractBatchesActivity;
        this.f649 = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addFlags(1);
        intent.setDataAndType(FileProvider.getUriForFile(this.f648, String.valueOf(this.f648.getApplicationContext().getPackageName()) + ".provider", new File(this.f649)), "text/plain");
        try {
            this.f648.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            C0312.m2466(this.f648.getApplicationContext(), "No app found to open the file.");
        }
    }
}
