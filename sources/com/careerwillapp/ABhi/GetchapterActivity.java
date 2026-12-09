package com.careerwillapp.ABhi;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.os.Vibrator;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.tabs.TabLayout;
import com.google.firebase.FirebaseApp;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.HashMap;
import qgrapx.C0125;
import qgrapx.C0129;
import qgrapx.C0343;
import qgrapx.ViewOnClickListenerC0297;

/* JADX INFO: loaded from: classes6.dex */
public class GetchapterActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: ۥۥ, reason: contains not printable characters */
    private Vibrator f107;

    /* JADX INFO: renamed from: ۦۗۤ, reason: contains not printable characters */
    private LinearLayout f108;

    /* JADX INFO: renamed from: ۦۘۤ, reason: contains not printable characters */
    private SharedPreferences f109;

    /* JADX INFO: renamed from: ۦۙ۟, reason: contains not printable characters */
    private Toolbar f112;

    /* JADX INFO: renamed from: ۦۙ۠, reason: contains not printable characters */
    private AppBarLayout f113;

    /* JADX INFO: renamed from: ۦۚۗ, reason: contains not printable characters */
    private SharedPreferences f114;

    /* JADX INFO: renamed from: ۦۤۦ, reason: contains not printable characters */
    private ViewPager f118;

    /* JADX INFO: renamed from: ۦۤۧ, reason: contains not printable characters */
    private TabLayout f119;

    /* JADX INFO: renamed from: ۦۤۨ, reason: contains not printable characters */
    private LinearLayout f120;

    /* JADX INFO: renamed from: ۦۤ۬, reason: contains not printable characters */
    private C0125 f121;

    /* JADX INFO: renamed from: ۦۧۥ, reason: contains not printable characters */
    private CoordinatorLayout f122;

    /* JADX INFO: renamed from: ۦۚۤ, reason: contains not printable characters */
    private HashMap<String, Object> f116 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۙۖ, reason: contains not printable characters */
    private HashMap<String, Object> f111 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۚ۫, reason: contains not printable characters */
    private ArrayList<HashMap<String, Object>> f117 = new ArrayList<>();

    /* JADX INFO: renamed from: ۦۚۘ, reason: contains not printable characters */
    private Intent f115 = new Intent();

    /* JADX INFO: renamed from: ۦۘۦ, reason: contains not printable characters */
    private Intent f110 = new Intent();

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.getchapter);
        m410(bundle);
        FirebaseApp.initializeApp(this);
        m409();
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m410(Bundle bundle) {
        this.f113 = (AppBarLayout) findViewById(R.id._app_bar);
        this.f122 = (CoordinatorLayout) findViewById(R.id._coordinator);
        Toolbar toolbar = (Toolbar) findViewById(R.id._toolbar);
        this.f112 = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        this.f112.setNavigationOnClickListener(new ViewOnClickListenerC0297(this));
        this.f120 = (LinearLayout) findViewById(R.id.linear3);
        this.f108 = (LinearLayout) findViewById(R.id.linear2);
        this.f118 = (ViewPager) findViewById(R.id.viewpager1);
        this.f119 = (TabLayout) findViewById(R.id.tablayout1);
        this.f121 = new C0125(this, getApplicationContext(), getSupportFragmentManager());
        this.f109 = getSharedPreferences(C0343.m2530("NA=="), 0);
        this.f114 = getSharedPreferences(C0343.m2530("MTUyTA=="), 0);
        this.f107 = (Vibrator) getSystemService(C0343.m2530("Iz0kX1khOzQ="));
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m409() {
        HashMap<String, Object> map = (HashMap) new Gson().fromJson(this.f114.getString(C0343.m2530("NjwnXUwwJhZfXSM9KVhLETUyTA=="), ""), new C0129(this).getType());
        this.f116 = map;
        setTitle(map.get(C0343.m2530("OzUrSA==")).toString());
        this.f121.m2278(4);
        this.f118.setAdapter(this.f121);
        this.f119.setupWithViewPager(this.f118);
        this.f119.setTabTextColors(-1, getResources().getColor(R.color.primaryLightColor));
        this.f119.setTabRippleColor(new ColorStateList(new int[][]{new int[]{android.R.attr.state_pressed}}, new int[]{-1}));
        this.f119.setSelectedTabIndicatorColor(getResources().getColor(R.color.primaryLightColor));
        this.f119.setSelectedTabIndicatorHeight(10);
    }
}
