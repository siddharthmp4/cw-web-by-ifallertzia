package qgrapx;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.view.View;
import com.careerwillapp.ABhi.SettingsActivity;
import com.google.android.material.snackbar.Snackbar;

/* JADX INFO: renamed from: qgrapx.ۦۥۧ, reason: contains not printable characters */
/* JADX INFO: compiled from: SettingsActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0281 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۘ۠ۥ, reason: contains not printable characters */
    final /* synthetic */ SettingsActivity f994;

    public ViewOnClickListenerC0281(SettingsActivity settingsActivity) {
        this.f994 = settingsActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SettingsActivity settingsActivity = this.f994;
        settingsActivity.getApplicationContext();
        ((ClipboardManager) settingsActivity.getSystemService(C0343.m2530("NjgvXVo6NTRJ"))).setPrimaryClip(ClipData.newPlainText(C0343.m2530("NjgvXVo6NTRJ"), this.f994.f367.getString(C0343.m2530("ITst"), "").concat(this.f994.f367.getString(C0343.m2530("ITUh"), "")).replace(C0343.m2530("FzEnX10ndA=="), "")));
        Snackbar.make(this.f994.f382, C0343.m2530("ATstSFZ1FyldUTAwZn5NNjcjXkszISpBQXt6ZwwYb30="), -1).setAction(C0343.m2530("Gh8="), new ViewOnClickListenerC0282(this)).show();
    }
}
