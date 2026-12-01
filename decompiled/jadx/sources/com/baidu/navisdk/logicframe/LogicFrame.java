package com.baidu.navisdk.logicframe;

import androidx.lifecycle.AbstractC1035j;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.func.BaseFunc;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.framework.interfaces.InterfaceC4676b;
import com.baidu.navisdk.framework.interfaces.InterfaceC4683d;
import com.baidu.navisdk.framework.interfaces.InterfaceC4689e0;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4772t;
import com.baidu.navisdk.logicframe.C4861b;
import com.baidu.navisdk.module.init.C5098a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes2.dex */
public class LogicFrame<C extends C4861b> extends Func<C> {

    /* JADX INFO: renamed from: j */
    private final C4860a<C> f22882j;

    /* JADX INFO: renamed from: k */
    private final C4860a<C> f22883k;

    /* JADX INFO: renamed from: l */
    private volatile boolean f22884l;

    /* JADX INFO: renamed from: m */
    private final ArrayList<InterfaceC4689e0> f22885m;

    /* JADX INFO: renamed from: n */
    private final ArrayList<InterfaceC4683d> f22886n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC4676b f22887o;

    /* JADX INFO: renamed from: p */
    private final AbstractRunnableC7425b f22888p;

    /* JADX INFO: renamed from: q */
    private final C4751a.a f22889q;

    /* JADX INFO: renamed from: com.baidu.navisdk.logicframe.LogicFrame$a */
    public static final class C4857a implements C4751a.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ LogicFrame<C> f22890a;

        public C4857a(LogicFrame<C> logicFrame) {
            this.f22890a = logicFrame;
        }

        @Override // com.baidu.navisdk.framework.message.C4751a.a
        public void onEvent(Object obj) {
            obj.getClass();
            this.f22890a.m21951a(obj);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.logicframe.LogicFrame$b */
    public static final class C4858b implements InterfaceC4676b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ LogicFrame<C> f22891a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C f22892b;

        public C4858b(LogicFrame<C> logicFrame, C c10) {
            this.f22891a = logicFrame;
            this.f22892b = c10;
        }

        @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4676b
        public void initFailed(int i10) {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) this.f22891a).f22318g, "engineInitFail!");
            }
            this.f22892b.mo19472b("导航正在初始化，请稍后重试！");
        }

        @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4676b
        public void initStart() {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) this.f22891a).f22318g, "engineInitStart!");
                this.f22892b.mo19470a("导航开始初始化！");
            }
        }

        @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4676b
        public void initSuccess(boolean z10) {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) this.f22891a).f22318g, "engineInitSuccess!");
                this.f22892b.mo19470a("导航初始化成功！");
            }
            if (!((BaseFunc) this.f22891a).f22315e || ((LogicFrame) this.f22891a).f22884l || this.f22891a.m21961u()) {
                return;
            }
            this.f22891a.m21944B();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.logicframe.LogicFrame$c */
    public static final class C4859c extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ LogicFrame<C> f22893a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4859c(LogicFrame<C> logicFrame, String str) {
            super(str);
            this.f22893a = logicFrame;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            if (!((BaseFunc) this.f22893a).f22315e || ((LogicFrame) this.f22893a).f22884l || this.f22893a.m21961u()) {
                return;
            }
            this.f22893a.m21944B();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogicFrame(C c10) {
        super(c10);
        c10.getClass();
        this.f22882j = new C4860a<>();
        this.f22883k = new C4860a<>();
        this.f22885m = new ArrayList<>();
        this.f22886n = new ArrayList<>();
        this.f22887o = new C4858b(this, c10);
        this.f22888p = new C4859c(this, "BNWorkerCenter-onReallyStart");
        this.f22889q = new C4857a(this);
    }

    /* JADX INFO: renamed from: A */
    private final void m21943A() {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38125f(this.f22318g + "::Lifecycle::onPostReallyStart");
        }
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g(this.f22318g, this.f22318g + "::Lifecycle: postReallyStart!");
        }
        if (enumC7268i.m38114b()) {
            mo21127b("Lifecycle", "onPostReallyStart");
        }
        mo19432q();
        m21964x();
        m21963w();
        if (enumC7268i.m38114b()) {
            m21129l().mo19471a(this.f22318g, "Lifecycle", "onPostReallyStart");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public final void m21944B() {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38125f(this.f22318g + "::Lifecycle::onPreReallyStart");
        }
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g(this.f22318g, this.f22318g + "::Lifecycle: preReallyStart!");
        }
        if (enumC7268i.m38114b()) {
            mo21127b("Lifecycle", "onPreReallyStart");
        }
        mo19433r();
        m21965y();
        if (enumC7268i.m38114b()) {
            m21129l().mo19471a(this.f22318g, "Lifecycle", "onPreReallyStart");
        }
        if (!this.f22315e || this.f22884l || m21962v()) {
            return;
        }
        m21945C();
    }

    /* JADX INFO: renamed from: C */
    private final void m21945C() {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38125f(this.f22318g + "::Lifecycle::onReallyStart");
        }
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g(this.f22318g, this.f22318g + "::Lifecycle: reallyStart!");
        }
        if (enumC7268i.m38114b()) {
            mo21127b("Lifecycle", "onReallyStart");
        }
        m21971s();
        m21966z();
        if (enumC7268i.m38114b()) {
            m21129l().mo19471a(this.f22318g, "Lifecycle", "onReallyStart");
        }
        if (!this.f22315e || this.f22884l || m21960t()) {
            return;
        }
        m21943A();
    }

    /* JADX INFO: renamed from: D */
    private final void m21946D() {
        C4751a.m21395a().m21400a(this.f22889q, C4772t.class, new Class[0]);
    }

    /* JADX INFO: renamed from: E */
    private final void m21947E() {
        if (C5098a.m23421a()) {
            C7424a.m39131a(this.f22888p, 10002);
        } else {
            mo19465a(this.f22887o);
        }
    }

    /* JADX INFO: renamed from: F */
    private final void m21948F() {
        C4751a.m21395a().m21399a(this.f22889q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m21951a(Object obj) {
        if (obj instanceof C4772t) {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "handleEvent::SwitchToOtherPageBean --> page = " + ((C4772t) obj).m21414b() + '}');
            }
            if (((C4772t) obj).m21414b() != this) {
                m21959f(true);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m21953c(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38125f(this.f22318g + "::Lifecycle::onEarlyStop");
        }
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g(this.f22318g, this.f22318g + "::Lifecycle: earlyStop!");
        }
        if (enumC7268i.m38114b()) {
            mo21127b("Lifecycle", "onEarlyStop");
        }
        C7424a.m39130a(this.f22888p);
        m21955d(z10);
        mo19425b(z10);
        m21958e(z10);
        if (enumC7268i.m38114b()) {
            m21129l().mo19471a(this.f22318g, "Lifecycle", "onEarlyStop");
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m21955d(boolean z10) {
        for (Map.Entry<String, Func<C>> entry : this.f22883k.m21987b().entrySet()) {
            if (entry.getValue() instanceof LogicService) {
                ((LogicService) entry.getValue()).m21977b(z10);
            }
        }
        for (Map.Entry<String, Func<C>> entry2 : this.f22882j.m21987b().entrySet()) {
            if (entry2.getValue() instanceof LogicFunc) {
                ((LogicFunc) entry2.getValue()).m21972b(z10);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m21959f(boolean z10) {
        if (this.f22884l) {
            return;
        }
        synchronized (this) {
            try {
                if (!this.f22884l) {
                    m21953c(z10);
                    this.f22884l = true;
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private final boolean m21960t() {
        boolean zMo19466n = mo19466n();
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g(this.f22318g, "interceptPostReallyStart --> isInterceptPostReallyStart = " + zMo19466n);
        }
        return zMo19466n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public final boolean m21961u() {
        boolean zMo19467o = mo19467o();
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g(this.f22318g, "interceptPreReallyStart --> isInterceptPreReallyStart = " + zMo19467o);
        }
        return zMo19467o;
    }

    /* JADX INFO: renamed from: v */
    private final boolean m21962v() {
        boolean zMo19431p = mo19431p();
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g(this.f22318g, "interceptReallyStart --> isInterceptReallyStart = " + zMo19431p);
        }
        return zMo19431p;
    }

    /* JADX INFO: renamed from: w */
    private final void m21963w() {
        ArrayList arrayList;
        synchronized (this.f22885m) {
            arrayList = new ArrayList(this.f22885m);
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC4689e0) it.next()).m21176a();
        }
    }

    /* JADX INFO: renamed from: x */
    private final void m21964x() {
        for (Map.Entry<String, Func<C>> entry : this.f22883k.m21987b().entrySet()) {
            if (entry.getValue() instanceof LogicService) {
                ((LogicService) entry.getValue()).m21981q();
            }
        }
        for (Map.Entry<String, Func<C>> entry2 : this.f22882j.m21987b().entrySet()) {
            if (entry2.getValue() instanceof LogicFunc) {
                ((LogicFunc) entry2.getValue()).m21973q();
            }
        }
    }

    /* JADX INFO: renamed from: y */
    private final void m21965y() {
        for (Map.Entry<String, Func<C>> entry : this.f22883k.m21987b().entrySet()) {
            if (entry.getValue() instanceof LogicService) {
                ((LogicService) entry.getValue()).m21982r();
            }
        }
        for (Map.Entry<String, Func<C>> entry2 : this.f22882j.m21987b().entrySet()) {
            if (entry2.getValue() instanceof LogicFunc) {
                ((LogicFunc) entry2.getValue()).m21974r();
            }
        }
    }

    /* JADX INFO: renamed from: z */
    private final void m21966z() {
        for (Map.Entry<String, Func<C>> entry : this.f22883k.m21987b().entrySet()) {
            if (entry.getValue() instanceof LogicService) {
                ((LogicService) entry.getValue()).m21983s();
            }
        }
        for (Map.Entry<String, Func<C>> entry2 : this.f22882j.m21987b().entrySet()) {
            if (entry2.getValue() instanceof LogicFunc) {
                ((LogicFunc) entry2.getValue()).m21975s();
            }
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.framework.func.BaseFunc
    public void create() {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38125f(this.f22318g + "::Lifecycle::onCreate");
        }
        super.create();
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        synchronized (this.f22885m) {
            this.f22885m.clear();
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
        synchronized (this.f22886n) {
            this.f22886n.clear();
        }
        Iterator<Map.Entry<String, Func<C>>> it = this.f22883k.m21987b().entrySet().iterator();
        while (it.hasNext()) {
            getLifecycle().mo5296d(it.next().getValue());
        }
        Iterator<Map.Entry<String, Func<C>>> it2 = this.f22882j.m21987b().entrySet().iterator();
        while (it2.hasNext()) {
            getLifecycle().mo5296d(it2.next().getValue());
        }
        this.f22882j.m21985a();
        this.f22883k.m21985a();
        m21129l().mo19461d();
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: g */
    public void mo19495g() {
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: h */
    public void mo19428h() {
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: i */
    public void mo19429i() {
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "LogicFrame";
    }

    /* JADX INFO: renamed from: n */
    public boolean mo19466n() {
        return false;
    }

    /* JADX INFO: renamed from: o */
    public boolean mo19467o() {
        return false;
    }

    /* JADX INFO: renamed from: p */
    public boolean mo19431p() {
        return false;
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    public void pause() {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38125f(this.f22318g + "::Lifecycle::onPause");
        }
        super.pause();
    }

    /* JADX INFO: renamed from: q */
    public void mo19432q() {
    }

    /* JADX INFO: renamed from: r */
    public void mo19433r() {
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    public void resume() {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38125f(this.f22318g + "::Lifecycle::onResume");
        }
        super.resume();
    }

    /* JADX INFO: renamed from: s */
    public void m21971s() {
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    public void start() {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38125f(this.f22318g + "::Lifecycle::onStart");
        }
        if (!this.f22314d) {
            create();
        }
        C4751a.m21395a().m21396d(new C4772t(this));
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g(this.f22318g, this.f22318g + "::Lifecycle: start --> isStart = " + this.f22315e);
        }
        if (this.f22315e) {
            return;
        }
        if (enumC7268i.m38114b()) {
            mo21127b("Lifecycle", "onStart");
        }
        this.f22884l = false;
        m21946D();
        mo19428h();
        m21125a(AbstractC1035j.a.ON_START);
        this.f22315e = true;
        if (enumC7268i.m38114b()) {
            mo21126a("Lifecycle", "onStart");
        }
        m21947E();
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    public final void stop() {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38114b()) {
            enumC7268i.m38125f(this.f22318g + "::Lifecycle::onStop");
        }
        if (this.f22316f) {
            pause();
        }
        if (this.f22315e) {
            m21959f(false);
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g(this.f22318g, this.f22318g + "::Lifecycle: stopFunc!");
            }
            if (enumC7268i.m38114b()) {
                mo21127b("Lifecycle", "onStop");
            }
            m21125a(AbstractC1035j.a.ON_STOP);
            mo19429i();
            m21948F();
            this.f22315e = false;
            if (enumC7268i.m38114b()) {
                m21129l().mo19471a(this.f22318g, "Lifecycle", "onStop");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo19425b(boolean z10) {
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: f */
    public void mo19494f() {
    }

    /* JADX INFO: renamed from: a */
    public void mo19465a(InterfaceC4676b interfaceC4676b) {
        interfaceC4676b.getClass();
        C4666b.m21016a(m21129l().mo20774a(), interfaceC4676b);
    }

    /* JADX INFO: renamed from: a */
    public final void m21967a(LogicFunc<C> logicFunc) {
        if (logicFunc == null) {
            return;
        }
        C4860a<C> c4860a = this.f22882j;
        String strMo19430m = logicFunc.mo19430m();
        strMo19430m.getClass();
        c4860a.m21986a(strMo19430m, logicFunc);
    }

    /* JADX INFO: renamed from: a */
    public final void m21968a(LogicService<C> logicService) {
        if (logicService == null) {
            return;
        }
        logicService.m21976a(this.f22882j);
        C4860a<C> c4860a = this.f22883k;
        String strMo19430m = logicService.mo19430m();
        strMo19430m.getClass();
        c4860a.m21986a(strMo19430m, logicService);
    }

    @Override // com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        Iterator<Map.Entry<String, Func<C>>> it = this.f22883k.m21987b().entrySet().iterator();
        while (it.hasNext()) {
            getLifecycle().mo5293a(it.next().getValue());
        }
        Iterator<Map.Entry<String, Func<C>>> it2 = this.f22882j.m21987b().entrySet().iterator();
        while (it2.hasNext()) {
            getLifecycle().mo5293a(it2.next().getValue());
        }
    }

    /* JADX INFO: renamed from: d */
    public final <T extends LogicService<C>> T m21970d(String str) {
        str.getClass();
        return (T) this.f22883k.m21984a(str);
    }

    /* JADX INFO: renamed from: c */
    public final <T extends LogicFunc<C>> T m21969c(String str) {
        str.getClass();
        return (T) this.f22882j.m21984a(str);
    }

    /* JADX INFO: renamed from: e */
    private final void m21958e(boolean z10) {
        ArrayList arrayList;
        synchronized (this.f22886n) {
            arrayList = new ArrayList(this.f22886n);
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC4683d) it.next()).m21171a();
        }
    }
}
