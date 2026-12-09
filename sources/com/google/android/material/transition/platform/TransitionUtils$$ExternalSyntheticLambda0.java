package com.google.android.material.transition.platform;

import android.graphics.RectF;
import com.android.tools.r8.annotations.SynthesizedClassV2;
import com.google.android.material.shape.CornerSize;
import com.google.android.material.shape.ShapeAppearanceModel;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
@SynthesizedClassV2(apiLevel = -2, kind = 21, versionHash = "1f8e13343363e049817a9dcb5497db709a24997414e94a91798e0e92dd49259e")
public final /* synthetic */ class TransitionUtils$$ExternalSyntheticLambda0 implements ShapeAppearanceModel.CornerSizeUnaryOperator {
    public final /* synthetic */ RectF f$0;

    @Override // com.google.android.material.shape.ShapeAppearanceModel.CornerSizeUnaryOperator
    public final CornerSize apply(CornerSize cornerSize) {
        return TransitionUtils.lambda$convertToRelativeCornerSizes$0(this.f$0, cornerSize);
    }
}
