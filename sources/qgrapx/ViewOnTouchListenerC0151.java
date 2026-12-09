package qgrapx;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: qgrapx.ۦۜۙ, reason: contains not printable characters */
/* JADX INFO: compiled from: Media3Helper.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnTouchListenerC0151 implements View.OnTouchListener {

    /* JADX INFO: renamed from: ۥۡۘۥ, reason: contains not printable characters */
    final /* synthetic */ C0150 f724;

    /* JADX INFO: renamed from: ۦۤۖۥ, reason: contains not printable characters */
    private long f727 = 0;

    /* JADX INFO: renamed from: ۥۧۥ, reason: contains not printable characters */
    private boolean f725 = false;

    /* JADX INFO: renamed from: ۥ۫ۥ, reason: contains not printable characters */
    private boolean f726 = false;

    /* JADX INFO: renamed from: ۥۡۖۥ, reason: contains not printable characters */
    private final float f723 = 1.0f;

    /* JADX INFO: renamed from: ۦۤۙۥ, reason: contains not printable characters */
    private final float f729 = 2.0f;

    /* JADX INFO: renamed from: ۦۤۘۥ, reason: contains not printable characters */
    private Handler f728 = new Handler(Looper.getMainLooper());

    ViewOnTouchListenerC0151(C0150 c0150) {
        this.f724 = c0150;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int width = view.getWidth();
        float x = motionEvent.getX();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f725 = false;
            this.f726 = false;
            this.f728.postDelayed(new Runnable() { // from class: qgrapx.ۦۜۙ$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m2338();
                }
            }, 500L);
        } else if (action == 1) {
            this.f728.removeCallbacksAndMessages(null);
            if (!this.f725) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.f727 <= 200) {
                    this.f726 = true;
                    double d = x;
                    double d2 = width;
                    if (d < 0.3d * d2) {
                        this.f724.m2310();
                        this.f724.m2292(x, motionEvent.getY(), C0343.m2530("ZGQ1"), true);
                    } else if (d <= d2 * 0.7d) {
                        this.f724.m2307();
                    } else {
                        this.f724.m2311();
                        this.f724.m2292(x, motionEvent.getY(), C0343.m2530("ZGQ1"), false);
                    }
                } else {
                    new Handler().postDelayed(new Runnable() { // from class: qgrapx.ۦۜۙ$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m2339();
                        }
                    }, 200L);
                }
                this.f727 = jCurrentTimeMillis;
            } else {
                this.f724.m2318(1.0f);
                this.f724.f712 = 3;
                return true;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ۦۖۙ, reason: contains not printable characters */
    public /* synthetic */ void m2338() {
        this.f725 = true;
        this.f724.m2318(2.0f);
        this.f724.f712 = 7;
        this.f724.m2333(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ۦۖ۟, reason: contains not printable characters */
    public /* synthetic */ void m2339() {
        if (this.f726) {
            return;
        }
        C0150 c0150 = this.f724;
        c0150.m2333(!c0150.f701);
    }
}
