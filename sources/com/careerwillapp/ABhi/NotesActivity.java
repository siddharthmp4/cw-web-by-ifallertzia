package com.careerwillapp.ABhi;

import android.app.DownloadManager;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.internal.view.SupportMenu;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.firebase.FirebaseApp;
import com.google.gson.Gson;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import qgrapx.C0126;
import qgrapx.C0196;
import qgrapx.C0198;
import qgrapx.C0200;
import qgrapx.C0230;
import qgrapx.C0312;
import qgrapx.C0343;
import qgrapx.C0344;
import qgrapx.DialogInterfaceOnClickListenerC0194;
import qgrapx.InterfaceC0228;
import qgrapx.RunnableC0199;
import qgrapx.ViewOnClickListenerC0201;

/* JADX INFO: loaded from: classes6.dex */
public class NotesActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: ۦۗۜ, reason: contains not printable characters */
    private TextView f217;

    /* JADX INFO: renamed from: ۦۗۤ, reason: contains not printable characters */
    private LinearLayout f218;

    /* JADX INFO: renamed from: ۦۘۤ, reason: contains not printable characters */
    private SharedPreferences f219;

    /* JADX INFO: renamed from: ۦۙ۟, reason: contains not printable characters */
    private Toolbar f223;

    /* JADX INFO: renamed from: ۦۙ۠, reason: contains not printable characters */
    private AppBarLayout f224;

    /* JADX INFO: renamed from: ۦۚۖ, reason: contains not printable characters */
    private LottieAnimationView f225;

    /* JADX INFO: renamed from: ۦۚۗ, reason: contains not printable characters */
    private SharedPreferences f226;

    /* JADX INFO: renamed from: ۦۚۙ, reason: contains not printable characters */
    private C0230 f228;

    /* JADX INFO: renamed from: ۦۚۜ, reason: contains not printable characters */
    private ListView f229;

    /* JADX INFO: renamed from: ۦۚ۠, reason: contains not printable characters */
    private ProgressBar f230;

    /* JADX INFO: renamed from: ۦۚۢ, reason: contains not printable characters */
    private LinearLayout f231;

    /* JADX INFO: renamed from: ۦۚۨ, reason: contains not printable characters */
    private LinearLayout f234;

    /* JADX INFO: renamed from: ۦۛۧ, reason: contains not printable characters */
    private InterfaceC0228 f236;

    /* JADX INFO: renamed from: ۦۜۥ, reason: contains not printable characters */
    private LinearLayout f239;

    /* JADX INFO: renamed from: ۦۢۡ, reason: contains not printable characters */
    private LinearLayout f240;

    /* JADX INFO: renamed from: ۦۧۥ, reason: contains not printable characters */
    private CoordinatorLayout f243;

    /* JADX INFO: renamed from: ۦۨۥ, reason: contains not printable characters */
    private TextView f244;

    /* JADX INFO: renamed from: ۦۙۖ, reason: contains not printable characters */
    private HashMap<String, Object> f221 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۙۙ, reason: contains not printable characters */
    private String f222 = "";

    /* JADX INFO: renamed from: ۦۚۤ, reason: contains not printable characters */
    private HashMap<String, Object> f232 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۜۤ, reason: contains not printable characters */
    private String f238 = "";

    /* JADX INFO: renamed from: ۦۥۖۥ, reason: contains not printable characters */
    private String f241 = "";

    /* JADX INFO: renamed from: ۦۜ۟, reason: contains not printable characters */
    private String f237 = "";

    /* JADX INFO: renamed from: ۦۚۧ, reason: contains not printable characters */
    private HashMap<String, Object> f233 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۚ۫, reason: contains not printable characters */
    private ArrayList<HashMap<String, Object>> f235 = new ArrayList<>();

    /* JADX INFO: renamed from: ۦۥۢۥ, reason: contains not printable characters */
    private Intent f242 = new Intent();

    /* JADX INFO: renamed from: ۦۘۦ, reason: contains not printable characters */
    private Intent f220 = new Intent();

    /* JADX INFO: renamed from: ۦۚۘ, reason: contains not printable characters */
    private Intent f227 = new Intent();

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.notes);
        m463(bundle);
        FirebaseApp.initializeApp(this);
        if (ContextCompat.checkSelfPermission(this, C0343.m2530("NDoiX1c8MGhdXSc5L15LPDsoA2oQFQJyfQ0AA392FBgZfmwaBgdqfQ==")) == -1) {
            ActivityCompat.requestPermissions(this, new String[]{C0343.m2530("NDoiX1c8MGhdXSc5L15LPDsoA2oQFQJyfQ0AA392FBgZfmwaBgdqfQ==")}, 1000);
        } else {
            m462();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 1000) {
            m462();
        }
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m463(Bundle bundle) {
        this.f224 = (AppBarLayout) findViewById(R.id._app_bar);
        this.f243 = (CoordinatorLayout) findViewById(R.id._coordinator);
        Toolbar toolbar = (Toolbar) findViewById(R.id._toolbar);
        this.f223 = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        this.f223.setNavigationOnClickListener(new ViewOnClickListenerC0201(this));
        this.f240 = (LinearLayout) findViewById(R.id.linear4);
        this.f234 = (LinearLayout) findViewById(R.id.linear1);
        this.f218 = (LinearLayout) findViewById(R.id.linear2);
        this.f229 = (ListView) findViewById(R.id.listview1);
        this.f231 = (LinearLayout) findViewById(R.id.emptyLinear);
        this.f230 = (ProgressBar) findViewById(R.id.progressbar1);
        this.f244 = (TextView) findViewById(R.id.textview1);
        this.f239 = (LinearLayout) findViewById(R.id.linear5);
        this.f225 = (LottieAnimationView) findViewById(R.id.lottie1);
        this.f217 = (TextView) findViewById(R.id.textview2);
        this.f219 = getSharedPreferences(C0343.m2530("NA=="), 0);
        this.f226 = getSharedPreferences(C0343.m2530("MTUyTA=="), 0);
        this.f228 = new C0230(this);
        this.f236 = new C0200(this);
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m462() {
        HashMap<String, Object> map = (HashMap) new Gson().fromJson(this.f226.getString(C0343.m2530("OzsySEsBOzZEWwUmI1tROiE1aVkhNQ=="), ""), new C0196(this).getType());
        this.f232 = map;
        setTitle(map.get(C0343.m2530("ITs2RFsbNStI")).toString());
        String string = this.f219.getString(C0343.m2530("ITst"), "");
        String string2 = this.f219.getString(C0343.m2530("NCQ2e10n"), "");
        String string3 = this.f219.getString(C0343.m2530("NiMtSEE="), "");
        String string4 = this.f219.getString(C0343.m2530("NCEyRXMwLQ=="), "");
        HashMap<String, Object> mapM2279 = C0126.m2279(this.f219.getString(C0343.m2530("JzUoSVc4Cy9J"), ""), string, string2, string3);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
        String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
        mapM2279.put(C0343.m2530("GDUidRUUITJFFR4xPw=="), strEncodeToString);
        mapM2279.put(C0343.m2530("GDUidRUUITJFFQY9IUNZISE0SA=="), strM2532);
        mapM2279.put(C0343.m2530("DXkHWEw9eQ1IQQ=="), string4);
        if (this.f226.getString(C0343.m2530("PCcWTFEx"), "").equals(C0343.m2530("ZQ=="))) {
            this.f228.m2430(mapM2279);
            this.f228.m2429(C0343.m2530("EhES"), this.f219.getString(C0343.m2530("NCQvZVcmIA=="), "").concat(this.f219.getString(C0343.m2530("NCQvf1cgICNe"), "").concat(C0343.m2530("ejcxAFo0ICVFFTs7MkhLeg==").concat(this.f232.get(C0343.m2530("NzUyTlAcMA==")).toString().concat(C0343.m2530("aiApXVE2HSIQ").concat(this.f232.get(C0343.m2530("PDA=")).toString()))))), C0343.m2530("NDYuRA=="), this.f236);
        } else {
            this.f228.m2430(mapM2279);
            this.f228.m2429(C0343.m2530("EhES"), this.f219.getString(C0343.m2530("NCQvZVcmIA=="), "").concat(this.f219.getString(C0343.m2530("NCQvf1cgICNe"), "").concat(C0343.m2530("ejU2RBc=").concat(this.f219.getString(C0343.m2530("NCQve10nJy9CVg=="), "").concat(C0343.m2530("ejYnWVs9eShCTDAnaQ==").concat(this.f232.get(C0343.m2530("NzUyTlAcMA==")).toString().concat(C0343.m2530("aiApXVE2HSIQ").concat(this.f232.get(C0343.m2530("PDA=")).toString()))))))), C0343.m2530("NDYuRA=="), this.f236);
        }
        this.f229.setSelector(android.R.color.transparent);
        this.f229.setAdapter((ListAdapter) new C0198(this, this.f235));
        ((BaseAdapter) this.f229.getAdapter()).notifyDataSetChanged();
        this.f218.setVisibility(0);
        this.f244.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 1);
        _removeScollBar(this.f229);
        this.f231.setVisibility(8);
    }

    public void _removeScollBar(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public void m475(String str, String str2, String str3) {
        try {
            File file = new File(getApplicationContext().getExternalFilesDir(null), C0343.m2530("FAdrYG0ZAA97fQcHAw=="));
            if (!file.exists()) {
                file.mkdirs();
            }
            String path = new File(file, str3).getPath();
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) getApplicationContext().getSystemService(C0343.m2530("NjsoQ102IC9bUSEt"))).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
                request.setDescription(C0343.m2530("ETsxQ1Q6NSJEVjJ6aAMCdQ==") + str2);
                request.setTitle(str2);
                request.allowScanningByMediaScanner();
                request.setNotificationVisibility(1);
                request.setDestinationUri(Uri.fromFile(new File(file, str3)));
                DownloadManager downloadManager = (DownloadManager) getApplicationContext().getSystemService(C0343.m2530("MTsxQ1Q6NSI="));
                long jEnqueue = downloadManager.enqueue(request);
                ProgressDialog progressDialog = new ProgressDialog(this, R.style.CustomProgressDialog);
                progressDialog.setMax(100);
                progressDialog.setIndeterminate(true);
                progressDialog.setCancelable(true);
                progressDialog.setCanceledOnTouchOutside(false);
                progressDialog.setTitle(C0343.m2530("ETsxQ1Q6NSJEVjJ6aAM="));
                progressDialog.setMessage(C0343.m2530("ETsxQ1Q6NSJEVjJ6aAMZdHQ=") + str2 + C0343.m2530("e15MfUo6MzRISyZ0Zh0d"));
                boolean[] zArr = {true};
                progressDialog.setButton(-2, C0343.m2530("FjUoTl05"), new DialogInterfaceOnClickListenerC0194(this, zArr, progressDialog, downloadManager, jEnqueue));
                progressDialog.show();
                Button button = progressDialog.getButton(-2);
                if (button != null) {
                    button.setTextColor(SupportMenu.CATEGORY_MASK);
                }
                new Thread(new RunnableC0199(this, zArr, jEnqueue, downloadManager, progressDialog, str2, path)).start();
                return;
            }
            C0312.m2466(getApplicationContext(), C0343.m2530("GztmQ10hIylfU3U3KUNWMDcyRFc7dCdbWTw4J09UMHpoAxl0"));
        } catch (Exception e) {
            C0312.m2466(getApplicationContext(), C0343.m2530("ECY0Qkp1OyVOTScmI0kCdQ==").concat(e.getMessage()));
        }
    }
}
