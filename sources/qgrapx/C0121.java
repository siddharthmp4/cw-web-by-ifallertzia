package qgrapx;

import android.view.MenuItem;
import com.careerwillapp.ABhi.HomeActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

/* JADX INFO: renamed from: qgrapx.ۦۚۡ, reason: contains not printable characters */
/* JADX INFO: compiled from: HomeActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0121 implements BottomNavigationView.OnNavigationItemSelectedListener {

    /* JADX INFO: renamed from: ۦۧۚ, reason: contains not printable characters */
    final /* synthetic */ HomeActivity f668;

    public C0121(HomeActivity homeActivity) {
        this.f668 = homeActivity;
    }

    @Override // com.google.android.material.navigation.NavigationBarView.OnItemSelectedListener
    public boolean onNavigationItemSelected(MenuItem menuItem) {
        this.f668.f133.setCurrentItem(menuItem.getItemId());
        return true;
    }
}
