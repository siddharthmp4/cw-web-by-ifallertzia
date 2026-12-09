package qgrapx;

import android.app.Activity;
import android.app.DownloadManager;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import androidx.fragment.app.Fragment;
import com.airbnb.lottie.LottieAnimationView;
import com.careerwillapp.ABhi.R;
import com.google.firebase.FirebaseApp;
import com.google.gson.Gson;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: qgrapx.ۦۨۧ, reason: contains not printable characters */
/* JADX INFO: compiled from: TopicnotesFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0335 extends Fragment {

    /* JADX INFO: renamed from: ۦۗۜ, reason: contains not printable characters */
    private TextView f1089;

    /* JADX INFO: renamed from: ۦۗۤ, reason: contains not printable characters */
    private LinearLayout f1090;

    /* JADX INFO: renamed from: ۦۘۤ, reason: contains not printable characters */
    private SharedPreferences f1091;

    /* JADX INFO: renamed from: ۦۚۖ, reason: contains not printable characters */
    private LottieAnimationView f1095;

    /* JADX INFO: renamed from: ۦۚۗ, reason: contains not printable characters */
    private SharedPreferences f1096;

    /* JADX INFO: renamed from: ۦۚۙ, reason: contains not printable characters */
    private C0230 f1097;

    /* JADX INFO: renamed from: ۦۚۜ, reason: contains not printable characters */
    private ListView f1098;

    /* JADX INFO: renamed from: ۦۚ۠, reason: contains not printable characters */
    private ProgressBar f1099;

    /* JADX INFO: renamed from: ۦۚۢ, reason: contains not printable characters */
    private LinearLayout f1100;

    /* JADX INFO: renamed from: ۦۚۨ, reason: contains not printable characters */
    private LinearLayout f1103;

    /* JADX INFO: renamed from: ۦۛۧ, reason: contains not printable characters */
    private InterfaceC0228 f1105;

    /* JADX INFO: renamed from: ۦۜۥ, reason: contains not printable characters */
    private LinearLayout f1109;

    /* JADX INFO: renamed from: ۦۨۥ, reason: contains not printable characters */
    private TextView f1111;

    /* JADX INFO: renamed from: ۦۙۖ, reason: contains not printable characters */
    private HashMap<String, Object> f1093 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۙۙ, reason: contains not printable characters */
    private String f1094 = "";

    /* JADX INFO: renamed from: ۦۚۤ, reason: contains not printable characters */
    private HashMap<String, Object> f1101 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۚۧ, reason: contains not printable characters */
    private HashMap<String, Object> f1102 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۜۡ, reason: contains not printable characters */
    private HashMap<String, Object> f1107 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۜ۟, reason: contains not printable characters */
    private String f1106 = "";

    /* JADX INFO: renamed from: ۦۥۖۥ, reason: contains not printable characters */
    private String f1110 = "";

    /* JADX INFO: renamed from: ۦۜۤ, reason: contains not printable characters */
    private String f1108 = "";

    /* JADX INFO: renamed from: ۦۚ۫, reason: contains not printable characters */
    private ArrayList<HashMap<String, Object>> f1104 = new ArrayList<>();

    /* JADX INFO: renamed from: ۦۘۦ, reason: contains not printable characters */
    private Intent f1092 = new Intent();

    @Override // androidx.fragment.app.Fragment
    @NonNull
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.topicnotes_fragment, viewGroup, false);
        m2508(bundle, viewInflate);
        FirebaseApp.initializeApp(getContext());
        m2507();
        return viewInflate;
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m2508(Bundle bundle, View view) {
        this.f1103 = (LinearLayout) view.findViewById(R.id.linear1);
        this.f1090 = (LinearLayout) view.findViewById(R.id.linear2);
        this.f1098 = (ListView) view.findViewById(R.id.listview1);
        this.f1100 = (LinearLayout) view.findViewById(R.id.emptyLinear);
        this.f1099 = (ProgressBar) view.findViewById(R.id.progressbar1);
        this.f1111 = (TextView) view.findViewById(R.id.textview1);
        this.f1109 = (LinearLayout) view.findViewById(R.id.linear5);
        this.f1095 = (LottieAnimationView) view.findViewById(R.id.lottie1);
        this.f1089 = (TextView) view.findViewById(R.id.textview2);
        this.f1091 = getContext().getSharedPreferences("a", 0);
        this.f1096 = getContext().getSharedPreferences("data", 0);
        this.f1097 = new C0230((Activity) getContext());
        this.f1105 = new C0253(this);
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m2507() {
        String string = this.f1091.getString("tok", "");
        String string2 = this.f1091.getString("appVer", "");
        String string3 = this.f1091.getString("cwkey", "");
        String string4 = this.f1091.getString("authKey", "");
        HashMap<String, Object> mapM2279 = C0126.m2279(this.f1091.getString("random_id", ""), string, string2, string3);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
        String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
        mapM2279.put("MadX-Auth-Key", strEncodeToString);
        mapM2279.put("MadX-Auth-Signature", strM2532);
        mapM2279.put("X-Auth-Key", string4);
        this.f1101 = (HashMap) new Gson().fromJson(this.f1096.getString("chapterPreviousData", ""), new C0031(this).getType());
        HashMap<String, Object> map = new HashMap<>();
        this.f1107 = map;
        map.put("type", "notes");
        this.f1107.put("subjectId", this.f1101.get("subjectId").toString());
        this.f1107.put("chapterId", this.f1101.get("chapterId").toString());
        this.f1097.m2431(this.f1107, 0);
        this.f1097.m2430(mapM2279);
        if (this.f1096.getString("isPaid", "").equals("0")) {
            this.f1097.m2429("GET", this.f1091.getString("apiHost", "").concat(this.f1091.getString("apiRoutes", "").concat("/batch-notes/".concat(this.f1101.get("batchId").toString()))), "abhi", this.f1105);
        } else {
            this.f1097.m2429("GET", this.f1091.getString("apiHost", "").concat(this.f1091.getString("apiRoutes", "").concat("/api/".concat(this.f1091.getString("apiVersion", "").concat("/batch-notes/".concat(this.f1101.get("batchId").toString()))))), "abhi", this.f1105);
        }
        this.f1098.setSelector(android.R.color.transparent);
        this.f1090.setVisibility(0);
        this.f1111.setTypeface(Typeface.createFromAsset(getContext().getAssets(), "fonts/roboto_medium.ttf"), 1);
        this.f1089.setTypeface(Typeface.createFromAsset(getContext().getAssets(), "fonts/roboto_medium.ttf"), 1);
        this.f1100.setVisibility(8);
        _removeScollBar(this.f1098);
        this.f1098.setAdapter((ListAdapter) new C0348(this, this.f1104));
        ((BaseAdapter) this.f1098.getAdapter()).notifyDataSetChanged();
    }

    public void _removeScollBar(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public void m2519(String str, String str2, String str3) {
        try {
            File file = new File(getContext().getApplicationContext().getExternalFilesDir(null), "AS-MULTIVERSE");
            if (!file.exists()) {
                file.mkdirs();
            }
            String path = new File(file, str3).getPath();
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) getContext().getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
                request.setDescription("Downloading...: " + str2);
                request.setTitle(str2);
                request.allowScanningByMediaScanner();
                request.setNotificationVisibility(1);
                request.setDestinationUri(Uri.fromFile(new File(file, str3)));
                DownloadManager downloadManager = (DownloadManager) getContext().getApplicationContext().getSystemService("download");
                long jEnqueue = downloadManager.enqueue(request);
                ProgressDialog progressDialog = new ProgressDialog(getActivity(), R.style.CustomProgressDialog);
                progressDialog.setMax(100);
                progressDialog.setIndeterminate(true);
                progressDialog.setCancelable(true);
                progressDialog.setCanceledOnTouchOutside(false);
                progressDialog.setTitle("Downloading...");
                progressDialog.setMessage("Downloading...!! " + str2 + ".\n\nProgress  0%");
                boolean[] zArr = {true};
                progressDialog.setButton(-2, "Cancel", new DialogInterfaceOnClickListenerC0346(this, zArr, progressDialog, downloadManager, jEnqueue));
                progressDialog.show();
                Button button = progressDialog.getButton(-2);
                if (button != null) {
                    button.setTextColor(SupportMenu.CATEGORY_MASK);
                }
                new Thread(new RunnableC0347(this, zArr, jEnqueue, downloadManager, progressDialog, str2, path)).start();
                return;
            }
            C0312.m2466(getContext().getApplicationContext(), "No network connection available...!!");
        } catch (Exception e) {
            C0312.m2466(getContext().getApplicationContext(), "Error occurred: ".concat(e.getMessage()));
        }
    }
}
