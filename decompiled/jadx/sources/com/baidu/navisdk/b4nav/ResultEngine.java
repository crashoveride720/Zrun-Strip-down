package com.baidu.navisdk.b4nav;

import android.os.SystemClock;
import com.baidu.entity.p068pb.Cars;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.b4nav.framework.B4NavEngine;
import com.baidu.navisdk.b4nav.service.load.LoadDataService;
import com.baidu.navisdk.pbprocess.C5408a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.C7409u;
import com.baidu.navisdk.util.statistic.userop.C7411b;

/* JADX INFO: loaded from: classes2.dex */
public final class ResultEngine extends B4NavEngine<C4366c> {

    /* JADX INFO: renamed from: r */
    private C7409u f21386r;

    /* JADX INFO: renamed from: s */
    private final C4365b f21387s;

    /* JADX INFO: renamed from: w */
    private final void m19423w() {
        this.f21387s.m19452l();
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m19424a(int i10, boolean z10) {
        Cars.Content content;
        EnumC7268i enumC7268i = EnumC7268i.B4NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "changeToRoutInner --> routeIndex = " + i10 + ", isAuto" + z10);
        }
        Cars carsM25975a = C5408a.m25975a();
        if (enumC7268i.m38120d()) {
            String str = this.f22318g;
            StringBuilder sb2 = new StringBuilder("changeRoute --> routeCount = ");
            sb2.append((carsM25975a == null || (content = carsM25975a.getContent()) == null) ? null : Integer.valueOf(content.getRoutesCount()));
            enumC7268i.m38122e(str, sb2.toString());
        }
        if (carsM25975a == null || !carsM25975a.hasContent() || carsM25975a.getContent().getRoutesCount() <= i10) {
            return false;
        }
        this.f21387s.m19456p();
        throw null;
    }

    @Override // com.baidu.navisdk.logicframe.LogicFrame
    /* JADX INFO: renamed from: b */
    public void mo19425b(boolean z10) {
        super.mo19425b(z10);
        if (z10) {
            this.f21387s.m19444d(true);
            throw null;
        }
    }

    @Override // com.baidu.navisdk.logicframe.LogicFrame, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        if (!C7411b.m39083r().m39093e("2.1")) {
            C7411b.m39083r().m39087a("2.1", "", null, null);
        }
        C7409u c7409uM39052u = C7409u.m39052u();
        this.f21386r = c7409uM39052u;
        if (c7409uM39052u == null) {
            return;
        }
        c7409uM39052u.f35546z = SystemClock.elapsedRealtime();
    }

    @Override // com.baidu.navisdk.logicframe.LogicFrame, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        m19423w();
        throw null;
    }

    @Override // com.baidu.navisdk.logicframe.LogicFrame, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: h */
    public void mo19428h() {
        super.mo19428h();
        this.f21387s.m19440b(false);
        throw null;
    }

    @Override // com.baidu.navisdk.logicframe.LogicFrame, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: i */
    public void mo19429i() {
        super.mo19429i();
        this.f21387s.m19451k();
        throw null;
    }

    @Override // com.baidu.navisdk.logicframe.LogicFrame, com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "ResultEngine";
    }

    @Override // com.baidu.navisdk.b4nav.framework.B4NavEngine, com.baidu.navisdk.logicframe.LogicFrame
    /* JADX INFO: renamed from: p */
    public boolean mo19431p() {
        if (super.mo19431p()) {
            return true;
        }
        LoadDataService loadDataService = (LoadDataService) m21970d("LoadDataService");
        return loadDataService != null ? loadDataService.m19711u() : false;
    }

    @Override // com.baidu.navisdk.logicframe.LogicFrame
    /* JADX INFO: renamed from: q */
    public void mo19432q() {
        super.mo19432q();
        this.f21387s.m19451k();
        throw null;
    }

    @Override // com.baidu.navisdk.logicframe.LogicFrame
    /* JADX INFO: renamed from: r */
    public void mo19433r() {
        super.mo19433r();
        this.f21387s.m19445e();
        throw null;
    }

    @Override // com.baidu.navisdk.b4nav.framework.B4NavEngine
    /* JADX INFO: renamed from: v */
    public boolean mo19434v() {
        boolean zM38120d = EnumC7268i.COMMON.m38120d();
        C4365b c4365b = this.f21387s;
        if (zM38120d) {
            c4365b.m19455o();
            throw null;
        }
        c4365b.m19455o();
        throw null;
    }

    @Override // com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        if (c4323a.m19143f() != 1) {
            return null;
        }
        C4330h c4330hM19157a = C4330h.m19157a();
        Object objM19127a = c4323a.m19127a("routeIndex");
        objM19127a.getClass();
        int iIntValue = ((Number) objM19127a).intValue();
        Object objM19127a2 = c4323a.m19127a("isAuto");
        objM19127a2.getClass();
        return c4330hM19157a.m19159a(Boolean.valueOf(m19424a(iIntValue, ((Boolean) objM19127a2).booleanValue())));
    }
}
