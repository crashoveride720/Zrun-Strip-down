package com.baidu.navisdk.b4nav.func.resolver;

import com.android.mltcode.paycertification.utils.Constant;
import com.baidu.navisdk.b4nav.framework.func.CoreFunc;
import com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a;
import com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4455b;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DataResolverFunc<R> extends CoreFunc<R> {

    /* JADX INFO: renamed from: m */
    private AbstractRunnableC7425b f21498m;

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.resolver.DataResolverFunc$c */
    public class C4428c extends AbstractC4454a {
        public C4428c() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.resolver.DataResolverFunc$d */
    public class C4429d extends AbstractC4454a {
        public C4429d() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) DataResolverFunc.this).f22318g;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.resolver.DataResolverFunc$e */
    public class C4430e extends AbstractC4454a {
        public C4430e() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) DataResolverFunc.this).f22318g;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.resolver.DataResolverFunc$f */
    public class C4431f extends AbstractC4454a {
        public C4431f() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) DataResolverFunc.this).f22318g;
        }
    }

    /* JADX INFO: renamed from: w */
    private void m19670w() {
        AbstractRunnableC7425b abstractRunnableC7425b = this.f21498m;
        if (abstractRunnableC7425b != null) {
            C7424a.m39130a(abstractRunnableC7425b);
        }
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m19671v();
    }

    @Override // com.baidu.navisdk.b4nav.framework.func.CoreFunc, com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        m19670w();
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "DataResolverFunc";
    }

    /* JADX INFO: renamed from: v */
    public void m19671v() {
        m19480a(1000, new C4432g());
        m19480a(1002, new C4433h());
        m19480a(4001, new C4434i());
        m19481a(4001, new C4435j());
        m19480a(4003, new C4436k());
        m19480a(Constant.RESULT_CODE_4007, new C4437l());
        m19481a(Constant.RESULT_CODE_4007, new C4438m());
        m19480a(1003, new C4439n());
        m19480a(4002, new C4440o());
        m19480a(4012, new C4426a());
        m19480a(4017, new C4427b());
        m19480a(4014, new C4428c());
        m19480a(1052, new C4429d());
        m19480a(1053, new C4430e());
        m19480a(1054, new C4431f());
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.resolver.DataResolverFunc$a */
    public class C4426a extends AbstractC4454a {
        public C4426a() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) DataResolverFunc.this).f22318g;
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public int mo19490a(int i10) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.resolver.DataResolverFunc$b */
    public class C4427b extends AbstractC4454a {
        public C4427b() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) DataResolverFunc.this).f22318g;
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public int mo19490a(int i10) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.resolver.DataResolverFunc$g */
    public class C4432g extends AbstractC4454a {
        public C4432g() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) DataResolverFunc.this).f22318g;
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public int mo19490a(int i10) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.resolver.DataResolverFunc$h */
    public class C4433h extends AbstractC4454a {
        public C4433h() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) DataResolverFunc.this).f22318g;
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public int mo19490a(int i10) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.resolver.DataResolverFunc$i */
    public class C4434i extends AbstractC4454a {
        public C4434i() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) DataResolverFunc.this).f22318g;
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public int mo19490a(int i10) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.resolver.DataResolverFunc$j */
    public class C4435j extends AbstractC4455b {
        public C4435j() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4455b
        /* JADX INFO: renamed from: a */
        public String mo19546a() {
            return ((Func) DataResolverFunc.this).f22318g;
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4455b
        /* JADX INFO: renamed from: a */
        public int mo19545a(int i10) {
            return Integer.MAX_VALUE;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.resolver.DataResolverFunc$k */
    public class C4436k extends AbstractC4454a {
        public C4436k() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) DataResolverFunc.this).f22318g;
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public int mo19490a(int i10) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.resolver.DataResolverFunc$l */
    public class C4437l extends AbstractC4454a {
        public C4437l() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) DataResolverFunc.this).f22318g;
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public int mo19490a(int i10) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.resolver.DataResolverFunc$m */
    public class C4438m extends AbstractC4455b {
        public C4438m() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4455b
        /* JADX INFO: renamed from: a */
        public String mo19546a() {
            return ((Func) DataResolverFunc.this).f22318g;
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4455b
        /* JADX INFO: renamed from: a */
        public int mo19545a(int i10) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.resolver.DataResolverFunc$n */
    public class C4439n extends AbstractC4454a {
        public C4439n() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) DataResolverFunc.this).f22318g;
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public int mo19490a(int i10) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.resolver.DataResolverFunc$o */
    public class C4440o extends AbstractC4454a {
        public C4440o() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) DataResolverFunc.this).f22318g;
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public int mo19490a(int i10) {
            return 0;
        }
    }
}
