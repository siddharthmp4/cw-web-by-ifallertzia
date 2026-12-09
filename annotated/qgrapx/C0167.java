package qgrapx;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Vibrator;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.media3.common.C;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.airbnb.lottie.LottieAnimationView;
import com.careerwillapp.ABhi.NonScrollListView;
import com.careerwillapp.ABhi.R;
import com.google.firebase.FirebaseApp;
import com.google.gson.Gson;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: qgrapx.ۦ۟ۗ, reason: contains not printable characters */
/* JADX INFO: compiled from: MybatchFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0167 extends Fragment {

    /* JADX INFO: renamed from: ۥۖ, reason: contains not printable characters */
    private TextView f745;

    /* JADX INFO: renamed from: ۥۗ, reason: contains not printable characters */
    private NonScrollListView f746;

    /* JADX INFO: renamed from: ۥۚ, reason: contains not printable characters */
    private LinearLayout f749;

    /* JADX INFO: renamed from: ۥۜ, reason: contains not printable characters */
    private RecyclerView f751;

    /* JADX INFO: renamed from: ۥۥ, reason: contains not printable characters */
    private Vibrator f754;

    /* JADX INFO: renamed from: ۦۗۜ, reason: contains not printable characters */
    private TextView f756;

    /* JADX INFO: renamed from: ۦۘۤ, reason: contains not printable characters */
    private SharedPreferences f757;

    /* JADX INFO: renamed from: ۦۙ, reason: contains not printable characters */
    private TimerTask f759;

    /* JADX INFO: renamed from: ۦۚۖ, reason: contains not printable characters */
    private LottieAnimationView f762;

    /* JADX INFO: renamed from: ۦۚۗ, reason: contains not printable characters */
    private SharedPreferences f763;

    /* JADX INFO: renamed from: ۦۚ۟, reason: contains not printable characters */
    private LinearLayout f765;

    /* JADX INFO: renamed from: ۦۚ۠, reason: contains not printable characters */
    private ProgressBar f766;

    /* JADX INFO: renamed from: ۦۚۢ, reason: contains not printable characters */
    private LinearLayout f767;

    /* JADX INFO: renamed from: ۦۚۨ, reason: contains not printable characters */
    private LinearLayout f768;

    /* JADX INFO: renamed from: ۦۛۖ, reason: contains not printable characters */
    private ScrollView f770;

    /* JADX INFO: renamed from: ۦۢۡ, reason: contains not printable characters */
    private LinearLayout f774;

    /* JADX INFO: renamed from: ۦۤۖ, reason: contains not printable characters */
    private SharedPreferences f776;

    /* JADX INFO: renamed from: ۦۤۗ, reason: contains not printable characters */
    private C0230 f777;

    /* JADX INFO: renamed from: ۦۤۜ, reason: contains not printable characters */
    private InterfaceC0228 f778;

    /* JADX INFO: renamed from: ۦۤۦ, reason: contains not printable characters */
    private ViewPager f779;

    /* JADX INFO: renamed from: ۦۥ, reason: contains not printable characters */
    private LinearLayout f780;

    /* JADX INFO: renamed from: ۦۨۥ, reason: contains not printable characters */
    private TextView f783;

    /* JADX INFO: renamed from: ۦۖ۟, reason: contains not printable characters */
    private Timer f755 = new Timer();

    /* JADX INFO: renamed from: ۦۥ۬ۥ, reason: contains not printable characters */
    private Timer f782 = null;

    /* JADX INFO: renamed from: ۦۙۖ, reason: contains not printable characters */
    private HashMap<String, Object> f760 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۢ۟, reason: contains not printable characters */
    private HashMap<String, Object> f772 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۥ۫ۥ, reason: contains not printable characters */
    private double f781 = 0.0d;

    /* JADX INFO: renamed from: ۥۢۨۥ, reason: contains not printable characters */
    private double f752 = 0.0d;

    /* JADX INFO: renamed from: ۥۢ۫ۥ, reason: contains not printable characters */
    private String f753 = "";

    /* JADX INFO: renamed from: ۥۘ, reason: contains not printable characters */
    private double f747 = 0.0d;

    /* JADX INFO: renamed from: ۦۢۜ, reason: contains not printable characters */
    private HashMap<String, Object> f771 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۚ۫, reason: contains not printable characters */
    private ArrayList<HashMap<String, Object>> f769 = new ArrayList<>();

    /* JADX INFO: renamed from: ۦۢۢ, reason: contains not printable characters */
    private ArrayList<HashMap<String, Object>> f775 = new ArrayList<>();

    /* JADX INFO: renamed from: ۥۙ, reason: contains not printable characters */
    private ArrayList<HashMap<String, Object>> f748 = new ArrayList<>();

    /* JADX INFO: renamed from: ۦۢ۠, reason: contains not printable characters */
    private ArrayList<HashMap<String, Object>> f773 = new ArrayList<>();

    /* JADX INFO: renamed from: ۥۛ, reason: contains not printable characters */
    private Intent f750 = new Intent();

    /* JADX INFO: renamed from: ۦۘۦ, reason: contains not printable characters */
    private Intent f758 = new Intent();

    /* JADX INFO: renamed from: ۦۚۘ, reason: contains not printable characters */
    private Intent f764 = new Intent();

    /* JADX INFO: renamed from: ۦۚ, reason: contains not printable characters */
    private BroadcastReceiver f761 = new C0168(this);

    @Override // androidx.fragment.app.Fragment
    @NonNull
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.mybatch_fragment, viewGroup, false);
        m2345(bundle, viewInflate);
        FirebaseApp.initializeApp(getContext());
        m2344();
        return viewInflate;
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m2345(Bundle bundle, View view) {
        this.f780 = (LinearLayout) view.findViewById(R.id.body);
        this.f765 = (LinearLayout) view.findViewById(R.id.mainLoading);
        this.f770 = (ScrollView) view.findViewById(R.id.scroll);
        this.f766 = (ProgressBar) view.findViewById(R.id.progressbar1);
        this.f745 = (TextView) view.findViewById(R.id.textview4);
        this.f768 = (LinearLayout) view.findViewById(R.id.linear1);
        this.f774 = (LinearLayout) view.findViewById(R.id.linear4);
        this.f783 = (TextView) view.findViewById(R.id.textview1);
        this.f746 = (NonScrollListView) view.findViewById(R.id.nonScrollListView);
        this.f767 = (LinearLayout) view.findViewById(R.id.emptyLinear);
        this.f779 = (ViewPager) view.findViewById(R.id.viewpager1);
        this.f751 = (RecyclerView) view.findViewById(R.id.recyclerview1);
        this.f749 = (LinearLayout) view.findViewById(R.id.linear6);
        this.f762 = (LottieAnimationView) view.findViewById(R.id.lottie1);
        this.f756 = (TextView) view.findViewById(R.id.textview2);
        this.f763 = getContext().getSharedPreferences("data", 0);
        this.f776 = getContext().getSharedPreferences("fav", 0);
        this.f777 = new C0230((Activity) getContext());
        this.f754 = (Vibrator) getContext().getSystemService("vibrator");
        this.f757 = getContext().getSharedPreferences("a", 0);
        this.f779.addOnPageChangeListener(new C0166(this));
        this.f778 = new C0186(this);
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m2344() {
        this.f746.setAdapter((ListAdapter) new C0185(this, this.f769));
        ((BaseAdapter) this.f746.getAdapter()).notifyDataSetChanged();
        this.f783.setTextSize(0, getResources().getDimension(R.dimen._16ssp));
        this.f756.setTypeface(Typeface.createFromAsset(getContext().getAssets(), "fonts/roboto_regular.ttf"), 1);
        this.f745.setTypeface(Typeface.createFromAsset(getContext().getAssets(), "fonts/roboto_regular.ttf"), 1);
        String string = this.f757.getString("tok", "");
        String string2 = this.f757.getString("appVer", "");
        String string3 = this.f757.getString("cwkey", "");
        String string4 = this.f757.getString("authKey", "");
        HashMap<String, Object> mapM2279 = C0126.m2279(this.f757.getString("random_id", ""), string, string2, string3);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
        String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
        mapM2279.put("MadX-Auth-Key", strEncodeToString);
        mapM2279.put("MadX-Auth-Signature", strM2532);
        mapM2279.put("X-Auth-Key", string4);
        this.f777.m2430(mapM2279);
        this.f777.m2429("GET", this.f757.getString("apiHost", "").concat(this.f757.getString("apiRoutes", "").concat("/api/".concat(this.f757.getString("apiVersion", "").concat("/batch/?interfaceId=1&type=mybatch")))), "abhi", this.f778);
        _removeScollBar(this.f770);
        _removeScollBar(this.f746);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (!this.f776.getString("paidFavListView", "").equals("")) {
            this.f775 = (ArrayList) new Gson().fromJson("", new C0187(this).getType());
        }
        m2365();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        TimerTask timerTask = this.f759;
        if (timerTask != null) {
            timerTask.cancel();
            this.f759 = null;
        }
        Timer timer = this.f782;
        if (timer != null) {
            timer.cancel();
            this.f782 = null;
        }
    }

    public void _removeScollBar(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
    }

    /* JADX INFO: renamed from: ۦۥ, reason: contains not printable characters */
    public void m2365() {
        this.f748.clear();
        for (int i = 0; i < 5; i++) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("image", "m");
            this.f748.add(map);
        }
        this.f779.setAdapter(new C0179(this, this.f748));
        this.f751.setAdapter(new C0175(this, this.f748));
        this.f751.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.f781 = 0.0d;
        this.f752 = 0.0d;
        if (this.f759 == null) {
            this.f759 = new C0184(this);
            Timer timer = new Timer();
            this.f782 = timer;
            timer.scheduleAtFixedRate(this.f759, 0L, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        }
        IntentFilter intentFilter = new IntentFilter("com.dplay.CHNGE_SLIDE");
        if (Build.VERSION.SDK_INT >= 33) {
            requireActivity().registerReceiver(this.f761, intentFilter, 4);
        } else {
            requireActivity().registerReceiver(this.f761, intentFilter);
        }
    }
}
