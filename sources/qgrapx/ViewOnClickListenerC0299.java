package qgrapx;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetDialog;

/* JADX INFO: renamed from: qgrapx.ۦۦۧ, reason: contains not printable characters */
/* JADX INFO: compiled from: SigninActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0299 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۥۨۗۥ, reason: contains not printable characters */
    final /* synthetic */ ViewOnClickListenerC0305 f1015;

    /* JADX INFO: renamed from: ۦ۫ۚۥ, reason: contains not printable characters */
    private final /* synthetic */ BottomSheetDialog f1016;

    ViewOnClickListenerC0299(ViewOnClickListenerC0305 viewOnClickListenerC0305, BottomSheetDialog bottomSheetDialog) {
        this.f1015 = viewOnClickListenerC0305;
        this.f1016 = bottomSheetDialog;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f1016.dismiss();
    }
}
