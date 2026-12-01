package com.baidu.navisdk.b4nav.framework.func;

import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.b4nav.C4365b;
import com.baidu.navisdk.b4nav.C4366c;
import com.baidu.navisdk.b4nav.framework.repository.C4370a;
import com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a;
import com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4455b;
import com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4456c;
import com.baidu.navisdk.logicframe.LogicFunc;

/* JADX INFO: loaded from: classes2.dex */
public abstract class CoreFunc<R extends C4370a> extends LogicFunc<C4366c> {

    /* JADX INFO: renamed from: k */
    protected final R f21397k;

    /* JADX INFO: renamed from: l */
    protected final C4365b f21398l;

    /* JADX INFO: renamed from: a */
    public void m19480a(int i10, AbstractC4454a abstractC4454a) {
        m19484u().m19141e("RpMsgService").m19123a(1).m19124a(Integer.valueOf(i10)).m19131b(abstractC4454a).m19126a();
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        this.f21397k.mo19436a();
    }

    /* JADX INFO: renamed from: t */
    public R m19483t() {
        return this.f21397k;
    }

    /* JADX INFO: renamed from: u */
    public final C4323a m19484u() {
        return ((C4366c) this.f22320i).m20786j();
    }

    /* JADX INFO: renamed from: a */
    public void m19482a(int i10, AbstractC4456c abstractC4456c) {
        m19484u().m19141e("RpMsgService").m19123a(3).m19124a(Integer.valueOf(i10)).m19131b(abstractC4456c).m19126a();
    }

    /* JADX INFO: renamed from: a */
    public void m19481a(int i10, AbstractC4455b abstractC4455b) {
        m19484u().m19141e("RpMsgService").m19123a(5).m19124a(Integer.valueOf(i10)).m19131b(abstractC4455b).m19126a();
    }
}
