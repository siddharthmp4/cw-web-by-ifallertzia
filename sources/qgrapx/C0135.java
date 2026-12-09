package qgrapx;

import android.content.Intent;
import android.os.Process;
import android.util.Log;
import com.careerwillapp.ABhi.DebugActivity;
import com.careerwillapp.ABhi.MadxABhiApp;

/* JADX INFO: renamed from: qgrapx.ۦۛۛ, reason: contains not printable characters */
/* JADX INFO: compiled from: MadxABhiApp.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0135 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: ۦۨۢ, reason: contains not printable characters */
    final /* synthetic */ MadxABhiApp f683;

    public C0135(MadxABhiApp madxABhiApp) {
        this.f683 = madxABhiApp;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        Intent intent = new Intent(this.f683.getApplicationContext(), (Class<?>) DebugActivity.class);
        intent.setFlags(268468224);
        intent.putExtra(C0343.m2530("MCY0Qko="), Log.getStackTraceString(th));
        this.f683.startActivity(intent);
        C0320.m2497(Log.getStackTraceString(th));
        Process.killProcess(Process.myPid());
        System.exit(1);
    }
}
