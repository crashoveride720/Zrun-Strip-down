package com.baidu.navisdk.p159ui.routeguide.mapmode.subview.indoorpark;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.AbstractC6811b;
import com.baidu.navisdk.p159ui.routeguide.model.C6943n;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.indoorpark.e */
/* JADX INFO: loaded from: classes3.dex */
public class C6894e extends AbstractC7059d implements InterfaceC6891b {

    /* JADX INFO: renamed from: i */
    private ViewGroup f32999i;

    /* JADX INFO: renamed from: j */
    private ViewGroup f33000j;

    /* JADX INFO: renamed from: k */
    private ViewGroup f33001k;

    /* JADX INFO: renamed from: l */
    private C6893d f33002l;

    /* JADX INFO: renamed from: m */
    private ViewOnClickListenerC6892c f33003m;

    /* JADX INFO: renamed from: n */
    private AbstractC6811b f33004n;

    /* JADX INFO: renamed from: o */
    private View f33005o;

    /* JADX INFO: renamed from: p */
    private C5978b f33006p;

    public C6894e(Context context, ViewGroup viewGroup, AbstractC6811b abstractC6811b, C5978b c5978b) {
        super(context, viewGroup);
        if (this.f34374a == null) {
            LogUtil.m37974e("RGMMIndoorParkView", "------3");
            LogUtil.printCallStack();
        }
        this.f33006p = c5978b;
        this.f33004n = abstractC6811b;
        m35883V();
    }

    /* JADX INFO: renamed from: U */
    private void m35882U() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (this.f33005o == null || !m37701O() || (marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f33005o.getLayoutParams()) == null) {
            return;
        }
        if (m37700N()) {
            marginLayoutParams.leftMargin = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_control_panel_btn_height_new);
        } else {
            marginLayoutParams.leftMargin = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_icar_l_shadow_left);
        }
    }

    /* JADX INFO: renamed from: V */
    private void m35883V() {
        ViewGroup viewGroup = (ViewGroup) C7080b.m37782a(this.f34374a, C4662R.layout.bnav_layout_indoor_park_layout, (ViewGroup) null);
        this.f32999i = viewGroup;
        this.f33000j = (ViewGroup) viewGroup.findViewById(C4662R.id.indoor_park_floor_filter_container);
        this.f33001k = (ViewGroup) this.f32999i.findViewById(C4662R.id.indoor_park_bottombar_container);
        this.f33005o = this.f32999i.findViewById(C4662R.id.bnav_rg_baidu_map_logo);
        ViewGroup viewGroup2 = this.f34375b;
        if (viewGroup2 != null) {
            ((ViewGroup) viewGroup2.findViewById(C4662R.id.bnav_rg_indoor_park_container)).addView(this.f32999i);
            m35882U();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.indoorpark.InterfaceC6891b
    /* JADX INFO: renamed from: E */
    public void mo35860E() {
        mo35867c();
        C5978b c5978b = this.f33006p;
        if (c5978b != null) {
            c5978b.m20786j().m19141e("RGBucketGroupComponent").m19123a(1017).m19124a((Object) 40).m19126a();
        }
    }

    /* JADX INFO: renamed from: R */
    public void m35884R() {
        C6893d c6893d = this.f33002l;
        if (c6893d != null) {
            c6893d.mo23851a();
        }
    }

    /* JADX INFO: renamed from: S */
    public void m35885S() {
        if (this.f33003m == null) {
            this.f33003m = new ViewOnClickListenerC6892c(this.f34374a, this.f33001k, this.f33004n);
        }
        this.f33003m.mo23955g();
    }

    /* JADX INFO: renamed from: T */
    public void m35886T() {
        if (this.f33002l == null) {
            this.f33002l = new C6893d(this.f34374a, this.f33000j, this.f33004n);
        }
        this.f33002l.mo23955g();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.indoorpark.InterfaceC6891b
    /* JADX INFO: renamed from: a */
    public void mo35862a(ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        this.f34375b = viewGroup;
        if (viewGroup == null || (viewGroup2 = this.f32999i) == null) {
            return;
        }
        if (viewGroup2.getParent() instanceof ViewGroup) {
            ((ViewGroup) this.f32999i.getParent()).removeView(this.f32999i);
        }
        viewGroup.addView(this.f32999i);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        super.mo23860b();
        LogUtil.m37974e("RGMMIndoorParkView", "dispose");
        C6893d c6893d = this.f33002l;
        if (c6893d != null) {
            c6893d.mo23860b();
            this.f33002l = null;
        }
        ViewOnClickListenerC6892c viewOnClickListenerC6892c = this.f33003m;
        if (viewOnClickListenerC6892c != null) {
            viewOnClickListenerC6892c.mo23860b();
            this.f33003m = null;
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.indoorpark.InterfaceC6891b
    /* JADX INFO: renamed from: c */
    public void mo35867c() {
        String string;
        C6943n.a aVarM36667g = this.f33004n.mo34532a().m36667g();
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        RoutePlanNode routePlanNodeM22508g = c4927f != null ? c4927f.m22508g() : null;
        this.f33003m.m35873R();
        if (aVarM36667g != null && !TextUtils.isEmpty(aVarM36667g.m36689a())) {
            string = aVarM36667g.m36689a();
        } else if (routePlanNodeM22508g == null || TextUtils.isEmpty(routePlanNodeM22508g.getName())) {
            string = JarUtils.getResources().getString(C4662R.string.nsdk_string_indoor_nav_bottombar_yawing_text);
            this.f33003m.m35876e(8);
        } else {
            string = routePlanNodeM22508g.getName();
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMIndoorParkView", "updateStallName-> " + string);
        }
        this.f33003m.m35875b(string);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.indoorpark.InterfaceC6891b
    /* JADX INFO: renamed from: n */
    public void mo35868n() {
        ViewOnClickListenerC6892c viewOnClickListenerC6892c = this.f33003m;
        if (viewOnClickListenerC6892c != null) {
            viewOnClickListenerC6892c.m35875b(JarUtils.getResources().getString(C4662R.string.nsdk_string_indoor_nav_bottombar_yawing_text));
            this.f33003m.m35876e(8);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.indoorpark.InterfaceC6891b
    /* JADX INFO: renamed from: t */
    public void mo35869t() {
        if (this.f33004n.mo34534b()) {
            m35886T();
            m35887a(this.f33004n.mo34532a().m36671j());
        } else {
            m35884R();
        }
        m35885S();
        ViewOnClickListenerC6892c viewOnClickListenerC6892c = this.f33003m;
        if (viewOnClickListenerC6892c != null) {
            viewOnClickListenerC6892c.m35874S();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.indoorpark.InterfaceC6891b
    /* JADX INFO: renamed from: u */
    public void mo35870u() {
        m35884R();
        m35885S();
        if (this.f33003m != null) {
            mo35867c();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        super.mo23851a();
        ViewGroup viewGroup = this.f32999i;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23854a(ViewGroup viewGroup, int i10) {
        super.mo23854a(viewGroup, i10);
        m35882U();
        this.f33003m.mo23854a(viewGroup, i10);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.indoorpark.InterfaceC6891b
    /* JADX INFO: renamed from: a */
    public void mo35864a(C6890a.c cVar) {
        C6893d c6893d = this.f33002l;
        if (c6893d != null) {
            c6893d.m35879a(cVar);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35887a(List<String> list) {
        C6893d c6893d = this.f33002l;
        if (c6893d != null) {
            c6893d.m35881a(list);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.indoorpark.InterfaceC6891b
    /* JADX INFO: renamed from: a */
    public void mo35865a(String str) {
        C6893d c6893d = this.f33002l;
        if (c6893d != null) {
            c6893d.m35880a(str);
        }
    }
}
