package qgrapx;

import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.app.AlertDialog;
import androidx.core.view.ViewCompat;
import com.careerwillapp.ABhi.R;
import com.careerwillapp.ABhi.SettingsActivity;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

/* JADX INFO: renamed from: qgrapx.ۥۡۜۥ, reason: contains not printable characters */
/* JADX INFO: compiled from: SettingsActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0030 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۥۦ۟ۥ, reason: contains not printable characters */
    final /* synthetic */ SettingsActivity f460;

    public ViewOnClickListenerC0030(SettingsActivity settingsActivity) {
        this.f460 = settingsActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View viewInflate = this.f460.getLayoutInflater().inflate(R.layout.custom_theme, (ViewGroup) null);
        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(this.f460);
        materialAlertDialogBuilder.setView(viewInflate);
        final AlertDialog alertDialogCreate = materialAlertDialogBuilder.create();
        alertDialogCreate.show();
        int[] iArr = {-11751600, -12627531, -769226, -1499549, -6543440, -14575885, -16738680, -5317, -26624, -43230, -8825528, -6381922, -10453621, ViewCompat.MEASURED_STATE_MASK, -1, -12703965, -15064194, -16757440, -4246004};
        int i = 0;
        while (i < 19) {
            final int i2 = iArr[i];
            Resources resources = this.f460.getResources();
            StringBuilder sb = new StringBuilder(C0343.m2530("NjsqQk0n"));
            i++;
            sb.append(i);
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(resources.getIdentifier(sb.toString(), C0343.m2530("PDA="), this.f460.getPackageName()));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(i2);
            gradientDrawable.setCornerRadius(100.0f);
            linearLayout.setBackground(gradientDrawable);
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: qgrapx.ۥۡۜۥ$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f$0.m2160(i2, alertDialogCreate, view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public /* synthetic */ void m2160(int i, AlertDialog alertDialog, View view) {
        this.f460.findViewById(R.id.body).setBackgroundColor(i);
        alertDialog.dismiss();
    }
}
