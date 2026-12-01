package com.baidu.navisdk.b4nav.func.exttab;

import com.android.mltcode.paycertification.utils.Constant;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.b4nav.framework.func.CoreFunc;
import com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a;
import com.baidu.navisdk.framework.func.Func;

/* JADX INFO: loaded from: classes2.dex */
public class RouteExtTabFunc extends CoreFunc<Object> {

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.exttab.RouteExtTabFunc$a */
    public class C4382a extends AbstractC4454a {
        public C4382a() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) RouteExtTabFunc.this).f22318g;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.exttab.RouteExtTabFunc$b */
    public class C4383b extends AbstractC4454a {
        public C4383b() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) RouteExtTabFunc.this).f22318g;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.exttab.RouteExtTabFunc$c */
    public class C4384c extends AbstractC4454a {
        public C4384c() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) RouteExtTabFunc.this).f22318g;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.exttab.RouteExtTabFunc$d */
    public class C4385d extends AbstractC4454a {
        public C4385d() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) RouteExtTabFunc.this).f22318g;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.exttab.RouteExtTabFunc$e */
    public class C4386e extends AbstractC4454a {
        public C4386e() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) RouteExtTabFunc.this).f22318g;
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        if (c4323a.m19143f() != 1) {
            return super.mo19154a(c4323a);
        }
        m19537c(c4323a.m19135c("paramA"));
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public void m19537c(int i10) {
        this.f21398l.m19449i();
        throw null;
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m19480a(1000, new C4382a());
        m19480a(1002, new C4383b());
        m19480a(1001, new C4384c());
        m19480a(1003, new C4385d());
        m19480a(Constant.RESULT_CODE_4007, new C4386e());
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RouteExtTab";
    }
}
