package qgrapx;

import android.net.Uri;
import android.view.View;
import com.careerwillapp.ABhi.SigninActivity;

/* JADX INFO: renamed from: qgrapx.ۦۧۜ, reason: contains not printable characters */
/* JADX INFO: compiled from: SigninActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0309 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦ۫۠ۥ, reason: contains not printable characters */
    final /* synthetic */ SigninActivity f1026;

    public ViewOnClickListenerC0309(SigninActivity signinActivity) {
        this.f1026 = signinActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f1026.f422.setAction(C0343.m2530("NDoiX1c8MGhEViExKFkWNDcyRFc7ehBkfQI="));
        this.f1026.f422.setData(Uri.parse(C0343.m2530("PSAyXUtve2laXTd6JUxKMDE0WlE5OGhOVzh7KkJfPDo=")));
        SigninActivity signinActivity = this.f1026;
        signinActivity.startActivity(signinActivity.f422);
    }
}
