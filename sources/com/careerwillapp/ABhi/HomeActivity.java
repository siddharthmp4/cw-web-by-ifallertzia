package com.careerwillapp.ABhi;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;
import com.bumptech.glide.Glide;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.firebase.FirebaseApp;
import de.hdodenhof.circleimageview.CircleImageView;
import qgrapx.C0112;
import qgrapx.C0114;
import qgrapx.C0121;
import qgrapx.C0127;
import qgrapx.C0128;
import qgrapx.C0343;
import qgrapx.DialogInterfaceOnClickListenerC0113;
import qgrapx.DialogInterfaceOnClickListenerC0116;
import qgrapx.DialogInterfaceOnClickListenerC0117;
import qgrapx.DialogInterfaceOnClickListenerC0118;
import qgrapx.DialogInterfaceOnClickListenerC0119;
import qgrapx.DialogInterfaceOnClickListenerC0124;
import qgrapx.ViewOnClickListenerC0120;
import qgrapx.ViewOnClickListenerC0122;
import qgrapx.ViewOnClickListenerC0123;
import qgrapx.ViewOnClickListenerC0333;

/* JADX INFO: loaded from: classes6.dex */
public class HomeActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: ۥۥ, reason: contains not printable characters */
    private Vibrator f124;

    /* JADX INFO: renamed from: ۦۖۜ, reason: contains not printable characters */
    private LinearLayout f125;

    /* JADX INFO: renamed from: ۦۗۜ, reason: contains not printable characters */
    private TextView f126;

    /* JADX INFO: renamed from: ۦۗۤ, reason: contains not printable characters */
    private LinearLayout f127;

    /* JADX INFO: renamed from: ۦۗ۫, reason: contains not printable characters */
    private TextView f128;

    /* JADX INFO: renamed from: ۦۗ۬, reason: contains not printable characters */
    private LinearLayout f129;

    /* JADX INFO: renamed from: ۦۘۤ, reason: contains not printable characters */
    private SharedPreferences f130;

    /* JADX INFO: renamed from: ۦۤۢ, reason: contains not printable characters */
    private LinearLayout f132;

    /* JADX INFO: renamed from: ۦۤۦ, reason: contains not printable characters */
    private ViewPager f133;

    /* JADX INFO: renamed from: ۦۤۨ, reason: contains not printable characters */
    private LinearLayout f134;

    /* JADX INFO: renamed from: ۦۥ, reason: contains not printable characters */
    private LinearLayout f135;

    /* JADX INFO: renamed from: ۦۥۧ, reason: contains not printable characters */
    private ImageView f137;

    /* JADX INFO: renamed from: ۦۥۨ, reason: contains not printable characters */
    private LinearLayout f138;

    /* JADX INFO: renamed from: ۦۥ۫, reason: contains not printable characters */
    private BottomNavigationView f139;

    /* JADX INFO: renamed from: ۦۥ۬, reason: contains not printable characters */
    private C0114 f140;

    /* JADX INFO: renamed from: ۦۦۖ, reason: contains not printable characters */
    private LinearLayout f141;

    /* JADX INFO: renamed from: ۦۦۗ, reason: contains not printable characters */
    private LinearLayout f142;

    /* JADX INFO: renamed from: ۦۦۘ, reason: contains not printable characters */
    private LinearLayout f143;

    /* JADX INFO: renamed from: ۦۦۙ, reason: contains not printable characters */
    private ImageView f144;

    /* JADX INFO: renamed from: ۦۦۚ, reason: contains not printable characters */
    private LinearLayout f145;

    /* JADX INFO: renamed from: ۦۦۛ, reason: contains not printable characters */
    private LinearLayout f146;

    /* JADX INFO: renamed from: ۦۦۜ, reason: contains not printable characters */
    private LinearLayout f147;

    /* JADX INFO: renamed from: ۦۦ۟, reason: contains not printable characters */
    private CircleImageView f148;

    /* JADX INFO: renamed from: ۦۨۥ, reason: contains not printable characters */
    private TextView f149;

    /* JADX INFO: renamed from: ۦۚۘ, reason: contains not printable characters */
    private Intent f131 = new Intent();

    /* JADX INFO: renamed from: ۦۥۡ, reason: contains not printable characters */
    private Intent f136 = new Intent();

    /* JADX INFO: renamed from: ۥۡۜۥ, reason: contains not printable characters */
    private Intent f123 = new Intent();

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.home);
        m413(bundle);
        FirebaseApp.initializeApp(this);
        m412();
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m413(Bundle bundle) {
        this.f135 = (LinearLayout) findViewById(R.id.body);
        this.f125 = (LinearLayout) findViewById(R.id.topBar);
        this.f132 = (LinearLayout) findViewById(R.id.spacelinear1);
        this.f145 = (LinearLayout) findViewById(R.id.linear54);
        this.f146 = (LinearLayout) findViewById(R.id.spacelinear2);
        this.f143 = (LinearLayout) findViewById(R.id.frame);
        this.f144 = (ImageView) findViewById(R.id.menu_btn);
        this.f128 = (TextView) findViewById(R.id.app_name_bar);
        this.f129 = (LinearLayout) findViewById(R.id.topBarSpace);
        this.f148 = (CircleImageView) findViewById(R.id.circleimageview1);
        this.f147 = (LinearLayout) findViewById(R.id.linear56);
        this.f141 = (LinearLayout) findViewById(R.id.linear57);
        this.f142 = (LinearLayout) findViewById(R.id.button1);
        this.f137 = (ImageView) findViewById(R.id.imageview1);
        this.f149 = (TextView) findViewById(R.id.textview1);
        this.f126 = (TextView) findViewById(R.id.textview2);
        this.f127 = (LinearLayout) findViewById(R.id.linear2);
        this.f134 = (LinearLayout) findViewById(R.id.linear3);
        this.f138 = (LinearLayout) findViewById(R.id.background);
        this.f139 = (BottomNavigationView) findViewById(R.id.bottomnavigation1);
        this.f133 = (ViewPager) findViewById(R.id.viewpager1);
        this.f140 = new C0114(this, getApplicationContext(), getSupportFragmentManager());
        this.f130 = getSharedPreferences(C0343.m2530("NA=="), 0);
        this.f124 = (Vibrator) getSystemService(C0343.m2530("Iz0kX1khOzQ="));
        this.f144.setOnClickListener(new ViewOnClickListenerC0123(this));
        this.f148.setOnClickListener(new ViewOnClickListenerC0122(this));
        this.f141.setOnClickListener(new ViewOnClickListenerC0120(this));
        this.f142.setOnClickListener(new ViewOnClickListenerC0333(this));
        this.f139.setOnNavigationItemSelectedListener(new C0121(this));
        this.f133.addOnPageChangeListener(new C0112(this));
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m412() {
        this.f139.getMenu().add(0, 0, 0, C0343.m2530("GC1mb1khNy4=")).setIcon(R.drawable.house_40px);
        this.f139.getMenu().add(0, 1, 0, C0343.m2530("FDgqDXo0ICVF")).setIcon(R.drawable.batch_prediction_40px);
        this.f139.getMenu().add(0, 2, 0, C0343.m2530("HT01WVcnLQ==")).setIcon(R.drawable.history_40px);
        this.f139.getMenu().add(0, 3, 0, C0343.m2530("EzUwQk0nPTJI")).setIcon(R.drawable.heart_plus_40px);
        this.f140.m2277(4);
        this.f133.setAdapter(this.f140);
        this.f133.setCurrentItem(0);
        this.f133.getAdapter().notifyDataSetChanged();
        SharedPreferences sharedPreferences = this.f130;
        if (sharedPreferences.contains(sharedPreferences.getString(C0343.m2530("NgIjX0s8Oyg="), ""))) {
            if (this.f130.getString(C0343.m2530("NDooQk07NyNAXTsgEERLPDYqSA=="), "").equals(C0343.m2530("ISYzSA=="))) {
                this.f124.vibrate(80L);
                View viewInflate = getLayoutInflater().inflate(R.layout.image_banner, (ViewGroup) null);
                ImageView imageView = (ImageView) viewInflate.findViewById(R.id.bannerImage);
                TextView textView = (TextView) viewInflate.findViewById(R.id.titleText);
                TextView textView2 = (TextView) viewInflate.findViewById(R.id.messageText);
                textView.setText(this.f130.getString(C0343.m2530("NDooQk07NyNAXTsgEkRMOTE="), ""));
                textView2.setText(this.f130.getString(C0343.m2530("NDooQk07NyNAXTsgAkhLNiYvXUw8Oyg="), ""));
                Glide.with(getApplicationContext()).load(Uri.parse(this.f130.getString(C0343.m2530("NDooQk07NyNAXTsgD0BZMjE="), ""))).into(imageView);
                textView.setTextSize(0, getResources().getDimension(R.dimen._14ssp));
                textView2.setTextSize(0, getResources().getDimension(R.dimen._12ssp));
                textView.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GU9XOTBoWUwz")), 1);
                textView2.setTypeface(Typeface.createFromAsset(getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GURMNDgvThYhICA=")), 0);
                MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(this);
                materialAlertDialogBuilder.setView(viewInflate);
                materialAlertDialogBuilder.setCancelable(false);
                materialAlertDialogBuilder.setPositiveButton((CharSequence) this.f130.getString(C0343.m2530("NDooQk07NyNAXTsgBFhMITso"), ""), (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC0113(this));
                materialAlertDialogBuilder.setNegativeButton((CharSequence) C0343.m2530("FjUoTl05"), (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC0116(this));
                materialAlertDialogBuilder.show();
                return;
            }
            return;
        }
        this.f124.vibrate(80L);
        MaterialAlertDialogBuilder materialAlertDialogBuilder2 = new MaterialAlertDialogBuilder(this);
        materialAlertDialogBuilder2.setTitle((CharSequence) C0343.m2530("AjwnWR8mdAhIT3t6ZxI="));
        materialAlertDialogBuilder2.setMessage((CharSequence) C0343.m2530("t8PJDXYwI2ZrXTQgM19dJnRgDX07PCdDWzA5I0NMJm5Mz6TBdBRITjQ5NkhcdQEPAm0NdKStq3UHKkhdPnQoSE91NylBVyd0MkJWMCdmTFYxdDVAVzogLkhKdTonW1EyNTJEVzt6TM+kwXQVSFknNy4NUSZ0DkhKMHVmz7jGdBdYUTY/KlQYMz0oSRgsOzNfGDM1MEJKPCAjDVo0ICVFGCI9MkUYITwjDVYwI2ZeXTQmJUUYNzU0AzK3yNINDWVkbQ1+JzEjDXo0ICVFXSZ0pK2rdQEoQVc2PyNJGDQ6Ig1KMDUiVBgzOzQNXSMxNFRXOzFnJ9rJwGZ7UTExKQ1vNCAlRRgdPTVZVyctZs+4xnQDTEs8OD8NTCc1JUYYIjwnWRgsOzMNUDQiIw1PNCAlRV0xekzPpMF0BExMNjxma1kjOzRETDAnZs+4xnQLTEo+dCdDXHU1JU5dJidmVFcgJmZLWSM7NERMMHQkTEw2PCNeGDw6ZkwYITU2DDK3yNINazA1NUJWdRE+XVEnLWZqVDwgJUUYEz0+SFx1tsa+GBA6LEJBdSEoRFYhMTRfTSUgI0kYNjsoWV07IGZMWzYxNV4WX16kurd1FjNKGBM9PkhLdXJmfV0nMilfVTQ6JUgCX7bauRgGJTNMSz0xIg1VPDopXxg3ISFeGDM7NA1ZdScrQlchPCNfGCc9IkgWX7bauRgQOi5MVjYxIg1OPDAjQhgmIDRIWTg9KEoYMzs0DVsnPTVdGHN0IExLIXQ2QVksNidOU3tepLGsdQcrTEohMTQNdjogL0tRNjUyRFc7J2bPuMZ0FVlZLHQzXVw0ICNJGCI9MkVXICBmWVAwdDVdWTh6TCfIysbnDWg6IyNfXTF0JFQYATwjYFkxDAdvUDx6aAPayfy2sqL8"));
        materialAlertDialogBuilder2.setIcon(R.drawable.description_40px);
        materialAlertDialogBuilder2.setCancelable(false);
        materialAlertDialogBuilder2.setPositiveButton((CharSequence) C0343.m2530("Gj9qDX86IGZETA=="), (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC0117(this));
        materialAlertDialogBuilder2.setNegativeButton((CharSequence) C0343.m2530("FjUoTl05"), (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC0124(this));
        materialAlertDialogBuilder2.show();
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
        this.f128.setTextColor(-1);
        this.f144.setColorFilter(-1);
        this.f137.setColorFilter(getResources().getColor(R.color.textPrimary));
        this.f141.setBackground(new C0128(this).m2281(20, 2, getResources().getColor(R.color.primaryColor), getResources().getColor(R.color.linearHighlight)));
        this.f142.setBackground(new C0127(this).m2280(20, getResources().getColor(R.color.primaryColor)));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.f124.vibrate(80L);
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(this);
        materialAlertDialogBuilder.setTitle((CharSequence) C0343.m2530("ECwvWRgWNTRIXSd0EURUOXQHXUh7emgS"));
        materialAlertDialogBuilder.setMessage((CharSequence) C0343.m2530("FCYjDUE6IWZeTScxZlRXIHQxTFYhdDJCGDAsL1kYITwjDVklJHkNYTohNA1NOycnW10xdDZfVzImI15LdTknVBg3MWZBVyYgaAMWdA=="));
        materialAlertDialogBuilder.setIcon(R.drawable.exit_to_app_48px);
        materialAlertDialogBuilder.setCancelable(false);
        materialAlertDialogBuilder.setPositiveButton((CharSequence) C0343.m2530("DDE1ARgQLC9Z"), (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC0119(this));
        materialAlertDialogBuilder.setNegativeButton((CharSequence) C0343.m2530("FjUoTl05"), (DialogInterface.OnClickListener) new DialogInterfaceOnClickListenerC0118(this));
        materialAlertDialogBuilder.show();
    }
}
