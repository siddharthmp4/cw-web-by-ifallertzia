package qgrapx;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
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

/* JADX INFO: renamed from: qgrapx.ۦۡۜ, reason: contains not printable characters */
/* JADX INFO: compiled from: ProfileFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0208 extends Fragment {

    /* JADX INFO: renamed from: ۦۗۜ, reason: contains not printable characters */
    private TextView f861;

    /* JADX INFO: renamed from: ۦۘۤ, reason: contains not printable characters */
    private SharedPreferences f862;

    /* JADX INFO: renamed from: ۦۘۧ, reason: contains not printable characters */
    private ProgressDialog f863;

    /* JADX INFO: renamed from: ۦۚۖ, reason: contains not printable characters */
    private LottieAnimationView f865;

    /* JADX INFO: renamed from: ۦۚۗ, reason: contains not printable characters */
    private SharedPreferences f866;

    /* JADX INFO: renamed from: ۦۚۜ, reason: contains not printable characters */
    private ListView f869;

    /* JADX INFO: renamed from: ۦۚۢ, reason: contains not printable characters */
    private LinearLayout f870;

    /* JADX INFO: renamed from: ۦۚۨ, reason: contains not printable characters */
    private LinearLayout f873;

    /* JADX INFO: renamed from: ۦۜۥ, reason: contains not printable characters */
    private LinearLayout f875;

    /* JADX INFO: renamed from: ۦۢۡ, reason: contains not printable characters */
    private LinearLayout f876;

    /* JADX INFO: renamed from: ۦۦۤ, reason: contains not printable characters */
    private C0230 f881;

    /* JADX INFO: renamed from: ۦۦۦ, reason: contains not printable characters */
    private C0230 f882;

    /* JADX INFO: renamed from: ۦۦۧ, reason: contains not printable characters */
    private InterfaceC0228 f883;

    /* JADX INFO: renamed from: ۦۨۚ, reason: contains not printable characters */
    private SharedPreferences f885;

    /* JADX INFO: renamed from: ۦۨۜ, reason: contains not printable characters */
    private InterfaceC0228 f886;

    /* JADX INFO: renamed from: ۦۦۜۥ, reason: contains not printable characters */
    private boolean f877 = false;

    /* JADX INFO: renamed from: ۦۦۢ, reason: contains not printable characters */
    private HashMap<String, Object> f880 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۙۖ, reason: contains not printable characters */
    private HashMap<String, Object> f864 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۚۧ, reason: contains not printable characters */
    private HashMap<String, Object> f872 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۦۨ, reason: contains not printable characters */
    private HashMap<String, Object> f884 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۦ۠, reason: contains not printable characters */
    private HashMap<String, Object> f879 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۚۤ, reason: contains not printable characters */
    private HashMap<String, Object> f871 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۚ۫, reason: contains not printable characters */
    private ArrayList<HashMap<String, Object>> f874 = new ArrayList<>();

    /* JADX INFO: renamed from: ۦۦ۟ۥ, reason: contains not printable characters */
    private ArrayList<HashMap<String, Object>> f878 = new ArrayList<>();

    /* JADX INFO: renamed from: ۦۚۘ, reason: contains not printable characters */
    private Intent f867 = new Intent();

    /* JADX INFO: renamed from: ۦۚۛ, reason: contains not printable characters */
    private Intent f868 = new Intent();

    @Override // androidx.fragment.app.Fragment
    @NonNull
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.profile_fragment, viewGroup, false);
        m2397(bundle, viewInflate);
        FirebaseApp.initializeApp(getContext());
        m2396();
        return viewInflate;
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m2397(Bundle bundle, View view) {
        this.f876 = (LinearLayout) view.findViewById(R.id.linear4);
        this.f873 = (LinearLayout) view.findViewById(R.id.linear1);
        this.f869 = (ListView) view.findViewById(R.id.listview1);
        this.f870 = (LinearLayout) view.findViewById(R.id.emptyLinear);
        this.f875 = (LinearLayout) view.findViewById(R.id.linear5);
        this.f865 = (LottieAnimationView) view.findViewById(R.id.lottie1);
        this.f861 = (TextView) view.findViewById(R.id.textview2);
        this.f885 = getContext().getSharedPreferences(C0343.m2530("PT01WVcnLQ=="), 0);
        this.f866 = getContext().getSharedPreferences(C0343.m2530("MTUyTA=="), 0);
        this.f862 = getContext().getSharedPreferences(C0343.m2530("NA=="), 0);
        this.f882 = new C0230((Activity) getContext());
        this.f881 = new C0230((Activity) getContext());
        this.f883 = new C0211(this);
        this.f886 = new C0212(this);
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m2396() {
        this.f869.setSelector(android.R.color.transparent);
        _removeScollBar(this.f869);
        this.f865.setAnimation(C0343.m2530("MDk2WUF7PjVCVg=="));
        this.f861.setTextSize(0, getResources().getDimension(R.dimen._16ssp));
        this.f861.setTypeface(Typeface.createFromAsset(getContext().getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GV9dMiEqTEp7IDJL")), 1);
        this.f870.setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (!this.f866.getString(C0343.m2530("OC0ETEw2PApESyE="), "").equals("")) {
            this.f878 = (ArrayList) new Gson().fromJson(this.f866.getString(C0343.m2530("OC0ETEw2PApESyE="), ""), new C0210(this).getType());
        }
        if (!this.f885.getString(C0343.m2530("PT01WVcnLQpESyECL0hP"), "").equals("")) {
            this.f874 = (ArrayList) new Gson().fromJson(this.f885.getString(C0343.m2530("PT01WVcnLQpESyECL0hP"), ""), new C0036(this).getType());
            this.f870.setVisibility(8);
        }
        if (this.f874.size() == 0) {
            this.f870.setVisibility(0);
        }
        this.f869.setAdapter((ListAdapter) new C0261(this, this.f874));
        ((BaseAdapter) this.f869.getAdapter()).notifyDataSetChanged();
    }

    public void _removeScollBar(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public void m2414(boolean z) {
        if (z) {
            if (this.f863 == null) {
                ProgressDialog progressDialog = new ProgressDialog(getActivity());
                this.f863 = progressDialog;
                progressDialog.setCancelable(false);
                this.f863.setCanceledOnTouchOutside(false);
                this.f863.requestWindowFeature(1);
                this.f863.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            }
            this.f863.setMessage(null);
            this.f863.show();
            View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.custom_dialog, (ViewGroup) null);
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.linear_base);
            LottieAnimationView lottieAnimationView = (LottieAnimationView) viewInflate.findViewById(R.id.lottieAnimationView);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(Color.parseColor(C0343.m2530("dmR2HQhlZHYd")));
            gradientDrawable.setCornerRadius(0.0f);
            linearLayout.setBackground(gradientDrawable);
            this.f863.setContentView(viewInflate);
            lottieAnimationView.setAnimation(C0343.m2530("NDovQAp7PjVCVg=="));
            return;
        }
        ProgressDialog progressDialog2 = this.f863;
        if (progressDialog2 != null) {
            progressDialog2.dismiss();
        }
    }
}
