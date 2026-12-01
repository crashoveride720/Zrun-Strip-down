package com.baidu.navisdk.b4nav.func.calcroute;

import android.os.Bundle;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.b4nav.C4365b;
import com.baidu.navisdk.b4nav.C4366c;
import com.baidu.navisdk.b4nav.framework.func.CoreFunc;
import com.baidu.navisdk.b4nav.func.calcroute.listener.C4381c;
import com.baidu.navisdk.b4nav.func.calcroute.listener.HandlerC4380b;
import com.baidu.navisdk.b4nav.func.calcroute.listener.InterfaceC4379a;
import com.baidu.navisdk.b4nav.utils.C4457a;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4761i;
import com.baidu.navisdk.model.datastruct.C4884d;
import com.baidu.navisdk.module.offlinedownload.InterfaceC5197a;
import com.baidu.navisdk.module.routeresultbase.logic.calcroute.msgreceiver.C5286a;
import com.baidu.navisdk.p169vi.C7439b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class CalcRouteFunc<R> extends CoreFunc<R> {

    /* JADX INFO: renamed from: m */
    private C4381c f21412m;

    /* JADX INFO: renamed from: n */
    private HandlerC4380b f21413n;

    /* JADX INFO: renamed from: o */
    private C5286a f21414o;

    /* JADX INFO: renamed from: p */
    private C4751a.a f21415p;

    /* JADX INFO: renamed from: q */
    private InterfaceC4379a f21416q;

    /* JADX INFO: renamed from: r */
    private final InterfaceC5197a f21417r;

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.calcroute.CalcRouteFunc$a */
    public class C4377a implements C4751a.a {
        public C4377a() {
        }

        @Override // com.baidu.navisdk.framework.message.C4751a.a
        public void onEvent(Object obj) {
            if (obj instanceof C4761i) {
                C4761i c4761i = (C4761i) obj;
                if ((c4761i.m21410a() == 3030 || c4761i.m21410a() == 3060) && CalcRouteFunc.this.f21416q != null) {
                    CalcRouteFunc.this.f21416q.m19522a(c4761i.m21410a(), c4761i.m21411b(), c4761i.m21412c(), c4761i.m21413d());
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.calcroute.CalcRouteFunc$b */
    public class C4378b extends AbstractRunnableC7425b {
        public C4378b(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C4666b.m20997a(((C4366c) ((Func) CalcRouteFunc.this).f22320i).m19478o(), ((C4366c) ((Func) CalcRouteFunc.this).f22320i).m19477n(), "location_auto");
        }
    }

    /* JADX INFO: renamed from: A */
    private void m19507A() {
        if (this.f21415p != null) {
            return;
        }
        this.f21415p = new C4377a();
    }

    /* JADX INFO: renamed from: B */
    private void m19508B() {
        if (this.f21414o != null) {
            return;
        }
        this.f21414o = new C5286a(((C4366c) this.f22320i).mo20781e(), this.f21417r);
    }

    @Override // com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        int iM19143f = c4323a.m19143f();
        if (iM19143f == 0) {
            C4330h.m19157a();
            m19518x();
            throw null;
        }
        if (iM19143f == 1) {
            C4330h.m19157a();
            m19519y();
            throw null;
        }
        if (iM19143f != 2) {
            return null;
        }
        Object objM19127a = c4323a.m19127a("paramA");
        if (objM19127a instanceof C4884d) {
            return C4330h.m19157a().m19164b("resultA", Boolean.valueOf(m19514b((C4884d) objM19127a)));
        }
        if (objM19127a != null && !(objM19127a instanceof Integer)) {
            return null;
        }
        C4330h.m19157a();
        m19515c(objM19127a != null ? ((Integer) objM19127a).intValue() : 4);
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public boolean m19514b(C4884d c4884d) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(this.f22318g, "searchRoute --> param = " + c4884d);
            LogUtil.printCallStack();
        }
        boolean z10 = false;
        if (m19513a(c4884d)) {
            return false;
        }
        if (!C4457a.m19735a(((C4366c) this.f22320i).mo20781e())) {
            C7424a.m39137c(new C4378b("callLocatePermission"));
        }
        if (EnumC7268i.B4NAV.m38114b()) {
            ((C4366c) this.f22320i).mo19473b(this.f22318g, "searchRoute");
        }
        Bundle bundleM22224e = c4884d.m22224e();
        C4365b c4365b = this.f21398l;
        if (bundleM22224e != null && bundleM22224e.containsKey("dest_info")) {
            z10 = true;
        }
        c4365b.m19438a(z10);
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public boolean m19515c(int i10) {
        ((C4366c) this.f22320i).m19463r();
        throw null;
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m19517w();
        m19516v();
        m19508B();
        m19507A();
    }

    @Override // com.baidu.navisdk.b4nav.framework.func.CoreFunc, com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        this.f21412m = null;
        this.f21413n = null;
        this.f21416q = null;
        this.f21415p = null;
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: h */
    public void mo19428h() {
        super.mo19428h();
        C4381c c4381c = this.f21412m;
        if (c4381c != null) {
            c4381c.m19531a(this.f21416q);
        }
        HandlerC4380b handlerC4380b = this.f21413n;
        if (handlerC4380b != null) {
            handlerC4380b.m19524a(this.f21416q);
        }
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: i */
    public void mo19429i() {
        super.mo19429i();
        C4381c c4381c = this.f21412m;
        if (c4381c != null) {
            c4381c.m19531a((InterfaceC4379a) null);
        }
        HandlerC4380b handlerC4380b = this.f21413n;
        if (handlerC4380b != null) {
            handlerC4380b.m19524a(null);
        }
        C5286a c5286a = this.f21414o;
        if (c5286a != null) {
            c5286a.setJumpToDownloadListener(null);
        }
        BNRoutePlaner.getInstance().m20490b(this.f21412m);
        C7439b.m39159b(this.f21413n);
        BNRoutePlaner.getInstance().deleteObserver(this.f21414o);
        C4751a.m21395a().m21399a(this.f21415p);
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "CalcRouteFunc";
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc
    /* JADX INFO: renamed from: o */
    public void mo19502o() {
        super.mo19502o();
        BNRoutePlaner.getInstance().m20480a(this.f21412m);
        C7439b.m39156a(this.f21413n);
        BNRoutePlaner.getInstance().setObserver(this.f21414o);
        C4751a.m21395a().m21400a(this.f21415p, C4761i.class, new Class[0]);
    }

    /* JADX INFO: renamed from: v */
    public void m19516v() {
        if (this.f21413n != null) {
            return;
        }
        this.f21413n = new HandlerC4380b();
    }

    /* JADX INFO: renamed from: w */
    public void m19517w() {
        if (this.f21412m != null) {
            return;
        }
        this.f21412m = new C4381c(this.f21398l);
    }

    /* JADX INFO: renamed from: x */
    public boolean m19518x() {
        ((C4366c) this.f22320i).m19463r();
        throw null;
    }

    /* JADX INFO: renamed from: y */
    public boolean m19519y() {
        ((C4366c) this.f22320i).m19463r();
        throw null;
    }

    /* JADX INFO: renamed from: z */
    public void m19520z() {
        this.f21416q = null;
    }

    /* JADX INFO: renamed from: a */
    public void m19512a(InterfaceC4379a interfaceC4379a) {
        this.f21416q = interfaceC4379a;
    }

    /* JADX INFO: renamed from: a */
    public boolean m19513a(C4884d c4884d) {
        return false;
    }
}
