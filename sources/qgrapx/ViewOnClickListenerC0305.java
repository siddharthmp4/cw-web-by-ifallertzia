package qgrapx;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.careerwillapp.ABhi.R;
import com.careerwillapp.ABhi.SigninActivity;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.textfield.TextInputEditText;

/* JADX INFO: renamed from: qgrapx.ۦۧۘ, reason: contains not printable characters */
/* JADX INFO: compiled from: SigninActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0305 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦ۫ۢۥ, reason: contains not printable characters */
    final /* synthetic */ SigninActivity f1022;

    public ViewOnClickListenerC0305(SigninActivity signinActivity) {
        this.f1022 = signinActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this.f1022);
        View viewInflate = this.f1022.getLayoutInflater().inflate(R.layout.enter_token, (ViewGroup) null);
        bottomSheetDialog.setContentView(viewInflate);
        if (bottomSheetDialog.getWindow() != null) {
            bottomSheetDialog.getWindow().findViewById(R.id.design_bottom_sheet).setBackgroundResource(android.R.color.transparent);
        }
        bottomSheetDialog.setCancelable(false);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.slide);
        TextView textView = (TextView) viewInflate.findViewById(R.id.title);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.subtitle);
        TextInputEditText textInputEditText = (TextInputEditText) viewInflate.findViewById(R.id.edittext1);
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.cancel);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.cancel_t);
        LinearLayout linearLayout3 = (LinearLayout) viewInflate.findViewById(R.id.select);
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.select_t);
        LinearLayout linearLayout4 = (LinearLayout) viewInflate.findViewById(R.id.space_linear);
        textInputEditText.setFocusableInTouchMode(true);
        textInputEditText.setEnabled(true);
        linearLayout.setBackground(new C0303(this).m2464(10, -4342339));
        textView4.setBackground(new C0301(this).m2462(360, this.f1022.getResources().getColor(R.color.primaryColor)));
        textView3.setBackground(new C0300(this).m2461(360, this.f1022.getResources().getColor(R.color.primaryLightColor)));
        textView.setTextSize(0, this.f1022.getResources().getDimension(R.dimen._18ssp));
        textView2.setTextSize(0, this.f1022.getResources().getDimension(R.dimen._11ssp));
        textInputEditText.setTextSize(0, this.f1022.getResources().getDimension(R.dimen._11ssp));
        textView3.setTextSize(0, this.f1022.getResources().getDimension(R.dimen._12ssp));
        textView4.setTextSize(0, this.f1022.getResources().getDimension(R.dimen._12ssp));
        linearLayout2.setBackground(new C0302(this).m2463(360, this.f1022.getResources().getColor(R.color.primaryLightColor)));
        linearLayout3.setBackground(new C0295(this).m2460(360, this.f1022.getResources().getColor(R.color.primaryColor)));
        linearLayout4.setLayoutParams(new LinearLayout.LayoutParams(this.f1022.getResources().getDimensionPixelSize(R.dimen._10sdp), -2));
        textInputEditText.setOnEditorActionListener(new C0293(this, linearLayout3));
        linearLayout3.setOnClickListener(new ViewOnClickListenerC0294(this, textInputEditText, bottomSheetDialog));
        linearLayout2.setOnClickListener(new ViewOnClickListenerC0299(this, bottomSheetDialog));
        bottomSheetDialog.show();
    }
}
