package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.C4723c;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.widget.routesearchfilterview.BNRouteNearbySearchCallback;
import com.baidu.navisdk.p159ui.widget.routesearchfilterview.BNRouteNearbySearchFilterView;
import com.baidu.navisdk.pronavi.p139hd.C5628d;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.r */
/* JADX INFO: loaded from: classes3.dex */
public class C6908r extends AbstractC7059d {

    /* JADX INFO: renamed from: i */
    private String f33258i;

    /* JADX INFO: renamed from: j */
    private ViewGroup f33259j;

    /* JADX INFO: renamed from: k */
    private FrameLayout f33260k;

    /* JADX INFO: renamed from: l */
    private boolean f33261l;

    /* JADX INFO: renamed from: m */
    private BNRouteNearbySearchFilterView f33262m;

    /* JADX INFO: renamed from: n */
    private C6851a.n f33263n;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.r$a */
    public class a implements C6851a.n {
        public a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a.n
        /* JADX INFO: renamed from: a */
        public void mo24411a() {
            C6828x.m34987a().m35265c(C6908r.this.f33259j);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.r$b */
    public class b implements BNRouteNearbySearchCallback {
        public b() {
        }

        @Override // com.baidu.navisdk.p159ui.widget.routesearchfilterview.BNRouteNearbySearchCallback
        public void clickCallback(HashMap<String, ArrayList<String>> map) {
            C4338e.m19198E().m19265z();
            C4338e.m19198E().m19241d();
            ((AbstractC7059d) C6908r.this).f34376c.mo37326a(9, 0, 0, map);
        }
    }

    public C6908r(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a, String str) {
        super(context, viewGroup, interfaceC7030a);
        this.f33258i = str;
        m36155R();
        mo23857a(C7080b.m37800b());
    }

    /* JADX INFO: renamed from: R */
    private void m36155R() {
        ViewGroup viewGroup = this.f34375b;
        if (viewGroup == null) {
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) ((ViewStub) viewGroup.findViewById(C4662R.id.bnav_rg_nearby_search_stub)).inflate();
        this.f33259j = viewGroup2;
        this.f33260k = (FrameLayout) viewGroup2.findViewById(C4662R.id.bnav_rg_nearby_search_filter_container);
        this.f33263n = new a();
        C6828x.m34987a().m35237a(this.f33263n);
        m36156S();
        C6828x.m34987a().m35265c(this.f33259j);
    }

    /* JADX INFO: renamed from: S */
    private void m36156S() {
        if (this.f34374a == null || this.f34375b == null || this.f33259j == null || this.f33260k == null) {
            return;
        }
        if (1 == C6828x.m34987a().m35144A()) {
            this.f34379f = 1;
        } else {
            this.f34379f = 2;
        }
        BNRouteNearbySearchFilterView bNRouteNearbySearchFilterView = this.f33262m;
        if (bNRouteNearbySearchFilterView == null) {
            this.f33262m = new BNRouteNearbySearchFilterView(this.f34374a, this.f33258i, this.f34379f, new b(), true);
        } else {
            bNRouteNearbySearchFilterView.setCategoryName(this.f33258i, this.f34379f);
        }
        View mainView = this.f33262m.getMainView();
        FrameLayout frameLayout = this.f33260k;
        if (frameLayout == null || mainView == null) {
            return;
        }
        frameLayout.removeAllViews();
        if (mainView.getParent() != null) {
            ((ViewGroup) mainView.getParent()).removeAllViews();
        }
        this.f33260k.addView(mainView, new ViewGroup.LayoutParams(-2, -2));
    }

    /* JADX INFO: renamed from: e */
    private boolean m36159e(boolean z10) {
        BNRouteNearbySearchFilterView bNRouteNearbySearchFilterView = this.f33262m;
        if (bNRouteNearbySearchFilterView == null || bNRouteNearbySearchFilterView.getMainView() == null) {
            return false;
        }
        return this.f33262m.getIsTrueCurDay(z10);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        if (m36159e(z10)) {
            return;
        }
        super.mo23857a(z10);
        BNRouteNearbySearchFilterView bNRouteNearbySearchFilterView = this.f33262m;
        if (bNRouteNearbySearchFilterView == null || bNRouteNearbySearchFilterView.getMainView() == null) {
            return;
        }
        this.f33262m.updateStyle();
    }

    /* JADX INFO: renamed from: b */
    public void m36160b(String str) {
        this.f33258i = str;
        if (this.f34375b == null || this.f33259j == null) {
            return;
        }
        m36156S();
    }

    /* JADX INFO: renamed from: d */
    public void m36161d(boolean z10) {
        BNRouteNearbySearchFilterView bNRouteNearbySearchFilterView = this.f33262m;
        if (bNRouteNearbySearchFilterView == null) {
            return;
        }
        bNRouteNearbySearchFilterView.setEnabled(z10);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        ViewGroup viewGroup = this.f33259j;
        if (viewGroup != null && this.f33260k != null) {
            viewGroup.setVisibility(0);
            this.f33260k.setVisibility(0);
            this.f33261l = true;
            if (m37700N()) {
                C4723c c4723cM37602j = C7050b.m37602j();
                C5628d.f27281a.m27467a(this.f33259j, !c4723cM37602j.m21265a() || c4723cM37602j.m21273g(true), C7050b.m37577a(true, (C4723c) null), C6851a.m35113X1().m35333p());
            }
        }
        super.mo23955g();
        return true;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d, com.baidu.navisdk.framework.interfaces.InterfaceC4673a0
    /* JADX INFO: renamed from: k */
    public View[] mo21135k() {
        BNRouteNearbySearchFilterView bNRouteNearbySearchFilterView = this.f33262m;
        if (bNRouteNearbySearchFilterView == null || bNRouteNearbySearchFilterView.getMainView() == null || !this.f33262m.getMainView().isShown()) {
            return null;
        }
        return new View[]{this.f33262m.getMainView()};
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23854a(ViewGroup viewGroup, int i10) {
        super.mo23854a(viewGroup, i10);
        m36155R();
        mo23857a(C7080b.m37800b());
        if (this.f33261l) {
            mo23955g();
        } else {
            mo23851a();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        ViewGroup viewGroup = this.f33259j;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
            this.f33261l = false;
        }
        super.mo23851a();
    }
}
