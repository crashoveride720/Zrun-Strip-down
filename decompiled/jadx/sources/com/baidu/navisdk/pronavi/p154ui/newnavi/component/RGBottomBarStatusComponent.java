package com.baidu.navisdk.pronavi.p154ui.newnavi.component;

import android.view.ViewGroup;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.behavrules.event.C4488b;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.module.abtest.model.C4941j;
import com.baidu.navisdk.module.newguide.subviews.ViewOnClickListenerC5178a;
import com.baidu.navisdk.module.pronavi.InterfaceC5235c;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u;
import com.baidu.navisdk.pronavi.data.C5439a;
import com.baidu.navisdk.pronavi.data.p138vm.C5490b;
import com.baidu.navisdk.pronavi.data.p138vm.C5574q;
import com.baidu.navisdk.pronavi.data.p138vm.C5577r;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.iflytek.sparkchain.utils.constants.ErrorCode;

/* JADX INFO: loaded from: classes2.dex */
public final class RGBottomBarStatusComponent extends RGUiComponent {

    /* JADX INFO: renamed from: s */
    private ViewOnClickListenerC5178a f29114s;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.newnavi.component.RGBottomBarStatusComponent$a */
    public static final class C6261a implements ViewOnClickListenerC5178a.c {
        public C6261a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.baidu.navisdk.module.newguide.subviews.ViewOnClickListenerC5178a.c
        /* JADX INFO: renamed from: a */
        public void mo24414a() {
            ((C5978b) RGBottomBarStatusComponent.this.m21129l()).m26210z().mo37332c();
            if (C4941j.m22615w().mo22593o() == 1 || C4941j.m22615w().mo22593o() == 2) {
                C4941j.m22615w().m22619v();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.baidu.navisdk.module.newguide.subviews.ViewOnClickListenerC5178a.c
        /* JADX INFO: renamed from: b */
        public void mo24415b() {
            ((C5978b) RGBottomBarStatusComponent.this.m21129l()).m26210z().mo37335e();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.baidu.navisdk.module.newguide.subviews.ViewOnClickListenerC5178a.c
        /* JADX INFO: renamed from: c */
        public void mo24416c() {
            ((C5978b) RGBottomBarStatusComponent.this.m21129l()).m26210z().mo37326a(3, 0, 0, null);
            C7411b.m39083r().m39087a("3.s.5", null, null, "");
            if (C4941j.m22615w().mo22593o() == 1 || C4941j.m22615w().mo22593o() == 2) {
                C4941j.m22615w().m22616s();
            }
            C4505a.m19873a().m19879a(new C4488b("asr_e_c_multi_route_continue"));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.newnavi.component.RGBottomBarStatusComponent$b */
    public static final class C6262b implements ViewOnClickListenerC5178a.b {
        public C6262b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.baidu.navisdk.module.newguide.subviews.ViewOnClickListenerC5178a.b
        /* JADX INFO: renamed from: a */
        public void mo24412a() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) RGBottomBarStatusComponent.this).f22318g, "onHideStatusView: ");
            }
            C5574q c5574q = (C5574q) ((C5978b) RGBottomBarStatusComponent.this.m21129l()).mo25969c(C5574q.class);
            if (c5574q != null) {
                c5574q.m27143b(false);
            }
            C5577r c5577r = (C5577r) ((C5978b) RGBottomBarStatusComponent.this.m21129l()).mo25969c(C5577r.class);
            if (c5577r != null) {
                c5577r.m27165a(true);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.baidu.navisdk.module.newguide.subviews.ViewOnClickListenerC5178a.b
        /* JADX INFO: renamed from: b */
        public void mo24413b() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) RGBottomBarStatusComponent.this).f22318g, "onShowStatusView: ");
            }
            ((C5978b) RGBottomBarStatusComponent.this.m21129l()).m20786j().m19141e("RGNewQuitNaviComponent").m19123a(7006).m19126a();
            C5574q c5574q = (C5574q) ((C5978b) RGBottomBarStatusComponent.this.m21129l()).mo25969c(C5574q.class);
            if (c5574q != null) {
                c5574q.m27143b(true);
            }
            C5577r c5577r = (C5577r) ((C5978b) RGBottomBarStatusComponent.this.m21129l()).mo25969c(C5577r.class);
            if (c5577r != null) {
                c5577r.m27165a(false);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.newnavi.component.RGBottomBarStatusComponent$c */
    public static final class C6263c extends C6920u.l {
        public C6263c() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            ((C5978b) RGBottomBarStatusComponent.this.m21129l()).m26210z().mo37326a(3, 0, 0, null);
            C7411b.m39083r().m39087a("3.s.5", null, null, "");
            if (C4941j.m22615w().mo22593o() == 1 || C4941j.m22615w().mo22593o() == 2) {
                C4941j.m22615w().m22616s();
            }
            C4505a.m19873a().m19879a(new C4488b("asr_e_c_multi_route_continue"));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            ((C5978b) RGBottomBarStatusComponent.this.m21129l()).m26210z().mo37332c();
            if (C4941j.m22615w().mo22593o() == 1 || C4941j.m22615w().mo22593o() == 2) {
                C4941j.m22615w().m22619v();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGBottomBarStatusComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX INFO: renamed from: K */
    private final void m30607K() {
        ViewOnClickListenerC5178a viewOnClickListenerC5178a = this.f29114s;
        if (viewOnClickListenerC5178a != null) {
            viewOnClickListenerC5178a.m24405a(new C6261a());
        }
        ViewOnClickListenerC5178a viewOnClickListenerC5178a2 = this.f29114s;
        if (viewOnClickListenerC5178a2 != null) {
            viewOnClickListenerC5178a2.m24404a(new C6262b());
        }
    }

    /* JADX INFO: renamed from: L */
    private final void m30609L() {
        C4338e.m19198E().m19233a(true);
        new C6263c().mo27477c();
        C7411b.m39083r().m39087a("3.s.c", "", null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m30619b(RGBottomBarStatusComponent rGBottomBarStatusComponent, Boolean bool) {
        rGBottomBarStatusComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGBottomBarStatusComponent.f22318g, "initLiveData: getTempHideViewModel = " + bool);
        }
        bool.getClass();
        if (bool.booleanValue()) {
            ViewOnClickListenerC5178a viewOnClickListenerC5178a = rGBottomBarStatusComponent.f29114s;
            if (viewOnClickListenerC5178a != null) {
                viewOnClickListenerC5178a.m24403X();
                return;
            }
            return;
        }
        ViewOnClickListenerC5178a viewOnClickListenerC5178a2 = rGBottomBarStatusComponent.f29114s;
        if (viewOnClickListenerC5178a2 != null) {
            viewOnClickListenerC5178a2.m24397R();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m30621c(RGBottomBarStatusComponent rGBottomBarStatusComponent, Boolean bool) {
        rGBottomBarStatusComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGBottomBarStatusComponent.f22318g, "initLiveData: getStatusViewShowModel = " + bool);
        }
        bool.getClass();
        if (bool.booleanValue()) {
            ViewOnClickListenerC5178a viewOnClickListenerC5178a = rGBottomBarStatusComponent.f29114s;
            if (viewOnClickListenerC5178a != null) {
                viewOnClickListenerC5178a.mo23955g();
                return;
            }
            return;
        }
        ViewOnClickListenerC5178a viewOnClickListenerC5178a2 = rGBottomBarStatusComponent.f29114s;
        if (viewOnClickListenerC5178a2 != null) {
            viewOnClickListenerC5178a2.mo23851a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m30622d(RGBottomBarStatusComponent rGBottomBarStatusComponent, Boolean bool) {
        ViewOnClickListenerC5178a viewOnClickListenerC5178a;
        rGBottomBarStatusComponent.getClass();
        if (bool == null || bool.booleanValue() || (viewOnClickListenerC5178a = rGBottomBarStatusComponent.f29114s) == null) {
            return;
        }
        viewOnClickListenerC5178a.mo23851a();
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        switch (c4323a.m19143f()) {
            case 10101:
                m37917p().setVisibility(0);
                return null;
            case 10102:
                m37917p().setVisibility(8);
                return null;
            case ErrorCode.MSP_ERROR_NOT_SUPPORT /* 10103 */:
                C4330h c4330hM19157a = C4330h.m19157a();
                Object objM19127a = c4323a.m19127a("root_view_group");
                objM19127a.getClass();
                return c4330hM19157a.m19164b("resultA", m30614a((ViewGroup) objM19127a));
            case ErrorCode.MSP_ERROR_NOT_IMPLEMENT /* 10104 */:
                return C4330h.m19157a().m19159a(this);
            case ErrorCode.MSP_ERROR_ACCESS /* 10105 */:
                C4330h c4330hM19157a2 = C4330h.m19157a();
                ViewOnClickListenerC5178a viewOnClickListenerC5178a = this.f29114s;
                return c4330hM19157a2.m19159a(viewOnClickListenerC5178a != null ? Boolean.valueOf(viewOnClickListenerC5178a.m24402W()) : null);
            case ErrorCode.MSP_ERROR_INVALID_PARA /* 10106 */:
                C4330h c4330hM19157a3 = C4330h.m19157a();
                ViewOnClickListenerC5178a viewOnClickListenerC5178a2 = this.f29114s;
                return c4330hM19157a3.m19159a(viewOnClickListenerC5178a2 != null ? Boolean.valueOf(viewOnClickListenerC5178a2.m24401V()) : null);
            case ErrorCode.MSP_ERROR_INVALID_PARA_VALUE /* 10107 */:
                Object objM19127a2 = c4323a.m19127a("show_type");
                objM19127a2.getClass();
                int iIntValue = ((Number) objM19127a2).intValue();
                String str = (String) c4323a.m19127a("show_text");
                if (str == null) {
                    str = "";
                }
                m30616a(new C5439a(iIntValue, str, (InterfaceC5235c) c4323a.m19127a("show_callback")));
                return null;
            default:
                return super.mo19154a(c4323a);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGBottomBarStatusComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: r */
    public void mo27552r() {
        super.mo27552r();
        C5574q c5574q = (C5574q) ((C5978b) this.f22320i).mo25969c(C5574q.class);
        if (c5574q != null) {
            c5574q.m27149h().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.a
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGBottomBarStatusComponent.m30620b(this.f29167a, (Integer) obj);
                }
            });
            c5574q.m27145d().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.b
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGBottomBarStatusComponent.m30622d(this.f29169a, (Boolean) obj);
                }
            });
        }
        C5490b c5490b = (C5490b) ((C5978b) this.f22320i).mo25969c(C5490b.class);
        if (c5490b != null) {
            c5490b.m26725f().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.c
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGBottomBarStatusComponent.m30618a(this.f29171a, (Integer) obj);
                }
            });
            c5490b.m26723d().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.d
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGBottomBarStatusComponent.m30617a(this.f29173a, (Boolean) obj);
                }
            });
            c5490b.m26726g().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.e
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGBottomBarStatusComponent.m30619b(this.f29175a, (Boolean) obj);
                }
            });
            c5490b.m26724e().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.f
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGBottomBarStatusComponent.m30621c(this.f29178a, (Boolean) obj);
                }
            });
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m30607K();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m30620b(RGBottomBarStatusComponent rGBottomBarStatusComponent, Integer num) {
        rGBottomBarStatusComponent.getClass();
        if (num != null) {
            int iIntValue = num.intValue();
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(rGBottomBarStatusComponent.f22318g, "initLiveData: getTopBarStateModel = " + iIntValue);
            }
            ViewOnClickListenerC5178a viewOnClickListenerC5178a = rGBottomBarStatusComponent.f29114s;
            if (viewOnClickListenerC5178a != null) {
                viewOnClickListenerC5178a.m24409e(iIntValue);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30618a(RGBottomBarStatusComponent rGBottomBarStatusComponent, Integer num) {
        rGBottomBarStatusComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGBottomBarStatusComponent.f22318g, "initLiveData: getStatusViewVisibleModel = " + num);
        }
        ViewOnClickListenerC5178a viewOnClickListenerC5178a = rGBottomBarStatusComponent.f29114s;
        if (viewOnClickListenerC5178a != null) {
            num.getClass();
            viewOnClickListenerC5178a.m24410f(num.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30617a(RGBottomBarStatusComponent rGBottomBarStatusComponent, Boolean bool) {
        rGBottomBarStatusComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGBottomBarStatusComponent.f22318g, "initLiveData: getRouteSwitchViewModel = " + bool);
        }
        if (bool != null) {
            if (bool.booleanValue()) {
                rGBottomBarStatusComponent.m30609L();
            } else {
                C6823s.m34780f0().m34916f(143);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private final ViewOnClickListenerC5178a m30614a(ViewGroup viewGroup) {
        if (this.f29114s == null) {
            this.f29114s = new ViewOnClickListenerC5178a((C5978b) this.f22320i, ((C5978b) m21129l()).mo20774a(), viewGroup, ((C5978b) m21129l()).m26210z());
        }
        ViewOnClickListenerC5178a viewOnClickListenerC5178a = this.f29114s;
        viewOnClickListenerC5178a.getClass();
        return viewOnClickListenerC5178a;
    }

    /* JADX INFO: renamed from: a */
    private final void m30616a(C5439a c5439a) {
        ViewOnClickListenerC5178a viewOnClickListenerC5178a;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleProgressView: bottomStatusData = " + c5439a);
        }
        int iM26237c = c5439a.m26237c();
        if (iM26237c == 1) {
            ViewOnClickListenerC5178a viewOnClickListenerC5178a2 = this.f29114s;
            if (viewOnClickListenerC5178a2 != null) {
                viewOnClickListenerC5178a2.m24407b(c5439a.m26236b(), c5439a.m26235a());
                return;
            }
            return;
        }
        if (iM26237c == 2) {
            ViewOnClickListenerC5178a viewOnClickListenerC5178a3 = this.f29114s;
            if (viewOnClickListenerC5178a3 != null) {
                viewOnClickListenerC5178a3.m24400U();
                return;
            }
            return;
        }
        if (iM26237c != 3) {
            if (iM26237c == 4 && (viewOnClickListenerC5178a = this.f29114s) != null) {
                viewOnClickListenerC5178a.m24399T();
                return;
            }
            return;
        }
        ViewOnClickListenerC5178a viewOnClickListenerC5178a4 = this.f29114s;
        if (viewOnClickListenerC5178a4 != null) {
            viewOnClickListenerC5178a4.m24406a(c5439a.m26236b(), c5439a.m26235a());
        }
    }
}
