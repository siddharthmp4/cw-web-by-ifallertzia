package com.google.android.material.navigation;

import com.android.tools.r8.annotations.SynthesizedClassV2;
import com.google.android.material.motion.MaterialBackOrchestrator;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
@SynthesizedClassV2(apiLevel = -2, kind = 21, versionHash = "1f8e13343363e049817a9dcb5497db709a24997414e94a91798e0e92dd49259e")
public final /* synthetic */ class NavigationView$1$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ MaterialBackOrchestrator f$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.startListeningForBackCallbacksWithPriorityOverlay();
    }
}
