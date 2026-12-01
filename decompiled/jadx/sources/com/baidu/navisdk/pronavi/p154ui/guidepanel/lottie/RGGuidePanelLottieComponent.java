package com.baidu.navisdk.pronavi.p154ui.guidepanel.lottie;

import android.content.res.Configuration;
import android.view.ViewGroup;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.pronavi.data.p138vm.C5531i;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGGuidePanelLottieComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: s */
    private C6182a f28800s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGGuidePanelLottieComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX INFO: renamed from: f */
    private final void m30182f(int i10) {
        int i11;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onGuidePanelModeChange: " + i10);
        }
        if (i10 == 1) {
            i11 = C4662R.id.bnav_rg_simple_guide_lottie_anim_view;
        } else if (i10 != 2) {
            i11 = (mo27578J() && this.f34650o == 2) ? C4662R.id.bnav_rg_icar_guide_panel_lottie_anim_view : C4662R.id.bnav_rg_default_guide_panel_lottie_anim_view;
        } else {
            i11 = C4662R.id.bnav_rg_3d_guide_lottie_anim_view;
        }
        C6182a c6182a = this.f28800s;
        if (c6182a != null) {
            c6182a.m30189a(i11, i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        C4749c<C5531i.b> c4749cM26931e;
        super.mo27504a(configuration);
        C6182a c6182a = this.f28800s;
        if (c6182a != null) {
            ViewGroup viewGroup = this.f34645j;
            viewGroup.getClass();
            c6182a.m30190a(viewGroup, configuration != null ? configuration.orientation : 1);
        }
        C5531i c5531i = (C5531i) ((C5978b) m21129l()).mo25969c(C5531i.class);
        m30179a((c5531i == null || (c4749cM26931e = c5531i.m26931e()) == null) ? null : c4749cM26931e.getValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        ViewGroup viewGroup = this.f34645j;
        viewGroup.getClass();
        this.f28800s = new C6182a(viewGroup, C4662R.id.bnav_rg_default_guide_panel_lottie_anim_view, false, 4, null);
        C5531i c5531i = (C5531i) ((C5978b) m21129l()).mo25969c(C5531i.class);
        if (c5531i != null) {
            c5531i.m26931e().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.guidepanel.lottie.b
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGGuidePanelLottieComponent.m30180a(this.f28810a, (C5531i.b) obj);
                }
            });
            c5531i.m26930d().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.guidepanel.lottie.c
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGGuidePanelLottieComponent.m30181a(this.f28811a, (Integer) obj);
                }
            });
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        C6182a c6182a = this.f28800s;
        if (c6182a != null) {
            c6182a.m30192b();
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGGuidePanelLottieComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: o */
    public int mo27551o() {
        return C4662R.id.bnav_rg_mapmode_main_layout_new;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30181a(RGGuidePanelLottieComponent rGGuidePanelLottieComponent, Integer num) {
        rGGuidePanelLottieComponent.getClass();
        num.getClass();
        rGGuidePanelLottieComponent.m30182f(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30180a(RGGuidePanelLottieComponent rGGuidePanelLottieComponent, C5531i.b bVar) {
        rGGuidePanelLottieComponent.getClass();
        rGGuidePanelLottieComponent.m30179a(bVar);
    }

    /* JADX INFO: renamed from: a */
    private final void m30179a(C5531i.b bVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleLottieAnimator: " + bVar);
        }
        C6182a c6182a = this.f28800s;
        if (bVar == null) {
            if (c6182a != null) {
                c6182a.m30188a();
            }
        } else if (c6182a != null) {
            c6182a.m30191a(bVar);
        }
    }
}
