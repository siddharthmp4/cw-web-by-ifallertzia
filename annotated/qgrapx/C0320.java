package qgrapx;

import android.content.Context;
import android.content.Intent;
import com.careerwillapp.ABhi.MadxABhiApp;

/* JADX INFO: renamed from: qgrapx.ۦۧ۬, reason: contains not printable characters */
/* JADX INFO: compiled from: SketchLogger.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0320 {

    /* JADX INFO: renamed from: ۥۧ۠ۥ, reason: contains not printable characters */
    private static Thread f1072 = new C0314();

    /* JADX INFO: renamed from: ۦۙۡۥ, reason: contains not printable characters */
    private static volatile boolean f1073 = false;

    /* JADX INFO: renamed from: ۦۗۢ, reason: contains not printable characters */
    public static void m2499() {
        if (!f1073) {
            f1072.start();
            return;
        }
        throw new IllegalStateException("Logger already running");
    }

    /* JADX INFO: renamed from: ۦۖۙ, reason: contains not printable characters */
    public static void m2497(String str) {
        Context context = MadxABhiApp.f188;
        Intent intent = new Intent();
        intent.setAction("com.sketchware.remod.ACTION_NEW_DEBUG_LOG");
        intent.putExtra("log", str);
        intent.putExtra("packageName", context.getPackageName());
        context.sendBroadcast(intent);
    }
}
