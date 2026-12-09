package com.careerwillapp.ABhi;

import android.app.AlertDialog;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.FirebaseApp;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import qgrapx.C0230;
import qgrapx.C0321;
import qgrapx.C0322;
import qgrapx.C0327;
import qgrapx.C0328;
import qgrapx.C0343;
import qgrapx.DialogInterfaceOnClickListenerC0306;
import qgrapx.DialogInterfaceOnClickListenerC0319;
import qgrapx.InterfaceC0228;
import qgrapx.ViewOnClickListenerC0296;
import qgrapx.ViewOnClickListenerC0305;
import qgrapx.ViewOnClickListenerC0307;
import qgrapx.ViewOnClickListenerC0309;

/* JADX INFO: loaded from: classes6.dex */
public class SigninActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: ۥۖۙۥ, reason: contains not printable characters */
    private TextView f399;

    /* JADX INFO: renamed from: ۥۗۗۥ, reason: contains not printable characters */
    private TextInputLayout f400;

    /* JADX INFO: renamed from: ۥۗۘۥ, reason: contains not printable characters */
    private TextView f401;

    /* JADX INFO: renamed from: ۥۗۚۥ, reason: contains not printable characters */
    private TextInputEditText f403;

    /* JADX INFO: renamed from: ۥۗۛۥ, reason: contains not printable characters */
    private MaterialButton f404;

    /* JADX INFO: renamed from: ۥۗۜۥ, reason: contains not printable characters */
    private C0230 f405;

    /* JADX INFO: renamed from: ۥۥ, reason: contains not printable characters */
    private Vibrator f406;

    /* JADX INFO: renamed from: ۥۨۙۥ, reason: contains not printable characters */
    private TextView f407;

    /* JADX INFO: renamed from: ۥۨۛۥ, reason: contains not printable characters */
    private C0230 f409;

    /* JADX INFO: renamed from: ۥۨۜۥ, reason: contains not printable characters */
    private MaterialButton f410;

    /* JADX INFO: renamed from: ۦۖۖ, reason: contains not printable characters */
    private ScrollView f411;

    /* JADX INFO: renamed from: ۦۗۘ, reason: contains not printable characters */
    private TextView f413;

    /* JADX INFO: renamed from: ۦۗۚ, reason: contains not printable characters */
    private TextView f414;

    /* JADX INFO: renamed from: ۦۗۥ, reason: contains not printable characters */
    private LinearLayout f415;

    /* JADX INFO: renamed from: ۦۘۤ, reason: contains not printable characters */
    private SharedPreferences f416;

    /* JADX INFO: renamed from: ۦۘۧ, reason: contains not printable characters */
    private ProgressDialog f418;

    /* JADX INFO: renamed from: ۦۘۨ, reason: contains not printable characters */
    private TimerTask f419;

    /* JADX INFO: renamed from: ۦۚۗ, reason: contains not printable characters */
    private SharedPreferences f421;

    /* JADX INFO: renamed from: ۦۚۛۥ, reason: contains not printable characters */
    private LinearLayout f423;

    /* JADX INFO: renamed from: ۦۚ۟ۥ, reason: contains not printable characters */
    private InterfaceC0228 f424;

    /* JADX INFO: renamed from: ۦۚ۠ۥ, reason: contains not printable characters */
    private InterfaceC0228 f425;

    /* JADX INFO: renamed from: ۦۥ, reason: contains not printable characters */
    private LinearLayout f426;

    /* JADX INFO: renamed from: ۦۨۤۥ, reason: contains not printable characters */
    private TextView f429;

    /* JADX INFO: renamed from: ۦ۫ۜۥ, reason: contains not printable characters */
    private TextInputLayout f430;

    /* JADX INFO: renamed from: ۦ۫۟ۥ, reason: contains not printable characters */
    private TextInputEditText f431;

    /* JADX INFO: renamed from: ۦ۫ۡۥ, reason: contains not printable characters */
    private AlertDialog.Builder f432;

    /* JADX INFO: renamed from: ۦۖ۟, reason: contains not printable characters */
    private Timer f412 = new Timer();

    /* JADX INFO: renamed from: ۦۨۜۥ, reason: contains not printable characters */
    private HashMap<String, Object> f428 = new HashMap<>();

    /* JADX INFO: renamed from: ۥۗۙۥ, reason: contains not printable characters */
    private HashMap<String, Object> f402 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۙۖ, reason: contains not printable characters */
    private HashMap<String, Object> f420 = new HashMap<>();

    /* JADX INFO: renamed from: ۥۨۚۥ, reason: contains not printable characters */
    private HashMap<String, Object> f408 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۘۦ, reason: contains not printable characters */
    private Intent f417 = new Intent();

    /* JADX INFO: renamed from: ۦۚۘ, reason: contains not printable characters */
    private Intent f422 = new Intent();

    /* JADX INFO: renamed from: ۦۥۡ, reason: contains not printable characters */
    private Intent f427 = new Intent();

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.signin);
        m530(bundle);
        FirebaseApp.initializeApp(this);
        m529();
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m530(Bundle bundle) {
        this.f423 = (LinearLayout) findViewById(R.id.top_bg);
        this.f411 = (ScrollView) findViewById(R.id.vscroll1);
        this.f401 = (TextView) findViewById(R.id.welComeTextView);
        this.f407 = (TextView) findViewById(R.id.subTitleTextView);
        this.f426 = (LinearLayout) findViewById(R.id.body);
        this.f430 = (TextInputLayout) findViewById(R.id.textinputlayout3);
        this.f400 = (TextInputLayout) findViewById(R.id.textinputlayout4);
        this.f413 = (TextView) findViewById(R.id.textview7);
        this.f415 = (LinearLayout) findViewById(R.id.linear13);
        this.f404 = (MaterialButton) findViewById(R.id.loginButton);
        this.f414 = (TextView) findViewById(R.id.textview3);
        this.f410 = (MaterialButton) findViewById(R.id.tokenLoginButton);
        this.f431 = (TextInputEditText) findViewById(R.id.edittext2);
        this.f403 = (TextInputEditText) findViewById(R.id.edittext1);
        this.f399 = (TextView) findViewById(R.id.textview10);
        this.f429 = (TextView) findViewById(R.id.textview6);
        this.f409 = new C0230(this);
        this.f416 = getSharedPreferences("a", 0);
        this.f421 = getSharedPreferences("data", 0);
        this.f432 = new AlertDialog.Builder(this);
        this.f406 = (Vibrator) getSystemService("vibrator");
        this.f405 = new C0230(this);
        this.f413.setOnClickListener(new ViewOnClickListenerC0309(this));
        this.f404.setOnClickListener(new ViewOnClickListenerC0307(this));
        this.f410.setOnClickListener(new ViewOnClickListenerC0305(this));
        this.f429.setOnClickListener(new ViewOnClickListenerC0296(this));
        this.f425 = new C0327(this);
        this.f424 = new C0328(this);
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m529() {
        this.f423.setLayoutParams(new LinearLayout.LayoutParams(-1, getResources().getDimensionPixelSize(R.dimen._175sdp)));
        this.f410.setLayoutParams(new LinearLayout.LayoutParams(-1, getResources().getDimensionPixelSize(R.dimen._45sdp)));
        ((LinearLayout.LayoutParams) this.f410.getLayoutParams()).setMargins(getResources().getDimensionPixelSize(R.dimen._20sdp), getResources().getDimensionPixelSize(R.dimen._20sdp), getResources().getDimensionPixelSize(R.dimen._20sdp), getResources().getDimensionPixelSize(R.dimen._20sdp));
        this.f410.setTextSize(0, getResources().getDimension(R.dimen._11ssp));
        this.f404.setLayoutParams(new LinearLayout.LayoutParams(-1, getResources().getDimensionPixelSize(R.dimen._45sdp)));
        ((LinearLayout.LayoutParams) this.f404.getLayoutParams()).setMargins(getResources().getDimensionPixelSize(R.dimen._20sdp), getResources().getDimensionPixelSize(R.dimen._20sdp), getResources().getDimensionPixelSize(R.dimen._20sdp), getResources().getDimensionPixelSize(R.dimen._20sdp));
        this.f404.setTextSize(0, getResources().getDimension(R.dimen._11ssp));
        ((ViewGroup.MarginLayoutParams) this.f430.getLayoutParams()).setMargins(getResources().getDimensionPixelSize(R.dimen._20sdp), getResources().getDimensionPixelSize(R.dimen._30sdp), getResources().getDimensionPixelSize(R.dimen._20sdp), getResources().getDimensionPixelSize(R.dimen._10sdp));
        ((ViewGroup.MarginLayoutParams) this.f400.getLayoutParams()).setMargins(getResources().getDimensionPixelSize(R.dimen._20sdp), getResources().getDimensionPixelSize(R.dimen._10sdp), getResources().getDimensionPixelSize(R.dimen._20sdp), getResources().getDimensionPixelSize(R.dimen._30sdp));
        ((ViewGroup.MarginLayoutParams) this.f414.getLayoutParams()).setMargins(getResources().getDimensionPixelSize(R.dimen._20sdp), getResources().getDimensionPixelSize(R.dimen._20sdp), getResources().getDimensionPixelSize(R.dimen._20sdp), getResources().getDimensionPixelSize(R.dimen._20sdp));
        this.f401.setTextSize(0, getResources().getDimension(R.dimen._25ssp));
        this.f407.setTextSize(0, getResources().getDimension(R.dimen._12ssp));
        this.f414.setTextSize(0, getResources().getDimension(R.dimen._20ssp));
        this.f423.setBackground(new C0321(this));
        this.f423.setElevation(8.0f);
        this.f401.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/roboto_extrabold.ttf"), 1);
        this.f407.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/roboto_regular.ttf"), 0);
        this.f404.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/roboto_bold.ttf"), 0);
        this.f410.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/roboto_bold.ttf"), 0);
        this.f403.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/roboto_regular.ttf"), 0);
        this.f431.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/roboto_regular.ttf"), 0);
        this.f403.setOnEditorActionListener(new C0322(this));
        if (this.f416.contains("password") && this.f416.contains("number")) {
            this.f403.setText(this.f416.getString("password", ""));
            this.f431.setText(this.f416.getString("number", ""));
        }
        _removeScollBar(this.f411);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.f406.vibrate(80L);
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(this);
        materialAlertDialogBuilder.setTitle((CharSequence) "Exit Career Will App...?");
        materialAlertDialogBuilder.setMessage((CharSequence) "Are you sure you want to exit the app? Your unsaved progress may be lost...!");
        materialAlertDialogBuilder.setIcon(R.drawable.exit_to_app_48px);
        materialAlertDialogBuilder.setCancelable(false);
        materialAlertDialogBuilder.setPositiveButton((CharSequence) "Yes, Exit", (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC0319(this));
        materialAlertDialogBuilder.setNegativeButton((CharSequence) "Cancel", (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC0306(this));
        materialAlertDialogBuilder.show();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                if (checkSelfPermission("android.permission.POST_NOTIFICATIONS") == -1) {
                    requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 1111);
                }
            } else if (Build.VERSION.SDK_INT >= 26) {
                String strM2530 = "Channel name 1";
                String strM2531 = "Notification channel";
                NotificationChannel notificationChannel = new NotificationChannel("id 1", strM2530, 5);
                notificationChannel.setDescription(strM2531);
                ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannel);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public void m551(boolean z) {
        if (z) {
            if (this.f418 == null) {
                ProgressDialog progressDialog = new ProgressDialog(this);
                this.f418 = progressDialog;
                progressDialog.setCancelable(false);
                this.f418.setCanceledOnTouchOutside(false);
                this.f418.requestWindowFeature(1);
                this.f418.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            }
            this.f418.setMessage(null);
            this.f418.show();
            View viewInflate = getLayoutInflater().inflate(R.layout.custom_dialog, (ViewGroup) null);
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.linear_base);
            LottieAnimationView lottieAnimationView = (LottieAnimationView) viewInflate.findViewById(R.id.lottieAnimationView);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(Color.parseColor("#00000000"));
            gradientDrawable.setCornerRadius(0.0f);
            linearLayout.setBackground(gradientDrawable);
            this.f418.setContentView(viewInflate);
            lottieAnimationView.setAnimation("anim2.json");
            return;
        }
        ProgressDialog progressDialog2 = this.f418;
        if (progressDialog2 != null) {
            progressDialog2.dismiss();
        }
    }

    public void _removeScollBar(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
    }
}
