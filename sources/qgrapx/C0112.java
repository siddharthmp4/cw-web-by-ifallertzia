package qgrapx;

import androidx.viewpager.widget.ViewPager;
import com.careerwillapp.ABhi.HomeActivity;

/* JADX INFO: renamed from: qgrapx.ۦۚۖ, reason: contains not printable characters */
/* JADX INFO: compiled from: HomeActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0112 implements ViewPager.OnPageChangeListener {

    /* JADX INFO: renamed from: ۦۧ۟, reason: contains not printable characters */
    final /* synthetic */ HomeActivity f657;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
    }

    public C0112(HomeActivity homeActivity) {
        this.f657 = homeActivity;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        this.f657.f139.getMenu().findItem(i).setChecked(true);
    }
}
