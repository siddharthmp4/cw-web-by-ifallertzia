package com.careerwillapp.ABhi;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.FirebaseApp;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.HashMap;
import qgrapx.C0230;
import qgrapx.C0265;
import qgrapx.C0270;
import qgrapx.C0271;
import qgrapx.C0272;
import qgrapx.C0273;
import qgrapx.C0343;
import qgrapx.InterfaceC0228;
import qgrapx.ViewOnClickListenerC0037;
import qgrapx.ViewOnClickListenerC0242;
import qgrapx.ViewOnClickListenerC0243;

/* JADX INFO: loaded from: classes6.dex */
public class SearchActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: ۥۤۙۥ, reason: contains not printable characters */
    private ListView f296;

    /* JADX INFO: renamed from: ۥۤۛۥ, reason: contains not printable characters */
    private ImageView f298;

    /* JADX INFO: renamed from: ۥۤۜۥ, reason: contains not printable characters */
    private LinearLayout f299;

    /* JADX INFO: renamed from: ۦۖۛۥ, reason: contains not printable characters */
    private LinearLayout f300;

    /* JADX INFO: renamed from: ۦۖ۠ۥ, reason: contains not printable characters */
    private C0230 f301;

    /* JADX INFO: renamed from: ۦۗۜ, reason: contains not printable characters */
    private TextView f302;

    /* JADX INFO: renamed from: ۦۘۤ, reason: contains not printable characters */
    private SharedPreferences f303;

    /* JADX INFO: renamed from: ۦۚۗ, reason: contains not printable characters */
    private SharedPreferences f307;

    /* JADX INFO: renamed from: ۦۚۡ, reason: contains not printable characters */
    private LinearLayout f308;

    /* JADX INFO: renamed from: ۦۚۢ, reason: contains not printable characters */
    private LinearLayout f309;

    /* JADX INFO: renamed from: ۦۤۖ, reason: contains not printable characters */
    private SharedPreferences f315;

    /* JADX INFO: renamed from: ۦۥ, reason: contains not printable characters */
    private LinearLayout f316;

    /* JADX INFO: renamed from: ۦۥۥ, reason: contains not printable characters */
    private ImageView f317;

    /* JADX INFO: renamed from: ۦۥۧ, reason: contains not printable characters */
    private ImageView f318;

    /* JADX INFO: renamed from: ۦۧۜۥ, reason: contains not printable characters */
    private LinearLayout f319;

    /* JADX INFO: renamed from: ۦۧ۟ۥ, reason: contains not printable characters */
    private EditText f320;

    /* JADX INFO: renamed from: ۦۧۡۥ, reason: contains not printable characters */
    private InterfaceC0228 f321;

    /* JADX INFO: renamed from: ۦۙۚ, reason: contains not printable characters */
    private double f306 = 0.0d;

    /* JADX INFO: renamed from: ۥۤۚۥ, reason: contains not printable characters */
    private double f297 = 0.0d;

    /* JADX INFO: renamed from: ۦۙۖ, reason: contains not printable characters */
    private HashMap<String, Object> f305 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۚۧ, reason: contains not printable characters */
    private HashMap<String, Object> f310 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۢ۟, reason: contains not printable characters */
    private HashMap<String, Object> f312 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۚ۫, reason: contains not printable characters */
    private ArrayList<HashMap<String, Object>> f311 = new ArrayList<>();

    /* JADX INFO: renamed from: ۦۢ۠, reason: contains not printable characters */
    private ArrayList<HashMap<String, Object>> f313 = new ArrayList<>();

    /* JADX INFO: renamed from: ۦۢۢ, reason: contains not printable characters */
    private ArrayList<HashMap<String, Object>> f314 = new ArrayList<>();

    /* JADX INFO: renamed from: ۦۘۦ, reason: contains not printable characters */
    private Intent f304 = new Intent();

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.search);
        m496(bundle);
        FirebaseApp.initializeApp(this);
        m495();
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m496(Bundle bundle) {
        this.f316 = (LinearLayout) findViewById(R.id.body);
        this.f300 = (LinearLayout) findViewById(R.id.searchBody);
        this.f308 = (LinearLayout) findViewById(R.id.linear58);
        this.f296 = (ListView) findViewById(R.id.SuggestList);
        this.f309 = (LinearLayout) findViewById(R.id.emptyLinear);
        this.f317 = (ImageView) findViewById(R.id.imageview2);
        this.f319 = (LinearLayout) findViewById(R.id.searchBox);
        this.f299 = (LinearLayout) findViewById(R.id.close_linear);
        this.f318 = (ImageView) findViewById(R.id.imageview1);
        this.f320 = (EditText) findViewById(R.id.SuggestText);
        this.f298 = (ImageView) findViewById(R.id.imageview3);
        this.f302 = (TextView) findViewById(R.id.textview2);
        this.f301 = new C0230(this);
        this.f303 = getSharedPreferences(C0343.m2530("NA=="), 0);
        this.f307 = getSharedPreferences(C0343.m2530("MTUyTA=="), 0);
        this.f315 = getSharedPreferences(C0343.m2530("MzUw"), 0);
        this.f317.setOnClickListener(new ViewOnClickListenerC0242(this));
        this.f299.setOnClickListener(new ViewOnClickListenerC0243(this));
        this.f318.setOnClickListener(new ViewOnClickListenerC0037(this));
        this.f320.addTextChangedListener(new C0270(this));
        this.f321 = new C0271(this);
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m495() {
        _removeScollBar(this.f296);
        this.f296.setSelector(android.R.color.transparent);
        this.f302.setTextSize(0, getResources().getDimension(R.dimen._16ssp));
        this.f302.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GV9dMiEqTEp7IDJL")), 1);
        this.f320.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GV9dMiEqTEp7IDJL")), 1);
        this.f309.setVisibility(0);
        this.f296.setVisibility(8);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        if (!this.f315.getString(C0343.m2530("JTUvSX40IgpESyECL0hP"), "").equals("")) {
            this.f314 = (ArrayList) new Gson().fromJson(this.f315.getString(C0343.m2530("JTUvSX40IgpESyECL0hP"), ""), new C0272(this).getType());
        }
        Window window = getWindow();
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(getResources().getColor(R.color.background));
        this.f319.setBackground(new C0273(this).m2449(360, 0, getResources().getColor(R.color.primaryColor), getResources().getColor(R.color.linearHighlight)));
        this.f318.setColorFilter(getResources().getColor(R.color.onBackground));
        this.f317.setColorFilter(getResources().getColor(R.color.onBackground));
        this.f298.setColorFilter(getResources().getColor(R.color.onBackground));
        this.f299.setBackground(new C0265(this).m2448(360, 0, getResources().getColor(R.color.primaryColor), getResources().getColor(R.color.linearHighlight)));
    }

    public void _removeScollBar(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
    }
}
