package com.baidu.navisdk.b4nav.service.rpmsg;

import androidx.lifecycle.AbstractC1035j;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.b4nav.C4365b;
import com.baidu.navisdk.b4nav.C4366c;
import com.baidu.navisdk.b4nav.framework.service.CoreService;
import com.baidu.navisdk.b4nav.func.calcroute.CalcRouteFunc;
import com.baidu.navisdk.b4nav.func.calcroute.listener.InterfaceC4379a;
import com.baidu.navisdk.b4nav.utils.C4457a;
import com.baidu.navisdk.model.C4869c;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;

/* JADX INFO: loaded from: classes2.dex */
public class RpMsgService extends CoreService {

    /* JADX INFO: renamed from: l */
    private C4365b f21527l;

    /* JADX INFO: renamed from: m */
    private final C4869c<Integer, AbstractC4454a> f21528m;

    /* JADX INFO: renamed from: n */
    private final C4869c<Integer, AbstractC4456c> f21529n;

    /* JADX INFO: renamed from: o */
    private final C4869c<Integer, AbstractC4455b> f21530o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC4379a f21531p;

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.service.rpmsg.RpMsgService$a */
    public class C4453a extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f21532a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f21533b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f21534c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Object f21535d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4453a(String str, int i10, int i11, int i12, Object obj) {
            super(str);
            this.f21532a = i10;
            this.f21533b = i11;
            this.f21534c = i12;
            this.f21535d = obj;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            RpMsgService.this.m19725a(this.f21532a, this.f21533b, this.f21534c, this.f21535d);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m19717b(C4323a c4323a) {
        if (c4323a == null) {
            return;
        }
        C7424a.m39131a((AbstractRunnableC7425b) new C4453a("RpMsgSupport::handleRpMsg", c4323a.m19135c("paramA"), c4323a.m19135c("paramB"), c4323a.m19135c("paramC"), c4323a.m19127a("paramD")), 10002);
    }

    /* JADX INFO: renamed from: c */
    private void m19719c(C4323a c4323a) {
        if (c4323a == null) {
            return;
        }
        int iM19135c = c4323a.m19135c("paramA");
        AbstractC4455b abstractC4455b = (AbstractC4455b) c4323a.m19127a("paramB");
        if (abstractC4455b != null) {
            m19729a(iM19135c, abstractC4455b, abstractC4455b.mo19545a(iM19135c));
        }
    }

    /* JADX INFO: renamed from: f */
    private void m19722f(C4323a c4323a) {
        if (c4323a == null) {
            return;
        }
        int iM19135c = c4323a.m19135c("paramA");
        AbstractC4455b abstractC4455b = (AbstractC4455b) c4323a.m19127a("paramB");
        if (abstractC4455b != null) {
            m19728a(iM19135c, abstractC4455b);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m19723g(C4323a c4323a) {
        if (c4323a == null) {
            return;
        }
        int iM19135c = c4323a.m19135c("paramA");
        AbstractC4456c abstractC4456c = (AbstractC4456c) c4323a.m19127a("paramB");
        if (abstractC4456c != null) {
            m19730a(iM19135c, abstractC4456c);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m19724h(C4323a c4323a) {
        if (c4323a == null) {
            return;
        }
        int iM19135c = c4323a.m19135c("paramA");
        AbstractC4454a abstractC4454a = (AbstractC4454a) c4323a.m19127a("paramB");
        if (abstractC4454a != null) {
            m19726a(iM19135c, abstractC4454a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m19725a(int i10, int i11, int i12, Object obj) {
        EnumC7268i enumC7268i = EnumC7268i.B4NAV;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("RpMsgSupport", "handleRpMessage --> what = " + i10 + ", arg1 = " + i11 + ", arg2 = " + i12 + ", obj = " + obj);
        }
        if (getLifecycle().mo5294b().m5305b(AbstractC1035j.b.STARTED)) {
            String strM19734a = C4457a.m19734a(i10);
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("RpMsgSupport", "RpMsgSupport::handleRpMessage --> " + strM19734a);
            }
            if (enumC7268i.m38114b()) {
                ((C4366c) this.f22320i).mo19473b("RpMsgSupport", "handleRpMessage", strM19734a);
            }
            try {
                m19718b(strM19734a, i10, i11, i12, obj);
                throw null;
            } catch (Exception e10) {
                if (EnumC7268i.B4NAV.m38117c()) {
                    EnumC7268i.B4NAV.m38108a("RpMsgSupport handle " + strM19734a + " message exception!", e10);
                }
                if (EnumC7268i.B4NAV.m38114b()) {
                    ((C4366c) this.f22320i).mo19471a("RpMsgSupport", "handleRpMessage", strM19734a);
                }
            }
        }
    }

    @Override // com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        this.f21527l = ((C4366c) this.f22320i).m19462q();
        ((C4366c) this.f22320i).m20779a("RpMsgService", this);
        CalcRouteFunc calcRouteFunc = (CalcRouteFunc) m21978c("CalcRouteFunc");
        if (calcRouteFunc != null) {
            calcRouteFunc.m19512a(this.f21531p);
        }
    }

    @Override // com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        CalcRouteFunc calcRouteFunc = (CalcRouteFunc) m21978c("CalcRouteFunc");
        if (calcRouteFunc != null) {
            calcRouteFunc.m19520z();
        }
        ((C4366c) this.f22320i).m20780c("RpMsgService");
        this.f21528m.m22029a();
        throw null;
    }

    @Override // com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: i */
    public void mo19429i() {
        C4365b c4365b = this.f21527l;
        if (c4365b == null) {
            return;
        }
        c4365b.m19449i();
        throw null;
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RpMsgService";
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
    }

    /* JADX INFO: renamed from: e */
    private void m19721e(C4323a c4323a) {
        if (c4323a == null) {
            return;
        }
        int iM19135c = c4323a.m19135c("paramA");
        AbstractC4454a abstractC4454a = (AbstractC4454a) c4323a.m19127a("paramB");
        if (abstractC4454a != null) {
            m19727a(iM19135c, abstractC4454a, abstractC4454a.mo19490a(iM19135c));
        }
    }

    /* JADX INFO: renamed from: d */
    private void m19720d(C4323a c4323a) {
        if (c4323a == null) {
            return;
        }
        int iM19135c = c4323a.m19135c("paramA");
        AbstractC4456c abstractC4456c = (AbstractC4456c) c4323a.m19127a("paramB");
        if (abstractC4456c != null) {
            m19731a(iM19135c, abstractC4456c, abstractC4456c.m19733a(iM19135c));
        }
    }

    /* JADX INFO: renamed from: b */
    private void m19718b(String str, int i10, int i11, int i12, Object obj) {
        m19732a(str, i10, i11, i12, obj);
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m19732a(String str, int i10, int i11, int i12, Object obj) {
        this.f21529n.m22028a(Integer.valueOf(i10));
        throw null;
    }

    @Override // com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        switch (c4323a.m19143f()) {
            case 1:
                m19721e(c4323a);
                break;
            case 2:
                m19724h(c4323a);
                break;
            case 3:
                m19720d(c4323a);
                break;
            case 4:
                m19723g(c4323a);
                break;
            case 5:
                m19719c(c4323a);
                break;
            case 6:
                m19722f(c4323a);
                break;
            case 7:
                m19717b(c4323a);
                break;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m19727a(int i10, AbstractC4454a abstractC4454a, int i11) {
        if (abstractC4454a == null) {
            return;
        }
        this.f21528m.m22031a(Integer.valueOf(i10), abstractC4454a, i11);
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public void m19726a(int i10, AbstractC4454a abstractC4454a) {
        if (abstractC4454a == null) {
            return;
        }
        this.f21528m.m22030a(Integer.valueOf(i10), abstractC4454a);
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public void m19731a(int i10, AbstractC4456c abstractC4456c, int i11) {
        if (abstractC4456c == null) {
            return;
        }
        this.f21529n.m22031a(Integer.valueOf(i10), abstractC4456c, i11);
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public void m19730a(int i10, AbstractC4456c abstractC4456c) {
        if (abstractC4456c == null) {
            return;
        }
        this.f21529n.m22030a(Integer.valueOf(i10), abstractC4456c);
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public void m19729a(int i10, AbstractC4455b abstractC4455b, int i11) {
        if (abstractC4455b == null) {
            return;
        }
        this.f21530o.m22031a(Integer.valueOf(i10), abstractC4455b, i11);
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public void m19728a(int i10, AbstractC4455b abstractC4455b) {
        if (abstractC4455b == null) {
            return;
        }
        this.f21530o.m22030a(Integer.valueOf(i10), abstractC4455b);
        throw null;
    }
}
