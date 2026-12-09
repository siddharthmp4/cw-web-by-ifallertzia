package qgrapx;

import android.view.KeyEvent;
import android.widget.TextView;
import com.careerwillapp.ABhi.SigninActivity;

/* JADX INFO: renamed from: qgrapx.ۦۨۗ, reason: contains not printable characters */
/* JADX INFO: compiled from: SigninActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0322 implements TextView.OnEditorActionListener {

    /* JADX INFO: renamed from: ۥۖ۟ۥ, reason: contains not printable characters */
    final /* synthetic */ SigninActivity f1075;

    public C0322(SigninActivity signinActivity) {
        this.f1075 = signinActivity;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        this.f1075.f404.performClick();
        return true;
    }
}
