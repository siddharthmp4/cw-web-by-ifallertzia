package com.careerwillapp.ABhi;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import qgrapx.C0135;
import qgrapx.C0313;
import qgrapx.C0320;

/* JADX INFO: loaded from: classes6.dex */
public class MadxABhiApp extends Application {

    /* JADX INFO: renamed from: ۦۨۤ, reason: contains not printable characters */
    public static volatile Handler f187;

    /* JADX INFO: renamed from: ۦۨ۫, reason: contains not printable characters */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile Context f188;

    /* JADX INFO: renamed from: ۦۨ۬, reason: contains not printable characters */
    private static MadxABhiApp f189;

    @Override // android.app.Application
    public void onCreate() {
        f189 = this;
        C0313.m2469(this);
        try {
            f188 = getApplicationContext();
        } catch (Throwable unused) {
        }
        Thread.setDefaultUncaughtExceptionHandler(new C0135(this));
        C0320.m2499();
        super.onCreate();
        if (f188 == null) {
            f188 = getApplicationContext();
        }
        f187 = new Handler(f188.getMainLooper());
    }
}
