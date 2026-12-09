package qgrapx;

import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.careerwillapp.ABhi.LecturesActivity;
import com.careerwillapp.ABhi.R;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: qgrapx.ۦۛۢ, reason: contains not printable characters */
/* JADX INFO: compiled from: LecturesActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0140 extends BaseAdapter {

    /* JADX INFO: renamed from: ۦۛ۫, reason: contains not printable characters */
    ArrayList<HashMap<String, Object>> f688;

    /* JADX INFO: renamed from: ۦۧۧ, reason: contains not printable characters */
    final /* synthetic */ LecturesActivity f689;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public C0140(LecturesActivity lecturesActivity, ArrayList<HashMap<String, Object>> arrayList) {
        this.f689 = lecturesActivity;
        this.f688 = arrayList;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f688.size();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public HashMap<String, Object> getItem(int i) {
        return this.f688.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View viewInflate = view == null ? this.f689.getLayoutInflater().inflate(R.layout.video, (ViewGroup) null) : view;
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.outer);
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.linear19);
        LinearLayout linearLayout3 = (LinearLayout) viewInflate.findViewById(R.id.linear_more);
        LinearLayout linearLayout4 = (LinearLayout) viewInflate.findViewById(R.id.imgouter);
        LinearLayout linearLayout5 = (LinearLayout) viewInflate.findViewById(R.id.video_duration_container);
        TextView textView = (TextView) viewInflate.findViewById(R.id.video_duration);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.title);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.time);
        linearLayout3.setVisibility(8);
        linearLayout.setBackground(new C0131(this).m2282(30, 2, this.f689.getResources().getColor(R.color.primaryColor), this.f689.getResources().getColor(R.color.linearHighlight)));
        linearLayout4.setBackground(new C0132(this).m2283(30, 2, this.f689.getResources().getColor(R.color.primaryColor), this.f689.getResources().getColor(R.color.linearHighlight)));
        textView2.setText(((HashMap) this.f689.f170.get(i)).get(C0343.m2530("OTE1Xlc7GidAXQ==")).toString());
        if (((HashMap) this.f689.f170.get(i)).get(C0343.m2530("IT0rSHwgJidZUTo6")).toString().isEmpty()) {
            linearLayout5.setVisibility(8);
        } else {
            linearLayout5.setVisibility(0);
        }
        textView.setText(((HashMap) this.f689.f170.get(i)).get(C0343.m2530("IT0rSHwgJidZUTo6")).toString());
        textView2.setTypeface(Typeface.createFromAsset(this.f689.getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GU9XOTBoWUwz")), 1);
        textView3.setTypeface(Typeface.createFromAsset(this.f689.getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 1);
        textView2.setTextSize(0, this.f689.getResources().getDimension(R.dimen._12ssp));
        textView3.setTextSize(0, this.f689.getResources().getDimension(R.dimen._10ssp));
        textView.setTextSize(0, this.f689.getResources().getDimension(R.dimen._10ssp));
        ((ViewGroup.MarginLayoutParams) linearLayout2.getLayoutParams()).setMargins(this.f689.getResources().getDimensionPixelSize(R.dimen._6sdp), this.f689.getResources().getDimensionPixelSize(R.dimen._6sdp), this.f689.getResources().getDimensionPixelSize(R.dimen._6sdp), this.f689.getResources().getDimensionPixelSize(R.dimen._6sdp));
        textView3.setText(((HashMap) this.f689.f170.get(i)).get(C0343.m2530("JiAnX0wRNTJIbDw5Iw==")).toString().replace(C0343.m2530("eA=="), " "));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        float f = 30;
        float f2 = 0;
        gradientDrawable.setCornerRadii(new float[]{f, f, f2, f2, f, f, f2, f2});
        gradientDrawable.setColor(this.f689.getResources().getColor(R.color.linearHighlight));
        gradientDrawable.setStroke(2, this.f689.getResources().getColor(R.color.primaryColor));
        linearLayout5.setBackground(gradientDrawable);
        linearLayout4.setPadding(this.f689.getResources().getDimensionPixelSize(R.dimen._2sdp), this.f689.getResources().getDimensionPixelSize(R.dimen._2sdp), this.f689.getResources().getDimensionPixelSize(R.dimen._2sdp), this.f689.getResources().getDimensionPixelSize(R.dimen._2sdp));
        linearLayout4.setLayoutParams(new C0130(this, this.f689.getResources().getDimensionPixelSize(R.dimen._100sdp), this.f689.getResources().getDimensionPixelSize(R.dimen._75sdp)));
        return viewInflate;
    }
}
