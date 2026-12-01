package com.baidu.navisdk.pronavi.logic.service.switchroute;

import android.os.Bundle;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4587d;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.pronavi.data.model.C5481v;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGSwitchRouteService<C extends C5758a> extends RGBaseLogicService<C> {

    /* JADX INFO: renamed from: q */
    private C5481v f28005q;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.switchroute.RGSwitchRouteService$a */
    public static final class C5877a extends AbstractC4584a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGSwitchRouteService<C> f28006a;

        public C5877a(RGSwitchRouteService<C> rGSwitchRouteService) {
            this.f28006a = rGSwitchRouteService;
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public String getName() {
            String str = ((Func) this.f28006a).f22318g;
            str.getClass();
            return str;
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public void onRoutePlan(int i10, int i11, C4587d c4587d, Bundle bundle) {
            if (i10 == 18) {
                if (!C6784b.m34169g0().m34171A()) {
                    EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(((Func) this.f28006a).f22318g, "RP_BUILD_SUCCESS return by hasCalcRoute fail");
                        return;
                    }
                    return;
                }
                if (!C6784b.m34169g0().m34172B()) {
                    EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                    if (enumC7268i2.m38120d()) {
                        enumC7268i2.m38122e(((Func) this.f28006a).f22318g, "RP_BUILD_SUCCESS return by hasCallCheckOtherRoute fail");
                        return;
                    }
                    return;
                }
                Bundle bundle2 = new Bundle();
                BNRouteGuider.getInstance().getRouteInfoInUniform(3, bundle2);
                bundle2.putInt("subType", i11);
                C5481v c5481v = ((RGSwitchRouteService) this.f28006a).f28005q;
                C4750d<Bundle> c4750dM26658b = c5481v != null ? c5481v.m26658b() : null;
                if (c4750dM26658b == null) {
                    return;
                }
                c4750dM26658b.setValue(bundle2);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGSwitchRouteService(C c10) {
        super(c10);
        c10.getClass();
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService, com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        this.f28005q = (C5481v) ((C5758a) this.f22320i).m25951b(C5481v.class);
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGSwitchRouteService";
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: v */
    public AbstractC4584a mo27654v() {
        return new C5877a(this);
    }
}
