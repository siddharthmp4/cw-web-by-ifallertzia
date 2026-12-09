package qgrapx;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.careerwillapp.ABhi.R;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: qgrapx.ۦۢۛ, reason: contains not printable characters */
/* JADX INFO: compiled from: PhysicsActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0225 extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: ۦۖۘۥ, reason: contains not printable characters */
    private static final String f906 = C0343.m2530("NCYhclQ8JzI=");

    /* JADX INFO: renamed from: ۦۚ۫, reason: contains not printable characters */
    private ArrayList<HashMap<String, Object>> f907;

    /* JADX INFO: renamed from: ۦۢۥ, reason: contains not printable characters */
    public static C0225 m2424(ArrayList<HashMap<String, Object>> arrayList) {
        C0225 c0225 = new C0225();
        Bundle bundle = new Bundle();
        bundle.putSerializable(f906, arrayList);
        c0225.setArguments(bundle);
        return c0225;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.f907 = (ArrayList) getArguments().getSerializable(f906);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.bottom_sheet_timetable, viewGroup, false);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.recyclerView);
        ((LinearLayout) viewInflate.findViewById(R.id.slide)).setBackground(new C0222(this).m2421(10, -4342339));
        recyclerView.setLayoutManager(new LinearLayoutManager(viewInflate.getContext()));
        recyclerView.setAdapter(new C0221(this.f907));
        return viewInflate;
    }
}
