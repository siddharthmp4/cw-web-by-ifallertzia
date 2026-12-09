package qgrapx;

import android.view.View;

/* JADX INFO: renamed from: qgrapx.ۥۡۤۥ, reason: contains not printable characters */
/* JADX INFO: compiled from: Media3Helper.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0032 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۥۢۧۥ, reason: contains not printable characters */
    final /* synthetic */ C0150 f462;

    /* JADX INFO: renamed from: ۦۦۖۥ, reason: contains not printable characters */
    private int f463 = 0;

    /* JADX INFO: renamed from: ۦۦۙۥ, reason: contains not printable characters */
    private int[] f465 = {0, 3};

    /* JADX INFO: renamed from: ۦۦۘۥ, reason: contains not printable characters */
    private String[] f464 = {C0343.m2530("Ex0S"), C0343.m2530("Ex0KYQ==")};

    ViewOnClickListenerC0032(C0150 c0150) {
        this.f462 = c0150;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f463 = (this.f463 + 1) % this.f465.length;
        C0025.m2156(new Runnable() { // from class: qgrapx.ۥۡۤۥ$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2161();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ۦۖۙ, reason: contains not printable characters */
    public /* synthetic */ void m2161() {
        this.f462.f713.setResizeMode(this.f465[this.f463]);
        C0025.m2158(this.f464[this.f463]);
    }
}
