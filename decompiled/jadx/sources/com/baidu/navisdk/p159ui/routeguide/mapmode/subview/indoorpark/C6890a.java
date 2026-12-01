package com.baidu.navisdk.p159ui.routeguide.mapmode.subview.indoorpark;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.indoorpark.a */
/* JADX INFO: loaded from: classes3.dex */
public class C6890a extends RecyclerView.AbstractC1126h<d> {

    /* JADX INFO: renamed from: a */
    private Context f32975a;

    /* JADX INFO: renamed from: c */
    private c f32977c;

    /* JADX INFO: renamed from: b */
    private List<String> f32976b = new ArrayList();

    /* JADX INFO: renamed from: d */
    private int f32978d = -1;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.indoorpark.a$a */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f32979a;

        public a(int i10) {
            this.f32979a = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C6890a.this.m35853a(this.f32979a);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.indoorpark.a$b */
    public class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f32981a;

        public b(int i10) {
            this.f32981a = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C6890a.this.m35853a(this.f32981a);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.indoorpark.a$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo34648a(String str);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.indoorpark.a$d */
    public static class d extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: a */
        private TextView f32983a;

        public d(View view) {
            super(view);
            this.f32983a = (TextView) view.findViewById(C4662R.id.name);
        }
    }

    public C6890a(Context context) {
        this.f32975a = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(d dVar, int i10) {
        if (dVar == null) {
            return;
        }
        if (i10 == 0) {
            int i11 = this.f32978d;
            View view = dVar.itemView;
            if (i11 == i10) {
                view.setBackgroundResource(C4662R.drawable.nsdk_bmbar_up_bac_press);
            } else {
                view.setBackgroundResource(C4662R.drawable.nsdk_bmbar_up_bac);
            }
        } else {
            int itemCount = getItemCount() - 1;
            int i12 = this.f32978d;
            if (i10 == itemCount) {
                View view2 = dVar.itemView;
                if (i12 == i10) {
                    view2.setBackgroundResource(C4662R.drawable.nsdk_bmbar_down_bac_press);
                } else {
                    view2.setBackgroundResource(C4662R.drawable.nsdk_bmbar_down_bac);
                }
            } else {
                View view3 = dVar.itemView;
                if (i12 == i10) {
                    view3.setBackgroundResource(C4662R.drawable.nsdk_bmbar_middle_bac_press);
                } else {
                    view3.setBackgroundResource(C4662R.drawable.nsdk_bmbar_middle_bac);
                }
            }
        }
        if (this.f32978d == i10) {
            dVar.f32983a.setTextColor(-1);
        } else {
            dVar.f32983a.setTextColor(-13488081);
        }
        dVar.f32983a.setText(this.f32976b.get(i10));
        dVar.f32983a.setOnClickListener(new a(i10));
        dVar.itemView.setOnClickListener(new b(i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        return this.f32976b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public d onCreateViewHolder(ViewGroup viewGroup, int i10) {
        View viewInflate = JarUtils.inflate(this.f32975a, C4662R.layout.nsdk_layout_indoor_park_floor_filter_recycler_item, null);
        if (viewInflate == null) {
            return null;
        }
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_42dp), JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_37dp)));
        return new d(viewInflate);
    }

    /* JADX INFO: renamed from: a */
    public void m35858a(List<String> list) {
        this.f32976b.clear();
        this.f32976b.addAll(list);
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: a */
    public void m35855a(c cVar) {
        this.f32977c = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m35853a(int i10) {
        if (C7086h.m37839a()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("FastDoubleClick", "nearby search filter view,FastDoubleClick");
            }
        } else {
            this.f32978d = i10;
            c cVar = this.f32977c;
            if (cVar != null) {
                cVar.mo34648a(this.f32976b.get(i10));
            }
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35857a(String str) {
        if (C7283p0.m38228d(str)) {
            return;
        }
        int iIndexOf = this.f32976b.indexOf(str);
        if (iIndexOf < 0) {
            iIndexOf = 0;
        }
        this.f32978d = iIndexOf;
        notifyDataSetChanged();
    }
}
