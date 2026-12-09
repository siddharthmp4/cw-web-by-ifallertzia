package qgrapx;

import com.careerwillapp.ABhi.SigninActivity;

/* JADX INFO: renamed from: qgrapx.ۥۗۥ, reason: contains not printable characters */
/* JADX INFO: compiled from: MainActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class RunnableC0027 implements Runnable {

    /* JADX INFO: renamed from: ۦ۫ۛ, reason: contains not printable characters */
    final /* synthetic */ C0136 f457;

    RunnableC0027(C0136 c0136) {
        this.f457 = c0136;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f457.f684.f211 || this.f457.f684.isFinishing()) {
            return;
        }
        this.f457.f684.f195.setClass(this.f457.f684.getApplicationContext(), SigninActivity.class);
        this.f457.f684.f195.setFlags(67108864);
        this.f457.f684.startActivity(this.f457.f684.f195);
        this.f457.f684.f211 = true;
        this.f457.f684.finish();
    }
}
