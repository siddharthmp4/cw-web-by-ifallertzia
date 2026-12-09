package qgrapx;

import android.content.DialogInterface;
import android.view.View;
import com.careerwillapp.ABhi.R;
import com.careerwillapp.ABhi.SettingsActivity;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

/* JADX INFO: renamed from: qgrapx.ۦۥ۫, reason: contains not printable characters */
/* JADX INFO: compiled from: SettingsActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0283 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۘۢۥ, reason: contains not printable characters */
    final /* synthetic */ SettingsActivity f996;

    public ViewOnClickListenerC0283(SettingsActivity settingsActivity) {
        this.f996 = settingsActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f996.f329.vibrate(80L);
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(this.f996);
        materialAlertDialogBuilder.setTitle((CharSequence) C0343.m2530("BiE2XVcnIGZCTSd0DEJNJzojVBZ7enk="));
        materialAlertDialogBuilder.setMessage((CharSequence) C0343.m2530("DDszXxgmITZdVycgZkBdNDo1DUw9MWZaVyc4Ig1MOnQrSBZ1FWZeVTQ4Kg1cOjonWVE6OmZOWTt0K0xTMHQnDVo8M2ZJUTMyI19dOzcjDVE7dC1IXSU9KEoYFjU0SF0ndBFEVDl0B11IdSYzQ1Y8OiENSzg7KVlQOS1mTFYxdCRfUTszL0NfdS0pWBgwIiNDGDg7NEgYNDknV1E7M2ZLXTQgM19dJnpmaE4wJj8NWzo6Ml9RNyEyRFc7dC5IVCUnpK2sIjwjWVAwJmZETLfU314YNHQlQl4zMSPPuMwnZlpXJyAuDVcndCtCSjB6TCd7OT0lRhg3MSpCT3UgKQ18OjonWV11GilaGDQ6Ig1aMHQnDUg0JjINVzN0KVhKdT4pWEo7MT8DGAE8J0NTdS0pWBgzOzQNQTohNA1LICQ2QkohdWQ="));
        materialAlertDialogBuilder.setIcon(R.drawable.volunteer_activism_40px);
        materialAlertDialogBuilder.setCancelable(false);
        materialAlertDialogBuilder.setPositiveButton((CharSequence) C0343.m2530("ETsoTEwwdAhCTw=="), (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC0284(this));
        materialAlertDialogBuilder.setNegativeButton((CharSequence) C0343.m2530("FjUoTl05"), (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC0276(this));
        materialAlertDialogBuilder.show();
    }
}
