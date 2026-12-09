package qgrapx;

import android.view.View;
import com.careerwillapp.ABhi.PlayerActivity;

/* JADX INFO: renamed from: qgrapx.ۦۡۛ, reason: contains not printable characters */
/* JADX INFO: compiled from: PlayerActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnSystemUiVisibilityChangeListenerC0207 implements View.OnSystemUiVisibilityChangeListener {

    /* JADX INFO: renamed from: ۦۦۚۥ, reason: contains not printable characters */
    final /* synthetic */ PlayerActivity f860;

    public ViewOnSystemUiVisibilityChangeListenerC0207(PlayerActivity playerActivity) {
        this.f860 = playerActivity;
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public void onSystemUiVisibilityChange(int i) {
        if ((i & 4) == 0) {
            this.f860.m493();
        }
    }
}
