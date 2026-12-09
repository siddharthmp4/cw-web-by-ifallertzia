package qgrapx;

import com.careerwillapp.ABhi.MainActivity;
import java.util.TimerTask;

/* JADX INFO: renamed from: qgrapx.ۦۜۥ, reason: contains not printable characters */
/* JADX INFO: compiled from: MainActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0160 extends TimerTask {

    /* JADX INFO: renamed from: ۦ۬ۥ, reason: contains not printable characters */
    final /* synthetic */ MainActivity f738;

    public C0160(MainActivity mainActivity) {
        this.f738 = mainActivity;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        if (this.f738.f211 || this.f738.isFinishing()) {
            return;
        }
        this.f738.runOnUiThread(new RunnableC0158(this));
    }
}
