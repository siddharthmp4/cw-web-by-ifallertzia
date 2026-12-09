package qgrapx;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.widget.Toast;

/* JADX INFO: renamed from: qgrapx.ۦۧۡ, reason: contains not printable characters */
/* JADX INFO: compiled from: SketchwareUtil.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0312 {

    /* JADX INFO: renamed from: ۥۖۡۥ, reason: contains not printable characters */
    public static int f1029 = 2;

    /* JADX INFO: renamed from: ۥۧ۟ۥ, reason: contains not printable characters */
    public static int f1030 = 1;

    /* JADX INFO: renamed from: ۦۙۤۥ, reason: contains not printable characters */
    public static int f1031 = 3;

    /* JADX INFO: renamed from: ۦۖ۫, reason: contains not printable characters */
    public static boolean m2467(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService(C0343.m2530("NjsoQ102IC9bUSEt"))).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public static void m2466(Context context, String str) {
        Toast.makeText(context, str, 0).show();
    }
}
