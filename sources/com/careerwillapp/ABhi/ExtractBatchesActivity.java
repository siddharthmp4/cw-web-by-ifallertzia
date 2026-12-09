package com.careerwillapp.ABhi;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.firebase.FirebaseApp;
import com.google.gson.Gson;
import java.util.Calendar;
import java.util.HashMap;
import qgrapx.C0026;
import qgrapx.C0077;
import qgrapx.C0109;
import qgrapx.C0126;
import qgrapx.C0343;
import qgrapx.DialogInterfaceOnClickListenerC0105;
import qgrapx.DialogInterfaceOnClickListenerC0106;
import qgrapx.DialogInterfaceOnClickListenerC0107;
import qgrapx.DialogInterfaceOnClickListenerC0110;
import qgrapx.DialogInterfaceOnClickListenerC0111;
import qgrapx.ViewOnClickListenerC0076;
import qgrapx.ViewOnClickListenerC0079;

/* JADX INFO: loaded from: classes6.dex */
public class ExtractBatchesActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: ۥۥ, reason: contains not printable characters */
    private Vibrator f89;

    /* JADX INFO: renamed from: ۦۘۤ, reason: contains not printable characters */
    private SharedPreferences f90;

    /* JADX INFO: renamed from: ۦۙ۟, reason: contains not printable characters */
    private Toolbar f91;

    /* JADX INFO: renamed from: ۦۙ۠, reason: contains not printable characters */
    private AppBarLayout f92;

    /* JADX INFO: renamed from: ۦۚۗ, reason: contains not printable characters */
    private SharedPreferences f93;

    /* JADX INFO: renamed from: ۦۡ۫, reason: contains not printable characters */
    private HorizontalScrollView f96;

    /* JADX INFO: renamed from: ۦۢۗ, reason: contains not printable characters */
    private ExtendedFloatingActionButton f99;

    /* JADX INFO: renamed from: ۦۢۘ, reason: contains not printable characters */
    private LinearLayout f100;

    /* JADX INFO: renamed from: ۦۢۙ, reason: contains not printable characters */
    private NestedScrollView f101;

    /* JADX INFO: renamed from: ۦۢۛ, reason: contains not printable characters */
    private LinearLayout f103;

    /* JADX INFO: renamed from: ۦۤ۬ۥ, reason: contains not printable characters */
    private TextView f104;

    /* JADX INFO: renamed from: ۦۧۥ, reason: contains not printable characters */
    private CoordinatorLayout f105;

    /* JADX INFO: renamed from: ۦۢۖ, reason: contains not printable characters */
    private String f98 = "";

    /* JADX INFO: renamed from: ۦۢۚ, reason: contains not printable characters */
    private String f102 = "";

    /* JADX INFO: renamed from: ۦۚۤ, reason: contains not printable characters */
    private HashMap<String, Object> f95 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۡ۬, reason: contains not printable characters */
    private Calendar f97 = Calendar.getInstance();

    /* JADX INFO: renamed from: ۦۚۘ, reason: contains not printable characters */
    private Intent f94 = new Intent();

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.extract_batches);
        m400(bundle);
        FirebaseApp.initializeApp(this);
        m399();
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m400(Bundle bundle) {
        this.f92 = (AppBarLayout) findViewById(R.id._app_bar);
        this.f105 = (CoordinatorLayout) findViewById(R.id._coordinator);
        Toolbar toolbar = (Toolbar) findViewById(R.id._toolbar);
        this.f91 = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        this.f91.setNavigationOnClickListener(new ViewOnClickListenerC0079(this));
        this.f99 = (ExtendedFloatingActionButton) findViewById(R.id._fab);
        this.f103 = (LinearLayout) findViewById(R.id.logs_layout);
        this.f100 = (LinearLayout) findViewById(R.id.logs);
        this.f101 = (NestedScrollView) findViewById(R.id.vscroll1);
        this.f96 = (HorizontalScrollView) findViewById(R.id.hscroll2);
        this.f104 = (TextView) findViewById(R.id.log_textview);
        this.f93 = getSharedPreferences(C0343.m2530("MTUyTA=="), 0);
        this.f90 = getSharedPreferences(C0343.m2530("NA=="), 0);
        this.f89 = (Vibrator) getSystemService(C0343.m2530("Iz0kX1khOzQ="));
        this.f99.setOnClickListener(new ViewOnClickListenerC0076(this));
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m399() {
        this.f99.setBackgroundColor(getResources().getColor(R.color.primaryColor));
        HashMap<String, Object> map = (HashMap) new Gson().fromJson(this.f93.getString(C0343.m2530("PTsrSGgnMTBEVyAnAkxMNA=="), ""), new C0077(this).getType());
        this.f95 = map;
        setTitle(map.get(C0343.m2530("NzUyTlAbNStI")).toString());
        _removeScollBar(this.f101);
        _removeScollBar(this.f96);
        String string = this.f90.getString(C0343.m2530("ITst"), "");
        String string2 = this.f90.getString(C0343.m2530("NCQ2e10n"), "");
        String string3 = this.f90.getString(C0343.m2530("NiMtSEE="), "");
        String string4 = this.f90.getString(C0343.m2530("NCQvZVcmIA=="), "");
        String string5 = this.f90.getString(C0343.m2530("NCQve10nJy9CVg=="), "");
        String string6 = this.f90.getString(C0343.m2530("MTsxQ1Q6NSJsSDw="), "");
        C0109.m2269(this.f95, C0126.m2279(string4, string, string2, string3), string4, string5, string6, this.f104, this.f101, this, new C0026(this));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.f89.vibrate(80L);
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(this);
        materialAlertDialogBuilder.setTitle((CharSequence) C0343.m2530("BiApXRgQLDJfWTYgL0Nfe3poEg=="));
        materialAlertDialogBuilder.setMessage((CharSequence) C0343.m2530("FCYjDUE6IWZeTScxZlRXIHQxTFYhdDJCGCYgKV0YNzUyTlB1MT5ZSjQ3MkRWMnpoAwdq"));
        materialAlertDialogBuilder.setIcon(R.drawable.description_40px);
        materialAlertDialogBuilder.setCancelable(false);
        materialAlertDialogBuilder.setPositiveButton((CharSequence) C0343.m2530("DDE1ARgGICld"), (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC0110(this));
        materialAlertDialogBuilder.setNegativeButton((CharSequence) C0343.m2530("FjUoTl05"), (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC0111(this));
        materialAlertDialogBuilder.show();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuItem menuItemAdd = menu.add(0, 1, 0, C0343.m2530("BiApXQ=="));
        menuItemAdd.setIcon(R.drawable.stop_circle_40px);
        menuItemAdd.setShowAsAction(2);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 1) {
            onBackPressed();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    public void _removeScollBar(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
    }

    /* JADX INFO: renamed from: ۦۢۥ, reason: contains not printable characters */
    public void m407(String str) {
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(this);
        materialAlertDialogBuilder.setTitle((CharSequence) C0343.m2530("BjEqSFshdAldTDw7KF4="));
        materialAlertDialogBuilder.setMessage((CharSequence) (C0343.m2530("AjUoWRghO2ZeUDQmIw1MPT01DV48OCMSMl8=") + str));
        materialAlertDialogBuilder.setPositiveButton((CharSequence) C0343.m2530("GiQjQw=="), (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC0106(this, str));
        materialAlertDialogBuilder.setNegativeButton((CharSequence) C0343.m2530("BjwnX10="), (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC0107(this, str));
        materialAlertDialogBuilder.setNeutralButton((CharSequence) C0343.m2530("FjgpXl0="), (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC0105(this));
        materialAlertDialogBuilder.show();
    }
}
