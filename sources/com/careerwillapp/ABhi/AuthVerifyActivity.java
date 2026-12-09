package com.careerwillapp.ABhi;

import android.app.ProgressDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.Html;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.firebase.FirebaseApp;
import java.util.Timer;
import java.util.TimerTask;
import qgrapx.C0038;
import qgrapx.C0040;
import qgrapx.C0045;
import qgrapx.C0046;
import qgrapx.C0050;
import qgrapx.C0055;
import qgrapx.C0056;
import qgrapx.C0057;
import qgrapx.C0230;
import qgrapx.C0254;
import qgrapx.C0312;
import qgrapx.C0343;
import qgrapx.DialogInterfaceOnClickListenerC0048;
import qgrapx.DialogInterfaceOnClickListenerC0049;
import qgrapx.InterfaceC0228;
import qgrapx.ViewOnClickListenerC0044;
import qgrapx.ViewOnClickListenerC0052;
import qgrapx.ViewOnClickListenerC0053;
import qgrapx.ViewOnClickListenerC0054;
import qgrapx.ViewOnClickListenerC0232;

/* JADX INFO: loaded from: classes6.dex */
public class AuthVerifyActivity extends AppCompatActivity {
    private LinearLayout O;

    /* JADX INFO: renamed from: ۥۥ, reason: contains not printable characters */
    private Vibrator f0;

    /* JADX INFO: renamed from: ۦۖۖ, reason: contains not printable characters */
    private ScrollView f1;

    /* JADX INFO: renamed from: ۦۖۗ, reason: contains not printable characters */
    private LinearLayout f2;

    /* JADX INFO: renamed from: ۦۖۜ, reason: contains not printable characters */
    private LinearLayout f3;

    /* JADX INFO: renamed from: ۦۗۖ, reason: contains not printable characters */
    private LinearLayout f5;

    /* JADX INFO: renamed from: ۦۗۗ, reason: contains not printable characters */
    private LinearLayout f6;

    /* JADX INFO: renamed from: ۦۗۘ, reason: contains not printable characters */
    private TextView f7;

    /* JADX INFO: renamed from: ۦۗۙ, reason: contains not printable characters */
    private LinearLayout f8;

    /* JADX INFO: renamed from: ۦۗۚ, reason: contains not printable characters */
    private TextView f9;

    /* JADX INFO: renamed from: ۦۗۛ, reason: contains not printable characters */
    private EditText f10;

    /* JADX INFO: renamed from: ۦۗۜ, reason: contains not printable characters */
    private TextView f11;

    /* JADX INFO: renamed from: ۦۗ۟, reason: contains not printable characters */
    private LinearLayout f12;

    /* JADX INFO: renamed from: ۦۗ۠, reason: contains not printable characters */
    private LinearLayout f13;

    /* JADX INFO: renamed from: ۦۗۡ, reason: contains not printable characters */
    private LinearLayout f14;

    /* JADX INFO: renamed from: ۦۗۢ, reason: contains not printable characters */
    private LinearLayout f15;

    /* JADX INFO: renamed from: ۦۗۤ, reason: contains not printable characters */
    private LinearLayout f16;

    /* JADX INFO: renamed from: ۦۗۥ, reason: contains not printable characters */
    private LinearLayout f17;

    /* JADX INFO: renamed from: ۦۗۦ, reason: contains not printable characters */
    private LinearLayout f18;

    /* JADX INFO: renamed from: ۦۗۧ, reason: contains not printable characters */
    private LinearLayout f19;

    /* JADX INFO: renamed from: ۦۗۨ, reason: contains not printable characters */
    private LinearLayout f20;

    /* JADX INFO: renamed from: ۦۗ۫, reason: contains not printable characters */
    private TextView f21;

    /* JADX INFO: renamed from: ۦۗ۬, reason: contains not printable characters */
    private LinearLayout f22;

    /* JADX INFO: renamed from: ۦۘۢ, reason: contains not printable characters */
    private InterfaceC0228 f23;

    /* JADX INFO: renamed from: ۦۘۤ, reason: contains not printable characters */
    private SharedPreferences f24;

    /* JADX INFO: renamed from: ۦۘۥ, reason: contains not printable characters */
    private C0230 f25;

    /* JADX INFO: renamed from: ۦۘۧ, reason: contains not printable characters */
    private ProgressDialog f27;

    /* JADX INFO: renamed from: ۦۘۨ, reason: contains not printable characters */
    private TimerTask f28;

    /* JADX INFO: renamed from: ۦۘ۫, reason: contains not printable characters */
    private TextView f29;

    /* JADX INFO: renamed from: ۦۘ۬, reason: contains not printable characters */
    private TextView f30;

    /* JADX INFO: renamed from: ۦۤۥ, reason: contains not printable characters */
    private LinearLayout f31;

    /* JADX INFO: renamed from: ۦۥ, reason: contains not printable characters */
    private LinearLayout f32;

    /* JADX INFO: renamed from: ۦۥۥ, reason: contains not printable characters */
    private ImageView f33;

    /* JADX INFO: renamed from: ۦۖ۟, reason: contains not printable characters */
    private Timer f4 = new Timer();

    /* JADX INFO: renamed from: ۦۘۦ, reason: contains not printable characters */
    private Intent f26 = new Intent();

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.auth_verify);
        m363(bundle);
        FirebaseApp.initializeApp(this);
        m362();
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m363(Bundle bundle) {
        this.f32 = (LinearLayout) findViewById(R.id.body);
        this.f3 = (LinearLayout) findViewById(R.id.topBar);
        this.f31 = (LinearLayout) findViewById(R.id.linear15);
        this.f1 = (ScrollView) findViewById(R.id.vscroll1);
        this.f2 = (LinearLayout) findViewById(R.id.how_to_linear);
        this.f21 = (TextView) findViewById(R.id.app_name_bar);
        this.f22 = (LinearLayout) findViewById(R.id.topBarSpace);
        this.f33 = (ImageView) findViewById(R.id.imageview2);
        this.f16 = (LinearLayout) findViewById(R.id.linear2);
        this.f14 = (LinearLayout) findViewById(R.id.auth_linear1);
        this.f15 = (LinearLayout) findViewById(R.id.boader_linear1);
        this.f19 = (LinearLayout) findViewById(R.id.auth_linear3);
        this.f20 = (LinearLayout) findViewById(R.id.linear12);
        this.f17 = (LinearLayout) findViewById(R.id.linear13);
        this.O = (LinearLayout) findViewById(R.id.auth_linear2);
        this.f18 = (LinearLayout) findViewById(R.id.paste_button);
        this.f10 = (EditText) findViewById(R.id.edittext1);
        this.f11 = (TextView) findViewById(R.id.textview2);
        this.f8 = (LinearLayout) findViewById(R.id.activate_button);
        this.f9 = (TextView) findViewById(R.id.textview3);
        this.f12 = (LinearLayout) findViewById(R.id.linear16);
        this.f13 = (LinearLayout) findViewById(R.id.linear17);
        this.f6 = (LinearLayout) findViewById(R.id.button);
        this.f7 = (TextView) findViewById(R.id.textview7);
        this.f5 = (LinearLayout) findViewById(R.id.button2);
        this.f30 = (TextView) findViewById(R.id.textview8);
        this.f29 = (TextView) findViewById(R.id.textview5);
        this.f24 = getSharedPreferences(C0343.m2530("NA=="), 0);
        this.f25 = new C0230(this);
        this.f0 = (Vibrator) getSystemService(C0343.m2530("Iz0kX1khOzQ="));
        this.f33.setOnClickListener(new ViewOnClickListenerC0232(this));
        this.f18.setOnClickListener(new ViewOnClickListenerC0053(this));
        this.f8.setOnClickListener(new ViewOnClickListenerC0054(this));
        this.f6.setOnClickListener(new ViewOnClickListenerC0052(this));
        this.f5.setOnClickListener(new ViewOnClickListenerC0044(this));
        this.f23 = new C0045(this);
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m362() {
        this.f14.setBackground(new C0046(this).m2169(30, 2, getResources().getColor(R.color.border), getResources().getColor(R.color.linearHighlight)));
        this.O.setBackground(new C0254(this).m2439(30, 2, getResources().getColor(R.color.linearHighlight), getResources().getColor(R.color.border)));
        this.f19.setBackground(new C0040(this).m2164(30, 2, getResources().getColor(R.color.border), getResources().getColor(R.color.linearHighlight)));
        this.f8.setBackground(new C0056(this).m2172(30, -10401301));
        this.f18.setBackground(new C0055(this).m2171(30, getResources().getColor(R.color.onBackground)));
        this.f6.setBackground(new C0057(this).m2173(30, -15681151));
        this.f5.setBackground(new C0050(this).m2170(30, -680437));
        this.f10.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUhAISYnT1c5MGhZTDM=")), 1);
        this.f21.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 1);
        this.f11.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 1);
        this.f9.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 1);
        this.f29.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 0);
        this.f29.setText(Html.fromHtml(C0343.m2530("t87mwoDadHpPBh07MQ1MOnQBSEx1DSlYSnUVM1lQdR8jVAR6NngRWidqek9Ka2VoDWw0JGZCVnVoJBN/MDojX1khMWZsTSE8ZmZdLGhpTwZ1NSRCTjBoJF8GZ3pmblc4JCpITDB0MkVddScvQEg5MWZZWSY/bl4RaTY0Ewt7dAVCSCx0P0JNJ3QHWEw9dA1IQWk2NBMMe3QWTEshMWZETHU1JEJOMHQnQ1x1ICddGGk2eHtdJz0gVBgUITJFGB4xPxEXN2p6T0praCRfBmk9eGNXITF8DW0mMWZZUDB0NUxVMHQiSE48NyMNXjomZkxUOXQ1WV0lJ2ZZV3UxKF5NJzFmXk02NyNeSzMhKg1OMCYvS1E2NTJEVzt6egJRaw==")));
        this.f2.setBackground(new C0038(this).m2162(30, 2, getResources().getColor(R.color.border), getResources().getColor(R.color.linearHighlight)));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        m374(false);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m374(false);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.f0.vibrate(80L);
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(this);
        materialAlertDialogBuilder.setTitle((CharSequence) C0343.m2530("ECwvWRgWNTRIXSd0EURUOXQHXUh7emgS"));
        materialAlertDialogBuilder.setMessage((CharSequence) C0343.m2530("FCYjDUE6IWZeTScxZlRXIHQxTFYhdDJCGDAsL1kYITwjDVklJHkNYTohNA1NOycnW10xdDZfVzImI15LdTknVBg3MWZBVyYgaAMWdA=="));
        materialAlertDialogBuilder.setIcon(R.drawable.exit_to_app_48px);
        materialAlertDialogBuilder.setCancelable(false);
        materialAlertDialogBuilder.setPositiveButton((CharSequence) C0343.m2530("DDE1ARgQLC9Z"), (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC0048(this));
        materialAlertDialogBuilder.setNegativeButton((CharSequence) C0343.m2530("FjUoTl05"), (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC0049(this));
        materialAlertDialogBuilder.show();
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public void m374(boolean z) {
        if (z) {
            if (this.f27 == null) {
                ProgressDialog progressDialog = new ProgressDialog(this);
                this.f27 = progressDialog;
                progressDialog.setCancelable(false);
                this.f27.setCanceledOnTouchOutside(false);
                this.f27.requestWindowFeature(1);
                this.f27.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            }
            this.f27.setMessage(null);
            this.f27.show();
            View viewInflate = getLayoutInflater().inflate(R.layout.custom_dialog, (ViewGroup) null);
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.linear_base);
            LottieAnimationView lottieAnimationView = (LottieAnimationView) viewInflate.findViewById(R.id.lottieAnimationView);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(Color.parseColor(C0343.m2530("dmR2HQhlZHYd")));
            gradientDrawable.setCornerRadius(0.0f);
            linearLayout.setBackground(gradientDrawable);
            this.f27.setContentView(viewInflate);
            lottieAnimationView.setAnimation(C0343.m2530("NDovQAp7PjVCVg=="));
            return;
        }
        ProgressDialog progressDialog2 = this.f27;
        if (progressDialog2 != null) {
            progressDialog2.dismiss();
        }
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public void m373(TextView textView) {
        ClipData primaryClip = ((ClipboardManager) getSystemService(C0343.m2530("NjgvXVo6NTRJ"))).getPrimaryClip();
        if (primaryClip != null) {
            textView.setText(primaryClip.getItemAt(0).getText().toString());
        } else {
            C0312.m2466(getApplicationContext(), C0343.m2530("FjgvXVo6NTRJGDwnZkhVJSA/AxZ7dQ=="));
        }
    }
}
