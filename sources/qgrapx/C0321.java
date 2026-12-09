package qgrapx;

import android.graphics.drawable.GradientDrawable;
import androidx.core.content.ContextCompat;
import com.careerwillapp.ABhi.R;
import com.careerwillapp.ABhi.SigninActivity;

/* JADX INFO: renamed from: qgrapx.ۦۨۖ, reason: contains not printable characters */
/* JADX INFO: compiled from: SigninActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0321 extends GradientDrawable {

    /* JADX INFO: renamed from: ۥۧ۬ۥ, reason: contains not printable characters */
    final /* synthetic */ SigninActivity f1074;

    public C0321(SigninActivity signinActivity) {
        this.f1074 = signinActivity;
        setShape(0);
        setColor(ContextCompat.getColor(signinActivity, R.color.primaryColor));
        setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 200.0f, 200.0f, 0.0f, 0.0f});
    }
}
