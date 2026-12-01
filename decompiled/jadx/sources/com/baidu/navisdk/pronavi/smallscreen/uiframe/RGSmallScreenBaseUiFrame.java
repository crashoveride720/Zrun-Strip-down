package com.baidu.navisdk.pronavi.smallscreen.uiframe;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.widget.RGRootViewFrameLayout;
import com.baidu.navisdk.pronavi.logic.p146i.InterfaceC5786a;
import com.baidu.navisdk.pronavi.logic.p146i.InterfaceC5787b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiFrame;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup;
import com.baidu.navisdk.pronavi.state.RGUiStateFrame;
import com.baidu.navisdk.uiframe.UiModuleGroup;
import com.baidu.navisdk.uiframe.framework.C7246a;
import com.baidu.navisdk.util.common.C7266h;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.nplatform.comapi.map.InterfaceC7543h;
import com.baidu.p057b.C3582i;
import com.umeng.analytics.pro.C11807bt;

/* JADX INFO: loaded from: classes2.dex */
public abstract class RGSmallScreenBaseUiFrame<C extends C5978b> extends RGUiFrame<C> implements InterfaceC5787b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGSmallScreenBaseUiFrame(C c10, View view) {
        super("RGSmallScreenUi", c10, view, false);
        c10.getClass();
        m28885H();
    }

    /* JADX INFO: renamed from: H */
    private final void m28885H() {
        mo28848E();
        if (mo26138d().m26182G()) {
            mo28849F();
        } else {
            mo28850G();
        }
    }

    /* JADX INFO: renamed from: E */
    public void mo28848E() {
    }

    /* JADX INFO: renamed from: F */
    public void mo28849F() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "initOnlyICarModule: ");
        }
    }

    /* JADX INFO: renamed from: G */
    public void mo28850G() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "initOnlyPhoneModule: ");
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.BaseUiFrame
    /* JADX INFO: renamed from: a */
    public ViewGroup mo26133a(Context context, int i10) {
        super.mo26133a(context, i10);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "loadUiFrameRootView:" + i10);
        }
        try {
            RGRootViewFrameLayout rGRootViewFrameLayout = this.f28132u;
            if (rGRootViewFrameLayout != null) {
                C7266h.m38094a(rGRootViewFrameLayout);
                this.f28132u.removeAllViews();
                this.f28132u = null;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        View viewPreloadInflate = JarUtils.preloadInflate(context, m28887a(i10), null, false);
        if (viewPreloadInflate == null) {
            C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.ui.widget.RGRootViewFrameLayout");
            return null;
        }
        RGRootViewFrameLayout rGRootViewFrameLayout2 = (RGRootViewFrameLayout) viewPreloadInflate;
        this.f28132u = rGRootViewFrameLayout2;
        return rGRootViewFrameLayout2;
    }

    @Override // com.baidu.navisdk.uiframe.ModularUiFrame
    /* JADX INFO: renamed from: d */
    public C mo26138d() {
        C7246a c7246aMo26138d = super.mo26138d();
        c7246aMo26138d.getClass();
        return (C) c7246aMo26138d;
    }

    @Override // com.baidu.navisdk.uiframe.ModularUiFrame
    /* JADX INFO: renamed from: f */
    public boolean mo26142f() {
        return false;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiFrame, com.baidu.navisdk.pronavi.state.RGUiStateFrame, com.baidu.navisdk.uiframe.state.UiStateFrame, com.baidu.navisdk.uiframe.ModularUiFrame
    /* JADX INFO: renamed from: h */
    public void mo26143h() {
        super.mo26143h();
        InterfaceC5786a interfaceC5786aM26200p = ((C5978b) this.f34623f).m26200p();
        if (interfaceC5786aM26200p != null) {
            interfaceC5786aM26200p.setInterceptor(this);
        }
        m37905a(((C5978b) this.f34623f).mo26199o(), "onCreate", "normal");
        InterfaceC7543h interfaceC7543hM26205u = ((C5978b) this.f34623f).m26205u();
        if (interfaceC7543hM26205u != null) {
            interfaceC7543hM26205u.mo39993a(((C5978b) this.f34623f).mo26199o() != 2);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiFrame, com.baidu.navisdk.pronavi.state.RGUiStateFrame, com.baidu.navisdk.uiframe.state.UiStateFrame, com.baidu.navisdk.uiframe.ModularUiFrame
    /* JADX INFO: renamed from: i */
    public void mo26144i() {
        super.mo26144i();
        InterfaceC5786a interfaceC5786aM26200p = ((C5978b) this.f34623f).m26200p();
        if (interfaceC5786aM26200p != null) {
            interfaceC5786aM26200p.removeInterceptor(this);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiFrame, com.baidu.navisdk.uiframe.ModularUiFrame
    /* JADX INFO: renamed from: a */
    public UiModuleGroup<C> mo28888a(final View view) {
        final C5978b c5978b = (C5978b) this.f34623f;
        return new RGUiModuleGroup<C>(c5978b) { // from class: com.baidu.navisdk.pronavi.smallscreen.uiframe.RGSmallScreenBaseUiFrame$createModuleGroup$1
            @Override // com.baidu.navisdk.uiframe.UiModule
            /* JADX INFO: renamed from: a */
            public ViewGroup mo27503a(int i10, View view2) {
                View view3 = view;
                if (view3 != null) {
                    return (ViewGroup) view3;
                }
                C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup");
                return null;
            }

            @Override // com.baidu.navisdk.uiframe.UiModule
            /* JADX INFO: renamed from: b */
            public View mo27505b(int i10, View view2) {
                RGRootViewFrameLayout rGRootViewFrameLayout = ((RGUiStateFrame) this).f28132u;
                RGSmallScreenBaseUiFrame<C> rGSmallScreenBaseUiFrame = this;
                return rGRootViewFrameLayout == null ? rGSmallScreenBaseUiFrame.mo26133a(((C5978b) this.f22320i).mo20781e(), i10) : ((RGUiStateFrame) rGSmallScreenBaseUiFrame).f28132u;
            }

            @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup, com.baidu.navisdk.uiframe.UiModuleGroup, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
            /* JADX INFO: renamed from: e */
            public void mo19427e() {
                super.mo19427e();
                RGRootViewFrameLayout rGRootViewFrameLayout = ((RGUiStateFrame) this).f28132u;
                if (rGRootViewFrameLayout != null) {
                    C7266h.m38094a(rGRootViewFrameLayout);
                }
            }

            @Override // com.baidu.navisdk.framework.func.Func
            /* JADX INFO: renamed from: m */
            public String mo19430m() {
                return "RGSmallScreenUiModular";
            }

            @Override // com.baidu.navisdk.uiframe.UiModule
            /* JADX INFO: renamed from: s */
            public String[] mo27970s() {
                return new String[]{"onCreate"};
            }

            @Override // com.baidu.navisdk.uiframe.UiModule
            /* JADX INFO: renamed from: v */
            public String[] mo28889v() {
                return new String[]{"onCreate"};
            }
        };
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiFrame, com.baidu.navisdk.uiframe.ModularUiFrame, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        if (c4323a.m19143f() == 10002) {
            String str = (String) c4323a.m19127a(C11807bt.f67097e);
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            m37908a(str);
            return null;
        }
        return super.mo19154a(c4323a);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiFrame, com.baidu.navisdk.uiframe.ModularUiFrame
    /* JADX INFO: renamed from: a */
    public void mo26134a(Configuration configuration, View view) {
        configuration.getClass();
        view.getClass();
        super.mo26134a(configuration, view);
    }

    /* JADX INFO: renamed from: a */
    public final int m28887a(int i10) {
        return C4662R.layout.nsdk_layout_rg_small_screen_root_view;
    }
}
