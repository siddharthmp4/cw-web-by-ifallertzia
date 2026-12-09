package com.careerwillapp.ABhi;

import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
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
import qgrapx.C0126;
import qgrapx.C0139;
import qgrapx.C0140;
import qgrapx.C0141;
import qgrapx.C0143;
import qgrapx.C0144;
import qgrapx.C0147;
import qgrapx.C0230;
import qgrapx.C0268;
import qgrapx.C0343;
import qgrapx.C0344;
import qgrapx.InterfaceC0228;
import qgrapx.ViewOnClickListenerC0115;

/* JADX INFO: loaded from: classes6.dex */
public class LecturesActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: ۦۗۜ, reason: contains not printable characters */
    private TextView f151;

    /* JADX INFO: renamed from: ۦۗۤ, reason: contains not printable characters */
    private LinearLayout f152;

    /* JADX INFO: renamed from: ۦۘۤ, reason: contains not printable characters */
    private SharedPreferences f153;

    /* JADX INFO: renamed from: ۦۘۧ, reason: contains not printable characters */
    private ProgressDialog f154;

    /* JADX INFO: renamed from: ۦۙ۟, reason: contains not printable characters */
    private Toolbar f157;

    /* JADX INFO: renamed from: ۦۙ۠, reason: contains not printable characters */
    private AppBarLayout f158;

    /* JADX INFO: renamed from: ۦۚۖ, reason: contains not printable characters */
    private LottieAnimationView f159;

    /* JADX INFO: renamed from: ۦۚۗ, reason: contains not printable characters */
    private SharedPreferences f160;

    /* JADX INFO: renamed from: ۦۚۙ, reason: contains not printable characters */
    private C0230 f162;

    /* JADX INFO: renamed from: ۦۚۜ, reason: contains not printable characters */
    private ListView f164;

    /* JADX INFO: renamed from: ۦۚ۠, reason: contains not printable characters */
    private ProgressBar f165;

    /* JADX INFO: renamed from: ۦۚۢ, reason: contains not printable characters */
    private LinearLayout f166;

    /* JADX INFO: renamed from: ۦۚۨ, reason: contains not printable characters */
    private LinearLayout f169;

    /* JADX INFO: renamed from: ۦۛۧ, reason: contains not printable characters */
    private InterfaceC0228 f171;

    /* JADX INFO: renamed from: ۦۜۥ, reason: contains not printable characters */
    private LinearLayout f172;

    /* JADX INFO: renamed from: ۦۢۡ, reason: contains not printable characters */
    private LinearLayout f173;

    /* JADX INFO: renamed from: ۦۦۤ, reason: contains not printable characters */
    private C0230 f177;

    /* JADX INFO: renamed from: ۦۦۦ, reason: contains not printable characters */
    private C0230 f178;

    /* JADX INFO: renamed from: ۦۦۧ, reason: contains not printable characters */
    private InterfaceC0228 f179;

    /* JADX INFO: renamed from: ۦۧۥ, reason: contains not printable characters */
    private CoordinatorLayout f183;

    /* JADX INFO: renamed from: ۦۨۚ, reason: contains not printable characters */
    private SharedPreferences f184;

    /* JADX INFO: renamed from: ۦۨۜ, reason: contains not printable characters */
    private InterfaceC0228 f185;

    /* JADX INFO: renamed from: ۦۨۥ, reason: contains not printable characters */
    private TextView f186;

    /* JADX INFO: renamed from: ۦۙۙ, reason: contains not printable characters */
    private String f156 = "";

    /* JADX INFO: renamed from: ۦۙۖ, reason: contains not printable characters */
    private HashMap<String, Object> f155 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۦ۫, reason: contains not printable characters */
    private String f181 = "";

    /* JADX INFO: renamed from: ۦۚۤ, reason: contains not printable characters */
    private HashMap<String, Object> f167 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۦۨ, reason: contains not printable characters */
    private HashMap<String, Object> f180 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۦ۬, reason: contains not printable characters */
    private HashMap<String, Object> f182 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۦۢ, reason: contains not printable characters */
    private HashMap<String, Object> f176 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۚۧ, reason: contains not printable characters */
    private HashMap<String, Object> f168 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۦ۠, reason: contains not printable characters */
    private HashMap<String, Object> f174 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۚ۫, reason: contains not printable characters */
    private ArrayList<HashMap<String, Object>> f170 = new ArrayList<>();

    /* JADX INFO: renamed from: ۦۦۡ, reason: contains not printable characters */
    private ArrayList<String> f175 = new ArrayList<>();

    /* JADX INFO: renamed from: ۥۡۛۥ, reason: contains not printable characters */
    private ArrayList<HashMap<String, Object>> f150 = new ArrayList<>();

    /* JADX INFO: renamed from: ۦۚۛ, reason: contains not printable characters */
    private Intent f163 = new Intent();

    /* JADX INFO: renamed from: ۦۚۘ, reason: contains not printable characters */
    private Intent f161 = new Intent();

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.lectures);
        m422(bundle);
        FirebaseApp.initializeApp(this);
        m421();
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m422(Bundle bundle) {
        this.f158 = (AppBarLayout) findViewById(R.id._app_bar);
        this.f183 = (CoordinatorLayout) findViewById(R.id._coordinator);
        Toolbar toolbar = (Toolbar) findViewById(R.id._toolbar);
        this.f157 = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        this.f157.setNavigationOnClickListener(new ViewOnClickListenerC0115(this));
        this.f173 = (LinearLayout) findViewById(R.id.linear4);
        this.f169 = (LinearLayout) findViewById(R.id.linear1);
        this.f152 = (LinearLayout) findViewById(R.id.linear2);
        this.f164 = (ListView) findViewById(R.id.listview1);
        this.f166 = (LinearLayout) findViewById(R.id.emptyLinear);
        this.f165 = (ProgressBar) findViewById(R.id.progressbar1);
        this.f186 = (TextView) findViewById(R.id.textview1);
        this.f172 = (LinearLayout) findViewById(R.id.linear5);
        this.f159 = (LottieAnimationView) findViewById(R.id.lottie1);
        this.f151 = (TextView) findViewById(R.id.textview2);
        this.f162 = new C0230(this);
        this.f153 = getSharedPreferences("a", 0);
        this.f160 = getSharedPreferences("data", 0);
        this.f178 = new C0230(this);
        this.f177 = new C0230(this);
        this.f184 = getSharedPreferences("history", 0);
        this.f164.setOnItemClickListener(new C0144(this));
        this.f171 = new C0143(this);
        this.f179 = new C0147(this);
        this.f185 = new C0268(this);
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m421() {
        HashMap<String, Object> map = (HashMap) new Gson().fromJson(this.f160.getString("lecTopicPreviousData", ""), new C0141(this).getType());
        this.f167 = map;
        setTitle(map.get("topicName").toString());
        String string = this.f153.getString("tok", "");
        String string2 = this.f153.getString("appVer", "");
        String string3 = this.f153.getString("cwkey", "");
        String string4 = this.f153.getString("authKey", "");
        HashMap<String, Object> mapM2279 = C0126.m2279(this.f153.getString("random_id", ""), string, string2, string3);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
        String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
        mapM2279.put("MadX-Auth-Key", strEncodeToString);
        mapM2279.put("MadX-Auth-Signature", strM2532);
        mapM2279.put("X-Auth-Key", string4);
        if (this.f160.getString("isPaid", "").equals("0")) {
            this.f162.m2430(mapM2279);
            if (this.f167.get("id").toString().isEmpty()) {
                this.f162.m2429("GET", this.f153.getString("apiHost", "").concat(this.f153.getString("apiRoutes", "").concat("/cw-batch-detail/".concat(this.f167.get("batchId").toString().concat("?redirectBy=mybatch&pToken=&chapterId=0")))), "abhi", this.f171);
            } else {
                this.f162.m2429("GET", this.f153.getString("apiHost", "").concat(this.f153.getString("apiRoutes", "").concat("/cw-batch-detail/".concat(this.f167.get("batchId").toString().concat("?redirectBy=mybatch&topicId=".concat(this.f167.get("id").toString().concat("&pToken=&chapterId=0")))))), "abhi", this.f171);
            }
        } else {
            this.f162.m2430(mapM2279);
            if (this.f167.get("id").toString().isEmpty()) {
                this.f162.m2429("GET", this.f153.getString("apiHost", "").concat(this.f153.getString("apiRoutes", "").concat("/api/".concat(this.f153.getString("apiVersion", "").concat("/batch-detail/".concat(this.f167.get("batchId").toString().concat("?redirectBy=mybatch&pToken=&chapterId=0")))))), "abhi", this.f171);
            } else {
                this.f162.m2429("GET", this.f153.getString("apiHost", "").concat(this.f153.getString("apiRoutes", "").concat("/api/".concat(this.f153.getString("apiVersion", "").concat("/batch-detail/".concat(this.f167.get("batchId").toString().concat("?redirectBy=mybatch&topicId=".concat(this.f167.get("id").toString().concat("&pToken=&chapterId=0")))))))), "abhi", this.f171);
            }
        }
        this.f164.setSelector(android.R.color.transparent);
        this.f164.setAdapter((ListAdapter) new C0140(this, this.f170));
        ((BaseAdapter) this.f164.getAdapter()).notifyDataSetChanged();
        this.f152.setVisibility(0);
        this.f186.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/roboto_medium.ttf"), 1);
        _removeScollBar(this.f164);
        this.f166.setVisibility(8);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.f184.getString("historyListView", "").equals("")) {
            return;
        }
        this.f150 = (ArrayList) new Gson().fromJson(this.f184.getString("historyListView", ""), new C0139(this).getType());
    }

    public void _removeScollBar(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public void m444(boolean z) {
        if (z) {
            if (this.f154 == null) {
                ProgressDialog progressDialog = new ProgressDialog(this);
                this.f154 = progressDialog;
                progressDialog.setCancelable(false);
                this.f154.setCanceledOnTouchOutside(false);
                this.f154.requestWindowFeature(1);
                this.f154.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            }
            this.f154.setMessage(null);
            this.f154.show();
            View viewInflate = getLayoutInflater().inflate(R.layout.custom_dialog, (ViewGroup) null);
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.linear_base);
            LottieAnimationView lottieAnimationView = (LottieAnimationView) viewInflate.findViewById(R.id.lottieAnimationView);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(Color.parseColor("#00000000"));
            gradientDrawable.setCornerRadius(0.0f);
            linearLayout.setBackground(gradientDrawable);
            this.f154.setContentView(viewInflate);
            lottieAnimationView.setAnimation("anim2.json");
            return;
        }
        ProgressDialog progressDialog2 = this.f154;
        if (progressDialog2 != null) {
            progressDialog2.dismiss();
        }
    }
}
