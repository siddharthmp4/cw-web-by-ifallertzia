package qgrapx;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;

/* JADX INFO: renamed from: qgrapx.ۦۜۜ, reason: contains not printable characters */
/* JADX INFO: compiled from: Media3Helper.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0154 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۤۚۥ, reason: contains not printable characters */
    final /* synthetic */ C0150 f732;

    ViewOnClickListenerC0154(C0150 c0150) {
        this.f732 = c0150;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String[] strArr = {C0343.m2530("PDArA1E7ICNfVjAgaElXIjoqQlkxeitMVjQzI18WJTgzXg=="), C0343.m2530("PDArA1E7ICNfVjAgaElXIjoqQlkxeitMVjQzI18="), C0343.m2530("PDArA1E7ICNfVjAgaElXIjoqQlkxeitMVjQzI18WNDArA1Q8ICM="), C0343.m2530("NjsrA1QwNTBHXTs6aEALIGwiQk87OClMXDAm")};
        Context context = view.getContext();
        for (int i = 0; i < 4; i++) {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(strArr[i]);
            if (launchIntentForPackage != null) {
                launchIntentForPackage.setAction(C0343.m2530("NDoiX1c8MGhEViExKFkWNDcyRFc7ehBkfQI="));
                launchIntentForPackage.setData(Uri.parse(this.f732.f709));
                context.startActivity(launchIntentForPackage);
                return;
            }
        }
        Intent intent = new Intent(C0343.m2530("NDoiX1c8MGhEViExKFkWNDcyRFc7ehBkfQI="), Uri.parse(C0343.m2530("PSAyXUtve2ldVDQtaEpXOjMqSBY2OysCSyE7NEgXNCQ2XhcxMTJMUTkneURcaD0iQBY8OjJISjsxMgNcOiMoQVc0MGhAWTs1IUhK")));
        C0312.m2466(context, C0343.m2530("ETsxQ1Q6NSINCREZZmxIJXpoDBk="));
        context.startActivity(intent);
    }
}
