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

/* JADX INFO: renamed from: qgrapx.ۦۘۧ, reason: contains not printable characters */
/* JADX INFO: compiled from: DppPdfFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0090 extends BaseAdapter {

    /* JADX INFO: renamed from: ۦۛ۫, reason: contains not printable characters */
    ArrayList<HashMap<String, Object>> f594;

    /* JADX INFO: renamed from: ۦ۠۫, reason: contains not printable characters */
    final /* synthetic */ C0087 f595;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public C0090(C0087 c0087, ArrayList<HashMap<String, Object>> arrayList) {
        this.f595 = c0087;
        this.f594 = arrayList;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f594.size();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public HashMap<String, Object> getItem(int i) {
        return this.f594.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        LayoutInflater layoutInflater = this.f595.getActivity().getLayoutInflater();
        if (view == null) {
            view = layoutInflater.inflate(R.layout.pdf, (ViewGroup) null);
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.n_outer_line);
        TextView textView = (TextView) view.findViewById(R.id.notes_title);
        TextView textView2 = (TextView) view.findViewById(R.id.publishedAt);
        linearLayout.setElevation(5.0f);
        linearLayout.setBackground(new C0082(this).m2196(25, 2, this.f595.getResources().getColor(R.color.primaryColor), this.f595.getResources().getColor(R.color.linearHighlight)));
        textView.setTextSize(0, this.f595.getResources().getDimension(R.dimen._12ssp));
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, this.f595.getResources().getDimensionPixelSize(R.dimen._65sdp)));
        ((LinearLayout.LayoutParams) linearLayout.getLayoutParams()).setMargins(this.f595.getResources().getDimensionPixelSize(R.dimen._10sdp), this.f595.getResources().getDimensionPixelSize(R.dimen._5sdp), this.f595.getResources().getDimensionPixelSize(R.dimen._10sdp), this.f595.getResources().getDimensionPixelSize(R.dimen._5sdp));
        textView.setTypeface(Typeface.createFromAsset(this.f595.getContext().getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 1);
        textView.setText(this.f594.get(i).get(C0343.m2530("MTsleVEhOCM=")).toString());
        textView2.setText(this.f594.get(i).get(C0343.m2530("JSEkQVEmPCNJeSE=")).toString());
        linearLayout.setOnClickListener(new ViewOnClickListenerC0080(this, i));
        return view;
    }
}
