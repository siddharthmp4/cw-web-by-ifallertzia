package com.google.gson.internal;

import com.android.tools.r8.annotations.SynthesizedClassV2;
import com.google.gson.InstanceCreator;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
@SynthesizedClassV2(apiLevel = -2, kind = 18, versionHash = "7c88e2682319ec3b349b615d9fb99e8c6c1b82359c5cf351cae1ea4e990bbe58")
public final /* synthetic */ class ConstructorConstructor$$ExternalSyntheticLambda13 implements ObjectConstructor {
    public final /* synthetic */ InstanceCreator f$0;
    public final /* synthetic */ Type f$1;

    public /* synthetic */ ConstructorConstructor$$ExternalSyntheticLambda13(InstanceCreator instanceCreator, Type type) {
        this.f$0 = instanceCreator;
        this.f$1 = type;
    }

    @Override // com.google.gson.internal.ObjectConstructor
    public final Object construct() {
        return ConstructorConstructor.lambda$get$0(this.f$0, this.f$1);
    }
}
