package qgrapx;

import com.careerwillapp.ABhi.ExtractBatchesActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: qgrapx.ۥۖۥ, reason: contains not printable characters */
/* JADX INFO: compiled from: ExtractBatchesActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0026 implements InterfaceC0099 {

    /* JADX INFO: renamed from: ۦۡۨ, reason: contains not printable characters */
    final /* synthetic */ ExtractBatchesActivity f456;

    public C0026(ExtractBatchesActivity extractBatchesActivity) {
        this.f456 = extractBatchesActivity;
    }

    @Override // qgrapx.InterfaceC0099
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public void mo2159(ArrayList<String> arrayList) throws Throwable {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append("\n");
        }
        String str = C0343.m2530("eg==") + C0339.m2521(this.f456.f95.get(C0343.m2530("NzUyTlAbNStI")).toString()) + C0343.m2530("eyA+WQ==");
        String string = sb.toString();
        String strM2248 = C0104.m2248(this.f456.getApplicationContext());
        this.f456.f98 = strM2248.concat(str);
        File file = new File(strM2248);
        if (!file.exists()) {
            file.mkdirs();
        }
        C0104.m2249(this.f456.f98, string);
        this.f456.f93.edit().putString(C0343.m2530("PCcWX1c2MTVeUTsz"), C0343.m2530("ISYzSA==")).commit();
        ExtractBatchesActivity extractBatchesActivity = this.f456;
        extractBatchesActivity.m407(extractBatchesActivity.f98);
    }
}
