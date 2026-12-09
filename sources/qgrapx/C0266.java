package qgrapx;

import androidx.annotation.NonNull;
import com.careerwillapp.ABhi.MainActivity;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* JADX INFO: renamed from: qgrapx.ۦۥۖۥ, reason: contains not printable characters */
/* JADX INFO: compiled from: MainActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0266 implements OnCompleteListener<Void> {

    /* JADX INFO: renamed from: ۦ۬۟, reason: contains not printable characters */
    final /* synthetic */ MainActivity f978;

    public C0266(MainActivity mainActivity) {
        this.f978 = mainActivity;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(@NonNull Task<Void> task) {
        if (task.isSuccessful()) {
            this.f978.f194.edit().putString(C0343.m2530("GzsyRF48NydZUTo6"), C0343.m2530("ASYzSA==")).commit();
        } else {
            this.f978.f194.edit().putString(C0343.m2530("GzsyRF48NydZUTo6"), C0343.m2530("EzUqXl0=")).commit();
        }
    }
}
