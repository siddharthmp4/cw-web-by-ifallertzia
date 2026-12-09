package qgrapx;

import android.R;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: qgrapx.ۦۢۗ, reason: contains not printable characters */
/* JADX INFO: compiled from: PhysicsActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0221 extends RecyclerView.Adapter<C0224> {

    /* JADX INFO: renamed from: ۦۧۗۥ, reason: contains not printable characters */
    private final ArrayList<HashMap<String, Object>> f900;

    public C0221(ArrayList<HashMap<String, Object>> arrayList) {
        this.f900 = arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: ۦۢۥ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C0224 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new C0224(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.simple_list_item_2, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull C0224 c0224, int i) {
        HashMap<String, Object> map = this.f900.get(i);
        c0224.f904.setText(map.get(C0343.m2530("IT0yQV0=")).toString());
        c0224.f905.setText(map.get(C0343.m2530("NjsoWV07IA==")).toString());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f900.size();
    }
}
