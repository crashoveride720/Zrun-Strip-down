package com.baidu.navisdk.pronavi.p154ui.newnavi.component;

import android.content.res.Configuration;
import android.view.ViewGroup;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.model.datastruct.C4912r;
import com.baidu.navisdk.p159ui.roadcondition.view.BNHoriRoadConditionView;
import com.baidu.navisdk.pronavi.data.p138vm.C5612w;
import com.baidu.navisdk.pronavi.data.p138vm.multiroute.C5548c;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class RGNewRoadConditionComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: s */
    private BNHoriRoadConditionView f29146s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGNewRoadConditionComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX INFO: renamed from: K */
    private final void m30701K() {
        AbstractC1063x<Boolean> abstractC1063xM27093e;
        C4749c<Integer> c4749cM27365h;
        C4750d<Integer> c4750dM27361d;
        C4750d<List<C4912r>> c4750dM27366i;
        C4750d<Double> c4750dM27362e;
        C5612w c5612wM30704M = m30704M();
        if (c5612wM30704M != null && (c4750dM27362e = c5612wM30704M.m27362e()) != null) {
            c4750dM27362e.observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.z
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGNewRoadConditionComponent.m30713a(this.f29215a, (Double) obj);
                }
            });
        }
        C5612w c5612wM30704M2 = m30704M();
        if (c5612wM30704M2 != null && (c4750dM27366i = c5612wM30704M2.m27366i()) != null) {
            c4750dM27366i.observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.a0
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGNewRoadConditionComponent.m30715a(this.f29168a, (List) obj);
                }
            });
        }
        C5612w c5612wM30704M3 = m30704M();
        if (c5612wM30704M3 != null && (c4750dM27361d = c5612wM30704M3.m27361d()) != null) {
            c4750dM27361d.observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.b0
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGNewRoadConditionComponent.m30714a(this.f29170a, (Integer) obj);
                }
            });
        }
        C5612w c5612wM30704M4 = m30704M();
        if (c5612wM30704M4 != null && (c4749cM27365h = c5612wM30704M4.m27365h()) != null) {
            c4749cM27365h.observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.c0
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGNewRoadConditionComponent.m30717b(this.f29172a, (Integer) obj);
                }
            });
        }
        C5548c c5548cM30706N = m30706N();
        if (c5548cM30706N == null || (abstractC1063xM27093e = c5548cM30706N.m27093e()) == null) {
            return;
        }
        abstractC1063xM27093e.observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.d0
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGNewRoadConditionComponent.m30712a(this.f29174a, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: renamed from: L */
    private final int m30703L() {
        if (mo27578J() && this.f28203q == 2) {
            return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_guide_panel_icar_l_shadow_left);
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: M */
    private final C5612w m30704M() {
        return (C5612w) ((C5978b) m21129l()).mo25969c(C5612w.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: N */
    private final C5548c m30706N() {
        return (C5548c) ((C5978b) m21129l()).mo25969c(C5548c.class);
    }

    /* JADX INFO: renamed from: O */
    private final void m30708O() {
        if (this.f29146s == null) {
            BNHoriRoadConditionView bNHoriRoadConditionView = (BNHoriRoadConditionView) this.f34645j.findViewById(C4662R.id.bnav_rg_hori_road_condition);
            this.f29146s = bNHoriRoadConditionView;
            if (bNHoriRoadConditionView != null) {
                bNHoriRoadConditionView.setOrientation(this.f28203q);
                bNHoriRoadConditionView.setICar(mo27578J());
            }
        }
        m30710P();
    }

    /* JADX INFO: renamed from: P */
    private final void m30710P() {
        BNHoriRoadConditionView bNHoriRoadConditionView;
        if (mo27578J() && (bNHoriRoadConditionView = this.f29146s) != null) {
            ViewGroup.LayoutParams layoutParams = bNHoriRoadConditionView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.leftMargin = m30703L();
                marginLayoutParams.rightMargin = m30703L();
            }
            bNHoriRoadConditionView.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30712a(RGNewRoadConditionComponent rGNewRoadConditionComponent, Boolean bool) {
        C5612w c5612wM30704M;
        C5612w c5612wM30704M2;
        rGNewRoadConditionComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGNewRoadConditionComponent.f22318g, "MultiRouteTabViewState: show = " + bool);
        }
        if (!bool.booleanValue() && (c5612wM30704M2 = rGNewRoadConditionComponent.m30704M()) != null && c5612wM30704M2.m27363f() == 3) {
            BNHoriRoadConditionView bNHoriRoadConditionView = rGNewRoadConditionComponent.f29146s;
            if (bNHoriRoadConditionView == null) {
                return;
            }
            bNHoriRoadConditionView.setVisibility(0);
            return;
        }
        if (rGNewRoadConditionComponent.mo27578J() && rGNewRoadConditionComponent.f28203q == 2 && (c5612wM30704M = rGNewRoadConditionComponent.m30704M()) != null && c5612wM30704M.m27363f() == 3) {
            BNHoriRoadConditionView bNHoriRoadConditionView2 = rGNewRoadConditionComponent.f29146s;
            if (bNHoriRoadConditionView2 == null) {
                return;
            }
            bNHoriRoadConditionView2.setVisibility(0);
            return;
        }
        BNHoriRoadConditionView bNHoriRoadConditionView3 = rGNewRoadConditionComponent.f29146s;
        if (bNHoriRoadConditionView3 == null) {
            return;
        }
        bNHoriRoadConditionView3.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m30717b(RGNewRoadConditionComponent rGNewRoadConditionComponent, Integer num) {
        C5548c c5548cM30706N;
        rGNewRoadConditionComponent.getClass();
        if (num != null && num.intValue() == 3 && (c5548cM30706N = rGNewRoadConditionComponent.m30706N()) != null && !c5548cM30706N.m27099k()) {
            BNHoriRoadConditionView bNHoriRoadConditionView = rGNewRoadConditionComponent.f29146s;
            if (bNHoriRoadConditionView == null) {
                return;
            }
            bNHoriRoadConditionView.setVisibility(0);
            return;
        }
        if (rGNewRoadConditionComponent.mo27578J() && rGNewRoadConditionComponent.f28203q == 2 && num != null && num.intValue() == 3) {
            BNHoriRoadConditionView bNHoriRoadConditionView2 = rGNewRoadConditionComponent.f29146s;
            if (bNHoriRoadConditionView2 == null) {
                return;
            }
            bNHoriRoadConditionView2.setVisibility(0);
            return;
        }
        BNHoriRoadConditionView bNHoriRoadConditionView3 = rGNewRoadConditionComponent.f29146s;
        if (bNHoriRoadConditionView3 == null) {
            return;
        }
        bNHoriRoadConditionView3.setVisibility(8);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m30708O();
        m30701K();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        BNHoriRoadConditionView bNHoriRoadConditionView = this.f29146s;
        if (bNHoriRoadConditionView != null) {
            m37917p().removeView(bNHoriRoadConditionView);
        }
        this.f29146s = null;
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGNewRoadConditionComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: o */
    public int mo27551o() {
        return C4662R.id.bn_rg_bottombar_new_road_container;
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: s */
    public String[] mo27970s() {
        return new String[]{"bottom_eta_init"};
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: d */
    public void mo27506d(boolean z10) {
        super.mo27506d(z10);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        final BNHoriRoadConditionView bNHoriRoadConditionView = this.f29146s;
        if (bNHoriRoadConditionView != null) {
            bNHoriRoadConditionView.setOrientation(this.f28203q);
            bNHoriRoadConditionView.post(new Runnable() { // from class: com.baidu.navisdk.pronavi.ui.newnavi.component.e0
                @Override // java.lang.Runnable
                public final void run() {
                    RGNewRoadConditionComponent.m30716a(bNHoriRoadConditionView, this);
                }
            });
        }
        m30710P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30716a(BNHoriRoadConditionView bNHoriRoadConditionView, RGNewRoadConditionComponent rGNewRoadConditionComponent) {
        C4750d<Double> c4750dM27362e;
        Double value;
        C4750d<List<C4912r>> c4750dM27366i;
        bNHoriRoadConditionView.getClass();
        rGNewRoadConditionComponent.getClass();
        C5612w c5612wM30704M = rGNewRoadConditionComponent.m30704M();
        bNHoriRoadConditionView.m33782a((c5612wM30704M == null || (c4750dM27366i = c5612wM30704M.m27366i()) == null) ? null : c4750dM27366i.getValue());
        C5612w c5612wM30704M2 = rGNewRoadConditionComponent.m30704M();
        if (c5612wM30704M2 != null && (c4750dM27362e = c5612wM30704M2.m27362e()) != null && (value = c4750dM27362e.getValue()) != null) {
            bNHoriRoadConditionView.m33780a(value.doubleValue());
        }
        bNHoriRoadConditionView.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30713a(RGNewRoadConditionComponent rGNewRoadConditionComponent, Double d10) {
        rGNewRoadConditionComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGNewRoadConditionComponent.f22318g, "bindRoadConditionVM: carProgress = " + d10);
        }
        BNHoriRoadConditionView bNHoriRoadConditionView = rGNewRoadConditionComponent.f29146s;
        if (bNHoriRoadConditionView != null) {
            d10.getClass();
            bNHoriRoadConditionView.m33780a(d10.doubleValue());
        }
        BNHoriRoadConditionView bNHoriRoadConditionView2 = rGNewRoadConditionComponent.f29146s;
        if (bNHoriRoadConditionView2 != null) {
            bNHoriRoadConditionView2.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30715a(RGNewRoadConditionComponent rGNewRoadConditionComponent, List list) {
        rGNewRoadConditionComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGNewRoadConditionComponent.f22318g, "bindRoadConditionVM: data = " + list);
        }
        BNHoriRoadConditionView bNHoriRoadConditionView = rGNewRoadConditionComponent.f29146s;
        if (bNHoriRoadConditionView != null) {
            bNHoriRoadConditionView.m33782a((List<? extends C4912r>) list);
        }
        BNHoriRoadConditionView bNHoriRoadConditionView2 = rGNewRoadConditionComponent.f29146s;
        if (bNHoriRoadConditionView2 != null) {
            bNHoriRoadConditionView2.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30714a(RGNewRoadConditionComponent rGNewRoadConditionComponent, Integer num) {
        rGNewRoadConditionComponent.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGNewRoadConditionComponent.f22318g, "bindRoadConditionVM: type = " + num);
        }
        BNHoriRoadConditionView bNHoriRoadConditionView = rGNewRoadConditionComponent.f29146s;
        if (bNHoriRoadConditionView != null) {
            num.getClass();
            bNHoriRoadConditionView.m33781a(num.intValue());
        }
        BNHoriRoadConditionView bNHoriRoadConditionView2 = rGNewRoadConditionComponent.f29146s;
        if (bNHoriRoadConditionView2 != null) {
            bNHoriRoadConditionView2.invalidate();
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        switch (c4323a.m19143f()) {
            case 8001:
                BNHoriRoadConditionView bNHoriRoadConditionView = this.f29146s;
                if (bNHoriRoadConditionView != null) {
                    bNHoriRoadConditionView.setVisibility(0);
                }
                return null;
            case 8002:
                BNHoriRoadConditionView bNHoriRoadConditionView2 = this.f29146s;
                if (bNHoriRoadConditionView2 != null) {
                    bNHoriRoadConditionView2.setVisibility(8);
                }
                return null;
            case 8003:
                int isShowMapSwitch = BNCommSettingManager.getInstance().getIsShowMapSwitch();
                BNHoriRoadConditionView bNHoriRoadConditionView3 = this.f29146s;
                if (isShowMapSwitch == 3) {
                    if (bNHoriRoadConditionView3 != null) {
                        bNHoriRoadConditionView3.setVisibility(0);
                    }
                } else if (bNHoriRoadConditionView3 != null) {
                    bNHoriRoadConditionView3.setVisibility(8);
                }
                return null;
            default:
                return super.mo19154a(c4323a);
        }
    }
}
