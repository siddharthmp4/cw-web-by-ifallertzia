package qgrapx;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.careerwillapp.ABhi.R;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: qgrapx.ۦ۟ۡ, reason: contains not printable characters */
/* JADX INFO: compiled from: MybatchFragmentActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0175 extends RecyclerView.Adapter<C0178> {

    /* JADX INFO: renamed from: ۥۡ, reason: contains not printable characters */
    final /* synthetic */ C0167 f804;

    /* JADX INFO: renamed from: ۦۛ۫, reason: contains not printable characters */
    ArrayList<HashMap<String, Object>> f805;

    public C0175(C0167 c0167, ArrayList<HashMap<String, Object>> arrayList) {
        this.f804 = c0167;
        this.f805 = arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0178 onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewInflate = this.f804.getActivity().getLayoutInflater().inflate(R.layout.dots, (ViewGroup) null);
        viewInflate.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        return new C0178(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void onBindViewHolder(C0178 c0178, int i) {
        View view = c0178.itemView;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.linear1);
        view.setLayoutParams(new RecyclerView.LayoutParams(-2, -2));
        linearLayout.setBackground(new C0176(this).m2378(90, 0, 0, -1));
        if (this.f804.f781 == i) {
            linearLayout.setBackground(new C0180(this).m2380(90, 2, this.f804.getResources().getColor(R.color.primaryLightColor), this.f804.getResources().getColor(R.color.primaryColor)));
            linearLayout.setElevation(10.0f);
        } else {
            linearLayout.setElevation(5.0f);
        }
        linearLayout.setOnClickListener(new ViewOnClickListenerC0181(this, i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f805.size();
    }
}
