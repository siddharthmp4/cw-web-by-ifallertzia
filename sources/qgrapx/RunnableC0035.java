package qgrapx;

/* JADX INFO: renamed from: qgrapx.ۥۡۧۥ, reason: contains not printable characters */
/* JADX INFO: compiled from: MybatchFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class RunnableC0035 implements Runnable {

    /* JADX INFO: renamed from: ۥۨ, reason: contains not printable characters */
    final /* synthetic */ C0184 f469;

    RunnableC0035(C0184 c0184) {
        this.f469 = c0184;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!this.f469.f818.isAdded() || this.f469.f818.f779 == null || this.f469.f818.f748 == null || this.f469.f818.f748.isEmpty()) {
            return;
        }
        this.f469.f818.f779.setCurrentItem((int) this.f469.f818.f752);
        this.f469.f818.f752 += 1.0d;
        if (this.f469.f818.f752 == this.f469.f818.f748.size()) {
            this.f469.f818.f752 = 0.0d;
        }
    }
}
