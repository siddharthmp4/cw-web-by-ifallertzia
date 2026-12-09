package qgrapx;

import android.view.View;
import android.widget.ImageView;
import com.careerwillapp.ABhi.R;
import com.google.gson.Gson;
import java.util.HashMap;

/* JADX INFO: renamed from: qgrapx.ۦۙۗ, reason: contains not printable characters */
/* JADX INFO: compiled from: FreeBatchesFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0095 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۦۥۗ, reason: contains not printable characters */
    final /* synthetic */ C0094 f606;

    /* JADX INFO: renamed from: ۦۥۘ, reason: contains not printable characters */
    private final /* synthetic */ int f607;

    /* JADX INFO: renamed from: ۦۥۛ, reason: contains not printable characters */
    private final /* synthetic */ ImageView f608;

    ViewOnClickListenerC0095(C0094 c0094, int i, ImageView imageView) {
        this.f606 = c0094;
        this.f607 = i;
        this.f608 = imageView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f606.f604.f640.contains(this.f606.f605.get(this.f607).get("id").toString())) {
            this.f606.f604.f633 = new HashMap();
            this.f606.f604.f633.put("id", this.f606.f605.get(this.f607).get("id").toString());
            this.f606.f604.f633.put("batchName", this.f606.f605.get(this.f607).get("batchName").toString());
            this.f606.f604.f633.put("imageUrl", this.f606.f605.get(this.f607).get("imageUrl").toString());
            this.f606.f604.f633.put("instructorName", this.f606.f605.get(this.f607).get("instructorName").toString());
            this.f606.f604.f636.remove(this.f606.f604.f633);
            C0312.m2466(this.f606.f604.getContext().getApplicationContext(), "Batch Removed from Favorites ❌");
            this.f608.setImageResource(R.drawable.favorite_40px);
            this.f606.f604.f640.edit().remove(this.f606.f605.get(this.f607).get("id").toString()).commit();
        } else {
            this.f606.f604.f633 = new HashMap();
            this.f606.f604.f633.put("id", this.f606.f605.get(this.f607).get("id").toString());
            this.f606.f604.f633.put("batchName", this.f606.f605.get(this.f607).get("batchName").toString());
            this.f606.f604.f633.put("imageUrl", this.f606.f605.get(this.f607).get("imageUrl").toString());
            this.f606.f604.f633.put("instructorName", this.f606.f605.get(this.f607).get("instructorName").toString());
            this.f606.f604.f636.add(this.f606.f604.f633);
            C0312.m2466(this.f606.f604.getContext().getApplicationContext(), "Batch Added to Favorites ✅");
            this.f608.setImageResource(R.drawable.favorite_check_40px);
            this.f606.f604.f640.edit().putString(this.f606.f605.get(this.f607).get("id").toString(), "Liked").commit();
        }
        this.f606.f604.f640.edit().putString("paidFavListView", new Gson().toJson(this.f606.f604.f636)).commit();
    }
}
