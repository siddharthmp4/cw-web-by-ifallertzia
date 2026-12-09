package qgrapx;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.careerwillapp.ABhi.HomeActivity;

/* JADX INFO: renamed from: qgrapx.ۦۚۘ, reason: contains not printable characters */
/* JADX INFO: compiled from: HomeActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0114 extends FragmentStatePagerAdapter {

    /* JADX INFO: renamed from: ۦۤ۟, reason: contains not printable characters */
    int f659;

    /* JADX INFO: renamed from: ۦۤۡ, reason: contains not printable characters */
    Context f660;

    /* JADX INFO: renamed from: ۦۧۖ, reason: contains not printable characters */
    final /* synthetic */ HomeActivity f661;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0114(HomeActivity homeActivity, Context context, FragmentManager fragmentManager) {
        super(fragmentManager);
        this.f661 = homeActivity;
        this.f660 = context;
    }

    /* JADX INFO: renamed from: ۦۖ۫, reason: contains not printable characters */
    public void m2277(int i) {
        this.f659 = i;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.f659;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public CharSequence getPageTitle(int i) {
        return "";
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public Fragment getItem(int i) {
        if (i == 0) {
            return new C0167();
        }
        if (i == 1) {
            return new C0101();
        }
        if (i == 2) {
            return new C0208();
        }
        if (i == 3) {
            return new C0174();
        }
        return new Fragment();
    }
}
