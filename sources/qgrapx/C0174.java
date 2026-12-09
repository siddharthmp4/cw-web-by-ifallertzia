package qgrapx;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.airbnb.lottie.LottieAnimationView;
import com.careerwillapp.ABhi.R;
import com.google.firebase.FirebaseApp;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: qgrapx.ۦ۟۠, reason: contains not printable characters */
/* JADX INFO: compiled from: MyfavouriteFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0174 extends Fragment {

    /* JADX INFO: renamed from: ۦۗۜ, reason: contains not printable characters */
    private TextView f790;

    /* JADX INFO: renamed from: ۦۘۤ, reason: contains not printable characters */
    private SharedPreferences f791;

    /* JADX INFO: renamed from: ۦۚۖ, reason: contains not printable characters */
    private LottieAnimationView f794;

    /* JADX INFO: renamed from: ۦۚۗ, reason: contains not printable characters */
    private SharedPreferences f795;

    /* JADX INFO: renamed from: ۦۚۜ, reason: contains not printable characters */
    private ListView f796;

    /* JADX INFO: renamed from: ۦۚۢ, reason: contains not printable characters */
    private LinearLayout f797;

    /* JADX INFO: renamed from: ۦۚۨ, reason: contains not printable characters */
    private LinearLayout f798;

    /* JADX INFO: renamed from: ۦۜۥ, reason: contains not printable characters */
    private LinearLayout f800;

    /* JADX INFO: renamed from: ۦۢۡ, reason: contains not printable characters */
    private LinearLayout f802;

    /* JADX INFO: renamed from: ۦۤۖ, reason: contains not printable characters */
    private SharedPreferences f803;

    /* JADX INFO: renamed from: ۦۢ۟, reason: contains not printable characters */
    private HashMap<String, Object> f801 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۙۖ, reason: contains not printable characters */
    private HashMap<String, Object> f793 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۚ۫, reason: contains not printable characters */
    private ArrayList<HashMap<String, Object>> f799 = new ArrayList<>();

    /* JADX INFO: renamed from: ۦۘۦ, reason: contains not printable characters */
    private Intent f792 = new Intent();

    @Override // androidx.fragment.app.Fragment
    @NonNull
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.myfavourite_fragment, viewGroup, false);
        m2368(bundle, viewInflate);
        FirebaseApp.initializeApp(getContext());
        m2367();
        return viewInflate;
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m2368(Bundle bundle, View view) {
        this.f802 = (LinearLayout) view.findViewById(R.id.linear4);
        this.f798 = (LinearLayout) view.findViewById(R.id.linear1);
        this.f796 = (ListView) view.findViewById(R.id.listview1);
        this.f797 = (LinearLayout) view.findViewById(R.id.emptyLinear);
        this.f800 = (LinearLayout) view.findViewById(R.id.linear5);
        this.f794 = (LottieAnimationView) view.findViewById(R.id.lottie1);
        this.f790 = (TextView) view.findViewById(R.id.textview2);
        this.f803 = getContext().getSharedPreferences(C0343.m2530("MzUw"), 0);
        this.f791 = getContext().getSharedPreferences(C0343.m2530("NA=="), 0);
        this.f795 = getContext().getSharedPreferences(C0343.m2530("MTUyTA=="), 0);
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m2367() {
        this.f796.setSelector(android.R.color.transparent);
        _removeScollBar(this.f796);
        this.f794.setAnimation(C0343.m2530("MDk2WUF7PjVCVg=="));
        this.f790.setTextSize(0, getResources().getDimension(R.dimen._16ssp));
        this.f790.setTypeface(Typeface.createFromAsset(getContext().getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GV9dMiEqTEp7IDJL")), 1);
        this.f797.setVisibility(8);
        this.f790.setText(C0343.m2530("Gjs2Xhl1GClCUyZ0KkRTMHQ/Qk11PCdbXTu2xrRMdTUiSV0xdCdDQXUyJ1tXICYvWV11NidZWz0xNQ1BMCBo"));
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (!this.f803.getString(C0343.m2530("JTUvSX40IgpESyECL0hP"), "").equals("")) {
            this.f799 = (ArrayList) new Gson().fromJson(this.f803.getString(C0343.m2530("JTUvSX40IgpESyECL0hP"), ""), new C0202(this).getType());
        }
        if (this.f799.size() == 0) {
            this.f797.setVisibility(0);
        }
        this.f796.setAdapter((ListAdapter) new C0205(this, this.f799));
        ((BaseAdapter) this.f796.getAdapter()).notifyDataSetChanged();
    }

    public void _removeScollBar(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
    }
}
