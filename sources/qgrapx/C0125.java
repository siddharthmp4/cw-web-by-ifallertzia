package qgrapx;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.careerwillapp.ABhi.GetchapterActivity;

/* JADX INFO: renamed from: qgrapx.ۦۚۦ, reason: contains not printable characters */
/* JADX INFO: compiled from: GetchapterActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0125 extends FragmentStatePagerAdapter {

    /* JADX INFO: renamed from: ۦۤ۟, reason: contains not printable characters */
    int f672;

    /* JADX INFO: renamed from: ۦۤۡ, reason: contains not printable characters */
    Context f673;

    /* JADX INFO: renamed from: ۦۤۤ, reason: contains not printable characters */
    final /* synthetic */ GetchapterActivity f674;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0125(GetchapterActivity getchapterActivity, Context context, FragmentManager fragmentManager) {
        super(fragmentManager);
        this.f674 = getchapterActivity;
        this.f673 = context;
    }

    /* JADX INFO: renamed from: ۦۖ۫, reason: contains not printable characters */
    public void m2278(int i) {
        this.f672 = i;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.f672;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public CharSequence getPageTitle(int i) {
        if (i == 0) {
            return C0343.m2530("GREFeW0HERU=");
        }
        if (i == 1) {
            return C0343.m2530("GxsSaGs=");
        }
        if (i == 2) {
            return C0343.m2530("BRoB");
        }
        if (i == 3) {
            return C0343.m2530("EQQWDWgREjU=");
        }
        return "";
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public Fragment getItem(int i) {
        if (i == 0) {
            return new C0317();
        }
        if (i == 1) {
            return new C0335();
        }
        if (i == 2) {
            return new C0061();
        }
        if (i == 3) {
            return new C0087();
        }
        return new Fragment();
    }
}
