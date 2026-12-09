package qgrapx;

import android.view.View;
import android.widget.ImageView;
import com.careerwillapp.ABhi.R;
import com.google.gson.Gson;
import java.util.HashMap;

/* JADX INFO: renamed from: qgrapx.ۦۤ۬, reason: contains not printable characters */
/* JADX INFO: compiled from: SearchActivity.java */
/* JADX INFO: loaded from: classes9.dex */
class ViewOnClickListenerC0262 implements View.OnClickListener {

    /* JADX INFO: renamed from: ۥۦۗۥ, reason: contains not printable characters */
    private final /* synthetic */ int f972;

    /* JADX INFO: renamed from: ۦۘۙۥ, reason: contains not printable characters */
    final /* synthetic */ C0258 f973;

    /* JADX INFO: renamed from: ۦۘۜۥ, reason: contains not printable characters */
    private final /* synthetic */ ImageView f974;

    ViewOnClickListenerC0262(C0258 c0258, int i, ImageView imageView) {
        this.f973 = c0258;
        this.f972 = i;
        this.f974 = imageView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f973.f963.f315.contains(this.f973.f964.get(this.f972).get(C0343.m2530("PDA=")).toString())) {
            this.f973.f963.f312 = new HashMap();
            this.f973.f963.f312.put(C0343.m2530("PDA="), this.f973.f964.get(this.f972).get(C0343.m2530("PDA=")).toString());
            this.f973.f963.f312.put(C0343.m2530("NzUyTlAbNStI"), this.f973.f964.get(this.f972).get(C0343.m2530("NzUyTlAbNStI")).toString());
            this.f973.f963.f312.put(C0343.m2530("PDknSl0AJio="), this.f973.f964.get(this.f972).get(C0343.m2530("PDknSl0AJio=")).toString());
            this.f973.f963.f312.put(C0343.m2530("PDo1WUogNzJCShs1K0g="), this.f973.f964.get(this.f972).get(C0343.m2530("PDo1WUogNzJCShs1K0g=")).toString());
            this.f973.f963.f314.remove(this.f973.f963.f312);
            C0312.m2466(this.f973.f963.getApplicationContext(), C0343.m2530("FzUyTlB1BiNAVyMxIg1eJzsrDX40IilfUSExNQ3ayNg="));
            this.f974.setImageResource(R.drawable.favorite_40px);
            this.f973.f963.f315.edit().remove(this.f973.f964.get(this.f972).get(C0343.m2530("PDA=")).toString()).commit();
        } else {
            this.f973.f963.f312 = new HashMap();
            this.f973.f963.f312.put(C0343.m2530("PDA="), this.f973.f964.get(this.f972).get(C0343.m2530("PDA=")).toString());
            this.f973.f963.f312.put(C0343.m2530("NzUyTlAbNStI"), this.f973.f964.get(this.f972).get(C0343.m2530("NzUyTlAbNStI")).toString());
            this.f973.f963.f312.put(C0343.m2530("PDknSl0AJio="), this.f973.f964.get(this.f972).get(C0343.m2530("PDknSl0AJio=")).toString());
            this.f973.f963.f312.put(C0343.m2530("PDo1WUogNzJCShs1K0g="), this.f973.f964.get(this.f972).get(C0343.m2530("PDo1WUogNzJCShs1K0g=")).toString());
            this.f973.f963.f314.add(this.f973.f963.f312);
            C0312.m2466(this.f973.f963.getApplicationContext(), C0343.m2530("FzUyTlB1FSJJXTF0MkIYEzUwQko8ICNeGLfIww=="));
            this.f974.setImageResource(R.drawable.favorite_check_40px);
            this.f973.f963.f315.edit().putString(this.f973.f964.get(this.f972).get(C0343.m2530("PDA=")).toString(), C0343.m2530("GT0tSFw=")).commit();
        }
        this.f973.f963.f315.edit().putString(C0343.m2530("JTUvSX40IgpESyECL0hP"), new Gson().toJson(this.f973.f963.f314)).commit();
    }
}
