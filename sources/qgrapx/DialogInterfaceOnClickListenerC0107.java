package qgrapx;

import android.content.DialogInterface;
import android.content.Intent;
import androidx.core.content.FileProvider;
import com.careerwillapp.ABhi.ExtractBatchesActivity;
import java.io.File;

/* JADX INFO: renamed from: qgrapx.ۦۙۦ, reason: contains not printable characters */
/* JADX INFO: compiled from: ExtractBatchesActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class DialogInterfaceOnClickListenerC0107 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: ۦۡ۟, reason: contains not printable characters */
    final /* synthetic */ ExtractBatchesActivity f650;

    /* JADX INFO: renamed from: ۦۡ۠, reason: contains not printable characters */
    private final /* synthetic */ String f651;

    public DialogInterfaceOnClickListenerC0107(ExtractBatchesActivity extractBatchesActivity, String str) {
        this.f650 = extractBatchesActivity;
        this.f651 = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        Intent intent = new Intent(C0343.m2530("NDoiX1c8MGhEViExKFkWNDcyRFc7ehVodhE="));
        intent.setType(C0343.m2530("ITE+WRclOCdEVg=="));
        intent.putExtra(C0343.m2530("NDoiX1c8MGhEViExKFkWMCwyX1l7BxJ/fRQZ"), FileProvider.getUriForFile(this.f650, String.valueOf(this.f650.getApplicationContext().getPackageName()) + C0343.m2530("eyQ0Qk48MCNf"), new File(this.f651)));
        this.f650.startActivity(Intent.createChooser(intent, C0343.m2530("BjEoSRghOw==")));
    }
}
