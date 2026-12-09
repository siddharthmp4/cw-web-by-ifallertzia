package qgrapx;

import android.graphics.Typeface;
import android.net.Uri;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.careerwillapp.ABhi.R;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: qgrapx.ۦۙۖ, reason: contains not printable characters */
/* JADX INFO: compiled from: FreeBatchesFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0094 extends BaseAdapter {

    /* JADX INFO: renamed from: ۥۡ۫ۥ, reason: contains not printable characters */
    final /* synthetic */ C0101 f604;

    /* JADX INFO: renamed from: ۦۛ۫, reason: contains not printable characters */
    ArrayList<HashMap<String, Object>> f605;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public C0094(C0101 c0101, ArrayList<HashMap<String, Object>> arrayList) {
        this.f604 = c0101;
        this.f605 = arrayList;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f605.size();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public HashMap<String, Object> getItem(int i) {
        return this.f605.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View viewInflate = view == null ? this.f604.getActivity().getLayoutInflater().inflate(R.layout.batch, (ViewGroup) null) : view;
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.bg_linear);
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.teacher_linear);
        LinearLayout linearLayout3 = (LinearLayout) viewInflate.findViewById(R.id.linear15);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.imageUrl);
        TextView textView = (TextView) viewInflate.findViewById(R.id.batchName);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.batch_id_textView);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.like_imageview);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.instructorName);
        textView.setText(this.f605.get(i).get(C0343.m2530("NzUyTlAbNStI")).toString());
        textView2.setText(C0343.m2530("dg==").concat(this.f605.get(i).get(C0343.m2530("PDA=")).toString()));
        Glide.with(this.f604.getContext().getApplicationContext()).load(Uri.parse(this.f605.get(i).get(C0343.m2530("PDknSl0AJio=")).toString())).into(imageView);
        textView3.setText(this.f605.get(i).get(C0343.m2530("PDo1WUogNzJCShs1K0g=")).toString());
        linearLayout3.setLayoutParams(new LinearLayout.LayoutParams(this.f604.getResources().getDimensionPixelSize(R.dimen._45sdp), this.f604.getResources().getDimensionPixelSize(R.dimen._45sdp)));
        View view2 = viewInflate;
        ((ViewGroup.MarginLayoutParams) linearLayout3.getLayoutParams()).setMargins(this.f604.getResources().getDimensionPixelSize(R.dimen._10sdp), this.f604.getResources().getDimensionPixelSize(R.dimen._1sdp), this.f604.getResources().getDimensionPixelSize(R.dimen._10sdp), this.f604.getResources().getDimensionPixelSize(R.dimen._1sdp));
        textView.setTextSize(0, this.f604.getResources().getDimension(R.dimen._12ssp));
        textView2.setTextSize(0, this.f604.getResources().getDimension(R.dimen._11ssp));
        textView3.setTextSize(0, this.f604.getResources().getDimension(R.dimen._11ssp));
        linearLayout.setBackground(new C0097(this).m2218(25, 2, this.f604.getResources().getColor(R.color.primaryColor), this.f604.getResources().getColor(R.color.linearHighlight)));
        textView.setTypeface(Typeface.createFromAsset(this.f604.getContext().getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GU9XOTBoWUwz")), 1);
        textView2.setTypeface(Typeface.createFromAsset(this.f604.getContext().getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GV9dMiEqTEp7IDJL")), 0);
        textView3.setTypeface(Typeface.createFromAsset(this.f604.getContext().getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GV9dMiEqTEp7IDJL")), 0);
        linearLayout2.setBackground(new C0098(this).m2219(0, 0, 25, 25, 2, this.f604.getResources().getColor(R.color.primaryColor), this.f604.getResources().getColor(R.color.linearHighlight)));
        if (this.f604.f640.contains(this.f605.get(i).get(C0343.m2530("PDA=")).toString())) {
            imageView2.setImageResource(R.drawable.favorite_check_40px);
        } else {
            imageView2.setImageResource(R.drawable.favorite_40px);
        }
        imageView2.setOnClickListener(new ViewOnClickListenerC0095(this, i, imageView2));
        linearLayout.setOnClickListener(new ViewOnClickListenerC0096(this, i));
        try {
            if (i == this.f605.size() - 1 && !this.f604.f620 && !this.f604.f637) {
                this.f604.f620 = true;
                this.f604.f619 += 1.0d;
                String string = this.f604.f616.getString(C0343.m2530("ITst"), "");
                String string2 = this.f604.f616.getString(C0343.m2530("NCQ2e10n"), "");
                String string3 = this.f604.f616.getString(C0343.m2530("NiMtSEE="), "");
                String string4 = this.f604.f616.getString(C0343.m2530("NCEyRXMwLQ=="), "");
                HashMap<String, Object> mapM2279 = C0126.m2279(this.f604.f616.getString(C0343.m2530("JzUoSVc4Cy9J"), ""), string, string2, string3);
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                String strEncodeToString = Base64.encodeToString(String.valueOf(jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8), 2);
                String strM2532 = C0344.m2532(String.valueOf(jCurrentTimeMillis));
                mapM2279.put(C0343.m2530("GDUidRUUITJFFR4xPw=="), strEncodeToString);
                mapM2279.put(C0343.m2530("GDUidRUUITJFFQY9IUNZISE0SA=="), strM2532);
                mapM2279.put(C0343.m2530("DXkHWEw9eQ1IQQ=="), string4);
                this.f604.f641.m2430(mapM2279);
                this.f604.f641.m2429(C0343.m2530("EhES"), this.f604.f616.getString(C0343.m2530("NCQvZVcmIA=="), "").concat(this.f604.f616.getString(C0343.m2530("NCQvf1cgICNe"), "").concat(C0343.m2530("ejYnWVs9MTUSSDQzIxA=").concat(String.valueOf((long) this.f604.f619).concat(C0343.m2530("czgvQFEhaXQd"))))), C0343.m2530("NDYuRA=="), this.f604.f644);
                this.f604.f642.setVisibility(0);
            }
        } catch (Exception unused) {
        }
        return view2;
    }
}
