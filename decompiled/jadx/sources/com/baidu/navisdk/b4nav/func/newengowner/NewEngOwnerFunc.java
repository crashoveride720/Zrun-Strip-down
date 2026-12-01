package com.baidu.navisdk.b4nav.func.newengowner;

import com.baidu.navisdk.b4nav.framework.func.CoreFunc;
import com.baidu.navisdk.b4nav.framework.repository.C4370a;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4766n;
import com.baidu.navisdk.framework.message.bean.C4767o;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;

/* JADX INFO: loaded from: classes2.dex */
public class NewEngOwnerFunc extends CoreFunc<C4370a> {

    /* JADX INFO: renamed from: m */
    private final C4751a.a f21481m;

    /* JADX INFO: renamed from: n */
    private final AbstractRunnableC7425b f21482n;

    /* JADX INFO: renamed from: v */
    private void m19643v() {
        C7424a.m39131a(this.f21482n, 10002);
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: h */
    public void mo19428h() {
        super.mo19428h();
        C4751a.m21395a().m21405b(this.f21481m, C4766n.class, C4767o.class);
        m19643v();
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: i */
    public void mo19429i() {
        super.mo19429i();
        C4751a.m21395a().m21399a(this.f21481m);
        C7424a.m39130a(this.f21482n);
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "NewEngOwnerFunc";
    }
}
