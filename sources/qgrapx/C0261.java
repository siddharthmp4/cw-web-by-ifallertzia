package qgrapx;

import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.careerwillapp.ABhi.R;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: qgrapx.ۦۤ۫ۥ, reason: contains not printable characters */
/* JADX INFO: compiled from: ProfileFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0261 extends BaseAdapter {

    /* JADX INFO: renamed from: ۥۥۖۥ, reason: contains not printable characters */
    final /* synthetic */ C0208 f970;

    /* JADX INFO: renamed from: ۦۛ۫, reason: contains not printable characters */
    ArrayList<HashMap<String, Object>> f971;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public C0261(C0208 c0208, ArrayList<HashMap<String, Object>> arrayList) {
        this.f970 = c0208;
        this.f971 = arrayList;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f971.size();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public HashMap<String, Object> getItem(int i) {
        return this.f971.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View viewInflate = view == null ? this.f970.getActivity().getLayoutInflater().inflate(R.layout.video, (ViewGroup) null) : view;
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.outer);
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.linear19);
        LinearLayout linearLayout3 = (LinearLayout) viewInflate.findViewById(R.id.linear_more);
        LinearLayout linearLayout4 = (LinearLayout) viewInflate.findViewById(R.id.imgouter);
        LinearLayout linearLayout5 = (LinearLayout) viewInflate.findViewById(R.id.video_duration_container);
        TextView textView = (TextView) viewInflate.findViewById(R.id.video_duration);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.title);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.time);
        linearLayout3.setVisibility(0);
        linearLayout.setBackground(new C0237(this).m2438(30, 2, this.f970.getResources().getColor(R.color.primaryColor), this.f970.getResources().getColor(R.color.linearHighlight)));
        View view2 = viewInflate;
        linearLayout4.setBackground(new C0233(this).m2436(30, 2, this.f970.getResources().getColor(R.color.primaryColor), this.f970.getResources().getColor(R.color.linearHighlight)));
        textView2.setText(this.f971.get(i).get(C0343.m2530("OTE1Xlc7GidAXQ==")).toString());
        textView.setText(this.f971.get(i).get(C0343.m2530("IT0rSHwgJidZUTo6")).toString());
        if (((HashMap) this.f970.f874.get(i)).get(C0343.m2530("IT0rSHwgJidZUTo6")).toString().isEmpty()) {
            linearLayout5.setVisibility(8);
        } else {
            linearLayout5.setVisibility(0);
        }
        textView2.setTypeface(Typeface.createFromAsset(this.f970.getContext().getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GU9XOTBoWUwz")), 1);
        textView3.setTypeface(Typeface.createFromAsset(this.f970.getContext().getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 1);
        textView2.setTextSize(0, this.f970.getResources().getDimension(R.dimen._12ssp));
        textView3.setTextSize(0, this.f970.getResources().getDimension(R.dimen._10ssp));
        textView.setTextSize(0, this.f970.getResources().getDimension(R.dimen._10ssp));
        ((ViewGroup.MarginLayoutParams) linearLayout2.getLayoutParams()).setMargins(this.f970.getResources().getDimensionPixelSize(R.dimen._6sdp), this.f970.getResources().getDimensionPixelSize(R.dimen._6sdp), this.f970.getResources().getDimensionPixelSize(R.dimen._6sdp), this.f970.getResources().getDimensionPixelSize(R.dimen._6sdp));
        textView3.setText(this.f971.get(i).get(C0343.m2530("JiAnX0wRNTJIbDw5Iw==")).toString().replace(C0343.m2530("eA=="), " "));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        float f = 30;
        float f2 = 0;
        gradientDrawable.setCornerRadii(new float[]{f, f, f2, f2, f, f, f2, f2});
        gradientDrawable.setColor(this.f970.getResources().getColor(R.color.linearHighlight));
        gradientDrawable.setStroke(2, this.f970.getResources().getColor(R.color.primaryColor));
        linearLayout5.setBackground(gradientDrawable);
        linearLayout4.setPadding(this.f970.getResources().getDimensionPixelSize(R.dimen._2sdp), this.f970.getResources().getDimensionPixelSize(R.dimen._2sdp), this.f970.getResources().getDimensionPixelSize(R.dimen._2sdp), this.f970.getResources().getDimensionPixelSize(R.dimen._2sdp));
        linearLayout4.setLayoutParams(new C0234(this, this.f970.getResources().getDimensionPixelSize(R.dimen._100sdp), this.f970.getResources().getDimensionPixelSize(R.dimen._75sdp)));
        linearLayout.setOnClickListener(new ViewOnClickListenerC0231(this, i, textView2));
        linearLayout3.setOnClickListener(new ViewOnClickListenerC0235(this, i));
        return view2;
    }
}
