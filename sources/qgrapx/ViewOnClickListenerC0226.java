package qgrapx;

import android.view.View;
import android.widget.BaseAdapter;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.Gson;

/* JADX INFO: renamed from: qgrapx.ۦۢۜ, reason: contains not printable characters */
/* JADX INFO: compiled from: ProfileFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0226 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۥۥۚۥ, reason: contains not printable characters */
    private final /* synthetic */ int f908;

    /* JADX INFO: renamed from: ۦۗۛۥ, reason: contains not printable characters */
    private final /* synthetic */ BottomSheetDialog f909;

    /* JADX INFO: renamed from: ۦۗۜۥ, reason: contains not printable characters */
    final /* synthetic */ ViewOnClickListenerC0235 f910;

    ViewOnClickListenerC0226(ViewOnClickListenerC0235 viewOnClickListenerC0235, int i, BottomSheetDialog bottomSheetDialog) {
        this.f910 = viewOnClickListenerC0235;
        this.f908 = i;
        this.f909 = bottomSheetDialog;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f910.f928.f970.f885.contains(this.f910.f928.f971.get(this.f908).get(C0343.m2530("PDA=")).toString())) {
            this.f910.f928.f970.f885.edit().remove(this.f910.f928.f971.get(this.f908).get(C0343.m2530("PDA=")).toString()).commit();
            this.f910.f928.f971.remove(this.f908);
            ((BaseAdapter) this.f910.f928.f970.f869.getAdapter()).notifyDataSetChanged();
            if (this.f910.f928.f971.size() == 0) {
                this.f910.f928.f970.f870.setVisibility(0);
            }
        }
        this.f910.f928.f970.f885.edit().putString(C0343.m2530("PT01WVcnLQpESyECL0hP"), new Gson().toJson(this.f910.f928.f970.f874)).commit();
        this.f909.dismiss();
    }
}
