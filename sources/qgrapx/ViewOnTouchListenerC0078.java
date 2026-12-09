package qgrapx;

import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import android.view.View;
import com.careerwillapp.ABhi.ExpiredActivity;

/* JADX INFO: renamed from: qgrapx.ۦۘۘ, reason: contains not printable characters */
/* JADX INFO: compiled from: ExpiredActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnTouchListenerC0078 implements View.OnTouchListener {

    /* JADX INFO: renamed from: ۦ۠۟, reason: contains not printable characters */
    private final /* synthetic */ View f556;

    /* JADX INFO: renamed from: ۦ۠ۡ, reason: contains not printable characters */
    final /* synthetic */ ExpiredActivity f557;

    public ViewOnTouchListenerC0078(ExpiredActivity expiredActivity, View view) {
        this.f557 = expiredActivity;
        this.f556 = view;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            ObjectAnimator objectAnimator = new ObjectAnimator();
            objectAnimator.setTarget(this.f556);
            objectAnimator.setPropertyName(C0343.m2530("JjcnQV0N"));
            objectAnimator.setFloatValues(0.9f);
            objectAnimator.setDuration(100L);
            objectAnimator.start();
            ObjectAnimator objectAnimator2 = new ObjectAnimator();
            objectAnimator2.setTarget(this.f556);
            objectAnimator2.setPropertyName(C0343.m2530("JjcnQV0M"));
            objectAnimator2.setFloatValues(0.9f);
            objectAnimator2.setDuration(100L);
            objectAnimator2.start();
        } else if (action == 1) {
            ObjectAnimator objectAnimator3 = new ObjectAnimator();
            objectAnimator3.setTarget(this.f556);
            objectAnimator3.setPropertyName(C0343.m2530("JjcnQV0N"));
            objectAnimator3.setFloatValues(1.0f);
            objectAnimator3.setDuration(100L);
            objectAnimator3.start();
            ObjectAnimator objectAnimator4 = new ObjectAnimator();
            objectAnimator4.setTarget(this.f556);
            objectAnimator4.setPropertyName(C0343.m2530("JjcnQV0M"));
            objectAnimator4.setFloatValues(1.0f);
            objectAnimator4.setDuration(100L);
            objectAnimator4.start();
        }
        return false;
    }
}
