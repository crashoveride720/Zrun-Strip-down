package com.baidu.navisdk.b4nav.func.bindroute;

import androidx.lifecycle.AbstractC1063x;
import com.baidu.navisdk.b4nav.framework.func.CoreFunc;
import com.baidu.navisdk.b4nav.func.bindroute.C4376a;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.framework.data.C4669b;
import com.baidu.navisdk.module.init.C5098a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import p483n.InterfaceC16370a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BindRouteFunc<R extends C4376a> extends CoreFunc<R> {

    /* JADX INFO: renamed from: m */
    private final AbstractRunnableC7425b f21409m;

    /* JADX INFO: renamed from: n */
    private final AbstractRunnableC7425b f21410n;

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.bindroute.BindRouteFunc$a */
    public class C4375a implements InterfaceC16370a<C4669b, Boolean> {
        public C4375a(BindRouteFunc bindRouteFunc) {
        }

        @Override // p483n.InterfaceC16370a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(C4669b c4669b) {
            return Boolean.valueOf(c4669b != null && ((Boolean) c4669b.m21124a(Boolean.FALSE)).booleanValue());
        }
    }

    /* JADX INFO: renamed from: d */
    private void m19496d(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.B4NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "stopBindRoute --> immediately = " + z10);
            enumC7268i.m38125f("stopBindRoute");
        }
        C7424a.m39130a(this.f21410n);
        C7424a.m39130a(this.f21409m);
        if (z10) {
            m19498w();
        } else {
            C7424a.m39131a(this.f21410n, 10002);
        }
    }

    /* JADX INFO: renamed from: v */
    private void m19497v() {
        m19499a("is_page_started", ((C4376a) this.f21397k).m19485a("is_page_started"), new C4375a(this));
        this.f21398l.m19439b();
        throw null;
    }

    /* JADX INFO: renamed from: w */
    private synchronized void m19498w() {
        try {
            EnumC7268i enumC7268i = EnumC7268i.B4NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "stopBindRouteInner --> isStartDriving : " + ((C4376a) this.f21397k).m19506c());
            }
            if (!((C4376a) this.f21397k).m19506c()) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(this.f22318g, "stopBindRouteInner --> is not in driving mode!!!");
                }
                return;
            }
            ((C4376a) this.f21397k).m19504a(false);
            if (!C5098a.m23421a() && enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "stopBindRouteInner --> 引擎没有初始化！");
            }
            if (BNRoutePlaner.getInstance().m20334D()) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(this.f22318g, "stopBindRouteInner --> 成功 ");
                }
            } else {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(this.f22318g, "stopBindRouteInner --> 失败 ");
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public <I> void m19499a(String str, AbstractC1063x<I> abstractC1063x, InterfaceC16370a<I, Boolean> interfaceC16370a) {
        EnumC7268i enumC7268i = EnumC7268i.B4NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "addOption --> tag = " + str + ", source = " + abstractC1063x + ", func = " + interfaceC16370a);
        }
        ((C4376a) this.f21397k).m19505b().m21385a(str, abstractC1063x, interfaceC16370a);
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc
    /* JADX INFO: renamed from: c */
    public void mo19500c(boolean z10) {
        super.mo19500c(z10);
        m19496d(true);
        ((C4376a) this.f21397k).m19487b("is_page_started", Boolean.FALSE);
    }

    @Override // com.baidu.navisdk.b4nav.framework.func.CoreFunc, com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        ((C4376a) this.f21397k).m19505b().m21389b();
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: f */
    public void mo19494f() {
        super.mo19494f();
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: g */
    public void mo19495g() {
        super.mo19495g();
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: i */
    public void mo19429i() {
        super.mo19429i();
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "BindRouteFunc";
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc
    /* JADX INFO: renamed from: n */
    public void mo19501n() {
        super.mo19501n();
        ((C4376a) this.f21397k).m19487b("is_page_started", Boolean.TRUE);
        ((C4376a) this.f21397k).m19487b("jump_to_other_page", Boolean.FALSE);
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc
    /* JADX INFO: renamed from: o */
    public void mo19502o() {
        super.mo19502o();
        BNRoutePlaner.getInstance().m20334D();
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m19497v();
        throw null;
    }
}
