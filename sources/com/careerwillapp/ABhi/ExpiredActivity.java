package com.careerwillapp.ABhi;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.snackbar.Snackbar;
import com.google.firebase.FirebaseApp;
import qgrapx.C0084;
import qgrapx.C0085;
import qgrapx.C0343;
import qgrapx.ViewOnClickListenerC0081;
import qgrapx.ViewOnClickListenerC0083;
import qgrapx.ViewOnTouchListenerC0078;

/* JADX INFO: loaded from: classes6.dex */
public class ExpiredActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: ۦۗۜ, reason: contains not printable characters */
    private TextView f81;

    /* JADX INFO: renamed from: ۦۗۤ, reason: contains not printable characters */
    private LinearLayout f82;

    /* JADX INFO: renamed from: ۦۘۤ, reason: contains not printable characters */
    private SharedPreferences f83;

    /* JADX INFO: renamed from: ۦۚۨ, reason: contains not printable characters */
    private LinearLayout f84;

    /* JADX INFO: renamed from: ۦ۠ۦ, reason: contains not printable characters */
    private MaterialButton f85;

    /* JADX INFO: renamed from: ۦ۠ۧ, reason: contains not printable characters */
    private Intent f86 = new Intent();

    /* JADX INFO: renamed from: ۦ۠ۨ, reason: contains not printable characters */
    private LottieAnimationView f87;

    /* JADX INFO: renamed from: ۦۨۥ, reason: contains not printable characters */
    private TextView f88;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.expired);
        m396(bundle);
        FirebaseApp.initializeApp(this);
        m395();
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m396(Bundle bundle) {
        this.f84 = (LinearLayout) findViewById(R.id.linear1);
        this.f88 = (TextView) findViewById(R.id.textview1);
        this.f82 = (LinearLayout) findViewById(R.id.linear2);
        this.f87 = (LottieAnimationView) findViewById(R.id.lottie2);
        this.f81 = (TextView) findViewById(R.id.textview2);
        this.f85 = (MaterialButton) findViewById(R.id.materialbutton1);
        this.f83 = getSharedPreferences(C0343.m2530("NA=="), 0);
        this.f85.setOnClickListener(new ViewOnClickListenerC0081(this));
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m395() {
        this.f87.setAnimation(C0343.m2530("NDovQFkhPSlDFj8nKUM="));
        this.f82.setElevation(10.0f);
        this.f82.setBackground(new C0084(this).m2197(35, 3, getResources().getColor(R.color.primaryColor), getResources().getColor(R.color.background)));
        this.f85.setBackground(new C0085(this).m2198(100, getResources().getColor(R.color.primaryColor)));
        this.f88.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUhAISYnT1c5MGhZTDM=")), 1);
        this.f81.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GV9dMiEqTEp7IDJL")), 1);
        this.f85.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 1);
        if (!this.f83.getString(C0343.m2530("ICQiTEwwGSNeSzQzIw=="), "").equals("")) {
            this.f81.setText(this.f83.getString(C0343.m2530("ICQiTEwwGSNeSzQzIw=="), ""));
        }
        this.f88.setText(getString(R.string.app_name).concat(C0343.m2530("dXxm").concat(this.f83.getString(C0343.m2530("NgIjX0s8Oyg="), "").concat(C0343.m2530("dX1m")))));
        _click_animation_1(this.f85);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Snackbar.make(this.f85, C0343.m2530("FjgvTlN1OygNbSUwJ1lddRopWhZ7emcM"), -1).setAction(C0343.m2530("Gh8="), new ViewOnClickListenerC0083(this)).show();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        Window window = getWindow();
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(getResources().getColor(R.color.background));
    }

    public void _click_animation_1(View view) {
        view.setOnTouchListener(new ViewOnTouchListenerC0078(this, view));
    }
}
