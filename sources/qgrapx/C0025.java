package qgrapx;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.Toast;
import com.careerwillapp.ABhi.MadxABhiApp;
import java.util.Hashtable;

/* JADX INFO: renamed from: qgrapx.ۥ, reason: contains not printable characters */
/* JADX INFO: compiled from: AndroidUtilities.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0025 {

    /* JADX INFO: renamed from: ۦۖۙ, reason: contains not printable characters */
    private static Toast f441;

    /* JADX INFO: renamed from: ۦۖۚ, reason: contains not printable characters */
    public static boolean f442;

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public static final String f438 = C0343.m2530("MzsoWUt6JitIXDwhKwNMITI=");

    /* JADX INFO: renamed from: ۦۢۥ, reason: contains not printable characters */
    public static final String f455 = C0343.m2530("MzsoWUt6JitIXDwhK0RMNDgvThYhICA=");

    /* JADX INFO: renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final String f452 = C0343.m2530("MzsoWUt6JitCVjp6Mlle");

    /* JADX INFO: renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final String f451 = C0343.m2530("MzsoWUt6OTFyWjo4IgNMITI=");

    /* JADX INFO: renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final String f453 = C0343.m2530("MzsoWUt6NylYSjwxNHJWMCMZT1c5MGhZTDM=");

    /* JADX INFO: renamed from: ۦۖۢ, reason: contains not printable characters */
    public static DecelerateInterpolator f446 = new DecelerateInterpolator();

    /* JADX INFO: renamed from: ۥۡ۬ۥ, reason: contains not printable characters */
    public static AccelerateInterpolator f439 = new AccelerateInterpolator();

    /* JADX INFO: renamed from: ۦۖ۠, reason: contains not printable characters */
    public static OvershootInterpolator f444 = new OvershootInterpolator();

    /* JADX INFO: renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final RectF f445 = new RectF();

    /* JADX INFO: renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final Rect f449 = new Rect();

    /* JADX INFO: renamed from: ۦۖۧ, reason: contains not printable characters */
    public static float f450 = 1.0f;

    /* JADX INFO: renamed from: ۦۖۤ, reason: contains not printable characters */
    public static Point f447 = new Point();

    /* JADX INFO: renamed from: ۦۖۥ, reason: contains not printable characters */
    public static DisplayMetrics f448 = new DisplayMetrics();

    /* JADX INFO: renamed from: ۦۖۛ, reason: contains not printable characters */
    public static int f443 = 0;

    /* JADX INFO: renamed from: ۦۖۘ, reason: contains not printable characters */
    public static int f440 = 0;

    /* JADX INFO: renamed from: ۦۡۥ, reason: contains not printable characters */
    private static final Hashtable<String, Typeface> f454 = new Hashtable<>();

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public static int m2154(Context context) {
        int identifier = context.getResources().getIdentifier(C0343.m2530("JiAnWU0mCyRMSgo8I0RfPSA="), C0343.m2530("MT0rSFY="), C0343.m2530("NDoiX1c8MA=="));
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public static void m2155(Context context, Configuration configuration) {
        Display defaultDisplay;
        try {
            f450 = context.getResources().getDisplayMetrics().density;
            if (configuration == null) {
                configuration = context.getResources().getConfiguration();
            }
            boolean z = true;
            if (configuration.keyboard == 1 || configuration.hardKeyboardHidden != 1) {
                z = false;
            }
            f442 = z;
            WindowManager windowManager = (WindowManager) context.getSystemService(C0343.m2530("Ij0oSVci"));
            if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
                defaultDisplay.getMetrics(f448);
                defaultDisplay.getSize(f447);
            }
            if (configuration.screenWidthDp != 0) {
                int iCeil = (int) Math.ceil(configuration.screenWidthDp * f450);
                if (Math.abs(f447.x - iCeil) > 3) {
                    f447.x = iCeil;
                }
            }
            if (configuration.screenHeightDp != 0) {
                int iCeil2 = (int) Math.ceil(configuration.screenHeightDp * f450);
                if (Math.abs(f447.y - iCeil2) > 3) {
                    f447.y = iCeil2;
                }
            }
            C0103.m2244(C0343.m2530("ITkjXks0MyNeGDE9NV1UNC1mXlEvMWYQGA==") + f447.x + " " + f447.y + " " + f448.xdpi + C0343.m2530("LQ==") + f448.ydpi);
        } catch (Exception e) {
            C0103.m2244(C0343.m2530("ITkjXks0MyNeGA==") + e.toString());
        }
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public static int m2153(float f) {
        if (f == 0.0f) {
            return 0;
        }
        return (int) Math.ceil(f450 * f);
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public static void m2158(String str) {
        Toast toast = f441;
        if (toast == null) {
            f441 = Toast.makeText(MadxABhiApp.f188, str, 0);
        } else {
            toast.setText(str);
        }
        f441.show();
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public static void m2156(Runnable runnable) {
        m2157(runnable, 0L);
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public static void m2157(Runnable runnable, long j) {
        if (MadxABhiApp.f187 == null) {
            return;
        }
        if (j == 0) {
            MadxABhiApp.f187.post(runnable);
        } else {
            MadxABhiApp.f187.postDelayed(runnable, j);
        }
    }
}
