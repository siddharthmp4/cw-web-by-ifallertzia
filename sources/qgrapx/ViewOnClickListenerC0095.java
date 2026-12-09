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
        if (this.f606.f604.f640.contains(this.f606.f605.get(this.f607).get(C0343.m2530("PDA=")).toString())) {
            this.f606.f604.f633 = new HashMap();
            this.f606.f604.f633.put(C0343.m2530("PDA="), this.f606.f605.get(this.f607).get(C0343.m2530("PDA=")).toString());
            this.f606.f604.f633.put(C0343.m2530("NzUyTlAbNStI"), this.f606.f605.get(this.f607).get(C0343.m2530("NzUyTlAbNStI")).toString());
            this.f606.f604.f633.put(C0343.m2530("PDknSl0AJio="), this.f606.f605.get(this.f607).get(C0343.m2530("PDknSl0AJio=")).toString());
            this.f606.f604.f633.put(C0343.m2530("PDo1WUogNzJCShs1K0g="), this.f606.f605.get(this.f607).get(C0343.m2530("PDo1WUogNzJCShs1K0g=")).toString());
            this.f606.f604.f636.remove(this.f606.f604.f633);
            C0312.m2466(this.f606.f604.getContext().getApplicationContext(), C0343.m2530("FzUyTlB1BiNAVyMxIg1eJzsrDX40IilfUSExNQ3ayNg="));
            this.f608.setImageResource(R.drawable.favorite_40px);
            this.f606.f604.f640.edit().remove(this.f606.f605.get(this.f607).get(C0343.m2530("PDA=")).toString()).commit();
        } else {
            this.f606.f604.f633 = new HashMap();
            this.f606.f604.f633.put(C0343.m2530("PDA="), this.f606.f605.get(this.f607).get(C0343.m2530("PDA=")).toString());
            this.f606.f604.f633.put(C0343.m2530("NzUyTlAbNStI"), this.f606.f605.get(this.f607).get(C0343.m2530("NzUyTlAbNStI")).toString());
            this.f606.f604.f633.put(C0343.m2530("PDknSl0AJio="), this.f606.f605.get(this.f607).get(C0343.m2530("PDknSl0AJio=")).toString());
            this.f606.f604.f633.put(C0343.m2530("PDo1WUogNzJCShs1K0g="), this.f606.f605.get(this.f607).get(C0343.m2530("PDo1WUogNzJCShs1K0g=")).toString());
            this.f606.f604.f636.add(this.f606.f604.f633);
            C0312.m2466(this.f606.f604.getContext().getApplicationContext(), C0343.m2530("FzUyTlB1FSJJXTF0MkIYEzUwQko8ICNeGLfIww=="));
            this.f608.setImageResource(R.drawable.favorite_check_40px);
            this.f606.f604.f640.edit().putString(this.f606.f605.get(this.f607).get(C0343.m2530("PDA=")).toString(), C0343.m2530("GT0tSFw=")).commit();
        }
        this.f606.f604.f640.edit().putString(C0343.m2530("JTUvSX40IgpESyECL0hP"), new Gson().toJson(this.f606.f604.f636)).commit();
    }
}
