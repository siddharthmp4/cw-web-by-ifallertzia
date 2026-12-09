package qgrapx;

import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.careerwillapp.ABhi.PhysicsActivity;
import com.careerwillapp.ABhi.R;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: qgrapx.ۦۢۙ, reason: contains not printable characters */
/* JADX INFO: compiled from: PhysicsActivity.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0223 extends BaseAdapter {

    /* JADX INFO: renamed from: ۥۤۖۥ, reason: contains not printable characters */
    final /* synthetic */ PhysicsActivity f902;

    /* JADX INFO: renamed from: ۦۛ۫, reason: contains not printable characters */
    ArrayList<HashMap<String, Object>> f903;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public C0223(PhysicsActivity physicsActivity, ArrayList<HashMap<String, Object>> arrayList) {
        this.f902 = physicsActivity;
        this.f903 = arrayList;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f903.size();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public HashMap<String, Object> getItem(int i) {
        return this.f903.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View viewInflate = view == null ? this.f902.getLayoutInflater().inflate(R.layout.chapter_list, (ViewGroup) null) : view;
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.outerLinear);
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.barLinear);
        TextView textView = (TextView) viewInflate.findViewById(R.id.textTitle);
        LinearLayout linearLayout3 = (LinearLayout) viewInflate.findViewById(R.id.videoLinear);
        LinearLayout linearLayout4 = (LinearLayout) viewInflate.findViewById(R.id.exerciseLinear);
        LinearLayout linearLayout5 = (LinearLayout) viewInflate.findViewById(R.id.notesLinear);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.textVideos);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.textExercises);
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.textNotes);
        View view2 = viewInflate;
        linearLayout.setBackground(new C0218(this).m2417(30, 2, this.f902.getResources().getColor(R.color.primaryColor), this.f902.getResources().getColor(R.color.linearHighlight)));
        textView.setTextSize(0, this.f902.getResources().getDimension(R.dimen._12ssp));
        textView.setTypeface(Typeface.createFromAsset(this.f902.getAssets(), "fonts/roboto_bold.ttf"), 1);
        textView4.setTypeface(Typeface.createFromAsset(this.f902.getAssets(), "fonts/roboto_condensed_semibold.ttf"), 1);
        textView3.setTypeface(Typeface.createFromAsset(this.f902.getAssets(), "fonts/roboto_condensed_semibold.ttf"), 1);
        textView2.setTypeface(Typeface.createFromAsset(this.f902.getAssets(), "fonts/roboto_condensed_semibold.ttf"), 1);
        linearLayout3.setBackground(new C0263(this).m2447(360, 2, this.f902.getResources().getColor(R.color.border), this.f902.getResources().getColor(R.color.background)));
        linearLayout4.setBackground(new C0219(this).m2418(360, 2, this.f902.getResources().getColor(R.color.border), this.f902.getResources().getColor(R.color.background)));
        linearLayout5.setBackground(new C0215(this).m2416(360, 2, this.f902.getResources().getColor(R.color.border), this.f902.getResources().getColor(R.color.background)));
        textView.setText(this.f903.get(i).get("name").toString());
        textView2.setText(this.f903.get(i).get("chapter_count").toString().concat(" Chapter"));
        textView3.setText(this.f903.get(i).get("cls_count").toString().concat(" Videos"));
        textView4.setText(this.f903.get(i).get("notes_count").toString().concat(" Notes"));
        linearLayout2.setBackground(new C0213(this).m2415(30, this.f902.getResources().getColor(R.color.primaryColor)));
        linearLayout.setOnClickListener(new ViewOnClickListenerC0216(this, i));
        return view2;
    }
}
