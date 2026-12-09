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

/* JADX INFO: renamed from: qgrapx.ۦۡۙ, reason: contains not printable characters */
/* JADX INFO: compiled from: MyfavouriteFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0205 extends BaseAdapter {

    /* JADX INFO: renamed from: ۥۢۥ, reason: contains not printable characters */
    final /* synthetic */ C0174 f857;

    /* JADX INFO: renamed from: ۦۛ۫, reason: contains not printable characters */
    ArrayList<HashMap<String, Object>> f858;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public C0205(C0174 c0174, ArrayList<HashMap<String, Object>> arrayList) {
        this.f857 = c0174;
        this.f858 = arrayList;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f858.size();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public HashMap<String, Object> getItem(int i) {
        return this.f858.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View viewInflate = view == null ? this.f857.getActivity().getLayoutInflater().inflate(R.layout.batch, (ViewGroup) null) : view;
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.bg_linear);
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.teacher_linear);
        LinearLayout linearLayout3 = (LinearLayout) viewInflate.findViewById(R.id.linear15);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.imageUrl);
        TextView textView = (TextView) viewInflate.findViewById(R.id.batchName);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.batch_id_textView);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.like_imageview);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.instructorName);
        imageView2.setImageResource(R.drawable.favorite_check_40px);
        textView.setText(this.f858.get(i).get(C0343.m2530("NzUyTlAbNStI")).toString());
        textView2.setText(C0343.m2530("dg==").concat(this.f858.get(i).get(C0343.m2530("PDA=")).toString()));
        Glide.with(this.f857.getContext().getApplicationContext()).load(Uri.parse(this.f858.get(i).get(C0343.m2530("PDknSl0AJio=")).toString())).into(imageView);
        textView3.setText(this.f858.get(i).get(C0343.m2530("PDo1WUogNzJCShs1K0g=")).toString());
        linearLayout3.setLayoutParams(new LinearLayout.LayoutParams(this.f857.getResources().getDimensionPixelSize(R.dimen._45sdp), this.f857.getResources().getDimensionPixelSize(R.dimen._45sdp)));
        ((ViewGroup.MarginLayoutParams) linearLayout3.getLayoutParams()).setMargins(this.f857.getResources().getDimensionPixelSize(R.dimen._10sdp), this.f857.getResources().getDimensionPixelSize(R.dimen._1sdp), this.f857.getResources().getDimensionPixelSize(R.dimen._10sdp), this.f857.getResources().getDimensionPixelSize(R.dimen._1sdp));
        textView.setTextSize(0, this.f857.getResources().getDimension(R.dimen._12ssp));
        textView2.setTextSize(0, this.f857.getResources().getDimension(R.dimen._11ssp));
        textView3.setTextSize(0, this.f857.getResources().getDimension(R.dimen._11ssp));
        linearLayout.setBackground(new C0206(this).m2394(25, 2, this.f857.getResources().getColor(R.color.primaryColor), this.f857.getResources().getColor(R.color.linearHighlight)));
        textView.setTypeface(Typeface.createFromAsset(this.f857.getContext().getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GU9XOTBoWUwz")), 1);
        textView2.setTypeface(Typeface.createFromAsset(this.f857.getContext().getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GV9dMiEqTEp7IDJL")), 0);
        textView3.setTypeface(Typeface.createFromAsset(this.f857.getContext().getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GV9dMiEqTEp7IDJL")), 0);
        linearLayout2.setBackground(new C0203(this).m2391(0, 0, 25, 25, 2, this.f857.getResources().getColor(R.color.primaryColor), this.f857.getResources().getColor(R.color.linearHighlight)));
        imageView2.setOnClickListener(new ViewOnClickListenerC0034(this, i));
        linearLayout.setOnClickListener(new ViewOnClickListenerC0204(this, i));
        return viewInflate;
    }
}
