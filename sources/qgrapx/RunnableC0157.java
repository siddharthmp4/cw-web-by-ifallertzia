package qgrapx;

import com.careerwillapp.ABhi.ExpiredActivity;

/* JADX INFO: renamed from: qgrapx.ۦۜۡ, reason: contains not printable characters */
/* JADX INFO: compiled from: MainActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class RunnableC0157 implements Runnable {

    /* JADX INFO: renamed from: ۦۤۦۥ, reason: contains not printable characters */
    final /* synthetic */ C0156 f735;

    RunnableC0157(C0156 c0156) {
        this.f735 = c0156;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f735.f734.f211 || this.f735.f734.isFinishing()) {
            return;
        }
        this.f735.f734.f195.setClass(this.f735.f734.getApplicationContext(), ExpiredActivity.class);
        this.f735.f734.f195.setFlags(67108864);
        this.f735.f734.startActivity(this.f735.f734.f195);
        this.f735.f734.f211 = true;
        this.f735.f734.finish();
    }
}
