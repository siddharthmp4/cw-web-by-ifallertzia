package qgrapx;

import android.view.View;
import android.widget.BaseAdapter;
import com.google.gson.Gson;

/* JADX INFO: renamed from: qgrapx.ۥۡۦۥ, reason: contains not printable characters */
/* JADX INFO: compiled from: MyfavouriteFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0034 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۥۤۥ, reason: contains not printable characters */
    private final /* synthetic */ int f467;

    /* JADX INFO: renamed from: ۦۥ۠ۥ, reason: contains not printable characters */
    final /* synthetic */ C0205 f468;

    ViewOnClickListenerC0034(C0205 c0205, int i) {
        this.f468 = c0205;
        this.f467 = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f468.f857.f803.contains(this.f468.f858.get(this.f467).get(C0343.m2530("PDA=")).toString())) {
            this.f468.f857.f803.edit().remove(this.f468.f858.get(this.f467).get(C0343.m2530("PDA=")).toString()).commit();
            this.f468.f857.f799.remove(this.f467);
            C0312.m2466(this.f468.f857.getContext().getApplicationContext(), C0343.m2530("FzUyTlB1BiNAVyMxIg1eJzsrDX40IilfUSExNQ3ayNg="));
            ((BaseAdapter) this.f468.f857.f796.getAdapter()).notifyDataSetChanged();
            if (this.f468.f858.size() == 0) {
                this.f468.f857.f797.setVisibility(0);
            }
        }
        this.f468.f857.f803.edit().putString(C0343.m2530("JTUvSX40IgpESyECL0hP"), new Gson().toJson(this.f468.f857.f799)).commit();
    }
}
