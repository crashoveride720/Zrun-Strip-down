package com.baidu.navisdk.b4nav.func.necs;

import com.baidu.navisdk.b4nav.framework.func.CoreFunc;
import com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a;
import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.model.datastruct.chargestation.C4879c;
import com.baidu.navisdk.module.init.C5098a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;

/* JADX INFO: loaded from: classes2.dex */
public class NeCsFunc extends CoreFunc<C4418a> {

    /* JADX INFO: renamed from: m */
    private final BNDynamicOverlay f21471m;

    /* JADX INFO: renamed from: n */
    private final AbstractRunnableC7425b f21472n;

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.necs.NeCsFunc$a */
    public class C4410a extends AbstractC4454a {
        public C4410a() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) NeCsFunc.this).f22318g;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.necs.NeCsFunc$b */
    public class C4411b extends AbstractC4454a {
        public C4411b() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) NeCsFunc.this).f22318g;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.necs.NeCsFunc$c */
    public class C4412c extends AbstractC4454a {
        public C4412c() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) NeCsFunc.this).f22318g;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.necs.NeCsFunc$d */
    public class C4413d extends AbstractC4454a {
        public C4413d() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) NeCsFunc.this).f22318g;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.necs.NeCsFunc$e */
    public class C4414e extends AbstractC4454a {
        public C4414e() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) NeCsFunc.this).f22318g;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.necs.NeCsFunc$f */
    public class C4415f extends AbstractC4454a {
        public C4415f() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) NeCsFunc.this).f22318g;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.necs.NeCsFunc$g */
    public class C4416g extends AbstractC4454a {
        public C4416g() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) NeCsFunc.this).f22318g;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.necs.NeCsFunc$h */
    public class C4417h extends AbstractC4454a {
        public C4417h() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) NeCsFunc.this).f22318g;
        }
    }

    /* JADX INFO: renamed from: y */
    private void m19637y() {
        ((C4418a) this.f21397k).m19642a((C4879c) null);
        this.f21471m.clear(BNDynamicOverlay.Key.NE_CHARGING_STATION);
        this.f21471m.cancelFocusAll(BNDynamicOverlay.Key.NE_CHARGING_STATION);
        this.f21471m.cancelZoom(BNDynamicOverlay.Key.NE_CHARGING_STATION);
        this.f21471m.hideAllBySid(BNDynamicOverlay.Key.NE_CHARGING_STATION);
    }

    /* JADX INFO: renamed from: z */
    private void m19638z() {
        m19637y();
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc
    /* JADX INFO: renamed from: c */
    public void mo19500c(boolean z10) {
        super.mo19500c(z10);
        if (C5098a.m23421a()) {
            m19641x();
            m19639v();
            m19640w();
        }
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m19480a(1000, new C4410a());
        m19480a(1002, new C4411b());
        m19480a(1003, new C4412c());
        m19480a(4002, new C4413d());
        m19480a(4012, new C4414e());
        m19480a(1014, new C4415f());
        m19480a(4001, new C4416g());
        m19480a(4020, new C4417h());
    }

    @Override // com.baidu.navisdk.b4nav.framework.func.CoreFunc, com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        if (C5098a.m23421a()) {
            m19641x();
            m19639v();
            m19640w();
            C7424a.m39130a(this.f21472n);
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "NeCsFunc";
    }

    /* JADX INFO: renamed from: v */
    public void m19639v() {
        this.f21471m.clear(BNDynamicOverlay.Key.NE_LIGHT_CIRCLE);
        this.f21471m.hideAllBySid(BNDynamicOverlay.Key.NE_LIGHT_CIRCLE);
    }

    /* JADX INFO: renamed from: w */
    public void m19640w() {
        this.f21471m.clear(BNDynamicOverlay.Key.NE_CHARGE_DRAW_LINE);
        this.f21471m.hideAllBySid(BNDynamicOverlay.Key.NE_CHARGE_DRAW_LINE);
    }

    /* JADX INFO: renamed from: x */
    public void m19641x() {
        if (EnumC7268i.ROUTE_RESULT.m38120d()) {
            this.f21398l.m19443d();
            throw null;
        }
        m19638z();
    }
}
