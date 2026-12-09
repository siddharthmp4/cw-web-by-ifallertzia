package qgrapx;

import android.graphics.Typeface;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.careerwillapp.ABhi.R;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: qgrapx.ۦ۠ۗ, reason: contains not printable characters */
/* JADX INFO: compiled from: MybatchFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0185 extends BaseAdapter {

    /* JADX INFO: renamed from: ۥۦ, reason: contains not printable characters */
    final /* synthetic */ C0167 f819;

    /* JADX INFO: renamed from: ۦۛ۫, reason: contains not printable characters */
    ArrayList<HashMap<String, Object>> f820;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public C0185(C0167 c0167, ArrayList<HashMap<String, Object>> arrayList) {
        this.f819 = c0167;
        this.f820 = arrayList;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f820.size();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public HashMap<String, Object> getItem(int i) {
        return this.f820.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View viewInflate = view == null ? this.f819.getActivity().getLayoutInflater().inflate(R.layout.batch, (ViewGroup) null) : view;
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.bg_linear);
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.teacher_linear);
        LinearLayout linearLayout3 = (LinearLayout) viewInflate.findViewById(R.id.linear15);
        LinearLayout linearLayout4 = (LinearLayout) viewInflate.findViewById(R.id.linear18);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.imageUrl);
        TextView textView = (TextView) viewInflate.findViewById(R.id.batchName);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.batch_id_textView);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.instructorName);
        linearLayout4.setVisibility(8);
        textView.setText(this.f820.get(i).get(C0343.m2530("NzUyTlAbNStI")).toString());
        textView2.setText(C0343.m2530("dg==").concat(this.f820.get(i).get(C0343.m2530("PDA=")).toString()));
        Glide.with(this.f819.getContext().getApplicationContext()).load(Uri.parse(this.f820.get(i).get(C0343.m2530("PDknSl0AJio=")).toString())).into(imageView);
        textView3.setText(this.f820.get(i).get(C0343.m2530("PDo1WUogNzJCShs1K0g=")).toString());
        linearLayout3.setLayoutParams(new LinearLayout.LayoutParams(this.f819.getResources().getDimensionPixelSize(R.dimen._45sdp), this.f819.getResources().getDimensionPixelSize(R.dimen._45sdp)));
        ((ViewGroup.MarginLayoutParams) linearLayout3.getLayoutParams()).setMargins(this.f819.getResources().getDimensionPixelSize(R.dimen._10sdp), this.f819.getResources().getDimensionPixelSize(R.dimen._1sdp), this.f819.getResources().getDimensionPixelSize(R.dimen._10sdp), this.f819.getResources().getDimensionPixelSize(R.dimen._1sdp));
        textView.setTextSize(0, this.f819.getResources().getDimension(R.dimen._12ssp));
        textView2.setTextSize(0, this.f819.getResources().getDimension(R.dimen._11ssp));
        textView3.setTextSize(0, this.f819.getResources().getDimension(R.dimen._11ssp));
        linearLayout.setBackground(new C0182(this).m2381(25, 2, this.f819.getResources().getColor(R.color.primaryColor), this.f819.getResources().getColor(R.color.linearHighlight)));
        textView.setTypeface(Typeface.createFromAsset(this.f819.getContext().getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GU9XOTBoWUwz")), 1);
        textView2.setTypeface(Typeface.createFromAsset(this.f819.getContext().getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GV9dMiEqTEp7IDJL")), 0);
        textView3.setTypeface(Typeface.createFromAsset(this.f819.getContext().getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GV9dMiEqTEp7IDJL")), 0);
        linearLayout2.setBackground(new C0183(this).m2382(0, 0, 25, 25, 2, this.f819.getResources().getColor(R.color.primaryColor), this.f819.getResources().getColor(R.color.linearHighlight)));
        linearLayout.setOnClickListener(new ViewOnClickListenerC0177(this, i));
        return viewInflate;
    }
}
