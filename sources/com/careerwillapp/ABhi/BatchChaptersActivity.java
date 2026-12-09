package com.careerwillapp.ABhi;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.firebase.FirebaseApp;
import com.google.gson.Gson;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Timer;
import qgrapx.C0074;
import qgrapx.C0075;
import qgrapx.C0126;
import qgrapx.C0230;
import qgrapx.C0343;
import qgrapx.C0344;
import qgrapx.InterfaceC0228;
import qgrapx.ViewOnClickListenerC0041;

/* JADX INFO: loaded from: classes6.dex */
public class BatchChaptersActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: ۦۗۜ, reason: contains not printable characters */
    private TextView f35;

    /* JADX INFO: renamed from: ۦۘۤ, reason: contains not printable characters */
    private SharedPreferences f36;

    /* JADX INFO: renamed from: ۦۘۧ, reason: contains not printable characters */
    private ProgressDialog f38;

    /* JADX INFO: renamed from: ۦۙ۟, reason: contains not printable characters */
    private Toolbar f44;

    /* JADX INFO: renamed from: ۦۙ۠, reason: contains not printable characters */
    private AppBarLayout f45;

    /* JADX INFO: renamed from: ۦۚۖ, reason: contains not printable characters */
    private LottieAnimationView f46;

    /* JADX INFO: renamed from: ۦۚۗ, reason: contains not printable characters */
    private SharedPreferences f47;

    /* JADX INFO: renamed from: ۦۚۙ, reason: contains not printable characters */
    private C0230 f49;

    /* JADX INFO: renamed from: ۦۚۚ, reason: contains not printable characters */
    private SharedPreferences f50;

    /* JADX INFO: renamed from: ۦۚۜ, reason: contains not printable characters */
    private ListView f52;

    /* JADX INFO: renamed from: ۦۚ۟, reason: contains not printable characters */
    private LinearLayout f53;

    /* JADX INFO: renamed from: ۦۚ۠, reason: contains not printable characters */
    private ProgressBar f54;

    /* JADX INFO: renamed from: ۦۚۡ, reason: contains not printable characters */
    private LinearLayout f55;

    /* JADX INFO: renamed from: ۦۚۢ, reason: contains not printable characters */
    private LinearLayout f56;

    /* JADX INFO: renamed from: ۦۚۨ, reason: contains not printable characters */
    private LinearLayout f61;

    /* JADX INFO: renamed from: ۦۛۧ, reason: contains not printable characters */
    private InterfaceC0228 f64;

    /* JADX INFO: renamed from: ۦۧۥ, reason: contains not printable characters */
    private CoordinatorLayout f66;

    /* JADX INFO: renamed from: ۦۨۥ, reason: contains not printable characters */
    private TextView f67;

    /* JADX INFO: renamed from: ۦۖ۟, reason: contains not printable characters */
    private Timer f34 = new Timer();

    /* JADX INFO: renamed from: ۦۙۖ, reason: contains not printable characters */
    private HashMap<String, Object> f39 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۙۙ, reason: contains not printable characters */
    private String f42 = "";

    /* JADX INFO: renamed from: ۦۙۚ, reason: contains not printable characters */
    private double f43 = 0.0d;

    /* JADX INFO: renamed from: ۦۙۗ, reason: contains not printable characters */
    private double f40 = 0.0d;

    /* JADX INFO: renamed from: ۦۙۘ, reason: contains not printable characters */
    private boolean f41 = false;

    /* JADX INFO: renamed from: ۦۦۥ, reason: contains not printable characters */
    private String f65 = "";

    /* JADX INFO: renamed from: ۦۚ۬, reason: contains not printable characters */
    private String f63 = "";

    /* JADX INFO: renamed from: ۦۚۦ, reason: contains not printable characters */
    private double f59 = 0.0d;

    /* JADX INFO: renamed from: ۦۚۧ, reason: contains not printable characters */
    private HashMap<String, Object> f60 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۚۤ, reason: contains not printable characters */
    private HashMap<String, Object> f57 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۚۥ, reason: contains not printable characters */
    private String f58 = "";

    /* JADX INFO: renamed from: ۦۚ۫, reason: contains not printable characters */
    private ArrayList<HashMap<String, Object>> f62 = new ArrayList<>();

    /* JADX INFO: renamed from: ۦۘۦ, reason: contains not printable characters */
    private Intent f37 = new Intent();

    /* JADX INFO: renamed from: ۦۚۛ, reason: contains not printable characters */
    private Intent f51 = new Intent();

    /* JADX INFO: renamed from: ۦۚۘ, reason: contains not printable characters */
    private Intent f48 = new Intent();

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.batch_chapters);
        m377(bundle);
        FirebaseApp.initializeApp(this);
        m376();
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m377(Bundle bundle) {
        this.f45 = (AppBarLayout) findViewById(R.id._app_bar);
        this.f66 = (CoordinatorLayout) findViewById(R.id._coordinator);
        Toolbar toolbar = (Toolbar) findViewById(R.id._toolbar);
        this.f44 = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        this.f44.setNavigationOnClickListener(new ViewOnClickListenerC0041(this));
        this.f61 = (LinearLayout) findViewById(R.id.linear1);
        this.f53 = (LinearLayout) findViewById(R.id.mainLoading);
        this.f52 = (ListView) findViewById(R.id.listview1);
        this.f56 = (LinearLayout) findViewById(R.id.emptyLinear);
        this.f54 = (ProgressBar) findViewById(R.id.progressbar1);
        this.f67 = (TextView) findViewById(R.id.textview1);
        this.f55 = (LinearLayout) findViewById(R.id.linear58);
        this.f46 = (LottieAnimationView) findViewById(R.id.lottie1);
        this.f35 = (TextView) findViewById(R.id.textview2);
        this.f36 = getSharedPreferences(C0343.m2530("NA=="), 0);
        this.f47 = getSharedPreferences(C0343.m2530("MTUyTA=="), 0);
        this.f50 = getSharedPreferences(C0343.m2530("MTUyTHQ8IiM="), 0);
        this.f49 = new C0230(this);
        this.f64 = new C0074(this);
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m376() {
        HashMap<String, Object> map = (HashMap) new Gson().fromJson(getIntent().getStringExtra(C0343.m2530("JiEkR102IBZfXSM9KVhLETUyTA==")), new C0075(this).getType());
        this.f57 = map;
        setTitle(map.get(C0343.m2530("OzUrSA==")).toString());
        String string = this.f36.getString(C0343.m2530("ITst"), "");
        String string2 = this.f36.getString(C0343.m2530("NCQ2e10n"), "");
        String string3 = this.f36.getString(C0343.m2530("NiMtSEE="), "");
        String string4 = this.f36.getString(C0343.m2530("NCEyRXMwLQ=="), "");
        HashMap<String, Object> mapM2279 = C0126.m2279(this.f36.getString(C0343.m2530("JzUoSVc4Cy9J"), ""), string, string2, string3);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
        String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
        mapM2279.put(C0343.m2530("GDUidRUUITJFFR4xPw=="), strEncodeToString);
        mapM2279.put(C0343.m2530("GDUidRUUITJFFQY9IUNZISE0SA=="), strM2532);
        mapM2279.put(C0343.m2530("DXkHWEw9eQ1IQQ=="), string4);
        if (this.f47.getString(C0343.m2530("PCcWTFEx"), "").equals(C0343.m2530("ZQ=="))) {
            this.f49.m2430(mapM2279);
            this.f49.m2429(C0343.m2530("EhES"), this.f36.getString(C0343.m2530("NCQvZVcmIA=="), "").concat(this.f36.getString(C0343.m2530("NCQvf1cgICNe"), "").concat(C0343.m2530("ejYnWVs9eSVFWSUgI18X").concat(this.f57.get(C0343.m2530("NzUyTlAcMA==")).toString().concat(C0343.m2530("aiA/XV1oNypMSyZyNVhaPzElWXExaQ==").concat(this.f57.get(C0343.m2530("PDA=")).toString()))))), C0343.m2530("NDYuRA=="), this.f64);
        } else {
            this.f49.m2430(mapM2279);
            this.f49.m2429(C0343.m2530("EhES"), this.f36.getString(C0343.m2530("NCQvZVcmIA=="), "").concat(this.f36.getString(C0343.m2530("NCQvf1cgICNe"), "").concat(C0343.m2530("ejU2RBc=").concat(this.f36.getString(C0343.m2530("NCQve10nJy9CVg=="), "").concat(C0343.m2530("ejYnWVs9eSVFWSUgI18X").concat(this.f57.get(C0343.m2530("NzUyTlAcMA==")).toString().concat(C0343.m2530("aiA/XV1oNypMSyZyNVhaPzElWXExaQ==").concat(this.f57.get(C0343.m2530("PDA=")).toString()))))))), C0343.m2530("NDYuRA=="), this.f64);
        }
        this.f52.setSelector(android.R.color.transparent);
        this.f53.setVisibility(0);
        this.f67.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 1);
        this.f35.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 1);
        this.f56.setVisibility(8);
        _removeScollBar(this.f52);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                if (checkSelfPermission(C0343.m2530("NDoiX1c8MGhdXSc5L15LPDsoA2gaBxJydhoAD2txFhUSZHcbBw==")) == -1) {
                    requestPermissions(new String[]{C0343.m2530("NDoiX1c8MGhdXSc5L15LPDsoA2gaBxJydhoAD2txFhUSZHcbBw==")}, 1111);
                }
            } else if (Build.VERSION.SDK_INT >= 26) {
                String strM2530 = C0343.m2530("FjwnQ1YwOGZDWTgxZhw=");
                String strM2531 = C0343.m2530("GzsyRF48NydZUTo6Zk5QNDooSFQ=");
                NotificationChannel notificationChannel = new NotificationChannel(C0343.m2530("PDBmHA=="), strM2530, 5);
                notificationChannel.setDescription(strM2531);
                ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannel);
            }
        } catch (Exception unused) {
        }
        m387(false);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        m387(false);
    }

    public void _removeScollBar(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public void m387(boolean z) {
        if (z) {
            if (this.f38 == null) {
                ProgressDialog progressDialog = new ProgressDialog(this);
                this.f38 = progressDialog;
                progressDialog.setCancelable(false);
                this.f38.setCanceledOnTouchOutside(false);
                this.f38.requestWindowFeature(1);
                this.f38.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            }
            this.f38.setMessage(null);
            this.f38.show();
            View viewInflate = getLayoutInflater().inflate(R.layout.custom_dialog, (ViewGroup) null);
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.linear_base);
            LottieAnimationView lottieAnimationView = (LottieAnimationView) viewInflate.findViewById(R.id.lottieAnimationView);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(Color.parseColor(C0343.m2530("dmR2HQhlZHYd")));
            gradientDrawable.setCornerRadius(0.0f);
            linearLayout.setBackground(gradientDrawable);
            this.f38.setContentView(viewInflate);
            lottieAnimationView.setAnimation(C0343.m2530("NDovQAp7PjVCVg=="));
            return;
        }
        ProgressDialog progressDialog2 = this.f38;
        if (progressDialog2 != null) {
            progressDialog2.dismiss();
        }
    }
}
