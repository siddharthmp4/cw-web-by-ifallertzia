package qgrapx;

import com.careerwillapp.ABhi.ExpiredActivity;

/* JADX INFO: renamed from: qgrapx.ۦۜۧ, reason: contains not printable characters */
/* JADX INFO: compiled from: MainActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class RunnableC0162 implements Runnable {

    /* JADX INFO: renamed from: ۦ۫ۚ, reason: contains not printable characters */
    final /* synthetic */ C0161 f740;

    RunnableC0162(C0161 c0161) {
        this.f740 = c0161;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f740.f739.f211 || this.f740.f739.isFinishing()) {
            return;
        }
        this.f740.f739.f195.setClass(this.f740.f739.getApplicationContext(), ExpiredActivity.class);
        this.f740.f739.f195.setFlags(67108864);
        this.f740.f739.startActivity(this.f740.f739.f195);
        this.f740.f739.f211 = true;
        this.f740.f739.finish();
    }
}
