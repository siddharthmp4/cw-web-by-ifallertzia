package com.careerwillapp.ABhi;

import android.app.ActionBar;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.FirebaseApp;
import qgrapx.C0025;
import qgrapx.C0150;
import qgrapx.C0312;
import qgrapx.C0343;
import qgrapx.ViewOnSystemUiVisibilityChangeListenerC0207;
import qgrapx.ViewOnSystemUiVisibilityChangeListenerC0217;

/* JADX INFO: loaded from: classes6.dex */
public class PlayerActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: ۦۘۤ, reason: contains not printable characters */
    private SharedPreferences f282;

    /* JADX INFO: renamed from: ۦۦۧۥ, reason: contains not printable characters */
    public C0150 f287;

    /* JADX INFO: renamed from: ۦۦۨۥ, reason: contains not printable characters */
    private CustomPlayerView f288;

    /* JADX INFO: renamed from: ۦۧۚۥ, reason: contains not printable characters */
    private String f291 = "";

    /* JADX INFO: renamed from: ۦۦ۬ۥ, reason: contains not printable characters */
    private String f290 = "";

    /* JADX INFO: renamed from: ۦۦ۫ۥ, reason: contains not printable characters */
    private String f289 = "";

    /* JADX INFO: renamed from: ۦ۫ۥ, reason: contains not printable characters */
    private String f292 = "";

    /* JADX INFO: renamed from: ۦ۫ۦ, reason: contains not printable characters */
    private String f293 = "";
    private String O0 = "";

    /* JADX INFO: renamed from: ۦۦۢۥ, reason: contains not printable characters */
    private String f283 = "";

    /* JADX INFO: renamed from: ۦ۫ۨ, reason: contains not printable characters */
    private String f294 = "";

    /* JADX INFO: renamed from: ۦ۫۫, reason: contains not printable characters */
    private String f295 = "";

    /* JADX INFO: renamed from: ۦۦۦۥ, reason: contains not printable characters */
    private String f286 = "";

    /* JADX INFO: renamed from: ۦۦۥۥ, reason: contains not printable characters */
    private String f285 = "";

    /* JADX INFO: renamed from: ۦۦۤۥ, reason: contains not printable characters */
    private String f284 = "";

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.player);
        m491(bundle);
        FirebaseApp.initializeApp(this);
        m490();
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m491(Bundle bundle) {
        this.f288 = (CustomPlayerView) findViewById(R.id.playerView);
        this.f282 = getSharedPreferences("a", 0);
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m490() {
        getWindow().setStatusBarColor(0);
        getWindow().setFlags(Integer.MIN_VALUE, Integer.MIN_VALUE);
        if (Build.VERSION.SDK_INT >= 28) {
            getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
        }
        m493();
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new ViewOnSystemUiVisibilityChangeListenerC0217(this));
        setRequestedOrientation(6);
        C0025.m2155(this, getResources().getConfiguration());
        this.f287 = new C0150(this, this.f288);
        if (getIntent().hasExtra("title")) {
            String stringExtra = getIntent().getStringExtra("title");
            this.f291 = stringExtra;
            this.f287.m2322(stringExtra);
        }
        if (getIntent().hasExtra("useragent")) {
            String stringExtra2 = getIntent().getStringExtra("useragent");
            this.f289 = stringExtra2;
            this.f287.m2325(stringExtra2);
        }
        if (getIntent().hasExtra("referer")) {
            String stringExtra3 = getIntent().getStringExtra("referer");
            this.f292 = stringExtra3;
            this.f287.m2331(stringExtra3);
        }
        if (getIntent().hasExtra("cookie")) {
            String stringExtra4 = getIntent().getStringExtra("cookie");
            this.f294 = stringExtra4;
            this.f287.m2330(stringExtra4);
        }
        if (getIntent().hasExtra("origin")) {
            String stringExtra5 = getIntent().getStringExtra("origin");
            this.f293 = stringExtra5;
            this.f287.m2327(stringExtra5);
        }
        if (getIntent().hasExtra("jsonExtraHeaders")) {
            String stringExtra6 = getIntent().getStringExtra("jsonExtraHeaders");
            this.f285 = stringExtra6;
            this.f287.m2329(stringExtra6);
        }
        if (getIntent().hasExtra("key")) {
            this.O0 = getIntent().getStringExtra("key");
        }
        if (getIntent().hasExtra("videoType")) {
            this.f286 = getIntent().getStringExtra("videoType");
        }
        if (getIntent().hasExtra("scheme")) {
            this.f283 = getIntent().getStringExtra("scheme");
        }
        if (getIntent().hasExtra("url")) {
            String stringExtra7 = getIntent().getStringExtra("dl_url_idm");
            this.f295 = stringExtra7;
            this.f287.m2324(stringExtra7);
            this.f290 = getIntent().getStringExtra("url");
            if (this.f283.equals("clearkey") || (this.O0.contains(":") && !this.O0.contains("http") && !this.O0.contains("https"))) {
                this.f287.m2334(this.f290, this.O0, this.f283);
                return;
            } else {
                this.f287.m2335(this.f290, this.O0, this.f283, this.f286);
                return;
            }
        }
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        try {
            C0150 c0150 = this.f287;
            if (c0150 != null) {
                c0150.onResume();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        try {
            C0150 c0150 = this.f287;
            if (c0150 != null) {
                c0150.onPause();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            C0150 c0150 = this.f287;
            if (c0150 != null) {
                c0150.onStop();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            C0150 c0150 = this.f287;
            if (c0150 != null) {
                c0150.onDestroy();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        try {
            C0150 c0150 = this.f287;
            if (c0150 != null) {
                c0150.onStart();
                getWindow().setStatusBarColor(0);
                getWindow().setFlags(Integer.MIN_VALUE, Integer.MIN_VALUE);
                if (Build.VERSION.SDK_INT >= 28) {
                    getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
                }
                m493();
                getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new ViewOnSystemUiVisibilityChangeListenerC0207(this));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        try {
            C0150 c0150 = this.f287;
            if (c0150 != null) {
                c0150.finish();
            }
        } catch (Exception e) {
            C0312.m2466(getApplicationContext(), e.toString());
        }
    }

    @Override // android.app.Activity
    @RequiresApi(api = 26)
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        try {
            C0150 c0150 = this.f287;
            if (c0150 != null) {
                c0150.m2326();
            }
        } catch (Exception e) {
            C0312.m2466(getApplicationContext(), e.toString());
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        super.onPictureInPictureModeChanged(z, configuration);
        try {
            C0150 c0150 = this.f287;
            if (c0150 != null) {
                c0150.m2333(!z);
            }
        } catch (Exception e) {
            C0312.m2466(getApplicationContext(), e.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ۦۖۜ, reason: contains not printable characters */
    public void m493() {
        ActionBar actionBar = getActionBar();
        if (actionBar != null) {
            actionBar.hide();
        }
        getWindow().getDecorView().setSystemUiVisibility(5891);
    }
}
