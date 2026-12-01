package com.baidu.navisdk.pronavi.p154ui.mapmode;

import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGStateCar3D;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGStateNorth2D;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.pronavi.data.model.C5474o;
import com.baidu.navisdk.pronavi.data.p138vm.C5568o;
import com.baidu.navisdk.pronavi.data.p138vm.C5615x;
import com.baidu.navisdk.pronavi.logic.service.mutilmap.enums.EnumC5850a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.C15526s;
import p739xn.C20232n;

/* JADX INFO: loaded from: classes2.dex */
public final class RGMapModeComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: s */
    private final C5568o f28963s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGMapModeComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
        this.f28963s = (C5568o) c5978b.mo25969c(C5568o.class);
    }

    /* JADX INFO: renamed from: a */
    private final void m30400a(int i10, C5474o.b bVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleMultiMapStateChange: " + i10 + ", " + bVar);
        }
        if (((C5978b) this.f22320i).m26196d(RGFSMTable.FsmState.Fullview) || ((C5978b) this.f22320i).m26194c(RGFSMTable.FsmState.NearbySearch, RGFSMTable.FsmState.DynamicLayer)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "handleMultiMapStateChange cur fsm: " + ((C5978b) this.f22320i).m26198n() + ", " + ((C5978b) this.f22320i).m26197m());
                return;
            }
            return;
        }
        EnumC5850a enumC5850aM26570b = bVar.m26570b();
        EnumC5850a enumC5850a = EnumC5850a.SPLIT;
        if ((enumC5850aM26570b == enumC5850a || bVar.m26570b() == EnumC5850a.D3) && (bVar.m26572c() == enumC5850a || bVar.m26572c() == EnumC5850a.D3)) {
            m30405h(i10);
        } else {
            m30404g(i10);
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m30403f(int i10) {
        C5568o c5568o;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleMapModeChange: " + i10);
        }
        if (C15526s.m79938b(RouteGuideFSM.getInstance().getCurrentGlassState(), RGFSMTable.FsmState.Fullview) || (c5568o = this.f28963s) == null || !c5568o.m27128f()) {
            m30404g(i10);
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m30404g(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g + ':', "refreshSettingsChange: mapMode = " + i10);
        }
        if (i10 == 1) {
            RouteGuideFSM.getInstance().setFullViewByUser(false);
            RouteGuideFSM.getInstance().cacheBackMapState(RGFSMTable.FsmState.Car3D);
            C6784b.m34169g0().m34244u().m37277n();
        } else {
            if (i10 != 2) {
                return;
            }
            RouteGuideFSM.getInstance().setFullViewByUser(false);
            RouteGuideFSM.getInstance().cacheBackMapState(RGFSMTable.FsmState.North2D);
            C6784b.m34169g0().m34244u().m37277n();
        }
    }

    /* JADX INFO: renamed from: h */
    private final void m30405h(int i10) {
        C20232n<Integer, Integer> xYOffset;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "updateCarLogoOffset: " + i10);
        }
        if (i10 != 1) {
            xYOffset = i10 != 2 ? null : RGStateNorth2D.getXYOffset(false, (C5978b) this.f22320i);
        } else {
            xYOffset = RGStateCar3D.getXYOffset((C5978b) this.f22320i);
        }
        if (xYOffset != null) {
            BNMapController bNMapController = BNMapController.getInstance();
            Integer numM95608c = xYOffset.m95608c();
            numM95608c.getClass();
            int iIntValue = numM95608c.intValue();
            Integer numM95609d = xYOffset.m95609d();
            numM95609d.getClass();
            bNMapController.setCarLogoOffsetXY(iIntValue, numM95609d.intValue(), true);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        C4750d<C5474o.b> c4750dM27127e;
        C4750d<Integer> c4750dM27373d;
        super.mo19426d();
        C5615x c5615x = (C5615x) ((C5978b) this.f22320i).mo25969c(C5615x.class);
        if (c5615x != null && (c4750dM27373d = c5615x.m27373d()) != null) {
            c4750dM27373d.observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.mapmode.a
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGMapModeComponent.m30402a(this.f28964a, (Integer) obj);
                }
            });
        }
        C5568o c5568o = this.f28963s;
        if (c5568o == null || (c4750dM27127e = c5568o.m27127e()) == null) {
            return;
        }
        c4750dM27127e.observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.mapmode.b
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGMapModeComponent.m30401a(this.f28965a, (C5474o.b) obj);
            }
        });
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGMapModeComponent";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30401a(RGMapModeComponent rGMapModeComponent, C5474o.b bVar) {
        rGMapModeComponent.getClass();
        int iM34247x = C6784b.m34169g0().m34247x();
        bVar.getClass();
        rGMapModeComponent.m30400a(iM34247x, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30402a(RGMapModeComponent rGMapModeComponent, Integer num) {
        rGMapModeComponent.getClass();
        num.getClass();
        rGMapModeComponent.m30403f(num.intValue());
    }
}
