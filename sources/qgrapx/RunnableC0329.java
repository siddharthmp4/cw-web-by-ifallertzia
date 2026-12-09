package qgrapx;

import com.careerwillapp.ABhi.HomeActivity;

/* JADX INFO: renamed from: qgrapx.ۦۨ۠, reason: contains not printable characters */
/* JADX INFO: compiled from: SigninActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class RunnableC0329 implements Runnable {

    /* JADX INFO: renamed from: ۥۧۧۥ, reason: contains not printable characters */
    final /* synthetic */ C0326 f1082;

    RunnableC0329(C0326 c0326) {
        this.f1082 = c0326;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f1082.f1079.f1080.f422.setClass(this.f1082.f1079.f1080.getApplicationContext(), HomeActivity.class);
        this.f1082.f1079.f1080.f422.setFlags(67108864);
        this.f1082.f1079.f1080.startActivity(this.f1082.f1079.f1080.f422);
        this.f1082.f1079.f1080.f419.cancel();
        this.f1082.f1079.f1080.finish();
    }
}
