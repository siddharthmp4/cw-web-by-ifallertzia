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

/* JADX INFO: renamed from: qgrapx.ۦۨۤ, reason: contains not printable characters */
/* JADX INFO: compiled from: TopiclecFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0332 extends BaseAdapter {

    /* JADX INFO: renamed from: ۥۖۥۥ, reason: contains not printable characters */
    final /* synthetic */ C0317 f1085;

    /* JADX INFO: renamed from: ۦۛ۫, reason: contains not printable characters */
    ArrayList<HashMap<String, Object>> f1086;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public C0332(C0317 c0317, ArrayList<HashMap<String, Object>> arrayList) {
        this.f1085 = c0317;
        this.f1086 = arrayList;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f1086.size();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public HashMap<String, Object> getItem(int i) {
        return this.f1086.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View viewInflate = view == null ? this.f1085.getActivity().getLayoutInflater().inflate(R.layout.video, (ViewGroup) null) : view;
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.outer);
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.linear19);
        LinearLayout linearLayout3 = (LinearLayout) viewInflate.findViewById(R.id.linear_more);
        LinearLayout linearLayout4 = (LinearLayout) viewInflate.findViewById(R.id.imgouter);
        LinearLayout linearLayout5 = (LinearLayout) viewInflate.findViewById(R.id.video_duration_container);
        TextView textView = (TextView) viewInflate.findViewById(R.id.video_duration);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.title);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.time);
        linearLayout3.setVisibility(8);
        linearLayout.setBackground(new C0331(this).m2503(30, 2, this.f1085.getResources().getColor(R.color.primaryColor), this.f1085.getResources().getColor(R.color.linearHighlight)));
        linearLayout4.setBackground(new C0336(this).m2520(30, 2, this.f1085.getResources().getColor(R.color.primaryColor), this.f1085.getResources().getColor(R.color.linearHighlight)));
        textView2.setText(this.f1086.get(i).get(C0343.m2530("OTE1Xlc7GidAXQ==")).toString());
        if (this.f1086.get(i).get(C0343.m2530("IT0rSHwgJidZUTo6")).toString().isEmpty()) {
            linearLayout5.setVisibility(8);
        } else {
            linearLayout5.setVisibility(0);
        }
        textView.setText(this.f1086.get(i).get(C0343.m2530("IT0rSHwgJidZUTo6")).toString());
        textView2.setTypeface(Typeface.createFromAsset(this.f1085.getContext().getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GU9XOTBoWUwz")), 1);
        textView3.setTypeface(Typeface.createFromAsset(this.f1085.getContext().getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 1);
        textView2.setTextSize(0, this.f1085.getResources().getDimension(R.dimen._12ssp));
        textView3.setTextSize(0, this.f1085.getResources().getDimension(R.dimen._10ssp));
        textView.setTextSize(0, this.f1085.getResources().getDimension(R.dimen._10ssp));
        ((ViewGroup.MarginLayoutParams) linearLayout2.getLayoutParams()).setMargins(this.f1085.getResources().getDimensionPixelSize(R.dimen._6sdp), this.f1085.getResources().getDimensionPixelSize(R.dimen._6sdp), this.f1085.getResources().getDimensionPixelSize(R.dimen._6sdp), this.f1085.getResources().getDimensionPixelSize(R.dimen._6sdp));
        textView3.setText(this.f1086.get(i).get(C0343.m2530("JiAnX0wRNTJIbDw5Iw==")).toString().replace(C0343.m2530("eA=="), " "));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        float f = 30;
        float f2 = 0;
        gradientDrawable.setCornerRadii(new float[]{f, f, f2, f2, f, f, f2, f2});
        gradientDrawable.setColor(this.f1085.getResources().getColor(R.color.linearHighlight));
        gradientDrawable.setStroke(2, this.f1085.getResources().getColor(R.color.primaryColor));
        linearLayout5.setBackground(gradientDrawable);
        linearLayout4.setPadding(this.f1085.getResources().getDimensionPixelSize(R.dimen._2sdp), this.f1085.getResources().getDimensionPixelSize(R.dimen._2sdp), this.f1085.getResources().getDimensionPixelSize(R.dimen._2sdp), this.f1085.getResources().getDimensionPixelSize(R.dimen._2sdp));
        linearLayout4.setLayoutParams(new C0334(this, this.f1085.getResources().getDimensionPixelSize(R.dimen._100sdp), this.f1085.getResources().getDimensionPixelSize(R.dimen._75sdp)));
        linearLayout.setOnClickListener(new ViewOnClickListenerC0248(this, i));
        return viewInflate;
    }
}
