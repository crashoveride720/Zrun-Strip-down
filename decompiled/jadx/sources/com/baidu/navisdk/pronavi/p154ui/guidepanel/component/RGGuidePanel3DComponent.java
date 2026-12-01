package com.baidu.navisdk.pronavi.p154ui.guidepanel.component;

import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.C1065y;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.newguide.subviews.guides.C5186h;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.pronavi.data.p138vm.C5543m;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.C5582a;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.C5588d;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.classic.C5585a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup;
import com.baidu.navisdk.pronavi.p154ui.guidepanel.RGGuidePanel3DView;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p057b.C3582i;
import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes2.dex */
public final class RGGuidePanel3DComponent extends RGUiModuleGroup<C5978b> {

    /* JADX INFO: renamed from: r */
    private C5186h f28708r;

    /* JADX INFO: renamed from: s */
    private RGGuidePanel3DView f28709s;

    /* JADX INFO: renamed from: t */
    private C5582a f28710t;

    /* JADX INFO: renamed from: u */
    private boolean f28711u;

    /* JADX INFO: renamed from: v */
    private final InterfaceC1017b0<C5585a> f28712v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGGuidePanel3DComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
        this.f28712v = new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.guidepanel.component.g
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGGuidePanel3DComponent.m30060a(this.f28722a, (C5585a) obj);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: J */
    private final void m30052J() {
        RGGuidePanel3DView rGGuidePanel3DView = this.f28709s;
        if (rGGuidePanel3DView != null) {
            rGGuidePanel3DView.m30021a(LlmConfig.TEMPERATURE_MIN);
        }
        this.f28708r = new C5186h(((C5978b) m21129l()).mo20774a(), this.f34645j, ((C5978b) m21129l()).m26210z());
        ViewGroup viewGroup = this.f34645j;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.ui.guidepanel.component.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RGGuidePanel3DComponent.m30059a(view);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: K */
    private final boolean m30055K() {
        C5588d c5588d = (C5588d) ((C5978b) m21129l()).mo25969c(C5588d.class);
        return (c5588d != null ? c5588d.m27260d() : 1) == 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: L */
    private final void m30056L() {
        if (this.f28708r == null) {
            this.f28708r = new C5186h(((C5978b) m21129l()).mo20774a(), this.f34645j, ((C5978b) m21129l()).m26210z());
        }
        C5186h c5186h = this.f28708r;
        if (c5186h != null) {
            c5186h.mo23955g();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: M */
    private final void m30057M() {
        RGGuidePanel3DView rGGuidePanel3DView;
        C5543m c5543m = (C5543m) ((C5978b) m21129l()).mo25969c(C5543m.class);
        if (c5543m == null || (rGGuidePanel3DView = this.f28709s) == null) {
            return;
        }
        rGGuidePanel3DView.m30023a(C15526s.m79938b(c5543m.m27005h().getValue(), Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30062a(RGGuidePanel3DComponent rGGuidePanel3DComponent, Integer num) {
        C1065y<C5585a> c1065yM27185d;
        C1065y<C5585a> c1065yM27185d2;
        rGGuidePanel3DComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGGuidePanel3DComponent.f22318g + ':', "getCurrentTypeState: state = " + num);
        }
        if (num == null || num.intValue() != 2) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(rGGuidePanel3DComponent.f22318g + ':', "currentTypeState 2D: mContainerView = " + rGGuidePanel3DComponent.f34645j + ", guidePanel3DView = " + rGGuidePanel3DComponent.f28709s);
            }
            C5582a c5582a = rGGuidePanel3DComponent.f28710t;
            if (c5582a != null && (c1065yM27185d = c5582a.m27185d()) != null) {
                c1065yM27185d.removeObserver(rGGuidePanel3DComponent.f28712v);
            }
            ViewGroup viewGroup = rGGuidePanel3DComponent.f34645j;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            C6851a.m35113X1().m35167H1();
            C6851a.m35113X1().m35161F1();
            C6851a.m35113X1().m35149B1();
            C6851a.m35113X1().m35270c1();
            rGGuidePanel3DComponent.m30063e(false);
            return;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGGuidePanel3DComponent.f22318g + ':', "currentTypeState 3D: mContainerView = " + rGGuidePanel3DComponent.f34645j + ", guidePanel3DView = " + rGGuidePanel3DComponent.f28709s);
        }
        C5582a c5582a2 = rGGuidePanel3DComponent.f28710t;
        if (c5582a2 != null && (c1065yM27185d2 = c5582a2.m27185d()) != null) {
            c1065yM27185d2.observe(rGGuidePanel3DComponent, rGGuidePanel3DComponent.f28712v);
        }
        ViewGroup viewGroup2 = rGGuidePanel3DComponent.f34645j;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
        }
        C6851a.m35113X1().m35323m0();
        C6851a.m35113X1().m35313k0();
        C6851a.m35113X1().m35259b0();
        C6851a.m35113X1().m35195R();
        rGGuidePanel3DComponent.m30056L();
        rGGuidePanel3DComponent.m30063e(true);
        rGGuidePanel3DComponent.m30057M();
    }

    /* JADX INFO: renamed from: e */
    private final void m30063e(boolean z10) {
        C5582a c5582a = this.f28710t;
        if (c5582a != null) {
            c5582a.m27184a(z10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        if (this.f28709s == null) {
            this.f28709s = new RGGuidePanel3DView(((C5978b) m21129l()).mo20774a());
        }
        RGGuidePanel3DView rGGuidePanel3DView = this.f28709s;
        if (rGGuidePanel3DView != null) {
            return rGGuidePanel3DView;
        }
        C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.pronavi.ui.guidepanel.RGGuidePanel3DView");
        return null;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m30052J();
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGGuidePanel3DComponent";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: r */
    public void mo27552r() {
        super.mo27552r();
        this.f28710t = (C5582a) ((C5978b) m21129l()).mo25969c(C5582a.class);
        C5588d c5588d = (C5588d) ((C5978b) m21129l()).mo25969c(C5588d.class);
        if (c5588d != null) {
            c5588d.m27261e().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.guidepanel.component.e
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGGuidePanel3DComponent.m30062a(this.f28720a, (Integer) obj);
                }
            });
        }
        C5543m c5543m = (C5543m) ((C5978b) m21129l()).mo25969c(C5543m.class);
        if (c5543m != null) {
            c5543m.m27005h().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.guidepanel.component.f
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGGuidePanel3DComponent.m30061a(this.f28721a, (Boolean) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30060a(RGGuidePanel3DComponent rGGuidePanel3DComponent, C5585a c5585a) {
        rGGuidePanel3DComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGGuidePanel3DComponent.f22318g + ':', "getGuideViewLiveData: model = " + c5585a + ",mContainerView = " + rGGuidePanel3DComponent.f34645j + ", guidePanel3DView = " + rGGuidePanel3DComponent.f28709s);
        }
        rGGuidePanel3DComponent.f28711u = c5585a.m27209u() == 2;
        RGGuidePanel3DView rGGuidePanel3DView = rGGuidePanel3DComponent.f28709s;
        if (rGGuidePanel3DView != null) {
            rGGuidePanel3DView.m30022a(c5585a);
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public ViewGroup mo27503a(int i10, View view) {
        ViewGroup viewGroup = view != null ? (ViewGroup) view.findViewById(C4662R.id.bnav_rg_guide_panel_3d_container) : null;
        this.f34645j = viewGroup;
        return viewGroup;
    }

    @Override // com.baidu.navisdk.uiframe.state.UiStateModuleGroup, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        boolean zM30055K = m30055K();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g + ':', "onConfigurationChanged: is3DGuidePanelMode = " + zM30055K + ", mContainerView = " + this.f34645j + ", guidePanel3DView = " + this.f28709s);
        }
        ViewGroup viewGroup = this.f34645j;
        if (zM30055K) {
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            m30063e(true);
            C6851a.m35113X1().m35323m0();
            C6851a.m35113X1().m35313k0();
            C6851a.m35113X1().m35259b0();
            C6851a.m35113X1().m35195R();
            m30057M();
            return;
        }
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        m30063e(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30059a(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30061a(RGGuidePanel3DComponent rGGuidePanel3DComponent, Boolean bool) {
        rGGuidePanel3DComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGGuidePanel3DComponent.f22318g + ':', "mLaneLineDisplayState: state = " + bool);
        }
        RGGuidePanel3DView rGGuidePanel3DView = rGGuidePanel3DComponent.f28709s;
        if (rGGuidePanel3DView != null) {
            bool.getClass();
            rGGuidePanel3DView.m30023a(bool.booleanValue());
        }
    }
}
