package com.baidu.navisdk.b4nav.service.load;

import com.baidu.navisdk.b4nav.C4365b;
import com.baidu.navisdk.b4nav.C4366c;
import com.baidu.navisdk.b4nav.InterfaceC4364a;
import com.baidu.navisdk.b4nav.framework.service.CoreService;
import com.baidu.navisdk.b4nav.func.calcroute.CalcRouteFunc;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: loaded from: classes2.dex */
public class LoadDataService extends CoreService {

    /* JADX INFO: renamed from: l */
    protected C4365b f21525l;

    /* JADX INFO: renamed from: m */
    protected InterfaceC4364a f21526m;

    @Override // com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        this.f21525l = ((C4366c) this.f22320i).m19462q();
        this.f21526m = (InterfaceC4364a) ((C4366c) this.f22320i).mo20778a(InterfaceC4364a.class);
    }

    @Override // com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        this.f21525l = null;
        this.f21526m = null;
    }

    @Override // com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: f */
    public void mo19494f() {
    }

    @Override // com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: g */
    public void mo19495g() {
    }

    @Override // com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: h */
    public void mo19428h() {
        this.f21525l.m19445e();
        throw null;
    }

    @Override // com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: i */
    public void mo19429i() {
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "LoadDataService";
    }

    @Override // com.baidu.navisdk.logicframe.LogicService
    /* JADX INFO: renamed from: n */
    public void mo19708n() {
        m19710t();
    }

    @Override // com.baidu.navisdk.logicframe.LogicService
    /* JADX INFO: renamed from: o */
    public void mo19709o() {
        this.f21525l.m19448h();
        throw null;
    }

    /* JADX INFO: renamed from: t */
    public void m19710t() {
        C4365b c4365b = this.f21525l;
        if (c4365b != null) {
            c4365b.m19446f();
            throw null;
        }
        EnumC7268i enumC7268i = EnumC7268i.B4NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleRouteSearchType --> routeSearchType = 0");
        }
        C4365b c4365b2 = this.f21525l;
        if (c4365b2 == null) {
            m19712v();
        } else {
            c4365b2.m19447g();
            throw null;
        }
    }

    /* JADX INFO: renamed from: u */
    public boolean m19711u() {
        return false;
    }

    /* JADX INFO: renamed from: v */
    public void m19712v() {
    }

    /* JADX INFO: renamed from: w */
    public void m19713w() {
        C4365b c4365b = this.f21525l;
        if (c4365b != null) {
            c4365b.m19449i();
            throw null;
        }
        EnumC7268i enumC7268i = EnumC7268i.B4NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "notSearchRouteButParseSecondPb --> isLongDistance = false");
        }
    }

    /* JADX INFO: renamed from: x */
    public void m19714x() {
        if (this.f21525l == null || ((CalcRouteFunc) m21978c("CalcRouteFunc")) == null) {
            return;
        }
        this.f21525l.m19447g();
        throw null;
    }

    /* JADX INFO: renamed from: y */
    public void m19715y() {
        EnumC7268i enumC7268i = EnumC7268i.B4NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "searchRouteWithCars!!!");
        }
        C4365b c4365b = this.f21525l;
        if (c4365b != null) {
            c4365b.m19460t();
            throw null;
        }
        ((C4366c) this.f22320i).m19463r();
        throw null;
    }

    /* JADX INFO: renamed from: z */
    public void m19716z() {
        EnumC7268i enumC7268i = EnumC7268i.B4NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "searchRouteWithPb!!!");
        }
        C4365b c4365b = this.f21525l;
        if (c4365b != null) {
            c4365b.m19460t();
            throw null;
        }
        ((C4366c) this.f22320i).m19463r();
        throw null;
    }
}
