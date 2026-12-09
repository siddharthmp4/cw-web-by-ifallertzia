package qgrapx;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: renamed from: qgrapx.ۦ۟ۖ, reason: contains not printable characters */
/* JADX INFO: compiled from: MybatchFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class C0166 implements ViewPager.OnPageChangeListener {

    /* JADX INFO: renamed from: ۦۘ, reason: contains not printable characters */
    final /* synthetic */ C0167 f744;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
    }

    C0166(C0167 c0167) {
        this.f744 = c0167;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        double d = i;
        this.f744.f781 = d;
        RecyclerView recyclerView = this.f744.f751;
        C0167 c0167 = this.f744;
        recyclerView.setAdapter(new C0175(c0167, c0167.f748));
        this.f744.f751.smoothScrollToPosition(i);
        this.f744.f752 = d;
    }
}
