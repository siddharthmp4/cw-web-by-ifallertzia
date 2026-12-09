package qgrapx;

import android.view.View;
import com.careerwillapp.ABhi.GetchapterActivity;
import com.google.gson.Gson;

/* JADX INFO: renamed from: qgrapx.ۦۗۢ, reason: contains not printable characters */
/* JADX INFO: compiled from: BatchChaptersActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0068 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۛ۠, reason: contains not printable characters */
    private final /* synthetic */ int f545;

    /* JADX INFO: renamed from: ۦۥۗۥ, reason: contains not printable characters */
    final /* synthetic */ C0279 f546;

    ViewOnClickListenerC0068(C0279 c0279, int i) {
        this.f546 = c0279;
        this.f545 = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            this.f546.f992.f39 = this.f546.f991.get(this.f545);
            this.f546.f992.f37.setClass(this.f546.f992.getApplicationContext(), GetchapterActivity.class);
            this.f546.f992.f47.edit().putString(C0343.m2530("NjwnXUwwJhZfXSM9KVhLETUyTA=="), new Gson().toJson(this.f546.f992.f39)).commit();
            this.f546.f992.startActivity(this.f546.f992.f37);
        } catch (Exception e) {
            C0312.m2466(this.f546.f992.getApplicationContext(), e.toString());
        }
    }
}
