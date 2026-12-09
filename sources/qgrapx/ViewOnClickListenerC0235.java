package qgrapx;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.careerwillapp.ABhi.R;
import com.google.android.material.bottomsheet.BottomSheetDialog;

/* JADX INFO: renamed from: qgrapx.ۦۢۨ, reason: contains not printable characters */
/* JADX INFO: compiled from: ProfileFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0235 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۗۙۥ, reason: contains not printable characters */
    final /* synthetic */ C0261 f928;

    /* JADX INFO: renamed from: ۦۨۚۥ, reason: contains not printable characters */
    private final /* synthetic */ int f929;

    ViewOnClickListenerC0235(C0261 c0261, int i) {
        this.f928 = c0261;
        this.f929 = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this.f928.f970.requireContext());
        View viewInflate = this.f928.f970.getActivity().getLayoutInflater().inflate(R.layout.watched_history, (ViewGroup) null);
        bottomSheetDialog.setContentView(viewInflate);
        if (bottomSheetDialog.getWindow() != null) {
            bottomSheetDialog.getWindow().findViewById(R.id.design_bottom_sheet).setBackgroundResource(android.R.color.transparent);
        }
        bottomSheetDialog.setCancelable(true);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.slide);
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.remove_linear);
        linearLayout.setBackground(new C0227(this).m2425(10, -4342339));
        linearLayout2.setOnClickListener(new ViewOnClickListenerC0226(this, this.f929, bottomSheetDialog));
        bottomSheetDialog.show();
    }
}
