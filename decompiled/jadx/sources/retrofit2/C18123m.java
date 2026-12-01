package retrofit2;

import bo.InterfaceC2014e;
import co.C2523b;
import co.C2524c;
import java.lang.reflect.Method;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import p314eo.AbstractC13433d;
import p314eo.C13437h;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20226h;
import p739xn.C20233o;
import p739xn.C20234p;
import p766yo.C20834e1;
import p766yo.C20876n;
import p766yo.InterfaceC20867l;

/* JADX INFO: renamed from: retrofit2.m */
/* JADX INFO: loaded from: classes6.dex */
public final class C18123m {

    /* JADX INFO: renamed from: retrofit2.m$a */
    public static final class a extends AbstractC15528u implements InterfaceC16567l<Throwable, C20221e0> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC18110b f93061f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC18110b interfaceC18110b) {
            super(1);
            this.f93061f = interfaceC18110b;
        }

        /* JADX INFO: renamed from: b */
        public final void m88330b(Throwable th2) {
            this.f93061f.cancel();
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ C20221e0 invoke(Throwable th2) {
            m88330b(th2);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: retrofit2.m$b */
    public static final class b extends AbstractC15528u implements InterfaceC16567l<Throwable, C20221e0> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC18110b f93062f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC18110b interfaceC18110b) {
            super(1);
            this.f93062f = interfaceC18110b;
        }

        /* JADX INFO: renamed from: b */
        public final void m88331b(Throwable th2) {
            this.f93062f.cancel();
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ C20221e0 invoke(Throwable th2) {
            m88331b(th2);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: retrofit2.m$c */
    public static final class c<T> implements InterfaceC18114d<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC20867l f93063a;

        public c(InterfaceC20867l interfaceC20867l) {
            this.f93063a = interfaceC20867l;
        }

        @Override // retrofit2.InterfaceC18114d
        /* JADX INFO: renamed from: a */
        public void mo88309a(InterfaceC18110b<T> interfaceC18110b, Throwable th2) {
            interfaceC18110b.getClass();
            th2.getClass();
            InterfaceC20867l interfaceC20867l = this.f93063a;
            C20233o.a aVar = C20233o.f100018b;
            interfaceC20867l.resumeWith(C20233o.m95611b(C20234p.m95620a(th2)));
        }

        @Override // retrofit2.InterfaceC18114d
        /* JADX INFO: renamed from: b */
        public void mo88310b(InterfaceC18110b<T> interfaceC18110b, C18132v<T> c18132v) {
            interfaceC18110b.getClass();
            c18132v.getClass();
            if (!c18132v.m88389d()) {
                InterfaceC20867l interfaceC20867l = this.f93063a;
                C18120j c18120j = new C18120j(c18132v);
                C20233o.a aVar = C20233o.f100018b;
                interfaceC20867l.resumeWith(C20233o.m95611b(C20234p.m95620a(c18120j)));
                return;
            }
            T tM88387a = c18132v.m88387a();
            if (tM88387a != null) {
                this.f93063a.resumeWith(C20233o.m95611b(tM88387a));
                return;
            }
            Object objTag = interfaceC18110b.request().tag(C18122l.class);
            if (objTag == null) {
                C15526s.m79945i();
            }
            objTag.getClass();
            Method methodM88325a = ((C18122l) objTag).m88325a();
            StringBuilder sb2 = new StringBuilder("Response from ");
            methodM88325a.getClass();
            Class<?> declaringClass = methodM88325a.getDeclaringClass();
            declaringClass.getClass();
            sb2.append(declaringClass.getName());
            sb2.append('.');
            sb2.append(methodM88325a.getName());
            sb2.append(" was null but response body type was declared as non-null");
            C20226h c20226h = new C20226h(sb2.toString());
            InterfaceC20867l interfaceC20867l2 = this.f93063a;
            C20233o.a aVar2 = C20233o.f100018b;
            interfaceC20867l2.resumeWith(C20233o.m95611b(C20234p.m95620a(c20226h)));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: retrofit2.m$d */
    public static final class d<T> implements InterfaceC18114d<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC20867l f93064a;

        public d(InterfaceC20867l interfaceC20867l) {
            this.f93064a = interfaceC20867l;
        }

        @Override // retrofit2.InterfaceC18114d
        /* JADX INFO: renamed from: a */
        public void mo88309a(InterfaceC18110b<T> interfaceC18110b, Throwable th2) {
            interfaceC18110b.getClass();
            th2.getClass();
            InterfaceC20867l interfaceC20867l = this.f93064a;
            C20233o.a aVar = C20233o.f100018b;
            interfaceC20867l.resumeWith(C20233o.m95611b(C20234p.m95620a(th2)));
        }

        @Override // retrofit2.InterfaceC18114d
        /* JADX INFO: renamed from: b */
        public void mo88310b(InterfaceC18110b<T> interfaceC18110b, C18132v<T> c18132v) {
            interfaceC18110b.getClass();
            c18132v.getClass();
            boolean zM88389d = c18132v.m88389d();
            InterfaceC20867l interfaceC20867l = this.f93064a;
            if (zM88389d) {
                interfaceC20867l.resumeWith(C20233o.m95611b(c18132v.m88387a()));
                return;
            }
            C18120j c18120j = new C18120j(c18132v);
            C20233o.a aVar = C20233o.f100018b;
            interfaceC20867l.resumeWith(C20233o.m95611b(C20234p.m95620a(c18120j)));
        }
    }

    /* JADX INFO: renamed from: retrofit2.m$e */
    public static final class e extends AbstractC15528u implements InterfaceC16567l<Throwable, C20221e0> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC18110b f93065f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC18110b interfaceC18110b) {
            super(1);
            this.f93065f = interfaceC18110b;
        }

        /* JADX INFO: renamed from: b */
        public final void m88332b(Throwable th2) {
            this.f93065f.cancel();
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ C20221e0 invoke(Throwable th2) {
            m88332b(th2);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: retrofit2.m$f */
    public static final class f<T> implements InterfaceC18114d<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC20867l f93066a;

        public f(InterfaceC20867l interfaceC20867l) {
            this.f93066a = interfaceC20867l;
        }

        @Override // retrofit2.InterfaceC18114d
        /* JADX INFO: renamed from: a */
        public void mo88309a(InterfaceC18110b<T> interfaceC18110b, Throwable th2) {
            interfaceC18110b.getClass();
            th2.getClass();
            InterfaceC20867l interfaceC20867l = this.f93066a;
            C20233o.a aVar = C20233o.f100018b;
            interfaceC20867l.resumeWith(C20233o.m95611b(C20234p.m95620a(th2)));
        }

        @Override // retrofit2.InterfaceC18114d
        /* JADX INFO: renamed from: b */
        public void mo88310b(InterfaceC18110b<T> interfaceC18110b, C18132v<T> c18132v) {
            interfaceC18110b.getClass();
            c18132v.getClass();
            this.f93066a.resumeWith(C20233o.m95611b(c18132v));
        }
    }

    /* JADX INFO: renamed from: retrofit2.m$g */
    public static final class g implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC2014e f93067a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Exception f93068b;

        public g(InterfaceC2014e interfaceC2014e, Exception exc) {
            this.f93067a = interfaceC2014e;
            this.f93068b = exc;
        }

        @Override // java.lang.Runnable
        public final void run() {
            InterfaceC2014e interfaceC2014eM10686c = C2523b.m10686c(this.f93067a);
            Exception exc = this.f93068b;
            C20233o.a aVar = C20233o.f100018b;
            interfaceC2014eM10686c.resumeWith(C20233o.m95611b(C20234p.m95620a(exc)));
        }
    }

    /* JADX INFO: renamed from: retrofit2.m$h */
    @InterfaceC13435f(m71960c = "retrofit2.KotlinExtensions", m71961f = "KotlinExtensions.kt", m71962l = {113}, m71963m = "suspendAndThrow")
    public static final class h extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public /* synthetic */ Object f93069h;

        /* JADX INFO: renamed from: i */
        public int f93070i;

        /* JADX INFO: renamed from: j */
        public Object f93071j;

        public h(InterfaceC2014e interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f93069h = obj;
            this.f93070i |= Integer.MIN_VALUE;
            return C18123m.m88329d(null, this);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <T> Object m88326a(InterfaceC18110b<T> interfaceC18110b, InterfaceC2014e<? super T> interfaceC2014e) {
        C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
        c20876n.mo75287q(new a(interfaceC18110b));
        interfaceC18110b.mo88301e(new c(c20876n));
        Object objM97990A = c20876n.m97990A();
        if (objM97990A == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97990A;
    }

    /* JADX INFO: renamed from: b */
    public static final <T> Object m88327b(InterfaceC18110b<T> interfaceC18110b, InterfaceC2014e<? super T> interfaceC2014e) {
        C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
        c20876n.mo75287q(new b(interfaceC18110b));
        interfaceC18110b.mo88301e(new d(c20876n));
        Object objM97990A = c20876n.m97990A();
        if (objM97990A == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97990A;
    }

    /* JADX INFO: renamed from: c */
    public static final <T> Object m88328c(InterfaceC18110b<T> interfaceC18110b, InterfaceC2014e<? super C18132v<T>> interfaceC2014e) {
        C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
        c20876n.mo75287q(new e(interfaceC18110b));
        interfaceC18110b.mo88301e(new f(c20876n));
        Object objM97990A = c20876n.m97990A();
        if (objM97990A == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97990A;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m88329d(Exception exc, InterfaceC2014e<?> interfaceC2014e) throws Throwable {
        h hVar;
        if (interfaceC2014e instanceof h) {
            hVar = (h) interfaceC2014e;
            int i10 = hVar.f93070i;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f93070i = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(interfaceC2014e);
            }
        } else {
            hVar = new h(interfaceC2014e);
        }
        Object obj = hVar.f93069h;
        Object objM10689f = C2524c.m10689f();
        int i11 = hVar.f93070i;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            hVar.f93071j = exc;
            hVar.f93070i = 1;
            C20834e1.m97803a().mo70893w1(hVar.getContext(), new g(hVar, exc));
            Object objM10689f2 = C2524c.m10689f();
            if (objM10689f2 == C2524c.m10689f()) {
                C13437h.m71971c(hVar);
            }
            if (objM10689f2 == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
        }
        return C20221e0.f100007a;
    }
}
