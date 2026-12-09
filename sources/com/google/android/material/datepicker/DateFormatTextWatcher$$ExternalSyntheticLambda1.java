package com.google.android.material.datepicker;

import com.android.tools.r8.annotations.SynthesizedClassV2;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
@SynthesizedClassV2(apiLevel = -2, kind = 21, versionHash = "1f8e13343363e049817a9dcb5497db709a24997414e94a91798e0e92dd49259e")
public final /* synthetic */ class DateFormatTextWatcher$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ DateFormatTextWatcher f$0;
    public final /* synthetic */ long f$1;

    public /* synthetic */ DateFormatTextWatcher$$ExternalSyntheticLambda1(DateFormatTextWatcher dateFormatTextWatcher, long j) {
        this.f$0 = dateFormatTextWatcher;
        this.f$1 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.lambda$createRangeErrorCallback$1$com-google-android-material-datepicker-DateFormatTextWatcher(this.f$1);
    }
}
