package com.baidu.navisdk.pronavi.p154ui.guidepanel.component;

import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.C1065y;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.pronavi.data.p138vm.C5531i;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.C5589e;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.classic.C5587c;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.guidepanel.C6154c;
import com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6153b;
import com.baidu.navisdk.pronavi.p154ui.guidepanel.lottie.C6182a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p057b.C3582i;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes2.dex */
public final class RGGuidePanelSSComponent extends RGGuidePanel2DComponent {

    /* JADX INFO: renamed from: v */
    private C5589e f28716v;

    /* JADX INFO: renamed from: w */
    private C6182a f28717w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGGuidePanelSSComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.component.RGGuidePanel2DComponent
    /* JADX INFO: renamed from: M */
    public void mo30047M() {
        InterfaceC6153b interfaceC6153bM30045K = m30045K();
        if (interfaceC6153bM30045K != null) {
            interfaceC6153bM30045K.mo30003a(LlmConfig.TEMPERATURE_MIN);
        }
        ViewGroup viewGroup = this.f34645j;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.ui.guidepanel.component.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RGGuidePanelSSComponent.m30071a(view);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.component.RGGuidePanel2DComponent, com.baidu.navisdk.uiframe.state.UiStateModuleGroup, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        C4749c<C5531i.b> c4749cM26931e;
        InterfaceC6153b interfaceC6153bM30045K = m30045K();
        if (interfaceC6153bM30045K != null) {
            interfaceC6153bM30045K.mo30009a(Integer.valueOf(configuration != null ? configuration.orientation : 1));
        }
        C6182a c6182a = this.f28717w;
        if (c6182a != null) {
            ViewGroup viewGroup = this.f34645j;
            viewGroup.getClass();
            c6182a.m30190a(viewGroup, configuration != null ? configuration.orientation : 1);
        }
        C5531i c5531i = (C5531i) ((C5978b) m21129l()).mo25969c(C5531i.class);
        m30072a((c5531i == null || (c4749cM26931e = c5531i.m26931e()) == null) ? null : c4749cM26931e.getValue());
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        if (m30045K() == null) {
            C c10 = this.f22320i;
            c10.getClass();
            m30050a((InterfaceC6153b) new C6154c((C5978b) c10, null, 0, 6, null));
        }
        InterfaceC6153b interfaceC6153bM30045K = m30045K();
        if (interfaceC6153bM30045K != null) {
            return (C6154c) interfaceC6153bM30045K;
        }
        C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.pronavi.ui.guidepanel.RGGuidePanelSSView");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.component.RGGuidePanel2DComponent, com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        ViewGroup viewGroup = this.f34645j;
        viewGroup.getClass();
        this.f28717w = new C6182a(viewGroup, C4662R.id.bnav_rg_ss_guide_panel_lottie_anim_view, true);
        C5531i c5531i = (C5531i) ((C5978b) m21129l()).mo25969c(C5531i.class);
        if (c5531i != null) {
            c5531i.m26931e().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.guidepanel.component.i
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGGuidePanelSSComponent.m30073a(this.f28723a, (C5531i.b) obj);
                }
            });
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiModuleGroup, com.baidu.navisdk.uiframe.UiModuleGroup, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        C1065y<C5587c> c1065yM27198d;
        super.mo19427e();
        C5589e c5589e = this.f28716v;
        if (c5589e == null || (c1065yM27198d = c5589e.m27198d()) == null) {
            return;
        }
        c1065yM27198d.removeObserver(m30046L());
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.component.RGGuidePanel2DComponent, com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGGuidePanelSSComponent";
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.component.RGGuidePanel2DComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: r */
    public void mo27552r() {
        C1065y<C5587c> c1065yM27198d;
        super.mo27552r();
        C5589e c5589e = (C5589e) ((C5978b) this.f22320i).mo25969c(C5589e.class);
        this.f28716v = c5589e;
        if (c5589e == null || (c1065yM27198d = c5589e.m27198d()) == null) {
            return;
        }
        c1065yM27198d.observe(this, m30046L());
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModuleGroup
    /* JADX INFO: renamed from: y */
    public void mo28949y() {
        super.mo28949y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30073a(RGGuidePanelSSComponent rGGuidePanelSSComponent, C5531i.b bVar) {
        rGGuidePanelSSComponent.getClass();
        rGGuidePanelSSComponent.m30072a(bVar);
    }

    /* JADX INFO: renamed from: a */
    private final void m30072a(C5531i.b bVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleLottieAnimator: " + bVar);
        }
        C6182a c6182a = this.f28717w;
        if (bVar == null) {
            if (c6182a != null) {
                c6182a.m30188a();
            }
        } else if (c6182a != null) {
            c6182a.m30191a(bVar);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.component.RGGuidePanel2DComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public ViewGroup mo27503a(int i10, View view) {
        ViewGroup viewGroup = view != null ? (ViewGroup) view.findViewById(C4662R.id.bnav_rg_small_screen_guide_panel_container) : null;
        this.f34645j = viewGroup;
        return viewGroup;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30071a(View view) {
    }
}
