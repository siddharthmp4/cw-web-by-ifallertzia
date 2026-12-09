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

/* JADX INFO: renamed from: qgrapx.ۦۧۧ, reason: contains not printable characters */
/* JADX INFO: compiled from: TopiclecFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0317 extends Fragment {

    /* JADX INFO: renamed from: ۥۥ, reason: contains not printable characters */
    private Vibrator f1037;

    /* JADX INFO: renamed from: ۦۗۜ, reason: contains not printable characters */
    private TextView f1039;

    /* JADX INFO: renamed from: ۦۗۤ, reason: contains not printable characters */
    private LinearLayout f1040;

    /* JADX INFO: renamed from: ۦۘۤ, reason: contains not printable characters */
    private SharedPreferences f1041;

    /* JADX INFO: renamed from: ۦۘۧ, reason: contains not printable characters */
    private ProgressDialog f1043;

    /* JADX INFO: renamed from: ۦۚۖ, reason: contains not printable characters */
    private LottieAnimationView f1046;

    /* JADX INFO: renamed from: ۦۚۗ, reason: contains not printable characters */
    private SharedPreferences f1047;

    /* JADX INFO: renamed from: ۦۚۙ, reason: contains not printable characters */
    private C0230 f1049;

    /* JADX INFO: renamed from: ۦۚۜ, reason: contains not printable characters */
    private ListView f1051;

    /* JADX INFO: renamed from: ۦۚ۠, reason: contains not printable characters */
    private ProgressBar f1052;

    /* JADX INFO: renamed from: ۦۚۢ, reason: contains not printable characters */
    private LinearLayout f1053;

    /* JADX INFO: renamed from: ۦۚۨ, reason: contains not printable characters */
    private LinearLayout f1056;

    /* JADX INFO: renamed from: ۦۛۧ, reason: contains not printable characters */
    private InterfaceC0228 f1058;

    /* JADX INFO: renamed from: ۦۜۥ, reason: contains not printable characters */
    private LinearLayout f1060;

    /* JADX INFO: renamed from: ۦۦۤ, reason: contains not printable characters */
    private C0230 f1063;

    /* JADX INFO: renamed from: ۦۦۦ, reason: contains not printable characters */
    private C0230 f1064;

    /* JADX INFO: renamed from: ۦۦۧ, reason: contains not printable characters */
    private InterfaceC0228 f1065;

    /* JADX INFO: renamed from: ۦۨۚ, reason: contains not printable characters */
    private SharedPreferences f1066;

    /* JADX INFO: renamed from: ۦۨۜ, reason: contains not printable characters */
    private InterfaceC0228 f1067;

    /* JADX INFO: renamed from: ۦۨۥ, reason: contains not printable characters */
    private TextView f1068;

    /* JADX INFO: renamed from: ۦۖ۟, reason: contains not printable characters */
    private Timer f1038 = new Timer();

    /* JADX INFO: renamed from: ۦۙۖ, reason: contains not printable characters */
    private HashMap<String, Object> f1044 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۙۙ, reason: contains not printable characters */
    private String f1045 = "";

    /* JADX INFO: renamed from: ۦۨۧ, reason: contains not printable characters */
    private HashMap<String, Object> f1069 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۚۤ, reason: contains not printable characters */
    private HashMap<String, Object> f1054 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۚۧ, reason: contains not printable characters */
    private HashMap<String, Object> f1055 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۜۡ, reason: contains not printable characters */
    private HashMap<String, Object> f1059 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۦ۠, reason: contains not printable characters */
    private HashMap<String, Object> f1061 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۦۢ, reason: contains not printable characters */
    private HashMap<String, Object> f1062 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۚ۫, reason: contains not printable characters */
    private ArrayList<HashMap<String, Object>> f1057 = new ArrayList<>();

    /* JADX INFO: renamed from: ۥۡۛۥ, reason: contains not printable characters */
    private ArrayList<HashMap<String, Object>> f1036 = new ArrayList<>();

    /* JADX INFO: renamed from: ۦۘۦ, reason: contains not printable characters */
    private Intent f1042 = new Intent();

    /* JADX INFO: renamed from: ۦۚۘ, reason: contains not printable characters */
    private Intent f1048 = new Intent();

    /* JADX INFO: renamed from: ۦۚۛ, reason: contains not printable characters */
    private Intent f1050 = new Intent();

    @Override // androidx.fragment.app.Fragment
    @NonNull
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.topiclec_fragment, viewGroup, false);
        m2473(bundle, viewInflate);
        FirebaseApp.initializeApp(getContext());
        m2472();
        return viewInflate;
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m2473(Bundle bundle, View view) {
        this.f1056 = (LinearLayout) view.findViewById(R.id.linear1);
        this.f1040 = (LinearLayout) view.findViewById(R.id.linear2);
        this.f1051 = (ListView) view.findViewById(R.id.listview1);
        this.f1053 = (LinearLayout) view.findViewById(R.id.emptyLinear);
        this.f1052 = (ProgressBar) view.findViewById(R.id.progressbar1);
        this.f1068 = (TextView) view.findViewById(R.id.textview1);
        this.f1060 = (LinearLayout) view.findViewById(R.id.linear5);
        this.f1046 = (LottieAnimationView) view.findViewById(R.id.lottie1);
        this.f1039 = (TextView) view.findViewById(R.id.textview2);
        this.f1049 = new C0230((Activity) getContext());
        this.f1041 = getContext().getSharedPreferences("a", 0);
        this.f1047 = getContext().getSharedPreferences("data", 0);
        this.f1037 = (Vibrator) getContext().getSystemService("vibrator");
        this.f1066 = getContext().getSharedPreferences("history", 0);
        this.f1064 = new C0230((Activity) getContext());
        this.f1063 = new C0230((Activity) getContext());
        this.f1058 = new C0318(this);
        this.f1065 = new C0316(this);
        this.f1067 = new C0338(this);
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m2472() {
        this.f1054 = (HashMap) new Gson().fromJson(this.f1047.getString("chapterPreviousData", ""), new C0337(this).getType());
        String string = this.f1041.getString("tok", "");
        String string2 = this.f1041.getString("appVer", "");
        String string3 = this.f1041.getString("cwkey", "");
        String string4 = this.f1041.getString("authKey", "");
        HashMap<String, Object> mapM2279 = C0126.m2279(this.f1041.getString("random_id", ""), string, string2, string3);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
        String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
        mapM2279.put("MadX-Auth-Key", strEncodeToString);
        mapM2279.put("MadX-Auth-Signature", strM2532);
        mapM2279.put("X-Auth-Key", string4);
        HashMap<String, Object> map = new HashMap<>();
        this.f1059 = map;
        map.put("pToken", "");
        this.f1059.put("subjectId", this.f1054.get("subjectId").toString());
        this.f1059.put("chapterId", this.f1054.get("chapterId").toString());
        this.f1049.m2431(this.f1059, 0);
        this.f1049.m2430(mapM2279);
        if (this.f1047.getString("isPaid", "").equals("0")) {
            this.f1049.m2429("GET", this.f1041.getString("apiHost", "").concat(this.f1041.getString("apiRoutes", "").concat("/class-list/".concat(this.f1054.get("batchId").toString()))), "abhi", this.f1058);
        } else {
            this.f1049.m2429("GET", this.f1041.getString("apiHost", "").concat(this.f1041.getString("apiRoutes", "").concat("/api/".concat(this.f1041.getString("apiVersion", "").concat("/class-list/".concat(this.f1054.get("batchId").toString()))))), "abhi", this.f1058);
        }
        this.f1051.setSelector(android.R.color.transparent);
        this.f1051.setAdapter((ListAdapter) new C0332(this, this.f1057));
        ((BaseAdapter) this.f1051.getAdapter()).notifyDataSetChanged();
        this.f1068.setTypeface(Typeface.createFromAsset(getContext().getAssets(), "fonts/roboto_medium.ttf"), 1);
        _removeScollBar(this.f1051);
        this.f1053.setVisibility(8);
        this.f1040.setVisibility(0);
    }

    public void _removeScollBar(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public void m2495(boolean z) {
        if (z) {
            if (this.f1043 == null) {
                ProgressDialog progressDialog = new ProgressDialog(getActivity());
                this.f1043 = progressDialog;
                progressDialog.setCancelable(false);
                this.f1043.setCanceledOnTouchOutside(false);
                this.f1043.requestWindowFeature(1);
                this.f1043.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            }
            this.f1043.setMessage(null);
            this.f1043.show();
            View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.custom_dialog, (ViewGroup) null);
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.linear_base);
            LottieAnimationView lottieAnimationView = (LottieAnimationView) viewInflate.findViewById(R.id.lottieAnimationView);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(Color.parseColor("#00000000"));
            gradientDrawable.setCornerRadius(0.0f);
            linearLayout.setBackground(gradientDrawable);
            this.f1043.setContentView(viewInflate);
            lottieAnimationView.setAnimation("anim2.json");
            return;
        }
        ProgressDialog progressDialog2 = this.f1043;
        if (progressDialog2 != null) {
            progressDialog2.dismiss();
        }
    }
}
