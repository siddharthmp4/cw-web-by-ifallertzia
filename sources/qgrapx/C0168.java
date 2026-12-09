package qgrapx;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: qgrapx.ۦ۟ۘ, reason: contains not printable characters */
/* JADX INFO: compiled from: MybatchFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class C0168 extends BroadcastReceiver {

    /* JADX INFO: renamed from: ۦۗ, reason: contains not printable characters */
    final /* synthetic */ C0167 f784;

    C0168(C0167 c0167) {
        this.f784 = c0167;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        this.f784.f753 = intent.getStringExtra(C0343.m2530("JTs1"));
        C0167 c0167 = this.f784;
        c0167.f781 = Double.parseDouble(c0167.f753);
        RecyclerView recyclerView = this.f784.f751;
        C0167 c0168 = this.f784;
        recyclerView.setAdapter(new C0175(c0168, c0168.f748));
        this.f784.f751.smoothScrollToPosition((int) Double.parseDouble(this.f784.f753));
        C0167 c0169 = this.f784;
        c0169.f752 = Double.parseDouble(c0169.f753);
    }
}
