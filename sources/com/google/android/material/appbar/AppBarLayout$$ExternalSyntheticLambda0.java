package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import com.android.tools.r8.annotations.SynthesizedClassV2;
import com.google.android.material.shape.MaterialShapeDrawable;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
@SynthesizedClassV2(apiLevel = -2, kind = 21, versionHash = "1f8e13343363e049817a9dcb5497db709a24997414e94a91798e0e92dd49259e")
public final /* synthetic */ class AppBarLayout$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ AppBarLayout f$0;
    public final /* synthetic */ ColorStateList f$1;
    public final /* synthetic */ ColorStateList f$2;
    public final /* synthetic */ MaterialShapeDrawable f$3;
    public final /* synthetic */ Integer f$4;

    public /* synthetic */ AppBarLayout$$ExternalSyntheticLambda0(AppBarLayout appBarLayout, ColorStateList colorStateList, ColorStateList colorStateList2, MaterialShapeDrawable materialShapeDrawable, Integer num) {
        this.f$0 = appBarLayout;
        this.f$1 = colorStateList;
        this.f$2 = colorStateList2;
        this.f$3 = materialShapeDrawable;
        this.f$4 = num;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f$0.lambda$initializeLiftOnScrollWithColor$0$com-google-android-material-appbar-AppBarLayout(this.f$1, this.f$2, this.f$3, this.f$4, valueAnimator);
    }
}
