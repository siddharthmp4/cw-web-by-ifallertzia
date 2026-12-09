package qgrapx;

import android.content.Context;
import androidx.appcompat.app.AppCompatDelegate;

/* JADX INFO: renamed from: qgrapx.ۦۧۢ, reason: contains not printable characters */
/* JADX INFO: compiled from: ThemeUtils.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0313 {

    /* JADX INFO: renamed from: ۥۧۢۥ, reason: contains not printable characters */
    private static final String f1033 = C0343.m2530("NCQ2ckgnMSBe");

    /* JADX INFO: renamed from: ۥۖ۠ۥ, reason: contains not printable characters */
    private static final String f1032 = C0343.m2530("ITwjQF0KOSlJXQ==");

    /* JADX INFO: renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m2469(Context context) {
        AppCompatDelegate.setDefaultNightMode(context.getSharedPreferences(f1033, 0).getInt(f1032, -1));
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public static void m2468(Context context, int i) {
        context.getSharedPreferences(f1033, 0).edit().putInt(f1032, i).apply();
        AppCompatDelegate.setDefaultNightMode(i);
    }

    /* JADX INFO: renamed from: ۦۖ۬, reason: contains not printable characters */
    public static int m2470(Context context) {
        return context.getSharedPreferences(f1033, 0).getInt(f1032, -1);
    }
}
