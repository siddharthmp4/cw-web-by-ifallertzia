package com.google.android.gms.internal.firebase_messaging;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
final class zzr extends zzm {
    zzr() {
    }

    @Override // com.google.android.gms.internal.firebase_messaging.zzm
    public final void zza(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
    }
}
