package p635t6;

import bo.InterfaceC2014e;
import co.C2524c;
import java.util.List;
import p029b7.C1525f;
import p029b7.C1533n;
import p029b7.InterfaceC1531l;
import p045c7.C2144i;
import p314eo.AbstractC13433d;
import p314eo.InterfaceC13435f;
import p490n6.AbstractC16415j;
import p571q6.C17605g;
import p614rp.C18248r0;
import p739xn.C20234p;

/* JADX INFO: renamed from: t6.e */
/* JADX INFO: loaded from: classes.dex */
public final class C18698e implements InterfaceC18697d.a {

    /* JADX INFO: renamed from: a */
    public final C1525f f95076a;

    /* JADX INFO: renamed from: b */
    public final List<InterfaceC18697d> f95077b;

    /* JADX INFO: renamed from: c */
    public final int f95078c;

    /* JADX INFO: renamed from: d */
    public final C1525f f95079d;

    /* JADX INFO: renamed from: e */
    public final C2144i f95080e;

    /* JADX INFO: renamed from: f */
    public final AbstractC16415j f95081f;

    /* JADX INFO: renamed from: g */
    public final boolean f95082g;

    /* JADX INFO: renamed from: t6.e$a */
    @InterfaceC13435f(m71960c = "coil3.intercept.RealInterceptorChain", m71961f = "RealInterceptorChain.kt", m71962l = {31}, m71963m = "proceed")
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f95083h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f95084i;

        /* JADX INFO: renamed from: k */
        public int f95086k;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f95084i = obj;
            this.f95086k |= Integer.MIN_VALUE;
            return C18698e.this.m90781f(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C18698e(C1525f c1525f, List<? extends InterfaceC18697d> list, int i10, C1525f c1525f2, C2144i c2144i, AbstractC16415j abstractC16415j, boolean z10) {
        this.f95076a = c1525f;
        this.f95077b = list;
        this.f95078c = i10;
        this.f95079d = c1525f2;
        this.f95080e = c2144i;
        this.f95081f = abstractC16415j;
        this.f95082g = z10;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ C18698e m90776c(C18698e c18698e, int i10, C1525f c1525f, C2144i c2144i, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = c18698e.f95078c;
        }
        if ((i11 & 2) != 0) {
            c1525f = c18698e.getRequest();
        }
        if ((i11 & 4) != 0) {
            c2144i = c18698e.getSize();
        }
        return c18698e.m90778b(i10, c1525f, c2144i);
    }

    /* JADX INFO: renamed from: a */
    public final void m90777a(C1525f c1525f, InterfaceC18697d interfaceC18697d) {
        if (c1525f.m8015c() != this.f95076a.m8015c()) {
            C17605g.m86006a("Interceptor '", interfaceC18697d, "' cannot modify the request's context.");
            return;
        }
        if (c1525f.m8016d() == C1533n.f7115a) {
            C17605g.m86006a("Interceptor '", interfaceC18697d, "' cannot set the request's data to null.");
        } else if (c1525f.m8037y() != this.f95076a.m8037y()) {
            C17605g.m86006a("Interceptor '", interfaceC18697d, "' cannot modify the request's target.");
        } else {
            if (c1525f.m8036x() == this.f95076a.m8036x()) {
                return;
            }
            C17605g.m86006a("Interceptor '", interfaceC18697d, "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.");
        }
    }

    /* JADX INFO: renamed from: b */
    public final C18698e m90778b(int i10, C1525f c1525f, C2144i c2144i) {
        return new C18698e(this.f95076a, this.f95077b, i10, c1525f, c2144i, this.f95081f, this.f95082g);
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC16415j m90779d() {
        return this.f95081f;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m90780e() {
        return this.f95082g;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public Object m90781f(InterfaceC2014e<? super InterfaceC1531l> interfaceC2014e) {
        a aVar;
        InterfaceC18697d interfaceC18697d;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f95086k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f95086k = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC2014e);
            }
        } else {
            aVar = new a(interfaceC2014e);
        }
        Object obj = aVar.f95084i;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f95086k;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            InterfaceC18697d interfaceC18697d2 = this.f95077b.get(this.f95078c);
            InterfaceC18697d.a aVarM90776c = m90776c(this, this.f95078c + 1, null, null, 6, null);
            aVar.f95083h = interfaceC18697d2;
            aVar.f95086k = 1;
            Object objMo90764a = interfaceC18697d2.mo90764a(aVarM90776c, aVar);
            if (objMo90764a == objM10689f) {
                return objM10689f;
            }
            interfaceC18697d = interfaceC18697d2;
            obj = objMo90764a;
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            interfaceC18697d = (InterfaceC18697d) aVar.f95083h;
            C20234p.m95621b(obj);
        }
        InterfaceC1531l interfaceC1531l = (InterfaceC1531l) obj;
        m90777a(interfaceC1531l.getRequest(), interfaceC18697d);
        return interfaceC1531l;
    }

    @Override // p635t6.InterfaceC18697d.a
    public C1525f getRequest() {
        return this.f95079d;
    }

    @Override // p635t6.InterfaceC18697d.a
    public C2144i getSize() {
        return this.f95080e;
    }
}
