package com.baidu.navisdk.p159ui.routeguide.mapmode.subview.indoorpark;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.AbstractC6811b;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.indoorpark.d */
/* JADX INFO: loaded from: classes3.dex */
public class C6893d extends AbstractC7059d {

    /* JADX INFO: renamed from: i */
    private View f32990i;

    /* JADX INFO: renamed from: j */
    private View f32991j;

    /* JADX INFO: renamed from: k */
    private View f32992k;

    /* JADX INFO: renamed from: l */
    private ImageView f32993l;

    /* JADX INFO: renamed from: m */
    private ImageView f32994m;

    /* JADX INFO: renamed from: n */
    private LinearLayout f32995n;

    /* JADX INFO: renamed from: o */
    private RecyclerView f32996o;

    /* JADX INFO: renamed from: p */
    private C6890a f32997p;

    /* JADX INFO: renamed from: q */
    private LinearLayoutManager f32998q;

    public C6893d(Context context, ViewGroup viewGroup, AbstractC6811b abstractC6811b) {
        super(context, viewGroup);
    }

    /* JADX INFO: renamed from: e */
    private View m35877e(int i10) {
        return this.f32990i.findViewById(i10);
    }

    /* JADX INFO: renamed from: R */
    public void m35878R() {
        View viewInflate = JarUtils.inflate(this.f34374a, C4662R.layout.nsdk_layout_indoor_park_filter_view, null);
        this.f32990i = viewInflate;
        this.f34375b.addView(viewInflate);
        this.f32991j = m35877e(C4662R.id.floor_start_arrow_layout);
        this.f32992k = m35877e(C4662R.id.floor_end_arrow_layout);
        this.f32993l = (ImageView) m35877e(C4662R.id.floor_start_arrow);
        this.f32994m = (ImageView) m35877e(C4662R.id.floor_end_arrow);
        this.f32995n = (LinearLayout) m35877e(C4662R.id.floor_filter_brands);
        this.f32996o = (RecyclerView) m35877e(C4662R.id.floor_filter_brands_recycler_view);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f34374a);
        this.f32998q = linearLayoutManager;
        linearLayoutManager.setOrientation(1);
        this.f32996o.setLayoutManager(this.f32998q);
        C6890a c6890a = new C6890a(this.f34374a);
        this.f32997p = c6890a;
        this.f32996o.setAdapter(c6890a);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        super.mo23851a();
        View view = this.f32990i;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        super.mo23860b();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        super.mo23955g();
        if (this.f32990i == null) {
            m35878R();
        }
        this.f32990i.setVisibility(0);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m35879a(C6890a.c cVar) {
        this.f32997p.m35855a(cVar);
    }

    /* JADX INFO: renamed from: a */
    public void m35881a(List<String> list) {
        this.f32997p.m35858a(list);
    }

    /* JADX INFO: renamed from: a */
    public void m35880a(String str) {
        C6890a c6890a = this.f32997p;
        if (c6890a != null) {
            c6890a.m35857a(str);
        }
    }
}
