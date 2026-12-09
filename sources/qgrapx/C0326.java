package qgrapx;

import java.util.TimerTask;

/* JADX INFO: renamed from: qgrapx.ۦۨۛ, reason: contains not printable characters */
/* JADX INFO: compiled from: SigninActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class C0326 extends TimerTask {

    /* JADX INFO: renamed from: ۥۖۦۥ, reason: contains not printable characters */
    final /* synthetic */ C0327 f1079;

    C0326(C0327 c0327) {
        this.f1079 = c0327;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        this.f1079.f1080.runOnUiThread(new RunnableC0329(this));
    }
}
