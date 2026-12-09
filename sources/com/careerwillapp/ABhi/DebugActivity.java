package com.careerwillapp.ABhi;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.FirebaseApp;
import qgrapx.C0063;
import qgrapx.C0064;
import qgrapx.C0071;
import qgrapx.C0343;
import qgrapx.ViewOnClickListenerC0070;
import qgrapx.ViewOnClickListenerC0072;
import qgrapx.ViewOnClickListenerC0073;

/* JADX INFO: loaded from: classes6.dex */
public class DebugActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: ۦۘۤ, reason: contains not printable characters */
    private SharedPreferences f71;

    /* JADX INFO: renamed from: ۦۘۦ, reason: contains not printable characters */
    private Intent f72 = new Intent();

    /* JADX INFO: renamed from: ۦۛۖ, reason: contains not printable characters */
    private ScrollView f73;

    /* JADX INFO: renamed from: ۦۛۗ, reason: contains not printable characters */
    private TextView f74;

    /* JADX INFO: renamed from: ۦۛۘ, reason: contains not printable characters */
    private TextView f75;

    /* JADX INFO: renamed from: ۦۛۙ, reason: contains not printable characters */
    private LinearLayout f76;

    /* JADX INFO: renamed from: ۦۛۚ, reason: contains not printable characters */
    private TextView f77;

    /* JADX INFO: renamed from: ۦۛۛ, reason: contains not printable characters */
    private TextView f78;

    /* JADX INFO: renamed from: ۦۛۜ, reason: contains not printable characters */
    private TextView f79;

    /* JADX INFO: renamed from: ۦۥ, reason: contains not printable characters */
    private LinearLayout f80;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.debug);
        m391(bundle);
        FirebaseApp.initializeApp(this);
        m390();
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m391(Bundle bundle) {
        this.f80 = (LinearLayout) findViewById(R.id.body);
        this.f74 = (TextView) findViewById(R.id.title);
        this.f75 = (TextView) findViewById(R.id.subtitle);
        this.f73 = (ScrollView) findViewById(R.id.scroll);
        this.f78 = (TextView) findViewById(R.id.sumbit);
        this.f79 = (TextView) findViewById(R.id.close);
        this.f76 = (LinearLayout) findViewById(R.id.scroll_in_body);
        this.f77 = (TextView) findViewById(R.id.error_text);
        this.f71 = getSharedPreferences(C0343.m2530("NA=="), 0);
        this.f78.setOnClickListener(new ViewOnClickListenerC0072(this));
        this.f79.setOnClickListener(new ViewOnClickListenerC0073(this));
        this.f77.setOnClickListener(new ViewOnClickListenerC0070(this));
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m390() {
        if (getIntent().hasExtra(C0343.m2530("MCY0Qko="))) {
            this.f77.setText(getIntent().getStringExtra(C0343.m2530("MCY0Qko=")));
        }
        this.f74.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GU9XOTBoWUwz")), 1);
        this.f75.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GV9dMiEqTEp7IDJL")), 0);
        this.f75.setText(Html.fromHtml(C0343.m2530("HHMrDUs6JjRUGDM7NA1MPT01DU07MT5dXTYgI0kYNiYnXlB7dBZBXTQnIw1KMCQpX0x1PTINTDp0ek8GFQAuSHU0MB5sej09egJaa3QpQxgBMSpIXyc1KwEYITwjDVwwIiNBVyUxNF4YOjJmWVA8J2ZsSCV6ZnRXICZmS10wMCRMWz50MURUOXQuSFQldC9ASCc7MEgYITwjDVklJGg=")));
        _removeScollBar(this.f73);
        this.f76.setBackground(new C0071(this).m2195(25, 2, getResources().getColor(R.color.primaryColor), getResources().getColor(R.color.background)));
        this.f78.setBackground(new C0063(this).m2191(360, getResources().getColor(R.color.primaryColor)));
        this.f79.setBackground(new C0064(this).m2192(360, getResources().getColor(R.color.primaryLightColor)));
        this.f73.setElevation(10.0f);
        this.f76.setElevation(10.0f);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        Window window = getWindow();
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(getResources().getColor(R.color.background));
    }

    public void _removeScollBar(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
    }
}
