package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.account.InterfaceC4674a;
import com.baidu.navisdk.module.asr.C4965a;
import com.baidu.navisdk.module.newguide.controllers.C5129c;
import com.baidu.navisdk.module.plate.InterfaceC5207a;
import com.baidu.navisdk.module.plate.InterfaceC5209b;
import com.baidu.navisdk.module.plate.base.C5210a;
import com.baidu.navisdk.module.plate.view.C5220a;
import com.baidu.navisdk.module.plate.view.C5222c;
import com.baidu.navisdk.module.routepreference.C5269g;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6815k;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.routeguide.utils.C7054f;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p159ui.widget.BNFrameLayout;
import com.baidu.navisdk.p159ui.widget.BNOnTouchListener;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.v */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6921v extends AbstractC6872g implements InterfaceC5209b, InterfaceC5207a {

    /* JADX INFO: renamed from: e */
    private View f33419e;

    /* JADX INFO: renamed from: f */
    private ViewGroup f33420f;

    /* JADX INFO: renamed from: g */
    private C5222c f33421g;

    /* JADX INFO: renamed from: h */
    private final Context f33422h;

    /* JADX INFO: renamed from: i */
    private C5220a f33423i;

    /* JADX INFO: renamed from: j */
    private C5269g f33424j;

    /* JADX INFO: renamed from: k */
    private RelativeLayout f33425k;

    /* JADX INFO: renamed from: l */
    private int f33426l;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.v$a */
    public class a implements View.OnClickListener {
        public a(AbstractC6921v abstractC6921v) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMPlateLimitSettingCard", "onClick: ");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.v$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractC6921v.this.m36321u();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.v$c */
    public class c implements BNOnTouchListener {
        public c() {
        }

        @Override // com.baidu.navisdk.p159ui.widget.BNOnTouchListener
        public void onTouch(MotionEvent motionEvent) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMPlateLimitSettingCard", "mWatchTouch::onTouch");
            }
            AbstractC6921v.this.m35644m();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.v$d */
    public class d implements View.OnClickListener {
        public d(AbstractC6921v abstractC6921v) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C6815k.m34664g().m34669b(1009);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.v$e */
    public class e implements C5220a.c {
        public e(AbstractC6921v abstractC6921v) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.v$f */
    public class f implements InterfaceC4674a {
        public f(AbstractC6921v abstractC6921v) {
        }
    }

    public AbstractC6921v() {
        this.f32821a = 1009;
        this.f33422h = C6784b.m34169g0().m34220c();
        m36322v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public void m36321u() {
        View view = this.f33419e;
        if (view != null) {
            view.setVisibility(8);
        }
        C5220a c5220a = this.f33423i;
        if (c5220a != null) {
            c5220a.m33428b(true);
        }
        C6815k.m34664g().m34669b(1009);
    }

    /* JADX INFO: renamed from: v */
    private void m36322v() {
        RelativeLayout relativeLayout = (RelativeLayout) C7080b.m37781a(C6784b.m34169g0().m34220c(), C4662R.layout.nsdk_layout_rg_plate_setting_panel);
        this.f33420f = relativeLayout;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new a(this));
            this.f33425k = (RelativeLayout) this.f33420f.findViewById(C4662R.id.new_energy_container_view);
            C5222c c5222c = new C5222c(2);
            this.f33421g = c5222c;
            c5222c.m33399a(this.f33425k);
            this.f33421g.m33402b(this.f33420f);
            View viewFindViewById = this.f33420f.findViewById(C4662R.id.half_screen_mask_view);
            this.f33419e = viewFindViewById;
            viewFindViewById.setOnClickListener(new b());
            this.f33426l = C7054f.f34366a.m37683b();
            this.f33424j = mo35949p();
            BNFrameLayout bNFrameLayout = (BNFrameLayout) this.f33420f.findViewById(C4662R.id.watch_touch);
            if (bNFrameLayout != null) {
                bNFrameLayout.setTouchEventListener(new c());
            }
        }
    }

    /* JADX INFO: renamed from: w */
    private void m36323w() {
        int iM37585b;
        int dimensionPixelSize;
        RelativeLayout relativeLayout = this.f33425k;
        if (relativeLayout != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
            int dimensionPixelSize2 = 0;
            if (C6828x.m34987a().m35163G0()) {
                layoutParams.width = -1;
                layoutParams.leftMargin = 0;
                layoutParams.rightMargin = 0;
                layoutParams.bottomMargin = 0;
                return;
            }
            if (C6378a.f29433a.m31110k()) {
                iM37585b = this.f33422h.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_guide_panel_icar_l_shadow_left);
                dimensionPixelSize2 = this.f33422h.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_land_bottom_fixed_btn_margin_bottom);
                dimensionPixelSize = this.f33422h.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_left_panel_margin_left);
            } else {
                iM37585b = C7050b.m37585b(false, false);
                dimensionPixelSize = 0;
            }
            layoutParams.width = C7050b.m37596e() - (iM37585b * 2);
            layoutParams.leftMargin = C6854a.m35415c().m35416a() + iM37585b + dimensionPixelSize;
            layoutParams.rightMargin = iM37585b;
            layoutParams.bottomMargin = dimensionPixelSize2;
        }
    }

    /* JADX INFO: renamed from: x */
    private void m36324x() {
        if (!C7259d0.m38034b(this.f33422h)) {
            TipTool.onCreateToastDialog(this.f33422h, "当前无网络，请稍后再试");
            m36321u();
            return;
        }
        this.f33419e.setVisibility(0);
        if (this.f33423i == null) {
            this.f33423i = mo35947a(this.f33422h, this.f33421g);
        }
        m36319a(1);
        this.f33423i.m33425a(true, (Bundle) null);
        this.f33423i.m24755a((InterfaceC5207a) this);
        this.f33423i.m24757a((InterfaceC5209b) this);
        this.f33423i.m24754a(new d(this));
        this.f33423i.m24722a(new e(this));
    }

    /* JADX INFO: renamed from: y */
    private void m36325y() {
        C4666b.m21008a((InterfaceC4674a) new f(this));
    }

    /* JADX INFO: renamed from: a */
    public abstract C5220a mo35947a(Context context, C5222c c5222c);

    @Override // com.baidu.navisdk.module.plate.InterfaceC5207a
    /* JADX INFO: renamed from: a */
    public void mo24664a(int i10, int i11, Bundle bundle) {
        if (i11 == 0) {
            m36328s();
            return;
        }
        if (i11 != 4) {
            C6815k.m34664g().m34669b(1009);
        } else {
            if (bundle == null || !bundle.containsKey("limit_plate_info")) {
                return;
            }
            m36326d(((C5210a) bundle.getParcelable("limit_plate_info")).m24698b());
        }
    }

    @Override // com.baidu.navisdk.module.plate.InterfaceC5209b
    /* JADX INFO: renamed from: c */
    public void mo24696c() {
        C5220a c5220a = this.f33423i;
        if (c5220a != null) {
            c5220a.m24764m();
        }
        this.f33419e.setVisibility(8);
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo35948c(String str);

    /* JADX INFO: renamed from: d */
    public void m36326d(String str) {
        if (!C7259d0.m38034b(this.f33422h)) {
            TipTool.onCreateToastDialog(this.f33422h, "当前无网络，请稍后再试");
            return;
        }
        this.f33419e.setVisibility(0);
        m35646o();
        mo35948c(str);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: e */
    public View mo35433e() {
        return this.f33420f;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: f */
    public boolean mo35652f() {
        return false;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: g */
    public void mo35508g() {
        super.mo35508g();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: h */
    public void mo35434h() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMPlateLimitSettingCard", "onDestory: ");
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6872g, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: j */
    public void mo35435j() {
        RGRoutePlanFunc rGRoutePlanFunc;
        super.mo35435j();
        m36319a(this.f33426l);
        C5269g c5269gMo35949p = mo35949p();
        if (!this.f33424j.equals(c5269gMo35949p) && this.f33423i.f25468J) {
            this.f33424j = c5269gMo35949p;
            RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
            if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
                rGRoutePlanFunc.m28226C();
            }
            C6823s.m34780f0().m34862a(false, false, false);
        }
        this.f33423i.f25468J = true;
        C4965a.m22720b().m22722a(true);
        C4666b.m21030b(false);
        mo35434h();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6872g, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: k */
    public void mo35436k() {
        super.mo35436k();
        C4965a.m22720b().m22722a(false);
        C4666b.m21030b(true);
        if (this.f33420f != null) {
            m36324x();
        }
    }

    /* JADX INFO: renamed from: p */
    public abstract C5269g mo35949p();

    /* JADX INFO: renamed from: q */
    public abstract void mo35950q();

    /* JADX INFO: renamed from: r */
    public void m36327r() {
        m35644m();
    }

    /* JADX INFO: renamed from: s */
    public void m36328s() {
        if (!C7259d0.m38034b(this.f33422h)) {
            TipTool.onCreateToastDialog(this.f33422h, "当前无网络，请稍后再试");
        } else {
            if (!C4666b.m21082m0()) {
                m36325y();
                return;
            }
            this.f33419e.setVisibility(0);
            m35646o();
            mo35950q();
        }
    }

    /* JADX INFO: renamed from: t */
    public void m36329t() {
        this.f33423i.m24730s();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: d */
    public RelativeLayout.LayoutParams mo35432d() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(12);
        m36323w();
        return layoutParams;
    }

    /* JADX INFO: renamed from: a */
    private void m36319a(int i10) {
        C5129c.m23767a(i10);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: a */
    public void mo35431a(boolean z10) {
        super.mo35431a(z10);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMPlateLimitSettingCard", "updateStyle: " + z10);
        }
    }
}
