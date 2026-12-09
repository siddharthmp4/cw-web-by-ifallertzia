package qgrapx;

import android.os.Handler;
import android.os.Looper;
import java.util.TimerTask;

/* JADX INFO: renamed from: qgrapx.ۦ۠ۖ, reason: contains not printable characters */
/* JADX INFO: compiled from: MybatchFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class C0184 extends TimerTask {

    /* JADX INFO: renamed from: ۦۖ, reason: contains not printable characters */
    final /* synthetic */ C0167 f818;

    C0184(C0167 c0167) {
        this.f818 = c0167;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        new Handler(Looper.getMainLooper()).post(new RunnableC0035(this));
    }
}
