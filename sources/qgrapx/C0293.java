package qgrapx;

import android.view.KeyEvent;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: qgrapx.ۦۦ۠, reason: contains not printable characters */
/* JADX INFO: compiled from: SigninActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class C0293 implements TextView.OnEditorActionListener {

    /* JADX INFO: renamed from: ۦۚۖۥ, reason: contains not printable characters */
    private final /* synthetic */ LinearLayout f1006;

    /* JADX INFO: renamed from: ۦ۫ۘۥ, reason: contains not printable characters */
    final /* synthetic */ ViewOnClickListenerC0305 f1007;

    C0293(ViewOnClickListenerC0305 viewOnClickListenerC0305, LinearLayout linearLayout) {
        this.f1007 = viewOnClickListenerC0305;
        this.f1006 = linearLayout;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        this.f1006.performClick();
        return true;
    }
}
