package qgrapx;

import android.view.View;
import com.careerwillapp.ABhi.ExtractBatchesActivity;

/* JADX INFO: renamed from: qgrapx.ۦۘۙ, reason: contains not printable characters */
/* JADX INFO: compiled from: ExtractBatchesActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0079 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۡۦ, reason: contains not printable characters */
    final /* synthetic */ ExtractBatchesActivity f558;

    public ViewOnClickListenerC0079(ExtractBatchesActivity extractBatchesActivity) {
        this.f558 = extractBatchesActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f558.onBackPressed();
    }
}
