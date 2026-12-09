package qgrapx;

import com.careerwillapp.ABhi.SigninActivity;

/* JADX INFO: renamed from: qgrapx.ۦۜۨ, reason: contains not printable characters */
/* JADX INFO: compiled from: MainActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class RunnableC0163 implements Runnable {

    /* JADX INFO: renamed from: ۦ۫ۜ, reason: contains not printable characters */
    final /* synthetic */ C0136 f741;

    RunnableC0163(C0136 c0136) {
        this.f741 = c0136;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f741.f684.f211 || this.f741.f684.isFinishing()) {
            return;
        }
        this.f741.f684.f195.setClass(this.f741.f684.getApplicationContext(), SigninActivity.class);
        this.f741.f684.f195.setFlags(67108864);
        this.f741.f684.startActivity(this.f741.f684.f195);
        this.f741.f684.f211 = true;
        this.f741.f684.finish();
    }
}
