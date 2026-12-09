package qgrapx;

import android.content.Intent;
import com.careerwillapp.ABhi.HomeActivity;

/* JADX INFO: renamed from: qgrapx.ۦۖ۟, reason: contains not printable characters */
/* JADX INFO: compiled from: AuthVerifyActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class RunnableC0047 implements Runnable {

    /* JADX INFO: renamed from: ۦۙۨ, reason: contains not printable characters */
    final /* synthetic */ C0043 f487;

    RunnableC0047(C0043 c0043) {
        this.f487 = c0043;
    }

    @Override // java.lang.Runnable
    public void run() {
        Intent intent = new Intent();
        intent.setClass(this.f487.f483.f485.getApplicationContext(), HomeActivity.class);
        intent.setFlags(67108864);
        this.f487.f483.f485.startActivity(intent);
        this.f487.f483.f485.f28.cancel();
        this.f487.f483.f485.finish();
    }
}
