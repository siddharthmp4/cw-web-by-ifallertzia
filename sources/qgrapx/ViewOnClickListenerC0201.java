package qgrapx;

import android.view.View;
import com.careerwillapp.ABhi.NotesActivity;

/* JADX INFO: renamed from: qgrapx.ۦ۠۬, reason: contains not printable characters */
/* JADX INFO: compiled from: NotesActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class ViewOnClickListenerC0201 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۥۦۥ, reason: contains not printable characters */
    final /* synthetic */ NotesActivity f852;

    public ViewOnClickListenerC0201(NotesActivity notesActivity) {
        this.f852 = notesActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f852.onBackPressed();
    }
}
