package qgrapx;

import java.util.TimerTask;

/* JADX INFO: renamed from: qgrapx.ۦۖۙ, reason: contains not printable characters */
/* JADX INFO: compiled from: AuthVerifyActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class C0043 extends TimerTask {

    /* JADX INFO: renamed from: ۦۙۧ, reason: contains not printable characters */
    final /* synthetic */ C0045 f483;

    C0043(C0045 c0045) {
        this.f483 = c0045;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        this.f483.f485.runOnUiThread(new RunnableC0047(this));
    }
}
