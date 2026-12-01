package com.baidu.navisdk.p159ui.routeguide.mapmode.subview.parkinglot;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.C4917w;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.parkinglot.b */
/* JADX INFO: loaded from: classes3.dex */
public class C6904b extends RecyclerView.AbstractC1126h<c> {

    /* JADX INFO: renamed from: a */
    private Context f33192a;

    /* JADX INFO: renamed from: b */
    private InterfaceC6903a f33193b;

    /* JADX INFO: renamed from: c */
    private ArrayList<C4917w> f33194c;

    /* JADX INFO: renamed from: d */
    private int f33195d;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.parkinglot.b$a */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f33196a;

        public a(int i10) {
            this.f33196a = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C6904b.this.f33193b != null) {
                C6904b.this.f33193b.mo35617a(view, this.f33196a);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.parkinglot.b$b */
    public class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f33198a;

        public b(int i10) {
            this.f33198a = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C6904b.this.f33193b != null) {
                C6904b.this.f33193b.mo35617a(view, this.f33198a);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.parkinglot.b$c */
    public static class c extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: a */
        ImageView f33200a;

        /* JADX INFO: renamed from: b */
        TextView f33201b;

        /* JADX INFO: renamed from: c */
        TextView f33202c;

        /* JADX INFO: renamed from: d */
        TextView f33203d;

        /* JADX INFO: renamed from: e */
        TextView f33204e;

        /* JADX INFO: renamed from: f */
        TextView f33205f;

        /* JADX INFO: renamed from: g */
        TextView f33206g;

        /* JADX INFO: renamed from: h */
        TextView f33207h;

        /* JADX INFO: renamed from: i */
        View f33208i;

        /* JADX INFO: renamed from: j */
        View f33209j;

        /* JADX INFO: renamed from: k */
        View f33210k;

        /* JADX INFO: renamed from: l */
        View f33211l;

        /* JADX INFO: renamed from: m */
        TextView f33212m;

        /* JADX INFO: renamed from: n */
        LinearLayout f33213n;

        /* JADX INFO: renamed from: o */
        LinearLayout f33214o;

        /* JADX INFO: renamed from: p */
        LinearLayout f33215p;

        public c(View view) {
            super(view);
            this.f33200a = (ImageView) view.findViewById(C4662R.id.parking_icon);
            this.f33201b = (TextView) view.findViewById(C4662R.id.parking_name);
            this.f33202c = (TextView) view.findViewById(C4662R.id.parking_number);
            this.f33203d = (TextView) view.findViewById(C4662R.id.parking_distance);
            this.f33204e = (TextView) view.findViewById(C4662R.id.parking_cost);
            this.f33205f = (TextView) view.findViewById(C4662R.id.parking_label_desc);
            this.f33206g = (TextView) view.findViewById(C4662R.id.parking_label_type);
            this.f33207h = (TextView) view.findViewById(C4662R.id.parking_label_reservable);
            this.f33208i = view.findViewById(C4662R.id.parking_split_line);
            this.f33209j = view.findViewById(C4662R.id.parking_split_one);
            this.f33210k = view.findViewById(C4662R.id.parking_split_two);
            this.f33211l = view.findViewById(C4662R.id.parking_goto);
            this.f33212m = (TextView) view.findViewById(C4662R.id.parking_goto_tv);
            this.f33213n = (LinearLayout) view.findViewById(C4662R.id.parking_content);
            this.f33214o = (LinearLayout) view.findViewById(C4662R.id.parking_second_line_content);
            this.f33215p = (LinearLayout) view.findViewById(C4662R.id.parking_third_line_content);
        }
    }

    public C6904b(Context context, InterfaceC6903a interfaceC6903a, ArrayList<C4917w> arrayList, int i10) {
        this.f33192a = context;
        this.f33193b = interfaceC6903a;
        this.f33194c = arrayList;
        this.f33195d = i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c cVar, int i10) {
        int i11;
        C4917w c4917w = this.f33194c.get(i10);
        if (c4917w == null) {
            return;
        }
        cVar.f33200a.setImageDrawable(C6905c.m36089a(i10, i10 == this.f33195d));
        cVar.f33201b.setText(c4917w.f23469j);
        if (c4917w.f23464e < 0) {
            cVar.f33202c.setVisibility(8);
            i11 = 0;
        } else {
            int i12 = c4917w.f23465f;
            TextView textView = cVar.f33202c;
            if (i12 < 0) {
                textView.setText(String.format(Locale.getDefault(), "%d总", Integer.valueOf(c4917w.f23464e)));
            } else {
                textView.setText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_arrive_dest_park_desc, String.valueOf(c4917w.f23465f), String.valueOf(c4917w.f23464e)));
            }
            i11 = 1;
        }
        int i13 = i11;
        if (c4917w.f23466g <= 0) {
            cVar.f33203d.setVisibility(8);
        } else {
            i11++;
            String str = String.format(Locale.getDefault(), "%.1f", Double.valueOf(((double) c4917w.f23466g) / 1000.0d));
            cVar.f33203d.setVisibility(0);
            cVar.f33203d.setText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_arrive_dest_park_distance, str));
        }
        boolean zIsEmpty = TextUtils.isEmpty(c4917w.f23473n);
        TextView textView2 = cVar.f33204e;
        if (zIsEmpty) {
            textView2.setVisibility(8);
        } else {
            i11++;
            textView2.setVisibility(0);
            cVar.f33204e.setText(c4917w.f23473n);
        }
        if (i11 == 3) {
            cVar.f33209j.setVisibility(0);
            cVar.f33210k.setVisibility(0);
        } else if (i11 == 2) {
            View view = cVar.f33209j;
            if (i13 != 0) {
                view.setVisibility(0);
                cVar.f33210k.setVisibility(8);
            } else {
                view.setVisibility(8);
                cVar.f33210k.setVisibility(0);
            }
        } else {
            cVar.f33209j.setVisibility(8);
            cVar.f33210k.setVisibility(8);
        }
        boolean zIsEmpty2 = TextUtils.isEmpty(c4917w.f23476q);
        TextView textView3 = cVar.f33205f;
        if (zIsEmpty2) {
            textView3.setVisibility(8);
        } else {
            textView3.setVisibility(0);
            cVar.f33205f.setText(c4917w.f23476q);
            if (TextUtils.equals(c4917w.f23476q, "空") || TextUtils.equals(c4917w.f23476q, "车位充足")) {
                cVar.f33205f.setSelected(false);
            } else {
                cVar.f33205f.setSelected(true);
            }
        }
        String strM36090a = C6905c.m36090a(c4917w.f23475p);
        boolean zIsEmpty3 = TextUtils.isEmpty(strM36090a);
        TextView textView4 = cVar.f33206g;
        if (zIsEmpty3) {
            textView4.setVisibility(8);
        } else {
            textView4.setVisibility(0);
            cVar.f33206g.setText(strM36090a);
        }
        String strM36091a = C6905c.m36091a(c4917w.f23477r);
        boolean zIsEmpty4 = TextUtils.isEmpty(strM36091a);
        TextView textView5 = cVar.f33207h;
        if (zIsEmpty4) {
            textView5.setVisibility(8);
        } else {
            textView5.setVisibility(0);
            cVar.f33207h.setText(strM36091a);
        }
        int iM37804d = C7080b.m37804d(C4662R.dimen.navi_dimens_92dp);
        boolean zM36092a = C6905c.m36092a(c4917w);
        LinearLayout linearLayout = cVar.f33214o;
        if (zM36092a) {
            linearLayout.setVisibility(8);
            iM37804d = C7080b.m37804d(C4662R.dimen.navi_dimens_70dp);
        } else {
            linearLayout.setVisibility(0);
        }
        boolean zM36094b = C6905c.m36094b(c4917w);
        LinearLayout linearLayout2 = cVar.f33215p;
        if (zM36094b) {
            linearLayout2.setVisibility(8);
            iM37804d = C7080b.m37804d(C4662R.dimen.navi_dimens_70dp);
        } else {
            linearLayout2.setVisibility(0);
        }
        ViewGroup.LayoutParams layoutParams = cVar.f33213n.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = iM37804d;
            cVar.f33213n.setLayoutParams(layoutParams);
        }
        int size = this.f33194c.size() - 1;
        View view2 = cVar.f33208i;
        if (i10 == size) {
            view2.setVisibility(4);
        } else {
            view2.setVisibility(0);
        }
        m36085a(cVar);
        cVar.itemView.setOnClickListener(new a(i10));
        cVar.f33211l.setOnClickListener(new b(i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        ArrayList<C4917w> arrayList = this.f33194c;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public c onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new c(C7080b.m37782a(this.f33192a, C4662R.layout.nsdk_layout_rg_mapmode_arrive_dest_parking_item, (ViewGroup) null));
    }

    /* JADX INFO: renamed from: a */
    public void m36085a(c cVar) {
        C7080b.m37791a(cVar.f33201b, C4662R.color.nsdk_cl_text_a);
        C7080b.m37791a(cVar.f33202c, C4662R.color.nsdk_cl_text_i);
        C7080b.m37791a(cVar.f33203d, C4662R.color.nsdk_cl_text_i);
        C7080b.m37791a(cVar.f33204e, C4662R.color.nsdk_cl_text_i);
        C7080b.m37791a(cVar.f33206g, C4662R.color.nsdk_cl_text_i);
        C7080b.m37787a((View) cVar.f33206g, C4662R.drawable.nsdk_drawable_rg_arrive_dest_park_normal);
        C7080b.m37791a(cVar.f33207h, C4662R.color.nsdk_cl_text_i);
        C7080b.m37787a((View) cVar.f33207h, C4662R.drawable.nsdk_drawable_rg_arrive_dest_park_normal);
        C7080b.m37791a(cVar.f33212m, C4662R.color.nsdk_cl_text_i);
        C7080b.m37787a(cVar.f33208i, C4662R.color.nsdk_cl_bg_b);
        C7080b.m37787a(cVar.f33209j, C4662R.color.nsdk_cl_bg_g);
        C7080b.m37787a(cVar.f33210k, C4662R.color.nsdk_cl_bg_g);
    }

    /* JADX INFO: renamed from: a */
    public void m36087a(ArrayList<C4917w> arrayList, int i10) {
        this.f33194c = arrayList;
        this.f33195d = i10;
        notifyDataSetChanged();
    }
}
