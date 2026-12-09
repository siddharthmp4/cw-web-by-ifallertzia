package qgrapx;

import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.careerwillapp.ABhi.BatchChaptersActivity;
import com.careerwillapp.ABhi.R;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: qgrapx.ۦۥۥ, reason: contains not printable characters */
/* JADX INFO: compiled from: BatchChaptersActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0279 extends BaseAdapter {

    /* JADX INFO: renamed from: ۦۛ۫, reason: contains not printable characters */
    ArrayList<HashMap<String, Object>> f991;

    /* JADX INFO: renamed from: ۦۛ۬, reason: contains not printable characters */
    final /* synthetic */ BatchChaptersActivity f992;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public C0279(BatchChaptersActivity batchChaptersActivity, ArrayList<HashMap<String, Object>> arrayList) {
        this.f992 = batchChaptersActivity;
        this.f991 = arrayList;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f991.size();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public HashMap<String, Object> getItem(int i) {
        return this.f991.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        LayoutInflater layoutInflater = this.f992.getLayoutInflater();
        if (view == null) {
            view = layoutInflater.inflate(R.layout.chapter, (ViewGroup) null);
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.outerLinear);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.barLinear);
        TextView textView = (TextView) view.findViewById(R.id.textTitle);
        ImageView imageView = (ImageView) view.findViewById(R.id.imageview1);
        linearLayout.setBackground(new C0069(this).m2194(30, 2, this.f992.getResources().getColor(R.color.primaryColor), this.f992.getResources().getColor(R.color.linearHighlight)));
        textView.setTextSize(0, this.f992.getResources().getDimension(R.dimen._12ssp));
        imageView.setColorFilter(this.f992.getResources().getColor(R.color.onBackground));
        textView.setTypeface(Typeface.createFromAsset(this.f992.getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GU9XOTBoWUwz")), 1);
        linearLayout2.setBackground(new C0067(this).m2193(30, this.f992.getResources().getColor(R.color.primaryColor)));
        textView.setText(this.f991.get(i).get(C0343.m2530("OzUrSA==")).toString());
        linearLayout.setOnClickListener(new ViewOnClickListenerC0068(this, i));
        return view;
    }
}
