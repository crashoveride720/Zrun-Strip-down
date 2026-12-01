package com.baidu.navisdk.b4nav.func.mode;

import com.baidu.navisdk.b4nav.C4366c;
import com.baidu.navisdk.b4nav.framework.func.CoreFunc;
import com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.comapi.mapcontrol.MapParams;
import com.baidu.navisdk.comapi.mapcontrol.NavMapManager;
import com.baidu.navisdk.comapi.mapcontrol.NavMapModeManager;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.module.init.C5098a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ModeFunc<R> extends CoreFunc<R> {

    /* JADX INFO: renamed from: m */
    private boolean f21468m;

    /* JADX INFO: renamed from: n */
    private MapParams.PageState.RouteSubPageTag f21469n;

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.mode.ModeFunc$a */
    public class C4409a extends AbstractC4454a {
        public C4409a() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) ModeFunc.this).f22318g;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m19622a(MapParams.PageState.PageTag pageTag, MapParams.PageState.RouteSubPageTag routeSubPageTag) {
        this.f21469n = routeSubPageTag;
        BNSettingManager.isNoviceMode();
        m19623z();
        this.f21398l.m19449i();
        throw null;
    }

    /* JADX INFO: renamed from: z */
    private MapParams.PageState.Scene m19623z() {
        if (((C4366c) this.f22320i).m19478o() == 2) {
            return MapParams.PageState.Scene.Motorcycle;
        }
        if (((C4366c) this.f22320i).m19478o() == 3) {
            return MapParams.PageState.Scene.Truck;
        }
        return ((C4366c) this.f22320i).m19477n() == 1 ? MapParams.PageState.Scene.NewEnergy : MapParams.PageState.Scene.Navi;
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc
    /* JADX INFO: renamed from: c */
    public void mo19500c(boolean z10) {
        super.mo19500c(z10);
        if (C5098a.m23421a()) {
            m19622a(MapParams.PageState.PageTag.Invalid, this.f21469n);
            throw null;
        }
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m19480a(1002, new C4409a());
    }

    @Override // com.baidu.navisdk.b4nav.framework.func.CoreFunc, com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        if (C5098a.m23421a() && !((C4366c) this.f22320i).m19479p() && C5098a.m23421a()) {
            if (!this.f21468m) {
                NavMapManager.getInstance().removeNaviMapListener();
                NavMapManager.getInstance().handleRoadCondition(0);
                NavMapManager.getInstance().setNaviMapMode(0);
                NavMapManager.getInstance().handleMapOverlays(0);
            }
            m19628y();
            m19627x();
        }
        this.f21469n = MapParams.PageState.RouteSubPageTag.Invalid;
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: h */
    public void mo19428h() {
        super.mo19428h();
        m19625v();
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: i */
    public void mo19429i() {
        super.mo19429i();
        if (C5098a.m23421a()) {
            this.f21398l.m19457q();
            throw null;
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "ModeFunc";
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc
    /* JADX INFO: renamed from: p */
    public void mo19544p() {
        super.mo19544p();
        this.f21468m = false;
        BNRouteGuider.getInstance().setNaviMode(((C4366c) this.f22320i).m19474k());
        BNRoutePlaner.getInstance().m20341a(1, m19626w());
        m19624a(true, (BNMapObserver) null);
        throw null;
    }

    /* JADX INFO: renamed from: v */
    public void m19625v() {
        NavMapModeManager.getInstance().cacheMapMode();
    }

    /* JADX INFO: renamed from: w */
    public int m19626w() {
        int iM19478o = ((C4366c) this.f22320i).m19478o();
        int i10 = 2;
        if (iM19478o != 2) {
            i10 = 3;
            if (iM19478o != 3) {
                i10 = 1;
                if (((C4366c) this.f22320i).m19477n() == 1) {
                    return 4;
                }
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: x */
    public void m19627x() {
        NavMapModeManager.getInstance().reset();
    }

    /* JADX INFO: renamed from: y */
    public void m19628y() {
        NavMapModeManager.getInstance().restoreMapMode();
    }

    /* JADX INFO: renamed from: a */
    public void m19624a(boolean z10, BNMapObserver bNMapObserver) {
        NavMapModeManager.getInstance();
        this.f21398l.m19456p();
        throw null;
    }
}
