package qgrapx;

import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.careerwillapp.ABhi.NotesActivity;
import com.careerwillapp.ABhi.R;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: qgrapx.ۦ۠ۧ, reason: contains not printable characters */
/* JADX INFO: compiled from: NotesActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0198 extends BaseAdapter {

    /* JADX INFO: renamed from: ۦۛ۫, reason: contains not printable characters */
    ArrayList<HashMap<String, Object>> f842;

    /* JADX INFO: renamed from: ۦۥۚۥ, reason: contains not printable characters */
    final /* synthetic */ NotesActivity f843;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public C0198(NotesActivity notesActivity, ArrayList<HashMap<String, Object>> arrayList) {
        this.f843 = notesActivity;
        this.f842 = arrayList;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f842.size();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public HashMap<String, Object> getItem(int i) {
        return this.f842.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        LayoutInflater layoutInflater = this.f843.getLayoutInflater();
        if (view == null) {
            view = layoutInflater.inflate(R.layout.pdf, (ViewGroup) null);
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.n_outer_line);
        TextView textView = (TextView) view.findViewById(R.id.notes_title);
        linearLayout.setBackground(new C0190(this).m2386(25, 2, this.f843.getResources().getColor(R.color.primaryColor), this.f843.getResources().getColor(R.color.linearHighlight)));
        textView.setTextSize(0, this.f843.getResources().getDimension(R.dimen._12ssp));
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, this.f843.getResources().getDimensionPixelSize(R.dimen._65sdp)));
        ((LinearLayout.LayoutParams) linearLayout.getLayoutParams()).setMargins(this.f843.getResources().getDimensionPixelSize(R.dimen._10sdp), this.f843.getResources().getDimensionPixelSize(R.dimen._5sdp), this.f843.getResources().getDimensionPixelSize(R.dimen._10sdp), this.f843.getResources().getDimensionPixelSize(R.dimen._5sdp));
        textView.setTypeface(Typeface.createFromAsset(this.f843.getAssets(), C0343.m2530("MzsoWUt6JilPVyE7GUBdMT0zQBYhICA=")), 1);
        textView.setText(this.f842.get(i).get(C0343.m2530("MTsleVEhOCM=")).toString());
        linearLayout.setOnClickListener(new ViewOnClickListenerC0188(this, i));
        return view;
    }
}
