package com.baidu.navisdk.pronavi.p154ui.guidepanel.component;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.C1065y;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.module.newguide.subviews.guides.C5186h;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.pronavi.data.p138vm.C5543m;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.C5584c;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.classic.C5587c;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6153b;
import com.baidu.navisdk.pronavi.p154ui.guidepanel.RGGuidePanelICarView;
import com.baidu.navisdk.pronavi.p154ui.guidepanel.helper.InterfaceC6175a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.p055ar.base.MsgField;
import com.baidu.p057b.C3582i;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes2.dex */
public final class RGGuidePanelICarComponent extends RGGuidePanel2DComponent {

    /* JADX INFO: renamed from: v */
    private C5584c f28713v;

    /* JADX INFO: renamed from: w */
    private boolean f28714w;

    /* JADX INFO: renamed from: x */
    private int f28715x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGGuidePanelICarComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
        this.f28715x = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_icar_land_height) + JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_icar_l_shadow_top);
    }

    /* JADX INFO: renamed from: P */
    private final void m30065P() {
        C1065y<C5587c> c1065yM27198d;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleICarGuidePanelHide");
        }
        C5584c c5584c = this.f28713v;
        if (c5584c != null && (c1065yM27198d = c5584c.m27198d()) != null) {
            c1065yM27198d.removeObserver(m30046L());
        }
        ViewGroup viewGroup = this.f34645j;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        C6851a.m35113X1().m35167H1();
        C6851a.m35113X1().m35161F1();
        C6851a.m35113X1().m35149B1();
        C6851a.m35113X1().m35270c1();
        m30068f(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Q */
    private final void m30066Q() {
        InterfaceC6153b interfaceC6153bM30045K;
        Boolean value;
        C5543m c5543m;
        C4749c<Boolean> c4749cM27005h;
        C1065y<C5587c> c1065yM27198d;
        C1065y<C5587c> c1065yM27198d2;
        C5587c value2;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleICarGuidePanelShow");
        }
        C5584c c5584c = this.f28713v;
        if (c5584c != null && (c1065yM27198d2 = c5584c.m27198d()) != null && (value2 = c1065yM27198d2.getValue()) != null) {
            m30051e(value2.m27256u() == 2);
            InterfaceC6153b interfaceC6153bM30045K2 = m30045K();
            if (interfaceC6153bM30045K2 != null) {
                interfaceC6153bM30045K2.mo30006a(value2);
            }
        }
        C5584c c5584c2 = this.f28713v;
        if (c5584c2 != null && (c1065yM27198d = c5584c2.m27198d()) != null) {
            c1065yM27198d.observe(this, m30046L());
        }
        ViewGroup viewGroup = this.f34645j;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        C6851a.m35113X1().m35323m0();
        C6851a.m35113X1().m35313k0();
        C6851a.m35113X1().m35259b0();
        C6851a.m35113X1().m35195R();
        m30067O();
        m30068f(true);
        if (m30048N() || (interfaceC6153bM30045K = m30045K()) == null) {
            return;
        }
        C5978b c5978b = (C5978b) m21129l();
        if (c5978b == null || (c5543m = (C5543m) c5978b.mo25969c(C5543m.class)) == null || (c4749cM27005h = c5543m.m27005h()) == null || (value = c4749cM27005h.getValue()) == null) {
            value = Boolean.FALSE;
        }
        interfaceC6153bM30045K.mo30010a(value.booleanValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: O */
    public void m30067O() {
        if (m30044J() == null || this.f34650o == 2) {
            m30049a(new C5186h(((C5978b) m21129l()).mo20774a(), this.f34645j, ((C5978b) m21129l()).m26210z()));
        }
        C5186h c5186hM30044J = m30044J();
        if (c5186hM30044J != null) {
            c5186hM30044J.mo23955g();
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        int iM19143f = c4323a.m19143f();
        if (iM19143f == 20200) {
            m30065P();
            return null;
        }
        if (iM19143f != 20201) {
            return null;
        }
        this.f28715x = c4323a.m19135c("paramA");
        boolean zM19134b = c4323a.m19134b("paramB");
        InterfaceC6153b interfaceC6153bM30045K = m30045K();
        if (interfaceC6153bM30045K == null) {
            return null;
        }
        interfaceC6153bM30045K.mo30004a(this.f28715x, zM19134b);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        if (m30045K() == null || i10 == 2) {
            Context contextMo20774a = ((C5978b) m21129l()).mo20774a();
            contextMo20774a.getClass();
            m30050a((InterfaceC6153b) new RGGuidePanelICarView(contextMo20774a, null, 0, 6, null));
        }
        C4330h c4330hM19126a = ((C5978b) m21129l()).m20786j().m19141e("RGMultiMapComponent").m19123a(MsgField.IMSG_DEVICE_NOT_SUPPORT).m19126a();
        InterfaceC6153b interfaceC6153bM30045K = m30045K();
        if (interfaceC6153bM30045K != null) {
            interfaceC6153bM30045K.mo30008a(c4330hM19126a != null ? (InterfaceC6175a) c4330hM19126a.m19160a("resultA") : null);
        }
        InterfaceC6153b interfaceC6153bM30045K2 = m30045K();
        if (interfaceC6153bM30045K2 != null) {
            return (RGGuidePanelICarView) interfaceC6153bM30045K2;
        }
        C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.pronavi.ui.guidepanel.RGGuidePanelICarView");
        return null;
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModuleGroup
    /* JADX INFO: renamed from: c */
    public void mo28943c(String str, String str2, Bundle bundle) {
        super.mo28943c(str, str2, bundle);
        if (C15526s.m79938b(str2, RGFSMTable.FsmState.EnlargeRoadmap)) {
            this.f28714w = true;
        } else {
            this.f28714w = false;
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.component.RGGuidePanel2DComponent, com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup, com.baidu.navisdk.uiframe.UiModuleGroup, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        m30068f(false);
    }

    /* JADX INFO: renamed from: f */
    public void m30068f(boolean z10) {
        C5584c c5584c = this.f28713v;
        if (c5584c != null) {
            c5584c.m27203a(z10);
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: h */
    public void mo19428h() {
        super.mo19428h();
        if (this.f34650o == 2) {
            m30066Q();
        } else {
            m30065P();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.component.RGGuidePanel2DComponent, com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "GuidePanelICar";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.component.RGGuidePanel2DComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: r */
    public void mo27552r() {
        C1065y<C5587c> c1065yM27198d;
        super.mo27552r();
        C5584c c5584c = (C5584c) ((C5978b) m21129l()).mo25969c(C5584c.class);
        this.f28713v = c5584c;
        if (this.f34650o != 2 || c5584c == null || (c1065yM27198d = c5584c.m27198d()) == null) {
            return;
        }
        c1065yM27198d.observe(this, m30046L());
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModuleGroup
    /* JADX INFO: renamed from: c */
    public void mo28944c(boolean z10) {
        super.mo28944c(z10);
        InterfaceC6153b interfaceC6153bM30045K = m30045K();
        if (interfaceC6153bM30045K != null) {
            interfaceC6153bM30045K.setSupportAnimator(!z10);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.component.RGGuidePanel2DComponent, com.baidu.navisdk.uiframe.state.UiStateModuleGroup, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        InterfaceC6153b interfaceC6153bM30045K;
        super.mo27504a(configuration);
        InterfaceC6153b interfaceC6153bM30045K2 = m30045K();
        if (interfaceC6153bM30045K2 != null) {
            interfaceC6153bM30045K2.mo30002a();
        }
        if (configuration != null && configuration.orientation == 2) {
            m30066Q();
        } else {
            m30065P();
        }
        if (!this.f28714w || (interfaceC6153bM30045K = m30045K()) == null) {
            return;
        }
        interfaceC6153bM30045K.mo30004a(this.f28715x, true);
    }
}
