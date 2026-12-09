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
        throw new IllegalStateException(C0343.m2530("GTshSl0ndCdBSjA1IlQYJyEoQ1E7Mw=="));
    }

    /* JADX INFO: renamed from: ۦۖۙ, reason: contains not printable characters */
    public static void m2497(String str) {
        Context context = MadxABhiApp.f188;
        Intent intent = new Intent();
        intent.setAction(C0343.m2530("NjsrA0s+MTJOUCI1NEgWJzErQlx7FQV5cRoaGWN9AgsCaHoAExlhdxI="));
        intent.putExtra(C0343.m2530("OTsh"), str);
        intent.putExtra(C0343.m2530("JTUlRlkyMQhMVTA="), context.getPackageName());
        context.sendBroadcast(intent);
    }
}
