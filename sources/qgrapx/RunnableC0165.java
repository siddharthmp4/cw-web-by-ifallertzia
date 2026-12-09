package qgrapx;

import com.careerwillapp.ABhi.ExpiredActivity;

/* JADX INFO: renamed from: qgrapx.ۦۜ۬, reason: contains not printable characters */
/* JADX INFO: compiled from: MainActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class RunnableC0165 implements Runnable {

    /* JADX INFO: renamed from: ۦۤۢۥ, reason: contains not printable characters */
    final /* synthetic */ C0161 f743;

    RunnableC0165(C0161 c0161) {
        this.f743 = c0161;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f743.f739.f211 || this.f743.f739.isFinishing()) {
            return;
        }
        this.f743.f739.f195.setClass(this.f743.f739.getApplicationContext(), ExpiredActivity.class);
        this.f743.f739.f195.setFlags(67108864);
        this.f743.f739.startActivity(this.f743.f739.f195);
        this.f743.f739.f211 = true;
        this.f743.f739.finish();
    }
}
