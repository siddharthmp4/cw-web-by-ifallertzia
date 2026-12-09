package qgrapx;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import com.bumptech.glide.Glide;
import com.careerwillapp.ABhi.R;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: qgrapx.ۦ۟ۦ, reason: contains not printable characters */
/* JADX INFO: compiled from: MybatchFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0179 extends PagerAdapter {

    /* JADX INFO: renamed from: ۦۛ۫, reason: contains not printable characters */
    ArrayList<HashMap<String, Object>> f810;

    /* JADX INFO: renamed from: ۦ۫, reason: contains not printable characters */
    Context f811;

    /* JADX INFO: renamed from: ۦ۬, reason: contains not printable characters */
    final /* synthetic */ C0167 f812;

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public C0179(C0167 c0167, ArrayList<HashMap<String, Object>> arrayList) {
        this.f812 = c0167;
        this.f811 = c0167.getContext().getApplicationContext();
        this.f810 = arrayList;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.f810.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((View) obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object obj) {
        return super.getItemPosition(obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public CharSequence getPageTitle(int i) {
        return C0343.m2530("JTUhSBg=") + String.valueOf(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        View viewInflate = LayoutInflater.from(this.f811).inflate(R.layout.slider_cus, viewGroup, false);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.imageview1);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.linear3);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.imageview3);
        TextView textView = (TextView) viewInflate.findViewById(R.id.title1);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{this.f812.getResources().getColor(R.color.colorPrimary), this.f812.getResources().getColor(R.color.primaryLightColor)});
        gradientDrawable.setCornerRadius(20.0f);
        linearLayout.setElevation(15.0f);
        RippleDrawable rippleDrawable = new RippleDrawable(ColorStateList.valueOf(this.f812.getResources().getColor(R.color.primaryLightColor)), gradientDrawable, null);
        linearLayout.setClickable(true);
        linearLayout.setBackground(rippleDrawable);
        if (i == 0) {
            Glide.with(this.f812.getContext().getApplicationContext()).load(Uri.parse(this.f812.f757.getString(C0343.m2530("ITwzQFpk"), ""))).into(imageView);
            Glide.with(this.f812.getContext().getApplicationContext()).load(Uri.parse(this.f812.f757.getString(C0343.m2530("PDcpQwk="), ""))).into(imageView2);
            textView.setText(this.f812.f757.getString(C0343.m2530("IT0yQV1k"), ""));
            linearLayout.setOnClickListener(new ViewOnClickListenerC0171(this));
        }
        if (i == 1) {
            Glide.with(this.f812.getContext().getApplicationContext()).load(Uri.parse(this.f812.f757.getString(C0343.m2530("ITwzQFpn"), ""))).into(imageView);
            Glide.with(this.f812.getContext().getApplicationContext()).load(Uri.parse(this.f812.f757.getString(C0343.m2530("PDcpQwo="), ""))).into(imageView2);
            textView.setText(this.f812.f757.getString(C0343.m2530("IT0yQV1n"), ""));
            linearLayout.setOnClickListener(new ViewOnClickListenerC0172(this));
        }
        if (i == 2) {
            Glide.with(this.f812.getContext().getApplicationContext()).load(Uri.parse(this.f812.f757.getString(C0343.m2530("ITwzQFpm"), ""))).into(imageView);
            Glide.with(this.f812.getContext().getApplicationContext()).load(Uri.parse(this.f812.f757.getString(C0343.m2530("PDcpQws="), ""))).into(imageView2);
            textView.setText(this.f812.f757.getString(C0343.m2530("IT0yQV1m"), ""));
            linearLayout.setOnClickListener(new ViewOnClickListenerC0169(this));
        }
        if (i == 3) {
            Glide.with(this.f812.getContext().getApplicationContext()).load(Uri.parse(this.f812.f757.getString(C0343.m2530("ITwzQFph"), ""))).into(imageView);
            Glide.with(this.f812.getContext().getApplicationContext()).load(Uri.parse(this.f812.f757.getString(C0343.m2530("PDcpQww="), ""))).into(imageView2);
            textView.setText(this.f812.f757.getString(C0343.m2530("IT0yQV1h"), ""));
            linearLayout.setOnClickListener(new ViewOnClickListenerC0170(this));
        }
        if (i == 4) {
            Glide.with(this.f812.getContext().getApplicationContext()).load(Uri.parse(this.f812.f757.getString(C0343.m2530("ITwzQFpg"), ""))).into(imageView);
            Glide.with(this.f812.getContext().getApplicationContext()).load(Uri.parse(this.f812.f757.getString(C0343.m2530("PDcpQw0="), ""))).into(imageView2);
            textView.setText(this.f812.f757.getString(C0343.m2530("IT0yQV1g"), ""));
            linearLayout.setOnClickListener(new ViewOnClickListenerC0173(this));
        }
        viewGroup.addView(viewInflate);
        return viewInflate;
    }
}
