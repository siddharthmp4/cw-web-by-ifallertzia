package qgrapx;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Vibrator;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.airbnb.lottie.LottieAnimationView;
import com.careerwillapp.ABhi.R;
import com.google.firebase.FirebaseApp;
import com.google.gson.Gson;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Timer;

/* JADX INFO: renamed from: qgrapx.ۦۙ۟, reason: contains not printable characters */
/* JADX INFO: compiled from: FreeBatchesFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0101 extends Fragment {

    /* JADX INFO: renamed from: ۥۥ, reason: contains not printable characters */
    private Vibrator f613;

    /* JADX INFO: renamed from: ۦۗۜ, reason: contains not printable characters */
    private TextView f615;

    /* JADX INFO: renamed from: ۦۘۤ, reason: contains not printable characters */
    private SharedPreferences f616;

    /* JADX INFO: renamed from: ۦۚۖ, reason: contains not printable characters */
    private LottieAnimationView f622;

    /* JADX INFO: renamed from: ۦۚۗ, reason: contains not printable characters */
    private SharedPreferences f623;

    /* JADX INFO: renamed from: ۦۚۜ, reason: contains not printable characters */
    private ListView f624;

    /* JADX INFO: renamed from: ۦۚ۟, reason: contains not printable characters */
    private LinearLayout f625;

    /* JADX INFO: renamed from: ۦۚ۠, reason: contains not printable characters */
    private ProgressBar f626;

    /* JADX INFO: renamed from: ۦۚۢ, reason: contains not printable characters */
    private LinearLayout f627;

    /* JADX INFO: renamed from: ۦۚۨ, reason: contains not printable characters */
    private LinearLayout f629;

    /* JADX INFO: renamed from: ۦۜۥ, reason: contains not printable characters */
    private LinearLayout f631;

    /* JADX INFO: renamed from: ۦۢۡ, reason: contains not printable characters */
    private LinearLayout f635;

    /* JADX INFO: renamed from: ۦۤۖ, reason: contains not printable characters */
    private SharedPreferences f640;

    /* JADX INFO: renamed from: ۦۤۗ, reason: contains not printable characters */
    private C0230 f641;

    /* JADX INFO: renamed from: ۦۤۘ, reason: contains not printable characters */
    private LinearLayout f642;

    /* JADX INFO: renamed from: ۦۤۙ, reason: contains not printable characters */
    private ProgressBar f643;

    /* JADX INFO: renamed from: ۦۤۜ, reason: contains not printable characters */
    private InterfaceC0228 f644;

    /* JADX INFO: renamed from: ۦۨۥ, reason: contains not printable characters */
    private TextView f645;

    /* JADX INFO: renamed from: ۦۖ۟, reason: contains not printable characters */
    private Timer f614 = new Timer();

    /* JADX INFO: renamed from: ۦۙۘ, reason: contains not printable characters */
    private boolean f620 = false;

    /* JADX INFO: renamed from: ۦۙۖ, reason: contains not printable characters */
    private HashMap<String, Object> f618 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۙۗ, reason: contains not printable characters */
    private double f619 = 0.0d;

    /* JADX INFO: renamed from: ۦۙۚ, reason: contains not printable characters */
    private double f621 = 0.0d;

    /* JADX INFO: renamed from: ۦۢۤ, reason: contains not printable characters */
    private boolean f637 = false;

    /* JADX INFO: renamed from: ۦۢ۫, reason: contains not printable characters */
    private double f639 = 0.0d;

    /* JADX INFO: renamed from: ۦۢۨ, reason: contains not printable characters */
    private boolean f638 = false;

    /* JADX INFO: renamed from: ۦۢ۟, reason: contains not printable characters */
    private HashMap<String, Object> f633 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۢۜ, reason: contains not printable characters */
    private HashMap<String, Object> f632 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۚۧ, reason: contains not printable characters */
    private HashMap<String, Object> f628 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۚ۫, reason: contains not printable characters */
    private ArrayList<HashMap<String, Object>> f630 = new ArrayList<>();

    /* JADX INFO: renamed from: ۦۢۢ, reason: contains not printable characters */
    private ArrayList<HashMap<String, Object>> f636 = new ArrayList<>();

    /* JADX INFO: renamed from: ۦۢ۠, reason: contains not printable characters */
    private ArrayList<HashMap<String, Object>> f634 = new ArrayList<>();

    /* JADX INFO: renamed from: ۦۘۦ, reason: contains not printable characters */
    private Intent f617 = new Intent();

    @Override // androidx.fragment.app.Fragment
    @NonNull
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.free_batches_fragment, viewGroup, false);
        m2222(bundle, viewInflate);
        FirebaseApp.initializeApp(getContext());
        m2221();
        return viewInflate;
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m2222(Bundle bundle, View view) {
        this.f635 = (LinearLayout) view.findViewById(R.id.linear4);
        this.f629 = (LinearLayout) view.findViewById(R.id.linear1);
        this.f642 = (LinearLayout) view.findViewById(R.id.loading);
        this.f625 = (LinearLayout) view.findViewById(R.id.mainLoading);
        this.f624 = (ListView) view.findViewById(R.id.listview1);
        this.f627 = (LinearLayout) view.findViewById(R.id.emptyLinear);
        this.f626 = (ProgressBar) view.findViewById(R.id.progressbar1);
        this.f645 = (TextView) view.findViewById(R.id.textview1);
        this.f631 = (LinearLayout) view.findViewById(R.id.linear5);
        this.f622 = (LottieAnimationView) view.findViewById(R.id.lottie1);
        this.f615 = (TextView) view.findViewById(R.id.textview2);
        this.f643 = (ProgressBar) view.findViewById(R.id.progressbar2);
        this.f616 = getContext().getSharedPreferences("a", 0);
        this.f623 = getContext().getSharedPreferences("data", 0);
        this.f613 = (Vibrator) getContext().getSystemService("vibrator");
        this.f640 = getContext().getSharedPreferences("fav", 0);
        this.f641 = new C0230((Activity) getContext());
        this.f644 = new C0102(this);
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m2221() {
        this.f619 = 1.0d;
        this.f620 = false;
        String string = this.f616.getString("tok", "");
        String string2 = this.f616.getString("appVer", "");
        String string3 = this.f616.getString("cwkey", "");
        String string4 = this.f616.getString("authKey", "");
        HashMap<String, Object> mapM2279 = C0126.m2279(this.f616.getString("random_id", ""), string, string2, string3);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
        String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
        mapM2279.put("MadX-Auth-Key", strEncodeToString);
        mapM2279.put("MadX-Auth-Signature", strM2532);
        mapM2279.put("X-Auth-Key", string4);
        this.f641.m2430(mapM2279);
        this.f641.m2429("GET", this.f616.getString("apiHost", "").concat(this.f616.getString("apiRoutes", "").concat("/batches?page=".concat(String.valueOf((long) this.f619).concat("&limit=20")))), "abhi", this.f644);
        this.f624.setSelector(android.R.color.transparent);
        this.f642.setVisibility(8);
        this.f627.setVisibility(8);
        this.f625.setVisibility(0);
        _removeScollBar(this.f624);
        this.f622.setAnimation("empty.json");
        this.f645.setTextSize(0, getResources().getDimension(R.dimen._16ssp));
        this.f615.setTextSize(0, getResources().getDimension(R.dimen._16ssp));
        this.f645.setTypeface(Typeface.createFromAsset(getContext().getAssets(), "fonts/roboto_regular.ttf"), 1);
        this.f615.setTypeface(Typeface.createFromAsset(getContext().getAssets(), "fonts/roboto_regular.ttf"), 1);
        this.f624.setAdapter((ListAdapter) new C0094(this, this.f634));
        ((BaseAdapter) this.f624.getAdapter()).notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (this.f640.getString("paidFavListView", "").equals("")) {
            return;
        }
        this.f636 = (ArrayList) new Gson().fromJson(this.f640.getString("paidFavListView", ""), new C0315(this).getType());
    }

    public void _removeScollBar(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
    }
}
