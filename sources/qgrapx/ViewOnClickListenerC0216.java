package qgrapx;

import android.view.View;
import com.careerwillapp.ABhi.BatchChaptersActivity;
import com.careerwillapp.ABhi.GetchapterActivity;
import com.google.gson.Gson;

/* JADX INFO: renamed from: qgrapx.ۦۡۧ, reason: contains not printable characters */
/* JADX INFO: compiled from: PhysicsActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0216 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۥۤۗۥ, reason: contains not printable characters */
    private final /* synthetic */ int f894;

    /* JADX INFO: renamed from: ۦۖۙۥ, reason: contains not printable characters */
    final /* synthetic */ C0223 f895;

    ViewOnClickListenerC0216(C0223 c0223, int i) {
        this.f895 = c0223;
        this.f894 = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            this.f895.f902.f251 = this.f895.f903.get(this.f894);
            if (this.f895.f903.get(this.f894).get(C0343.m2530("NjwnXUwwJhlOVyA6Mg==")).toString().equals(C0343.m2530("ZQ=="))) {
                this.f895.f902.f249.setClass(this.f895.f902.getApplicationContext(), GetchapterActivity.class);
                this.f895.f902.f259.edit().putString(C0343.m2530("NjwnXUwwJhZfXSM9KVhLETUyTA=="), new Gson().toJson(this.f895.f902.f251)).commit();
                this.f895.f902.startActivity(this.f895.f902.f249);
            } else {
                this.f895.f902.f249.setClass(this.f895.f902.getApplicationContext(), BatchChaptersActivity.class);
                this.f895.f902.f249.putExtra(C0343.m2530("JiEkR102IBZfXSM9KVhLETUyTA=="), new Gson().toJson(this.f895.f902.f251));
                this.f895.f902.startActivity(this.f895.f902.f249);
            }
        } catch (Exception e) {
            C0312.m2466(this.f895.f902.getApplicationContext(), e.toString());
        }
    }
}
