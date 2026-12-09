package qgrapx;

import android.graphics.drawable.GradientDrawable;

/* JADX INFO: renamed from: qgrapx.ۦۡۗ, reason: contains not printable characters */
/* JADX INFO: compiled from: MyfavouriteFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class C0203 extends GradientDrawable {

    /* JADX INFO: renamed from: ۥۡۥ, reason: contains not printable characters */
    final /* synthetic */ C0205 f854;

    C0203(C0205 c0205) {
        this.f854 = c0205;
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public GradientDrawable m2391(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        setShape(0);
        setStroke(i5, i6);
        setColor(i7);
        float f = i;
        float f2 = i2;
        float f3 = i4;
        float f4 = i3;
        setCornerRadii(new float[]{f, f, f2, f2, f3, f3, f4, f4});
        return this;
    }
}
