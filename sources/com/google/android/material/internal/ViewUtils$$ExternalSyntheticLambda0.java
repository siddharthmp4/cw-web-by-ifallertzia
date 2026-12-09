package com.google.android.material.internal;

import android.view.View;
import com.android.tools.r8.annotations.SynthesizedClassV2;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
@SynthesizedClassV2(apiLevel = -2, kind = 21, versionHash = "1f8e13343363e049817a9dcb5497db709a24997414e94a91798e0e92dd49259e")
public final /* synthetic */ class ViewUtils$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ View f$0;
    public final /* synthetic */ boolean f$1;

    public /* synthetic */ ViewUtils$$ExternalSyntheticLambda0(View view, boolean z) {
        this.f$0 = view;
        this.f$1 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewUtils.lambda$requestFocusAndShowKeyboard$0(this.f$0, this.f$1);
    }
}
