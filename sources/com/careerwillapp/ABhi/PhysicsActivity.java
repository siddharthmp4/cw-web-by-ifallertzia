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
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.firebase.FirebaseApp;
import com.google.gson.Gson;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Timer;
import qgrapx.C0126;
import qgrapx.C0191;
import qgrapx.C0220;
import qgrapx.C0230;
import qgrapx.C0343;
import qgrapx.C0344;
import qgrapx.InterfaceC0228;
import qgrapx.ViewOnClickListenerC0189;
import qgrapx.ViewOnClickListenerC0192;

/* JADX INFO: loaded from: classes6.dex */
public class PhysicsActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: ۦۗۜ, reason: contains not printable characters */
    private TextView f247;

    /* JADX INFO: renamed from: ۦۘۤ, reason: contains not printable characters */
    private SharedPreferences f248;

    /* JADX INFO: renamed from: ۦۘۧ, reason: contains not printable characters */
    private ProgressDialog f250;

    /* JADX INFO: renamed from: ۦۙ۟, reason: contains not printable characters */
    private Toolbar f256;

    /* JADX INFO: renamed from: ۦۙ۠, reason: contains not printable characters */
    private AppBarLayout f257;

    /* JADX INFO: renamed from: ۦۚۖ, reason: contains not printable characters */
    private LottieAnimationView f258;

    /* JADX INFO: renamed from: ۦۚۗ, reason: contains not printable characters */
    private SharedPreferences f259;

    /* JADX INFO: renamed from: ۦۚۙ, reason: contains not printable characters */
    private C0230 f261;

    /* JADX INFO: renamed from: ۦۚۚ, reason: contains not printable characters */
    private SharedPreferences f262;

    /* JADX INFO: renamed from: ۦۚۜ, reason: contains not printable characters */
    private ListView f264;

    /* JADX INFO: renamed from: ۦۚ۟, reason: contains not printable characters */
    private LinearLayout f265;

    /* JADX INFO: renamed from: ۦۚ۠, reason: contains not printable characters */
    private ProgressBar f266;

    /* JADX INFO: renamed from: ۦۚۡ, reason: contains not printable characters */
    private LinearLayout f267;

    /* JADX INFO: renamed from: ۦۚۢ, reason: contains not printable characters */
    private LinearLayout f268;

    /* JADX INFO: renamed from: ۦۚۨ, reason: contains not printable characters */
    private LinearLayout f273;

    /* JADX INFO: renamed from: ۦۛۧ, reason: contains not printable characters */
    private InterfaceC0228 f276;

    /* JADX INFO: renamed from: ۦۢۗ, reason: contains not printable characters */
    private ExtendedFloatingActionButton f277;

    /* JADX INFO: renamed from: ۦۧۥ, reason: contains not printable characters */
    private CoordinatorLayout f280;

    /* JADX INFO: renamed from: ۦۨۥ, reason: contains not printable characters */
    private TextView f281;

    /* JADX INFO: renamed from: ۦۖ۟, reason: contains not printable characters */
    private Timer f246 = new Timer();

    /* JADX INFO: renamed from: ۦۙۖ, reason: contains not printable characters */
    private HashMap<String, Object> f251 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۙۙ, reason: contains not printable characters */
    private String f254 = "";

    /* JADX INFO: renamed from: ۦۙۚ, reason: contains not printable characters */
    private double f255 = 0.0d;

    /* JADX INFO: renamed from: ۦۙۗ, reason: contains not printable characters */
    private double f252 = 0.0d;

    /* JADX INFO: renamed from: ۦۙۘ, reason: contains not printable characters */
    private boolean f253 = false;

    /* JADX INFO: renamed from: ۦۦۥ, reason: contains not printable characters */
    private String f279 = "";

    /* JADX INFO: renamed from: ۦۚ۬, reason: contains not printable characters */
    private String f275 = "";

    /* JADX INFO: renamed from: ۦۚۦ, reason: contains not printable characters */
    private double f271 = 0.0d;

    /* JADX INFO: renamed from: ۦۚۧ, reason: contains not printable characters */
    private HashMap<String, Object> f272 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۚۤ, reason: contains not printable characters */
    private HashMap<String, Object> f269 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۚۥ, reason: contains not printable characters */
    private String f270 = "";

    /* JADX INFO: renamed from: ۥ۠ۥ, reason: contains not printable characters */
    private HashMap<String, Object> f245 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۚ۫, reason: contains not printable characters */
    private ArrayList<HashMap<String, Object>> f274 = new ArrayList<>();

    /* JADX INFO: renamed from: ۦۢ۠, reason: contains not printable characters */
    private ArrayList<HashMap<String, Object>> f278 = new ArrayList<>();

    /* JADX INFO: renamed from: ۦۘۦ, reason: contains not printable characters */
    private Intent f249 = new Intent();

    /* JADX INFO: renamed from: ۦۚۛ, reason: contains not printable characters */
    private Intent f263 = new Intent();

    /* JADX INFO: renamed from: ۦۚۘ, reason: contains not printable characters */
    private Intent f260 = new Intent();

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.physics);
        m478(bundle);
        FirebaseApp.initializeApp(this);
        m477();
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m478(Bundle bundle) {
        this.f257 = (AppBarLayout) findViewById(R.id._app_bar);
        this.f280 = (CoordinatorLayout) findViewById(R.id._coordinator);
        Toolbar toolbar = (Toolbar) findViewById(R.id._toolbar);
        this.f256 = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        this.f256.setNavigationOnClickListener(new ViewOnClickListenerC0189(this));
        this.f277 = (ExtendedFloatingActionButton) findViewById(R.id._fab);
        this.f273 = (LinearLayout) findViewById(R.id.linear1);
        this.f265 = (LinearLayout) findViewById(R.id.mainLoading);
        this.f264 = (ListView) findViewById(R.id.listview1);
        this.f268 = (LinearLayout) findViewById(R.id.emptyLinear);
        this.f266 = (ProgressBar) findViewById(R.id.progressbar1);
        this.f281 = (TextView) findViewById(R.id.textview1);
        this.f267 = (LinearLayout) findViewById(R.id.linear58);
        this.f258 = (LottieAnimationView) findViewById(R.id.lottie1);
        this.f247 = (TextView) findViewById(R.id.textview2);
        this.f248 = getSharedPreferences(C0343.m2530("NA=="), 0);
        this.f259 = getSharedPreferences(C0343.m2530("MTUyTA=="), 0);
        this.f262 = getSharedPreferences(C0343.m2530("MTUyTHQ8IiM="), 0);
        this.f261 = new C0230(this);
        this.f277.setOnClickListener(new ViewOnClickListenerC0192(this));
        this.f276 = new C0191(this);
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m477() {
        HashMap<String, Object> map = (HashMap) new Gson().fromJson(this.f259.getString(C0343.m2530("PTsrSGgnMTBEVyAnAkxMNA=="), ""), new C0220(this).getType());
        this.f269 = map;
        setTitle(map.get(C0343.m2530("NzUyTlAbNStI")).toString());
        String string = this.f248.getString(C0343.m2530("ITst"), "");
        String string2 = this.f248.getString(C0343.m2530("NCQ2e10n"), "");
        String string3 = this.f248.getString(C0343.m2530("NiMtSEE="), "");
        String string4 = this.f248.getString(C0343.m2530("NCEyRXMwLQ=="), "");
        HashMap<String, Object> mapM2279 = C0126.m2279(this.f248.getString(C0343.m2530("JzUoSVc4Cy9J"), ""), string, string2, string3);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
        String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
        mapM2279.put(C0343.m2530("GDUidRUUITJFFR4xPw=="), strEncodeToString);
        mapM2279.put(C0343.m2530("GDUidRUUITJFFQY9IUNZISE0SA=="), strM2532);
        mapM2279.put(C0343.m2530("DXkHWEw9eQ1IQQ=="), string4);
        this.f261.m2430(mapM2279);
        if (this.f259.getString(C0343.m2530("PCcWTFEx"), "").equals(C0343.m2530("ZQ=="))) {
            this.f261.m2429(C0343.m2530("EhES"), this.f248.getString(C0343.m2530("NCQvZVcmIA=="), "").concat(this.f248.getString(C0343.m2530("NCQvf1cgICNe"), "").concat(C0343.m2530("ejYnWVs9eTVYWj8xJVkX").concat(this.f269.get(C0343.m2530("PDA=")).toString().concat(C0343.m2530("aiA/XV1oNypMSyZyMkxaaDcqTEsm"))))), C0343.m2530("NDYuRA=="), this.f276);
        } else {
            this.f261.m2429(C0343.m2530("EhES"), this.f248.getString(C0343.m2530("NCQvZVcmIA=="), "").concat(this.f248.getString(C0343.m2530("NCQvf1cgICNe"), "").concat(C0343.m2530("ejU2RBc=").concat(this.f248.getString(C0343.m2530("NCQve10nJy9CVg=="), "").concat(C0343.m2530("ejYnWVs9eTVYWj8xJVkX").concat(this.f269.get(C0343.m2530("PDA=")).toString().concat(C0343.m2530("aiA/XV1oNypMSyZyMkxaaDcqTEsm"))))))), C0343.m2530("NDYuRA=="), this.f276);
        }
        this.f264.setSelector(android.R.color.transparent);
        this.f265.setVisibility(0);
        this.f281.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 1);
        this.f247.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 1);
        this.f268.setVisibility(8);
        _removeScollBar(this.f264);
        this.f277.setBackgroundColor(getResources().getColor(R.color.primaryColor));
        this.f277.show();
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
        m489(false);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        m489(false);
    }

    public void _removeScollBar(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public void m489(boolean z) {
        if (z) {
            if (this.f250 == null) {
                ProgressDialog progressDialog = new ProgressDialog(this);
                this.f250 = progressDialog;
                progressDialog.setCancelable(false);
                this.f250.setCanceledOnTouchOutside(false);
                this.f250.requestWindowFeature(1);
                this.f250.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            }
            this.f250.setMessage(null);
            this.f250.show();
            View viewInflate = getLayoutInflater().inflate(R.layout.custom_dialog, (ViewGroup) null);
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.linear_base);
            LottieAnimationView lottieAnimationView = (LottieAnimationView) viewInflate.findViewById(R.id.lottieAnimationView);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(Color.parseColor(C0343.m2530("dmR2HQhlZHYd")));
            gradientDrawable.setCornerRadius(0.0f);
            linearLayout.setBackground(gradientDrawable);
            this.f250.setContentView(viewInflate);
            lottieAnimationView.setAnimation(C0343.m2530("NDovQAp7PjVCVg=="));
            return;
        }
        ProgressDialog progressDialog2 = this.f250;
        if (progressDialog2 != null) {
            progressDialog2.dismiss();
        }
    }
}
