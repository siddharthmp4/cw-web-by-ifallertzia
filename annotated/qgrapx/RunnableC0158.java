package qgrapx;

/* JADX INFO: renamed from: qgrapx.ۦۜۢ, reason: contains not printable characters */
/* JADX INFO: compiled from: MainActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class RunnableC0158 implements Runnable {

    /* JADX INFO: renamed from: ۦ۬ۢ, reason: contains not printable characters */
    final /* synthetic */ C0160 f736;

    RunnableC0158(C0160 c0160) {
        this.f736 = c0160;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f736.f738.f211 || this.f736.f738.isFinishing()) {
            return;
        }
        this.f736.f738.f216.m2429("GET", "https://abhiguru143.github.io/asmultiverse/app.json", "mainHostAPI", this.f736.f738.f214);
    }
}
