package qgrapx;

import com.careerwillapp.ABhi.HomeActivity;

/* JADX INFO: renamed from: qgrapx.ۦۛۙ, reason: contains not printable characters */
/* JADX INFO: compiled from: MainActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class RunnableC0133 implements Runnable {

    /* JADX INFO: renamed from: ۦ۫ۘ, reason: contains not printable characters */
    final /* synthetic */ C0136 f681;

    RunnableC0133(C0136 c0136) {
        this.f681 = c0136;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f681.f684.f211 || this.f681.f684.isFinishing()) {
            return;
        }
        this.f681.f684.f215.setClass(this.f681.f684.getApplicationContext(), HomeActivity.class);
        this.f681.f684.f215.setFlags(67108864);
        this.f681.f684.startActivity(this.f681.f684.f215);
        this.f681.f684.f211 = true;
        this.f681.f684.finish();
    }
}
