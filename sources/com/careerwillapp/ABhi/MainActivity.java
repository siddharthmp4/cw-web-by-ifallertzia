package com.careerwillapp.ABhi;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Base64;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.media3.exoplayer.Renderer;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.material.snackbar.Snackbar;
import com.google.firebase.FirebaseApp;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import qgrapx.C0126;
import qgrapx.C0136;
import qgrapx.C0155;
import qgrapx.C0156;
import qgrapx.C0160;
import qgrapx.C0161;
import qgrapx.C0164;
import qgrapx.C0230;
import qgrapx.C0266;
import qgrapx.C0312;
import qgrapx.C0343;
import qgrapx.C0344;
import qgrapx.C0345;
import qgrapx.InterfaceC0228;
import qgrapx.ViewOnClickListenerC0159;

/* JADX INFO: loaded from: classes6.dex */
public class MainActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: ۥۡ۠ۥ, reason: contains not printable characters */
    private InterfaceC0228 f190;

    /* JADX INFO: renamed from: ۦۗۚ, reason: contains not printable characters */
    private TextView f192;

    /* JADX INFO: renamed from: ۦۗۜ, reason: contains not printable characters */
    private TextView f193;

    /* JADX INFO: renamed from: ۦۘۤ, reason: contains not printable characters */
    private SharedPreferences f194;

    /* JADX INFO: renamed from: ۦۘۨ, reason: contains not printable characters */
    private TimerTask f196;

    /* JADX INFO: renamed from: ۦۚۙ, reason: contains not printable characters */
    private C0230 f199;

    /* JADX INFO: renamed from: ۦۛۧ, reason: contains not printable characters */
    private InterfaceC0228 f201;

    /* JADX INFO: renamed from: ۦۜۥ, reason: contains not printable characters */
    private LinearLayout f202;

    /* JADX INFO: renamed from: ۦۢۡ, reason: contains not printable characters */
    private LinearLayout f203;

    /* JADX INFO: renamed from: ۦۤۤۥ, reason: contains not printable characters */
    private C0230 f206;

    /* JADX INFO: renamed from: ۦۤۨ, reason: contains not printable characters */
    private LinearLayout f207;

    /* JADX INFO: renamed from: ۦۥۥ, reason: contains not printable characters */
    private ImageView f208;

    /* JADX INFO: renamed from: ۦ۫۟, reason: contains not printable characters */
    private TimerTask f212;

    /* JADX INFO: renamed from: ۦ۫۠, reason: contains not printable characters */
    private OnCompleteListener f213;

    /* JADX INFO: renamed from: ۦ۫ۡ, reason: contains not printable characters */
    private InterfaceC0228 f214;

    /* JADX INFO: renamed from: ۦ۫ۤ, reason: contains not printable characters */
    private C0230 f216;

    /* JADX INFO: renamed from: ۦۖ۟, reason: contains not printable characters */
    private Timer f191 = new Timer();

    /* JADX INFO: renamed from: ۦۨۨ, reason: contains not printable characters */
    private boolean f211 = false;

    /* JADX INFO: renamed from: ۦۨۦ, reason: contains not printable characters */
    private boolean f209 = false;

    /* JADX INFO: renamed from: ۦۙۖ, reason: contains not printable characters */
    private HashMap<String, Object> f197 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۢ۫, reason: contains not printable characters */
    private double f204 = 0.0d;

    /* JADX INFO: renamed from: ۦۤ۠ۥ, reason: contains not printable characters */
    private boolean f205 = false;

    /* JADX INFO: renamed from: ۦۨۧ, reason: contains not printable characters */
    private HashMap<String, Object> f210 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۚ۫, reason: contains not printable characters */
    private ArrayList<HashMap<String, Object>> f200 = new ArrayList<>();

    /* JADX INFO: renamed from: ۦۘۦ, reason: contains not printable characters */
    private Intent f195 = new Intent();

    /* JADX INFO: renamed from: ۦۚۘ, reason: contains not printable characters */
    private Intent f198 = new Intent();

    /* JADX INFO: renamed from: ۦ۫ۢ, reason: contains not printable characters */
    private Intent f215 = new Intent();

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.main);
        m446(bundle);
        FirebaseApp.initializeApp(this);
        m445();
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m446(Bundle bundle) {
        this.f207 = (LinearLayout) findViewById(R.id.linear3);
        this.f203 = (LinearLayout) findViewById(R.id.linear4);
        this.f208 = (ImageView) findViewById(R.id.imageview2);
        this.f202 = (LinearLayout) findViewById(R.id.linear5);
        this.f193 = (TextView) findViewById(R.id.textview2);
        this.f192 = (TextView) findViewById(R.id.textview3);
        this.f199 = new C0230(this);
        this.f194 = getSharedPreferences(C0343.m2530("NA=="), 0);
        this.f206 = new C0230(this);
        this.f216 = new C0230(this);
        this.f201 = new C0136(this);
        this.f190 = new C0161(this);
        this.f213 = new C0164(this);
        this.f214 = new C0156(this);
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m445() {
        if (this.f194.getString(C0343.m2530("NCEyRXMwLQ=="), "").length() != 16) {
            this.f194.edit().remove(C0343.m2530("NCEyRXMwLQ==")).commit();
        }
        this.f194.edit().putString(C0343.m2530("NgIjX0s8Oyg="), C0343.m2530("ZGFoHwl7ZHA=")).commit();
        if (this.f209) {
            return;
        }
        this.f209 = true;
        if (C0312.m2467(getApplicationContext())) {
            FirebaseMessaging.getInstance().subscribeToTopic(C0343.m2530("NDgq")).addOnCompleteListener(new C0155(this));
        } else {
            C0312.m2466(getApplicationContext(), C0343.m2530("GztmZFYhMTRDXSF0BUJWOzElWVE6OmgDFg=="));
        }
        String packageName = getApplicationContext().getPackageName();
        if (getResources().getString(R.string.app_name).equals(C0343.m2530("FjU0SF0ndBFEVDk=")) && packageName.equals(C0343.m2530("NjsrA1s0JiNISiI9KkFZJSRobHo9PQ=="))) {
            if (getIntent().hasExtra(C0343.m2530("MCwyX1kRNTJMbjQ4M0g="))) {
                String stringExtra = getIntent().getStringExtra(C0343.m2530("MCwyX1kRNTJMbjQ4M0g="));
                if (stringExtra.contains(C0343.m2530("PSAyXUs="))) {
                    startActivity(new Intent(C0343.m2530("NDoiX1c8MGhEViExKFkWNDcyRFc7ehBkfQI="), Uri.parse(stringExtra)));
                    finishAffinity();
                } else {
                    startActivity(new Intent(getApplicationContext(), (Class<?>) MainActivity.class));
                    m456();
                }
            } else {
                m456();
            }
        } else {
            finishAffinity();
        }
        if (C0312.m2467(getApplicationContext())) {
            FirebaseMessaging.getInstance().subscribeToTopic(C0343.m2530("NDgq")).addOnCompleteListener(new C0266(this));
        } else {
            C0312.m2466(getApplicationContext(), C0343.m2530("GztmZFYhMTRDXSF0BUJWOzElWVE6OmgDFg=="));
        }
        String string = Settings.Secure.getString(getContentResolver(), C0343.m2530("NDoiX1c8MBlEXA=="));
        if (string == null || string.isEmpty() || string.equals(C0343.m2530("bGNxGVxgYiIbAGcxcxkBNg=="))) {
            StringBuilder sb = new StringBuilder(C0343.m2530("MzUqQVo0Ny0A"));
            sb.append(UUID.nameUUIDFromBytes((String.valueOf(Build.MODEL) + Build.MANUFACTURER + Build.BOARD).getBytes()).toString());
            string = sb.toString();
        }
        this.f194.edit().putString(C0343.m2530("JzUoSVc4Cy9J"), string).commit();
        this.f194.edit().putString(C0343.m2530("MTEwRFswGSlJXTk="), Build.MODEL).commit();
        this.f194.edit().putString(C0343.m2530("MTEwRFswAiNfSzw7KA=="), String.valueOf(Build.VERSION.SDK_INT)).commit();
        this.f194.edit().putString(C0343.m2530("MTEwRFswAClGXTs="), C0345.m2533(152)).commit();
        this.f193.setTextSize(0, getResources().getDimension(R.dimen._16ssp));
        this.f192.setTextSize(0, getResources().getDimension(R.dimen._25ssp));
        this.f208.setLayoutParams(new LinearLayout.LayoutParams(getResources().getDimensionPixelSize(R.dimen._150sdp), getResources().getDimensionPixelSize(R.dimen._150sdp)));
        this.f193.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 0);
        this.f192.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUhAISYnT1c5MGhZTDM=")), 1);
        File file = new File(getApplicationContext().getExternalFilesDir(null), C0343.m2530("FAdrYG0ZAA97fQcHAw=="));
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.f208.setColorFilter(getResources().getColor(R.color.primaryColor), PorterDuff.Mode.MULTIPLY);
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
        Window window = getWindow();
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(getResources().getColor(R.color.background));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        TimerTask timerTask = this.f212;
        if (timerTask != null) {
            timerTask.cancel();
        }
        TimerTask timerTask2 = this.f196;
        if (timerTask2 != null) {
            timerTask2.cancel();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f211 = true;
        TimerTask timerTask = this.f212;
        if (timerTask != null) {
            timerTask.cancel();
        }
        TimerTask timerTask2 = this.f196;
        if (timerTask2 != null) {
            timerTask2.cancel();
        }
    }

    /* JADX INFO: renamed from: ۦۖ۫, reason: contains not printable characters */
    public void m460() {
        if (this.f211 || isFinishing()) {
            return;
        }
        if (C0312.m2467(getApplicationContext())) {
            this.f194.edit().putString(C0343.m2530("JiAnX0w0JC8="), C0343.m2530("YDEkHgFmMSMUDTM1JBoMY2wnGgExZX4a")).commit();
            String string = this.f194.getString(C0343.m2530("ITst"), "");
            String string2 = this.f194.getString(C0343.m2530("NCQ2e10n"), "");
            String string3 = this.f194.getString(C0343.m2530("NiMtSEE="), "");
            String string4 = this.f194.getString(C0343.m2530("NCEyRXMwLQ=="), "");
            HashMap<String, Object> mapM2279 = C0126.m2279(this.f194.getString(C0343.m2530("JzUoSVc4Cy9J"), ""), string, string2, string3);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
            String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
            mapM2279.put(C0343.m2530("GDUidRUUITJFFR4xPw=="), strEncodeToString);
            mapM2279.put(C0343.m2530("GDUidRUUITJFFQY9IUNZISE0SA=="), strM2532);
            mapM2279.put(C0343.m2530("DXkHWEw9eQ1IQQ=="), string4);
            this.f206.m2430(mapM2279);
            this.f206.m2429(C0343.m2530("EhES"), this.f194.getString(C0343.m2530("PTsrSHklPQ=="), "").concat(C0343.m2530("ejknSUA0Ni5EFw==").concat(this.f194.getString(C0343.m2530("JiAnX0w0JC8="), "").concat(C0343.m2530("ejAjWVk8ODU=")))), C0343.m2530("NDYuRA=="), this.f190);
            return;
        }
        Snackbar.make(this.f192, C0343.m2530("BTgjTEswdCVFXTY/ZlRXICZmRFYhMTRDXSF0JUJWOzElWVE6OmgDFnQ="), -1).setAction(C0343.m2530("Gh8="), new ViewOnClickListenerC0159(this)).show();
    }

    /* JADX INFO: renamed from: ۦۖۨ, reason: contains not printable characters */
    private void m456() {
        TimerTask timerTask = this.f212;
        if (timerTask != null) {
            timerTask.cancel();
        }
        C0160 c0160 = new C0160(this);
        this.f212 = c0160;
        this.f191.scheduleAtFixedRate(c0160, 0L, Renderer.DEFAULT_DURATION_TO_PROGRESS_US);
    }
}
