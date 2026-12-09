package qgrapx;

import android.net.Uri;
import android.view.View;
import com.careerwillapp.ABhi.SettingsActivity;

/* JADX INFO: renamed from: qgrapx.ۦۤ۟, reason: contains not printable characters */
/* JADX INFO: compiled from: SettingsActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0245 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۙۗۥ, reason: contains not printable characters */
    final /* synthetic */ SettingsActivity f949;

    public ViewOnClickListenerC0245(SettingsActivity settingsActivity) {
        this.f949 = settingsActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f949.f380.setAction("android.intent.action.VIEW");
        this.f949.f380.setData(Uri.parse(this.f949.f367.getString("tgdl", "")));
        SettingsActivity settingsActivity = this.f949;
        settingsActivity.startActivity(settingsActivity.f380);
    }
}
