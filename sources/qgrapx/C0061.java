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

/* JADX INFO: renamed from: qgrapx.ۦۗۙ, reason: contains not printable characters */
/* JADX INFO: compiled from: DppFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0061 extends Fragment {

    /* JADX INFO: renamed from: ۦۗۜ, reason: contains not printable characters */
    private TextView f512;

    /* JADX INFO: renamed from: ۦۗۤ, reason: contains not printable characters */
    private LinearLayout f513;

    /* JADX INFO: renamed from: ۦۘۤ, reason: contains not printable characters */
    private SharedPreferences f514;

    /* JADX INFO: renamed from: ۦۚۖ, reason: contains not printable characters */
    private LottieAnimationView f518;

    /* JADX INFO: renamed from: ۦۚۗ, reason: contains not printable characters */
    private SharedPreferences f519;

    /* JADX INFO: renamed from: ۦۚۙ, reason: contains not printable characters */
    private C0230 f520;

    /* JADX INFO: renamed from: ۦۚۜ, reason: contains not printable characters */
    private ListView f521;

    /* JADX INFO: renamed from: ۦۚ۠, reason: contains not printable characters */
    private ProgressBar f522;

    /* JADX INFO: renamed from: ۦۚۢ, reason: contains not printable characters */
    private LinearLayout f523;

    /* JADX INFO: renamed from: ۦۚۨ, reason: contains not printable characters */
    private LinearLayout f526;

    /* JADX INFO: renamed from: ۦۛۧ, reason: contains not printable characters */
    private InterfaceC0228 f528;

    /* JADX INFO: renamed from: ۦۜۥ, reason: contains not printable characters */
    private LinearLayout f532;

    /* JADX INFO: renamed from: ۦۨۥ, reason: contains not printable characters */
    private TextView f534;

    /* JADX INFO: renamed from: ۦۙۖ, reason: contains not printable characters */
    private HashMap<String, Object> f516 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۙۙ, reason: contains not printable characters */
    private String f517 = "";

    /* JADX INFO: renamed from: ۦۚۤ, reason: contains not printable characters */
    private HashMap<String, Object> f524 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۚۧ, reason: contains not printable characters */
    private HashMap<String, Object> f525 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۜۡ, reason: contains not printable characters */
    private HashMap<String, Object> f530 = new HashMap<>();

    /* JADX INFO: renamed from: ۦۜ۟, reason: contains not printable characters */
    private String f529 = "";

    /* JADX INFO: renamed from: ۦۥۖۥ, reason: contains not printable characters */
    private String f533 = "";

    /* JADX INFO: renamed from: ۦۜۤ, reason: contains not printable characters */
    private String f531 = "";

    /* JADX INFO: renamed from: ۦۚ۫, reason: contains not printable characters */
    private ArrayList<HashMap<String, Object>> f527 = new ArrayList<>();

    /* JADX INFO: renamed from: ۦۘۦ, reason: contains not printable characters */
    private Intent f515 = new Intent();

    @Override // androidx.fragment.app.Fragment
    @NonNull
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dpp_fragment, viewGroup, false);
        m2179(bundle, viewInflate);
        FirebaseApp.initializeApp(getContext());
        m2178();
        return viewInflate;
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m2179(Bundle bundle, View view) {
        this.f526 = (LinearLayout) view.findViewById(R.id.linear1);
        this.f513 = (LinearLayout) view.findViewById(R.id.linear2);
        this.f521 = (ListView) view.findViewById(R.id.listview1);
        this.f523 = (LinearLayout) view.findViewById(R.id.emptyLinear);
        this.f522 = (ProgressBar) view.findViewById(R.id.progressbar1);
        this.f534 = (TextView) view.findViewById(R.id.textview1);
        this.f532 = (LinearLayout) view.findViewById(R.id.linear5);
        this.f518 = (LottieAnimationView) view.findViewById(R.id.lottie1);
        this.f512 = (TextView) view.findViewById(R.id.textview2);
        this.f514 = getContext().getSharedPreferences(C0343.m2530("NA=="), 0);
        this.f519 = getContext().getSharedPreferences(C0343.m2530("MTUyTA=="), 0);
        this.f520 = new C0230((Activity) getContext());
        this.f528 = new C0062(this);
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m2178() {
        String string = this.f514.getString(C0343.m2530("ITst"), "");
        String string2 = this.f514.getString(C0343.m2530("NCQ2e10n"), "");
        String string3 = this.f514.getString(C0343.m2530("NiMtSEE="), "");
        String string4 = this.f514.getString(C0343.m2530("NCEyRXMwLQ=="), "");
        HashMap<String, Object> mapM2279 = C0126.m2279(this.f514.getString(C0343.m2530("JzUoSVc4Cy9J"), ""), string, string2, string3);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
        String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
        mapM2279.put(C0343.m2530("GDUidRUUITJFFR4xPw=="), strEncodeToString);
        mapM2279.put(C0343.m2530("GDUidRUUITJFFQY9IUNZISE0SA=="), strM2532);
        mapM2279.put(C0343.m2530("DXkHWEw9eQ1IQQ=="), string4);
        this.f524 = (HashMap) new Gson().fromJson(this.f519.getString(C0343.m2530("NjwnXUwwJhZfXSM9KVhLETUyTA=="), ""), new C0065(this).getType());
        HashMap<String, Object> map = new HashMap<>();
        this.f530 = map;
        map.put(C0343.m2530("IS02SA=="), C0343.m2530("JToh"));
        this.f530.put(C0343.m2530("JiEkR102IA9J"), this.f524.get(C0343.m2530("JiEkR102IA9J")).toString());
        this.f530.put(C0343.m2530("NjwnXUwwJg9J"), this.f524.get(C0343.m2530("NjwnXUwwJg9J")).toString());
        this.f520.m2431(this.f530, 0);
        this.f520.m2430(mapM2279);
        if (this.f519.getString(C0343.m2530("PCcWTFEx"), "").equals(C0343.m2530("ZQ=="))) {
            this.f520.m2429(C0343.m2530("EhES"), this.f514.getString(C0343.m2530("NCQvZVcmIA=="), "").concat(this.f514.getString(C0343.m2530("NCQvf1cgICNe"), "").concat(C0343.m2530("ejYnWVs9eShCTDAnaQ==").concat(this.f524.get(C0343.m2530("NzUyTlAcMA==")).toString()))), C0343.m2530("NDYuRA=="), this.f528);
        } else {
            this.f520.m2429(C0343.m2530("EhES"), this.f514.getString(C0343.m2530("NCQvZVcmIA=="), "").concat(this.f514.getString(C0343.m2530("NCQvf1cgICNe"), "").concat(C0343.m2530("ejU2RBc=").concat(this.f514.getString(C0343.m2530("NCQve10nJy9CVg=="), "").concat(C0343.m2530("ejYnWVs9eShCTDAnaQ==").concat(this.f524.get(C0343.m2530("NzUyTlAcMA==")).toString()))))), C0343.m2530("NDYuRA=="), this.f528);
        }
        this.f521.setSelector(android.R.color.transparent);
        this.f513.setVisibility(0);
        this.f534.setTypeface(Typeface.createFromAsset(getContext().getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 1);
        this.f512.setTypeface(Typeface.createFromAsset(getContext().getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 1);
        this.f523.setVisibility(8);
        _removeScollBar(this.f521);
        this.f521.setAdapter((ListAdapter) new C0058(this, this.f527));
        ((BaseAdapter) this.f521.getAdapter()).notifyDataSetChanged();
    }

    public void _removeScollBar(View view) {
        view.setVerticalScrollBarEnabled(false);
        view.setHorizontalScrollBarEnabled(false);
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public void m2190(String str, String str2, String str3) {
        try {
            File file = new File(getContext().getApplicationContext().getExternalFilesDir(null), C0343.m2530("FAdrYG0ZAA97fQcHAw=="));
            if (!file.exists()) {
                file.mkdirs();
            }
            String path = new File(file, str3).getPath();
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) getContext().getApplicationContext().getSystemService(C0343.m2530("NjsoQ102IC9bUSEt"))).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
                request.setDescription(C0343.m2530("ETsxQ1Q6NSJEVjJ6aAMCdQ==") + str2);
                request.setTitle(str2);
                request.allowScanningByMediaScanner();
                request.setNotificationVisibility(1);
                request.setDestinationUri(Uri.fromFile(new File(file, str3)));
                DownloadManager downloadManager = (DownloadManager) getContext().getApplicationContext().getSystemService(C0343.m2530("MTsxQ1Q6NSI="));
                long jEnqueue = downloadManager.enqueue(request);
                ProgressDialog progressDialog = new ProgressDialog(getActivity(), R.style.CustomProgressDialog);
                progressDialog.setMax(100);
                progressDialog.setIndeterminate(true);
                progressDialog.setCancelable(true);
                progressDialog.setCanceledOnTouchOutside(false);
                progressDialog.setTitle(C0343.m2530("ETsxQ1Q6NSJEVjJ6aAM="));
                progressDialog.setMessage(C0343.m2530("ETsxQ1Q6NSJEVjJ6aAMZdHQ=") + str2 + C0343.m2530("e15MfUo6MzRISyZ0Zh0d"));
                boolean[] zArr = {true};
                progressDialog.setButton(-2, C0343.m2530("FjUoTl05"), new DialogInterfaceOnClickListenerC0066(this, zArr, progressDialog, downloadManager, jEnqueue));
                progressDialog.show();
                Button button = progressDialog.getButton(-2);
                if (button != null) {
                    button.setTextColor(SupportMenu.CATEGORY_MASK);
                }
                new Thread(new RunnableC0059(this, zArr, jEnqueue, downloadManager, progressDialog, str2, path)).start();
                return;
            }
            C0312.m2466(getContext().getApplicationContext(), C0343.m2530("GztmQ10hIylfU3U3KUNWMDcyRFc7dCdbWTw4J09UMHpoAxl0"));
        } catch (Exception e) {
            C0312.m2466(getContext().getApplicationContext(), C0343.m2530("ECY0Qkp1OyVOTScmI0kCdQ==").concat(e.getMessage()));
        }
    }
}
