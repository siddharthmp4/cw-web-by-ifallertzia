package com.google.android.material.snackbar;

import android.view.View;
import com.android.tools.r8.annotations.SynthesizedClassV2;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
@SynthesizedClassV2(apiLevel = -2, kind = 21, versionHash = "1f8e13343363e049817a9dcb5497db709a24997414e94a91798e0e92dd49259e")
public final /* synthetic */ class Snackbar$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ Snackbar f$0;
    public final /* synthetic */ View.OnClickListener f$1;

    public /* synthetic */ Snackbar$$ExternalSyntheticLambda0(Snackbar snackbar, View.OnClickListener onClickListener) {
        this.f$0 = snackbar;
        this.f$1 = onClickListener;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f$0.lambda$setAction$0$com-google-android-material-snackbar-Snackbar(this.f$1, view);
    }
}
