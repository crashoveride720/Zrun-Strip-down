package com.baidu.navisdk.p159ui.routeguide.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.pronavi.model.C5250f;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.util.C7080b;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.adapter.c */
/* JADX INFO: loaded from: classes3.dex */
public class C6731c extends RecyclerView.AbstractC1126h<b> {

    /* JADX INFO: renamed from: a */
    private List<C5250f> f31885a;

    /* JADX INFO: renamed from: b */
    private c f31886b = null;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.adapter.c$a */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f31887a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C5250f f31888b;

        public a(int i10, C5250f c5250f) {
            this.f31887a = i10;
            this.f31888b = c5250f;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C6731c.this.f31886b != null) {
                C6731c.this.f31886b.mo33881a(this.f31887a, this.f31888b);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.adapter.c$b */
    public class b extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: a */
        TextView f31890a;

        public b(C6731c c6731c, View view) {
            super(view);
            this.f31890a = (TextView) view.findViewById(C4662R.id.banv_zone_type);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.adapter.c$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo33881a(int i10, C5250f c5250f);
    }

    public C6731c(List<C5250f> list) {
        this.f31885a = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i10) {
        C5250f c5250f = this.f31885a.get(i10);
        bVar.f31890a.setText(c5250f.m24901b());
        bVar.f31890a.setOnClickListener(new a(i10, c5250f));
        boolean zM35163G0 = C6828x.m34987a().m35163G0();
        RecyclerView.C1135q c1135q = (RecyclerView.C1135q) bVar.f31890a.getLayoutParams();
        if (c1135q == null) {
            c1135q = new RecyclerView.C1135q(-1, C7080b.m37804d(C4662R.dimen.navi_dimens_36dp));
        }
        if (zM35163G0) {
            ((ViewGroup.MarginLayoutParams) c1135q).width = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) c1135q).width = C7080b.m37804d(C4662R.dimen.navi_dimens_107dp);
        }
        bVar.f31890a.setLayoutParams(c1135q);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        List<C5250f> list = this.f31885a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public b onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new b(this, C7080b.m37781a(C6784b.m34169g0().m34226e(), C4662R.layout.nsdk_layout_rg_mapmode_service_area_zone_item));
    }

    /* JADX INFO: renamed from: a */
    public void m33880a(List<C5250f> list) {
        this.f31885a = list;
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: a */
    public void m33879a(c cVar) {
        this.f31886b = cVar;
    }
}
