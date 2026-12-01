package com.baidu.navisdk.b4nav.func.autorefresh;

import com.baidu.navisdk.b4nav.framework.func.CoreFunc;
import com.baidu.navisdk.b4nav.framework.repository.C4370a;
import com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;

/* JADX INFO: loaded from: classes2.dex */
public class AutoRefreshFunc extends CoreFunc<C4370a> {

    /* JADX INFO: renamed from: m */
    private boolean f21403m;

    /* JADX INFO: renamed from: n */
    private final AbstractRunnableC7425b f21404n;

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.autorefresh.AutoRefreshFunc$a */
    public class C4374a extends AbstractC4454a {
        public C4374a() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) AutoRefreshFunc.this).f22318g;
        }
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m19480a(1002, new C4374a());
    }

    @Override // com.baidu.navisdk.b4nav.framework.func.CoreFunc, com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        this.f21403m = false;
        C7424a.m39130a(this.f21404n);
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: i */
    public void mo19429i() {
        super.mo19429i();
        C7424a.m39130a(this.f21404n);
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "AutoRefreshFunc";
    }
}
