package com.careerwillapp.ABhi;

import android.animation.ObjectAnimator;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Vibrator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.firebase.FirebaseApp;
import qgrapx.C0285;
import qgrapx.C0286;
import qgrapx.C0288;
import qgrapx.C0291;
import qgrapx.C0292;
import qgrapx.C0313;
import qgrapx.C0343;
import qgrapx.ViewOnClickListenerC0030;
import qgrapx.ViewOnClickListenerC0245;
import qgrapx.ViewOnClickListenerC0247;
import qgrapx.ViewOnClickListenerC0249;
import qgrapx.ViewOnClickListenerC0251;
import qgrapx.ViewOnClickListenerC0252;
import qgrapx.ViewOnClickListenerC0275;
import qgrapx.ViewOnClickListenerC0277;
import qgrapx.ViewOnClickListenerC0278;
import qgrapx.ViewOnClickListenerC0280;
import qgrapx.ViewOnClickListenerC0281;
import qgrapx.ViewOnClickListenerC0283;
import qgrapx.ViewOnClickListenerC0289;
import qgrapx.ViewOnClickListenerC0308;

/* JADX INFO: loaded from: classes6.dex */
public class SettingsActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: ۥۖۖۥ, reason: contains not printable characters */
    private LinearLayout f322;

    /* JADX INFO: renamed from: ۥۖۗۥ, reason: contains not printable characters */
    private ImageView f323;

    /* JADX INFO: renamed from: ۥۖۘۥ, reason: contains not printable characters */
    private ImageView f324;

    /* JADX INFO: renamed from: ۥۖۙۥ, reason: contains not printable characters */
    private TextView f325;

    /* JADX INFO: renamed from: ۥۚ, reason: contains not printable characters */
    private LinearLayout f328;

    /* JADX INFO: renamed from: ۥۥ, reason: contains not printable characters */
    private Vibrator f329;

    /* JADX INFO: renamed from: ۥۥۛۥ, reason: contains not printable characters */
    private LinearLayout f330;

    /* JADX INFO: renamed from: ۥۥۜۥ, reason: contains not printable characters */
    private LinearLayout f331;

    /* JADX INFO: renamed from: ۥۥ۟ۥ, reason: contains not printable characters */
    private TextView f332;

    /* JADX INFO: renamed from: ۥۥ۠ۥ, reason: contains not printable characters */
    private TextView f333;

    /* JADX INFO: renamed from: ۥۥۡۥ, reason: contains not printable characters */
    private ImageView f334;

    /* JADX INFO: renamed from: ۥۥۢۥ, reason: contains not printable characters */
    private ImageView f335;

    /* JADX INFO: renamed from: ۥۥۤۥ, reason: contains not printable characters */
    private LinearLayout f336;

    /* JADX INFO: renamed from: ۥۥۥۥ, reason: contains not printable characters */
    private TextView f337;

    /* JADX INFO: renamed from: ۥۥۦۥ, reason: contains not printable characters */
    private ImageView f338;

    /* JADX INFO: renamed from: ۥۥۧۥ, reason: contains not printable characters */
    private TextView f339;

    /* JADX INFO: renamed from: ۥۥۨۥ, reason: contains not printable characters */
    private TextView f340;

    /* JADX INFO: renamed from: ۥۥ۫ۥ, reason: contains not printable characters */
    private ImageView f341;

    /* JADX INFO: renamed from: ۥۥ۬ۥ, reason: contains not printable characters */
    private LinearLayout f342;

    /* JADX INFO: renamed from: ۥۦۙۥ, reason: contains not printable characters */
    private ScrollView f343;

    /* JADX INFO: renamed from: ۥۦۛۥ, reason: contains not printable characters */
    private LinearLayout f344;

    /* JADX INFO: renamed from: ۥۦۜۥ, reason: contains not printable characters */
    private LinearLayout f345;

    /* JADX INFO: renamed from: ۥۧۗۥ, reason: contains not printable characters */
    private ImageView f346;

    /* JADX INFO: renamed from: ۥۧۘۥ, reason: contains not printable characters */
    private ImageView f347;

    /* JADX INFO: renamed from: ۥۧۚۥ, reason: contains not printable characters */
    private ImageView f349;

    /* JADX INFO: renamed from: ۦۗۘ, reason: contains not printable characters */
    private TextView f352;

    /* JADX INFO: renamed from: ۦۗۚ, reason: contains not printable characters */
    private TextView f353;

    /* JADX INFO: renamed from: ۦۗۜ, reason: contains not printable characters */
    private TextView f354;

    /* JADX INFO: renamed from: ۦۗ۟ۥ, reason: contains not printable characters */
    private ImageView f355;

    /* JADX INFO: renamed from: ۦۗ۠ۥ, reason: contains not printable characters */
    private LinearLayout f356;

    /* JADX INFO: renamed from: ۦۗۡۥ, reason: contains not printable characters */
    private ImageView f357;

    /* JADX INFO: renamed from: ۦۗۢۥ, reason: contains not printable characters */
    private ImageView f358;

    /* JADX INFO: renamed from: ۦۗۤ, reason: contains not printable characters */
    private LinearLayout f359;

    /* JADX INFO: renamed from: ۦۗۤۥ, reason: contains not printable characters */
    private ImageView f360;

    /* JADX INFO: renamed from: ۦۗۥۥ, reason: contains not printable characters */
    private LinearLayout f361;

    /* JADX INFO: renamed from: ۦۗۦۥ, reason: contains not printable characters */
    private LinearLayout f362;

    /* JADX INFO: renamed from: ۦۗۧۥ, reason: contains not printable characters */
    private ImageView f363;

    /* JADX INFO: renamed from: ۦۗۨۥ, reason: contains not printable characters */
    private ImageView f364;

    /* JADX INFO: renamed from: ۦۗ۫ۥ, reason: contains not printable characters */
    private LinearLayout f365;

    /* JADX INFO: renamed from: ۦۗ۬ۥ, reason: contains not printable characters */
    private ImageView f366;

    /* JADX INFO: renamed from: ۦۘۤ, reason: contains not printable characters */
    private SharedPreferences f367;

    /* JADX INFO: renamed from: ۦۘ۬, reason: contains not printable characters */
    private TextView f369;

    /* JADX INFO: renamed from: ۦۙۘۥ, reason: contains not printable characters */
    private TextView f370;

    /* JADX INFO: renamed from: ۦۙۙۥ, reason: contains not printable characters */
    private LinearLayout f371;

    /* JADX INFO: renamed from: ۦۙۚۥ, reason: contains not printable characters */
    private ImageView f372;

    /* JADX INFO: renamed from: ۦۙۛۥ, reason: contains not printable characters */
    private TextView f373;

    /* JADX INFO: renamed from: ۦۙۜۥ, reason: contains not printable characters */
    private LinearLayout f374;

    /* JADX INFO: renamed from: ۦۙ۟, reason: contains not printable characters */
    private Toolbar f375;

    /* JADX INFO: renamed from: ۦۙ۠, reason: contains not printable characters */
    private AppBarLayout f377;

    /* JADX INFO: renamed from: ۦۚۗ, reason: contains not printable characters */
    private SharedPreferences f379;

    /* JADX INFO: renamed from: ۦۚۨ, reason: contains not printable characters */
    private LinearLayout f381;

    /* JADX INFO: renamed from: ۦۥ, reason: contains not printable characters */
    private LinearLayout f382;

    /* JADX INFO: renamed from: ۦۥۥ, reason: contains not printable characters */
    private ImageView f384;

    /* JADX INFO: renamed from: ۦۧۥ, reason: contains not printable characters */
    private CoordinatorLayout f385;

    /* JADX INFO: renamed from: ۦۨۚ, reason: contains not printable characters */
    private SharedPreferences f386;

    /* JADX INFO: renamed from: ۦۨ۟ۥ, reason: contains not printable characters */
    private LinearLayout f387;

    /* JADX INFO: renamed from: ۦۨ۠ۥ, reason: contains not printable characters */
    private ImageView f388;

    /* JADX INFO: renamed from: ۦۨۡۥ, reason: contains not printable characters */
    private LinearLayout f389;

    /* JADX INFO: renamed from: ۦۨۢۥ, reason: contains not printable characters */
    private ImageView f390;

    /* JADX INFO: renamed from: ۦۨۤۥ, reason: contains not printable characters */
    private TextView f391;

    /* JADX INFO: renamed from: ۦۨۥ, reason: contains not printable characters */
    private TextView f392;

    /* JADX INFO: renamed from: ۦۨۥۥ, reason: contains not printable characters */
    private ImageView f393;

    /* JADX INFO: renamed from: ۦۨۦۥ, reason: contains not printable characters */
    private ImageView f394;

    /* JADX INFO: renamed from: ۦۨۧۥ, reason: contains not printable characters */
    private Button f395;

    /* JADX INFO: renamed from: ۦۨۨۥ, reason: contains not printable characters */
    private LinearLayout f396;

    /* JADX INFO: renamed from: ۦۨ۫ۥ, reason: contains not printable characters */
    private ImageView f397;

    /* JADX INFO: renamed from: ۦۨ۬ۥ, reason: contains not printable characters */
    private ImageView f398;

    /* JADX INFO: renamed from: ۦۚۘ, reason: contains not printable characters */
    private Intent f380 = new Intent();

    /* JADX INFO: renamed from: ۥۧۙۥ, reason: contains not printable characters */
    private Intent f348 = new Intent();

    /* JADX INFO: renamed from: ۦۥۢۥ, reason: contains not printable characters */
    private Intent f383 = new Intent();

    /* JADX INFO: renamed from: ۥۖۛۥ, reason: contains not printable characters */
    private Intent f327 = new Intent();

    /* JADX INFO: renamed from: ۥۧۜۥ, reason: contains not printable characters */
    private Intent f351 = new Intent();

    /* JADX INFO: renamed from: ۦۘۦ, reason: contains not printable characters */
    private Intent f368 = new Intent();

    /* JADX INFO: renamed from: ۥۖۚۥ, reason: contains not printable characters */
    private Intent f326 = new Intent();

    /* JADX INFO: renamed from: ۥۧۛۥ, reason: contains not printable characters */
    private ObjectAnimator f350 = new ObjectAnimator();

    /* JADX INFO: renamed from: ۦۙ۠ۥ, reason: contains not printable characters */
    private Intent f378 = new Intent();

    /* JADX INFO: renamed from: ۦۙ۟ۥ, reason: contains not printable characters */
    private ObjectAnimator f376 = new ObjectAnimator();

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.settings);
        m515(bundle);
        FirebaseApp.initializeApp(this);
        m513();
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m515(Bundle bundle) {
        this.f377 = (AppBarLayout) findViewById(R.id._app_bar);
        this.f385 = (CoordinatorLayout) findViewById(R.id._coordinator);
        Toolbar toolbar = (Toolbar) findViewById(R.id._toolbar);
        this.f375 = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        this.f375.setNavigationOnClickListener(new ViewOnClickListenerC0247(this));
        this.f382 = (LinearLayout) findViewById(R.id.body);
        this.f343 = (ScrollView) findViewById(R.id.scrollLayout);
        this.f345 = (LinearLayout) findViewById(R.id.scrollLayoutBody);
        this.f344 = (LinearLayout) findViewById(R.id.app_settings_stage);
        this.f342 = (LinearLayout) findViewById(R.id.about_settings_stage);
        this.f396 = (LinearLayout) findViewById(R.id.about_settings_stag);
        this.f381 = (LinearLayout) findViewById(R.id.linear1);
        this.f362 = (LinearLayout) findViewById(R.id.tokenLinear);
        this.f336 = (LinearLayout) findViewById(R.id.donateLinear);
        this.f395 = (Button) findViewById(R.id.button1);
        this.f328 = (LinearLayout) findViewById(R.id.linear6);
        this.f361 = (LinearLayout) findViewById(R.id.otherAppLinear);
        this.f394 = (ImageView) findViewById(R.id.tokenImage);
        this.f339 = (TextView) findViewById(R.id.app_settings_stage_advanced_settings_title);
        this.f364 = (ImageView) findViewById(R.id.tokenArrow);
        this.f338 = (ImageView) findViewById(R.id.donateImage);
        this.f392 = (TextView) findViewById(R.id.textview1);
        this.f359 = (LinearLayout) findViewById(R.id.linear2);
        this.f363 = (ImageView) findViewById(R.id.donateArrow);
        this.f337 = (TextView) findViewById(R.id.textview11);
        this.f398 = (ImageView) findViewById(R.id.imageview7);
        this.f340 = (TextView) findViewById(R.id.textview15);
        this.f397 = (ImageView) findViewById(R.id.imageview8);
        this.f341 = (ImageView) findViewById(R.id.otherAppImage);
        this.f354 = (TextView) findViewById(R.id.textview2);
        this.f366 = (ImageView) findViewById(R.id.otherAppAerrow);
        this.f365 = (LinearLayout) findViewById(R.id.discordLinear);
        this.f331 = (LinearLayout) findViewById(R.id.join_tg);
        this.f387 = (LinearLayout) findViewById(R.id.instagramLinear);
        this.f330 = (LinearLayout) findViewById(R.id.whatAppLinear);
        this.f356 = (LinearLayout) findViewById(R.id.streamLinear);
        this.f389 = (LinearLayout) findViewById(R.id.youtubeLinear);
        this.f355 = (ImageView) findViewById(R.id.discordImage);
        this.f369 = (TextView) findViewById(R.id.textview8);
        this.f388 = (ImageView) findViewById(R.id.discordArrow);
        this.f358 = (ImageView) findViewById(R.id.telegramImage);
        this.f333 = (TextView) findViewById(R.id.join_tg_title);
        this.f357 = (ImageView) findViewById(R.id.tArrow);
        this.f390 = (ImageView) findViewById(R.id.instagramImage);
        this.f332 = (TextView) findViewById(R.id.about_settings_stage_contact_title);
        this.f360 = (ImageView) findViewById(R.id.iArrow);
        this.f335 = (ImageView) findViewById(R.id.waImage);
        this.f352 = (TextView) findViewById(R.id.textview7);
        this.f393 = (ImageView) findViewById(R.id.waArrow);
        this.f334 = (ImageView) findViewById(R.id.streamImage);
        this.f391 = (TextView) findViewById(R.id.textview6);
        this.f372 = (ImageView) findViewById(R.id.streamAppAerrow);
        this.f323 = (ImageView) findViewById(R.id.youtubeImage);
        this.f353 = (TextView) findViewById(R.id.textview3);
        this.f347 = (ImageView) findViewById(R.id.yArrow);
        this.f322 = (LinearLayout) findViewById(R.id.text_Linear);
        this.f371 = (LinearLayout) findViewById(R.id.quizLinear);
        this.f346 = (ImageView) findViewById(R.id.text_imageview);
        this.f370 = (TextView) findViewById(R.id.textview9);
        this.f374 = (LinearLayout) findViewById(R.id.hot_linear);
        this.f384 = (ImageView) findViewById(R.id.imageview2);
        this.f325 = (TextView) findViewById(R.id.textview10);
        this.f349 = (ImageView) findViewById(R.id.quizImage);
        this.f373 = (TextView) findViewById(R.id.app_settings_stage_languages_title);
        this.f324 = (ImageView) findViewById(R.id.quizArrow);
        this.f367 = getSharedPreferences(C0343.m2530("NA=="), 0);
        this.f379 = getSharedPreferences(C0343.m2530("MTUyTA=="), 0);
        this.f329 = (Vibrator) getSystemService(C0343.m2530("Iz0kX1khOzQ="));
        this.f386 = getSharedPreferences(C0343.m2530("PT01WVcnLQ=="), 0);
        this.f362.setOnClickListener(new ViewOnClickListenerC0281(this));
        this.f336.setOnClickListener(new ViewOnClickListenerC0283(this));
        this.f395.setOnClickListener(new ViewOnClickListenerC0030(this));
        this.f328.setOnClickListener(new ViewOnClickListenerC0277(this));
        this.f361.setOnClickListener(new ViewOnClickListenerC0275(this));
        this.f365.setOnClickListener(new ViewOnClickListenerC0280(this));
        this.f331.setOnClickListener(new ViewOnClickListenerC0278(this));
        this.f387.setOnClickListener(new ViewOnClickListenerC0308(this));
        this.f330.setOnClickListener(new ViewOnClickListenerC0249(this));
        this.f356.setOnClickListener(new ViewOnClickListenerC0245(this));
        this.f389.setOnClickListener(new ViewOnClickListenerC0252(this));
        this.f322.setOnClickListener(new ViewOnClickListenerC0251(this));
        this.f371.setOnClickListener(new ViewOnClickListenerC0289(this));
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m513() {
        C0313.m2469(this);
        setTitle(C0343.m2530("BjEyWVE7MzU="));
        m527();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    /* JADX INFO: renamed from: ۦۗۤ, reason: contains not printable characters */
    public void m527() {
        this.f382.setBackgroundColor(getResources().getColor(R.color.background));
        this.f344.setBackground(new C0288(this).m2456(25, 2, getResources().getColor(R.color.primaryColor), getResources().getColor(R.color.linearHighlight)));
        this.f342.setBackground(new C0292(this).m2459(25, 2, getResources().getColor(R.color.primaryColor), getResources().getColor(R.color.linearHighlight)));
        this.f396.setBackground(new C0291(this).m2458(25, 2, getResources().getColor(R.color.primaryColor), getResources().getColor(R.color.linearHighlight)));
        this.f394.setColorFilter(getResources().getColor(R.color.textPrimary));
        this.f338.setColorFilter(getResources().getColor(R.color.textPrimary));
        this.f341.setColorFilter(getResources().getColor(R.color.textPrimary));
        this.f358.setColorFilter(getResources().getColor(R.color.textPrimary));
        this.f390.setColorFilter(getResources().getColor(R.color.textPrimary));
        this.f323.setColorFilter(getResources().getColor(R.color.textPrimary));
        this.f335.setColorFilter(getResources().getColor(R.color.textPrimary));
        this.f355.setColorFilter(getResources().getColor(R.color.textPrimary));
        this.f334.setColorFilter(getResources().getColor(R.color.textPrimary));
        this.f349.setColorFilter(getResources().getColor(R.color.textPrimary));
        this.f346.setColorFilter(getResources().getColor(R.color.textPrimary));
        this.f398.setColorFilter(getResources().getColor(R.color.textPrimary));
        this.f374.setBackground(new C0285(this).m2454(360, 2, getResources().getColor(R.color.primaryColor), -5317));
        this.f350.setTarget(this.f374);
        this.f350.setPropertyName(C0343.m2530("JzsyTEw8Oyg="));
        this.f350.setFloatValues(-10.0f, 10.0f);
        this.f350.setRepeatMode(2);
        this.f350.setRepeatCount(-1);
        this.f350.start();
        this.f339.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 0);
        this.f392.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 0);
        this.f354.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 0);
        this.f333.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 0);
        this.f332.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 0);
        this.f353.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 0);
        this.f352.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 0);
        this.f369.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 0);
        this.f391.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 0);
        this.f370.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 0);
        this.f325.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 0);
        this.f373.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 0);
        this.f359.setBackground(new C0286(this).m2455(360, 2, getResources().getColor(R.color.primaryColor), -5317));
        this.f340.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 0);
        this.f376.setTarget(this.f359);
        this.f376.setPropertyName(C0343.m2530("JzsyTEw8Oyg="));
        this.f376.setFloatValues(-10.0f, 10.0f);
        this.f376.setRepeatMode(2);
        this.f376.setRepeatCount(-1);
        this.f376.start();
    }

    /* JADX INFO: renamed from: ۦۗۡ, reason: contains not printable characters */
    public void m526() {
        int iM2470 = C0313.m2470(this);
        String[] strArr = {C0343.m2530("Bi01WV04dAJIXjQhKlk="), C0343.m2530("ETU0Rg=="), C0343.m2530("GT0hRUw=")};
        int i = 1;
        if (iM2470 != 2) {
            i = iM2470 == 1 ? 2 : 0;
        }
        new MaterialAlertDialogBuilder(this).setTitle((CharSequence) C0343.m2530("ATwjQF0=")).setSingleChoiceItems((CharSequence[]) strArr, i, new DialogInterface.OnClickListener() { // from class: com.careerwillapp.ABhi.SettingsActivity$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                this.f$0.m514(dialogInterface, i2);
            }
        }).setNegativeButton((CharSequence) C0343.m2530("FjUoTl05"), (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public /* synthetic */ void m514(DialogInterface dialogInterface, int i) {
        if (i == 0) {
            C0313.m2468(this, -1);
        } else if (i == 1) {
            C0313.m2468(this, 2);
        } else if (i == 2) {
            C0313.m2468(this, 1);
        }
        dialogInterface.dismiss();
        recreate();
    }
}
