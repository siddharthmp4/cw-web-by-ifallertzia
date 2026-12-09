package qgrapx;

import com.careerwillapp.ABhi.MainActivity;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.iid.InstanceIdResult;

/* JADX INFO: renamed from: qgrapx.ۦۜ۫, reason: contains not printable characters */
/* JADX INFO: compiled from: MainActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0164 implements OnCompleteListener<InstanceIdResult> {

    /* JADX INFO: renamed from: ۥۡ۟ۥ, reason: contains not printable characters */
    final /* synthetic */ MainActivity f742;

    public C0164(MainActivity mainActivity) {
        this.f742 = mainActivity;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task<InstanceIdResult> task) {
        task.isSuccessful();
        task.getResult().getToken();
        if (task.getException() != null) {
            task.getException().getMessage();
        }
    }
}
