package p024b2;

import bo.InterfaceC2014e;
import co.C2524c;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p020ap.C1314j;
import p020ap.C1315k;
import p020ap.C1321q;
import p020ap.InterfaceC1311g;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: b2.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1468l<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC20877n0 f6741a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16571p<T, InterfaceC2014e<? super C20221e0>, Object> f6742b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1311g<T> f6743c;

    /* JADX INFO: renamed from: d */
    public final AtomicInteger f6744d;

    /* JADX INFO: renamed from: b2.l$a */
    public static final class a extends AbstractC15528u implements InterfaceC16567l<Throwable, C20221e0> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16567l<Throwable, C20221e0> f6745f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ C1468l<T> f6746g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ InterfaceC16571p<T, Throwable, C20221e0> f6747h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l, C1468l<T> c1468l, InterfaceC16571p<? super T, ? super Throwable, C20221e0> interfaceC16571p) {
            super(1);
            this.f6745f = interfaceC16567l;
            this.f6746g = c1468l;
            this.f6747h = interfaceC16571p;
        }

        /* JADX INFO: renamed from: b */
        public final void m7772b(Throwable th2) {
            C20221e0 c20221e0;
            this.f6745f.invoke(th2);
            this.f6746g.f6743c.mo7023b(th2);
            do {
                Object objM7110f = C1315k.m7110f(this.f6746g.f6743c.mo7044r());
                if (objM7110f == null) {
                    c20221e0 = null;
                } else {
                    this.f6747h.invoke((T) objM7110f, th2);
                    c20221e0 = C20221e0.f100007a;
                }
            } while (c20221e0 != null);
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ C20221e0 invoke(Throwable th2) {
            m7772b(th2);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: b2.l$b */
    @InterfaceC13435f(m71960c = "androidx.datastore.core.SimpleActor$offer$2", m71961f = "SimpleActor.kt", m71962l = {UMErrorCode.E_UM_BE_ERROR_WORK_MODE, UMErrorCode.E_UM_BE_ERROR_WORK_MODE}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f6748h;

        /* JADX INFO: renamed from: i */
        public int f6749i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C1468l<T> f6750j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C1468l<T> c1468l, InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f6750j = c1468l;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new b(this.f6750j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0055 A[PHI: r1 r6
          0x0055: PHI (r1v1 no.p) = (r1v2 no.p), (r1v4 no.p) binds: [B:17:0x0052, B:10:0x0019] A[DONT_GENERATE, DONT_INLINE]
          0x0055: PHI (r6v9 java.lang.Object) = (r6v16 java.lang.Object), (r6v0 java.lang.Object) binds: [B:17:0x0052, B:10:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
        
            if (r1.invoke(r6, r5) == r0) goto L21;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x005e -> B:22:0x0061). Please report as a decompilation issue!!! */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC16571p interfaceC16571p;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f6749i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                if (!(this.f6750j.f6744d.get() > 0)) {
                    C18248r0.m88772a("Check failed.");
                    return null;
                }
                C20881o0.m98022f(this.f6750j.f6741a);
                interfaceC16571p = this.f6750j.f6742b;
                InterfaceC1311g interfaceC1311g = this.f6750j.f6743c;
                this.f6748h = interfaceC16571p;
                this.f6749i = 1;
                obj = interfaceC1311g.mo7046s(this);
                if (obj != objM10689f) {
                    this.f6748h = null;
                    this.f6749i = 2;
                }
                return objM10689f;
            }
            if (i10 == 1) {
                interfaceC16571p = (InterfaceC16571p) this.f6748h;
                C20234p.m95621b(obj);
                this.f6748h = null;
                this.f6749i = 2;
            } else {
                if (i10 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            if (this.f6750j.f6744d.decrementAndGet() == 0) {
                return C20221e0.f100007a;
            }
            C20881o0.m98022f(this.f6750j.f6741a);
            interfaceC16571p = this.f6750j.f6742b;
            InterfaceC1311g interfaceC1311g2 = this.f6750j.f6743c;
            this.f6748h = interfaceC16571p;
            this.f6749i = 1;
            obj = interfaceC1311g2.mo7046s(this);
            if (obj != objM10689f) {
                this.f6748h = null;
                this.f6749i = 2;
            }
            return objM10689f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1468l(InterfaceC20877n0 interfaceC20877n0, InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l, InterfaceC16571p<? super T, ? super Throwable, C20221e0> interfaceC16571p, InterfaceC16571p<? super T, ? super InterfaceC2014e<? super C20221e0>, ? extends Object> interfaceC16571p2) {
        interfaceC20877n0.getClass();
        interfaceC16567l.getClass();
        interfaceC16571p.getClass();
        interfaceC16571p2.getClass();
        this.f6741a = interfaceC20877n0;
        this.f6742b = interfaceC16571p2;
        this.f6743c = C1314j.m7104b(Integer.MAX_VALUE, null, null, 6, null);
        this.f6744d = new AtomicInteger(0);
        InterfaceC20820b2 interfaceC20820b2 = (InterfaceC20820b2) interfaceC20877n0.mo5312Z().mo6504j(InterfaceC20820b2.f102024q1);
        if (interfaceC20820b2 == null) {
            return;
        }
        interfaceC20820b2.mo76749h1(new a(interfaceC16567l, this, interfaceC16571p));
    }

    /* JADX INFO: renamed from: e */
    public final void m7771e(T t10) {
        Object objMo7021a = this.f6743c.mo7021a(t10);
        if (objMo7021a instanceof C1315k.a) {
            Throwable thM7109e = C1315k.m7109e(objMo7021a);
            if (thM7109e != null) {
                throw thM7109e;
            }
            throw new C1321q("Channel was closed normally");
        }
        if (!C1315k.m7114j(objMo7021a)) {
            C18248r0.m88772a("Check failed.");
        } else if (this.f6744d.getAndIncrement() == 0) {
            C20852i.m97865d(this.f6741a, null, null, new b(this, null), 3, null);
        }
    }
}
