package qgrapx;

import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.careerwillapp.ABhi.R;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: qgrapx.ۦ۫ۡ, reason: contains not printable characters */
/* JADX INFO: compiled from: TopicnotesFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0348 extends BaseAdapter {

    /* JADX INFO: renamed from: ۦۛ۫, reason: contains not printable characters */
    ArrayList<HashMap<String, Object>> f1141;

    /* JADX INFO: renamed from: ۦ۬ۙۥ, reason: contains not printable characters */
    final /* synthetic */ C0335 f1142;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public C0348(C0335 c0335, ArrayList<HashMap<String, Object>> arrayList) {
        this.f1142 = c0335;
        this.f1141 = arrayList;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f1141.size();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public HashMap<String, Object> getItem(int i) {
        return this.f1141.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        LayoutInflater layoutInflater = this.f1142.getActivity().getLayoutInflater();
        if (view == null) {
            view = layoutInflater.inflate(R.layout.pdf, (ViewGroup) null);
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.n_outer_line);
        TextView textView = (TextView) view.findViewById(R.id.notes_title);
        TextView textView2 = (TextView) view.findViewById(R.id.publishedAt);
        linearLayout.setBackground(new C0349(this).m2537(25, 2, this.f1142.getResources().getColor(R.color.primaryColor), this.f1142.getResources().getColor(R.color.linearHighlight)));
        textView.setTextSize(0, this.f1142.getResources().getDimension(R.dimen._12ssp));
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, this.f1142.getResources().getDimensionPixelSize(R.dimen._65sdp)));
        ((LinearLayout.LayoutParams) linearLayout.getLayoutParams()).setMargins(this.f1142.getResources().getDimensionPixelSize(R.dimen._10sdp), this.f1142.getResources().getDimensionPixelSize(R.dimen._5sdp), this.f1142.getResources().getDimensionPixelSize(R.dimen._10sdp), this.f1142.getResources().getDimensionPixelSize(R.dimen._5sdp));
        textView.setTypeface(Typeface.createFromAsset(this.f1142.getContext().getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 1);
        textView.setText(this.f1141.get(i).get(C0343.m2530("MTsleVEhOCM=")).toString());
        textView2.setText(this.f1141.get(i).get(C0343.m2530("JSEkQVEmPCNJeSE=")).toString());
        linearLayout.setOnClickListener(new ViewOnClickListenerC0340(this, i));
        return view;
    }
}
