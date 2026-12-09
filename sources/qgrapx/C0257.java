package qgrapx;

import android.view.View;
import androidx.media3.ui.PlayerView;

/* JADX INFO: renamed from: qgrapx.ۦۤۧۥ, reason: contains not printable characters */
/* JADX INFO: compiled from: Media3Helper.java */
/* JADX INFO: loaded from: classes9.dex */
class C0257 implements PlayerView.FullscreenButtonClickListener {

    /* JADX INFO: renamed from: ۥۢۦۥ, reason: contains not printable characters */
    final /* synthetic */ C0150 f962;

    C0257(C0150 c0150) {
        this.f962 = c0150;
    }

    @Override // androidx.media3.ui.PlayerView.FullscreenButtonClickListener
    public void onFullscreenButtonClick(final boolean z) {
        C0025.m2156(new Runnable() { // from class: qgrapx.ۦۤۧۥ$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2442(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ۦۖ۬, reason: contains not printable characters */
    public /* synthetic */ void m2442(boolean z) {
        if (z) {
            C0150 c0150 = this.f962;
            c0150.m2321((View) c0150.f713);
        } else {
            this.f962.m2328();
        }
    }
}
