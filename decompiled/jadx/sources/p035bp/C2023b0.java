package p035bp;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2523b;
import co.C2524c;
import java.util.Arrays;
import kotlin.jvm.internal.C15526s;
import p020ap.EnumC1304a;
import p267cp.AbstractC12880b;
import p267cp.AbstractC12884d;
import p267cp.C12882c;
import p267cp.InterfaceC12897q;
import p290dp.C13185e0;
import p314eo.AbstractC13433d;
import p314eo.C13437h;
import p314eo.InterfaceC13435f;
import p508o6.C16666h;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;
import p766yo.C20835e2;
import p766yo.C20876n;
import p766yo.C20884p;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20844g1;

/* JADX INFO: renamed from: bp.b0 */
/* JADX INFO: loaded from: classes5.dex */
public class C2023b0<T> extends AbstractC12880b<C2027d0> implements InterfaceC2057v<T>, InterfaceC2026d, InterfaceC12897q<T> {

    /* JADX INFO: renamed from: e */
    public final int f9285e;

    /* JADX INFO: renamed from: f */
    public final int f9286f;

    /* JADX INFO: renamed from: g */
    public final EnumC1304a f9287g;

    /* JADX INFO: renamed from: h */
    public Object[] f9288h;

    /* JADX INFO: renamed from: i */
    public long f9289i;

    /* JADX INFO: renamed from: j */
    public long f9290j;

    /* JADX INFO: renamed from: k */
    public int f9291k;

    /* JADX INFO: renamed from: l */
    public int f9292l;

    /* JADX INFO: renamed from: bp.b0$a */
    public static final class a implements InterfaceC20844g1 {

        /* JADX INFO: renamed from: a */
        public final C2023b0<?> f9293a;

        /* JADX INFO: renamed from: b */
        public long f9294b;

        /* JADX INFO: renamed from: c */
        public final Object f9295c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC2014e<C20221e0> f9296d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(C2023b0<?> c2023b0, long j10, Object obj, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            this.f9293a = c2023b0;
            this.f9294b = j10;
            this.f9295c = obj;
            this.f9296d = interfaceC2014e;
        }

        @Override // p766yo.InterfaceC20844g1
        /* JADX INFO: renamed from: c */
        public void mo8674c() {
            this.f9293a.m8673z(this);
        }
    }

    /* JADX INFO: renamed from: bp.b0$b */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f9297a;

        static {
            int[] iArr = new int[EnumC1304a.values().length];
            try {
                iArr[EnumC1304a.SUSPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1304a.DROP_LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1304a.DROP_OLDEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f9297a = iArr;
        }
    }

    /* JADX INFO: renamed from: bp.b0$c */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.SharedFlowImpl", m71961f = "SharedFlow.kt", m71962l = {387, 394, 397}, m71963m = "collect$suspendImpl")
    public static final class c<T> extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f9298h;

        /* JADX INFO: renamed from: i */
        public Object f9299i;

        /* JADX INFO: renamed from: j */
        public Object f9300j;

        /* JADX INFO: renamed from: k */
        public Object f9301k;

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f9302l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C2023b0<T> f9303m;

        /* JADX INFO: renamed from: n */
        public int f9304n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C2023b0<T> c2023b0, InterfaceC2014e<? super c> interfaceC2014e) {
            super(interfaceC2014e);
            this.f9303m = c2023b0;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f9302l = obj;
            this.f9304n |= Integer.MIN_VALUE;
            return C2023b0.m8632B(this.f9303m, null, this);
        }
    }

    public C2023b0(int i10, int i11, EnumC1304a enumC1304a) {
        this.f9285e = i10;
        this.f9286f = i11;
        this.f9287g = enumC1304a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0091, code lost:
    
        if (((p035bp.C2049o0) r9).m8774a(r0) == r1) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ <T> Object m8632B(C2023b0<T> c2023b0, InterfaceC2028e<? super T> interfaceC2028e, InterfaceC2014e<?> interfaceC2014e) throws Throwable {
        c cVar;
        C2023b0<T> c2023b1;
        Throwable th2;
        C2027d0 c2027d0;
        InterfaceC2028e<? super T> interfaceC2028e2;
        InterfaceC20820b2 interfaceC20820b2;
        InterfaceC2028e interfaceC2028e3;
        if (interfaceC2014e instanceof c) {
            cVar = (c) interfaceC2014e;
            int i10 = cVar.f9304n;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f9304n = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(c2023b0, interfaceC2014e);
            }
        } else {
            cVar = new c(c2023b0, interfaceC2014e);
        }
        Object obj = cVar.f9302l;
        Object objM10689f = C2524c.m10689f();
        int i11 = cVar.f9304n;
        if (i11 != 0) {
            if (i11 == 1) {
                c2027d0 = (C2027d0) cVar.f9300j;
                InterfaceC2028e<? super T> interfaceC2028e4 = (InterfaceC2028e) cVar.f9299i;
                C2023b0<T> c2023b2 = (C2023b0) cVar.f9298h;
                try {
                    C20234p.m95621b(obj);
                    interfaceC2028e2 = interfaceC2028e4;
                    c2023b0 = c2023b2;
                    try {
                        interfaceC20820b2 = (InterfaceC20820b2) cVar.getContext().mo6504j(InterfaceC20820b2.f102024q1);
                        interfaceC2028e3 = interfaceC2028e2;
                    } catch (Throwable th3) {
                        c2023b1 = c2023b0;
                        th2 = th3;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    c2023b1 = c2023b2;
                }
            } else {
                if (i11 != 2 && i11 != 3) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                InterfaceC20820b2 interfaceC20820b3 = (InterfaceC20820b2) cVar.f9301k;
                c2027d0 = (C2027d0) cVar.f9300j;
                InterfaceC2028e interfaceC2028e5 = (InterfaceC2028e) cVar.f9299i;
                c2023b1 = (C2023b0) cVar.f9298h;
                try {
                    C20234p.m95621b(obj);
                    interfaceC2028e3 = interfaceC2028e5;
                    interfaceC20820b2 = interfaceC20820b3;
                    c2023b0 = c2023b1;
                } catch (Throwable th5) {
                    th2 = th5;
                }
            }
            c2023b1.m69711l(c2027d0);
            throw th2;
        }
        C20234p.m95621b(obj);
        C2027d0 c2027d0M69710i = c2023b0.m69710i();
        try {
            if (interfaceC2028e instanceof C2049o0) {
                cVar.f9298h = c2023b0;
                cVar.f9299i = interfaceC2028e;
                cVar.f9300j = c2027d0M69710i;
                cVar.f9304n = 1;
            }
            interfaceC2028e2 = interfaceC2028e;
            c2027d0 = c2027d0M69710i;
            interfaceC20820b2 = (InterfaceC20820b2) cVar.getContext().mo6504j(InterfaceC20820b2.f102024q1);
            interfaceC2028e3 = interfaceC2028e2;
        } catch (Throwable th6) {
            c2023b1 = c2023b0;
            th2 = th6;
            c2027d0 = c2027d0M69710i;
        }
        while (true) {
            Object objM8663V = c2023b0.m8663V(c2027d0);
            if (objM8663V == C2025c0.f9314a) {
                cVar.f9298h = c2023b0;
                cVar.f9299i = interfaceC2028e3;
                cVar.f9300j = c2027d0;
                cVar.f9301k = interfaceC20820b2;
                cVar.f9304n = 2;
                if (c2023b0.m8672y(c2027d0, cVar) == objM10689f) {
                    break;
                }
            } else {
                if (interfaceC20820b2 != null) {
                    C20835e2.m97813g(interfaceC20820b2);
                }
                cVar.f9298h = c2023b0;
                cVar.f9299i = interfaceC2028e3;
                cVar.f9300j = c2027d0;
                cVar.f9301k = interfaceC20820b2;
                cVar.f9304n = 3;
                if (interfaceC2028e3.emit(objM8663V, cVar) == objM10689f) {
                    break;
                }
            }
        }
        return objM10689f;
    }

    /* JADX INFO: renamed from: G */
    public static /* synthetic */ <T> Object m8633G(C2023b0<T> c2023b0, T t10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM8649H;
        return (!c2023b0.mo8667b(t10) && (objM8649H = c2023b0.m8649H(t10, interfaceC2014e)) == C2524c.m10689f()) ? objM8649H : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: A */
    public final void m8644A() {
        if (this.f9286f != 0 || this.f9292l > 1) {
            Object[] objArr = this.f9288h;
            objArr.getClass();
            while (this.f9292l > 0 && C2025c0.m8680f(objArr, (m8653L() + ((long) m8658Q())) - 1) == C2025c0.f9314a) {
                this.f9292l--;
                C2025c0.m8681g(objArr, m8653L() + ((long) m8658Q()), null);
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m8645C(long j10) {
        AbstractC12884d[] abstractC12884dArr;
        if (this.f73065b != 0 && (abstractC12884dArr = this.f73064a) != null) {
            for (AbstractC12884d abstractC12884d : abstractC12884dArr) {
                if (abstractC12884d != null) {
                    C2027d0 c2027d0 = (C2027d0) abstractC12884d;
                    long j11 = c2027d0.f9315a;
                    if (j11 >= 0 && j11 < j10) {
                        c2027d0.f9315a = j10;
                    }
                }
            }
        }
        this.f9290j = j10;
    }

    @Override // p267cp.AbstractC12880b
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public C2027d0 mo8670j() {
        return new C2027d0();
    }

    @Override // p267cp.AbstractC12880b
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public C2027d0[] mo8671k(int i10) {
        return new C2027d0[i10];
    }

    /* JADX INFO: renamed from: F */
    public final void m8648F() {
        Object[] objArr = this.f9288h;
        objArr.getClass();
        C2025c0.m8681g(objArr, m8653L(), null);
        this.f9291k--;
        long jM8653L = m8653L() + 1;
        if (this.f9289i < jM8653L) {
            this.f9289i = jM8653L;
        }
        if (this.f9290j < jM8653L) {
            m8645C(jM8653L);
        }
    }

    /* JADX INFO: renamed from: H */
    public final Object m8649H(T t10, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        Throwable th2;
        InterfaceC2014e<C20221e0>[] interfaceC2014eArrM8651J;
        a aVar;
        C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
        c20876n.m97993G();
        InterfaceC2014e<C20221e0>[] interfaceC2014eArrM8651J2 = C12882c.f73068a;
        synchronized (this) {
            try {
                if (m8660S(t10)) {
                    try {
                        C20233o.a aVar2 = C20233o.f100018b;
                        c20876n.resumeWith(C20233o.m95611b(C20221e0.f100007a));
                        interfaceC2014eArrM8651J = m8651J(interfaceC2014eArrM8651J2);
                        aVar = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } else {
                    try {
                        aVar = new a(this, m8653L() + ((long) m8658Q()), t10, c20876n);
                        m8650I(aVar);
                        this.f9292l++;
                        if (this.f9286f == 0) {
                            interfaceC2014eArrM8651J2 = m8651J(interfaceC2014eArrM8651J2);
                        }
                        interfaceC2014eArrM8651J = interfaceC2014eArrM8651J2;
                    } catch (Throwable th4) {
                        th = th4;
                        th2 = th;
                        throw th2;
                    }
                }
                if (aVar != null) {
                    C20884p.m98028a(c20876n, aVar);
                }
                for (InterfaceC2014e<C20221e0> interfaceC2014e2 : interfaceC2014eArrM8651J) {
                    if (interfaceC2014e2 != null) {
                        C20233o.a aVar3 = C20233o.f100018b;
                        interfaceC2014e2.resumeWith(C20233o.m95611b(C20221e0.f100007a));
                    }
                }
                Object objM97990A = c20876n.m97990A();
                if (objM97990A == C2524c.m10689f()) {
                    C13437h.m71971c(interfaceC2014e);
                }
                return objM97990A == C2524c.m10689f() ? objM97990A : C20221e0.f100007a;
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m8650I(Object obj) {
        int iM8658Q = m8658Q();
        Object[] objArrM8659R = this.f9288h;
        if (objArrM8659R == null) {
            objArrM8659R = m8659R(null, 0, 2);
        } else if (iM8658Q >= objArrM8659R.length) {
            objArrM8659R = m8659R(objArrM8659R, iM8658Q, objArrM8659R.length * 2);
        }
        C2025c0.m8681g(objArrM8659R, m8653L() + ((long) iM8658Q), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [bo.e<xn.e0>[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX INFO: renamed from: J */
    public final InterfaceC2014e<C20221e0>[] m8651J(InterfaceC2014e<C20221e0>[] interfaceC2014eArr) {
        AbstractC12884d[] abstractC12884dArr;
        C2027d0 c2027d0;
        InterfaceC2014e<? super C20221e0> interfaceC2014e;
        int length = interfaceC2014eArr.length;
        if (this.f73065b != 0 && (abstractC12884dArr = this.f73064a) != null) {
            int length2 = abstractC12884dArr.length;
            int i10 = 0;
            interfaceC2014eArr = interfaceC2014eArr;
            while (i10 < length2) {
                AbstractC12884d abstractC12884d = abstractC12884dArr[i10];
                if (abstractC12884d != null && (interfaceC2014e = (c2027d0 = (C2027d0) abstractC12884d).f9316b) != null && m8662U(c2027d0) >= 0) {
                    int length3 = interfaceC2014eArr.length;
                    interfaceC2014eArr = interfaceC2014eArr;
                    if (length >= length3) {
                        interfaceC2014eArr = Arrays.copyOf((Object[]) interfaceC2014eArr, Math.max(2, interfaceC2014eArr.length * 2));
                    }
                    ((InterfaceC2014e[]) interfaceC2014eArr)[length] = interfaceC2014e;
                    c2027d0.f9316b = null;
                    length++;
                }
                i10++;
                interfaceC2014eArr = interfaceC2014eArr;
            }
        }
        return (InterfaceC2014e[]) interfaceC2014eArr;
    }

    /* JADX INFO: renamed from: K */
    public final long m8652K() {
        return m8653L() + ((long) this.f9291k);
    }

    /* JADX INFO: renamed from: L */
    public final long m8653L() {
        return Math.min(this.f9290j, this.f9289i);
    }

    /* JADX INFO: renamed from: M */
    public final T m8654M() {
        Object[] objArr = this.f9288h;
        objArr.getClass();
        return (T) C2025c0.m8680f(objArr, (this.f9289i + ((long) m8657P())) - 1);
    }

    /* JADX INFO: renamed from: N */
    public final Object m8655N(long j10) {
        Object[] objArr = this.f9288h;
        objArr.getClass();
        Object objM8680f = C2025c0.m8680f(objArr, j10);
        return objM8680f instanceof a ? ((a) objM8680f).f9295c : objM8680f;
    }

    /* JADX INFO: renamed from: O */
    public final long m8656O() {
        return m8653L() + ((long) this.f9291k) + ((long) this.f9292l);
    }

    /* JADX INFO: renamed from: P */
    public final int m8657P() {
        return (int) ((m8653L() + ((long) this.f9291k)) - this.f9289i);
    }

    /* JADX INFO: renamed from: Q */
    public final int m8658Q() {
        return this.f9291k + this.f9292l;
    }

    /* JADX INFO: renamed from: R */
    public final Object[] m8659R(Object[] objArr, int i10, int i11) {
        if (i11 <= 0) {
            C18248r0.m88772a("Buffer size overflow");
            return null;
        }
        Object[] objArr2 = new Object[i11];
        this.f9288h = objArr2;
        if (objArr != null) {
            long jM8653L = m8653L();
            for (int i12 = 0; i12 < i10; i12++) {
                long j10 = ((long) i12) + jM8653L;
                C2025c0.m8681g(objArr2, j10, C2025c0.m8680f(objArr, j10));
            }
        }
        return objArr2;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m8660S(T t10) {
        if (m69712m() == 0) {
            return m8661T(t10);
        }
        if (this.f9291k >= this.f9286f && this.f9290j <= this.f9289i) {
            int i10 = b.f9297a[this.f9287g.ordinal()];
            if (i10 == 1) {
                return false;
            }
            if (i10 == 2) {
                return true;
            }
            if (i10 != 3) {
                C16666h.m83504a();
                return false;
            }
        }
        m8650I(t10);
        int i11 = this.f9291k + 1;
        this.f9291k = i11;
        if (i11 > this.f9286f) {
            m8648F();
        }
        if (m8657P() > this.f9285e) {
            m8664W(this.f9289i + 1, this.f9290j, m8652K(), m8656O());
        }
        return true;
    }

    /* JADX INFO: renamed from: T */
    public final boolean m8661T(T t10) {
        if (this.f9285e == 0) {
            return true;
        }
        m8650I(t10);
        int i10 = this.f9291k + 1;
        this.f9291k = i10;
        if (i10 > this.f9285e) {
            m8648F();
        }
        this.f9290j = m8653L() + ((long) this.f9291k);
        return true;
    }

    /* JADX INFO: renamed from: U */
    public final long m8662U(C2027d0 c2027d0) {
        long j10 = c2027d0.f9315a;
        if (j10 >= m8652K() && (this.f9286f > 0 || j10 > m8653L() || this.f9292l == 0)) {
            return -1L;
        }
        return j10;
    }

    /* JADX INFO: renamed from: V */
    public final Object m8663V(C2027d0 c2027d0) {
        Object obj;
        InterfaceC2014e<C20221e0>[] interfaceC2014eArrM8665X = C12882c.f73068a;
        synchronized (this) {
            try {
                long jM8662U = m8662U(c2027d0);
                if (jM8662U < 0) {
                    obj = C2025c0.f9314a;
                } else {
                    long j10 = c2027d0.f9315a;
                    Object objM8655N = m8655N(jM8662U);
                    c2027d0.f9315a = jM8662U + 1;
                    interfaceC2014eArrM8665X = m8665X(j10);
                    obj = objM8655N;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (InterfaceC2014e<C20221e0> interfaceC2014e : interfaceC2014eArrM8665X) {
            if (interfaceC2014e != null) {
                C20233o.a aVar = C20233o.f100018b;
                interfaceC2014e.resumeWith(C20233o.m95611b(C20221e0.f100007a));
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: W */
    public final void m8664W(long j10, long j11, long j12, long j13) {
        long jMin = Math.min(j11, j10);
        for (long jM8653L = m8653L(); jM8653L < jMin; jM8653L++) {
            Object[] objArr = this.f9288h;
            objArr.getClass();
            C2025c0.m8681g(objArr, jM8653L, null);
        }
        this.f9289i = j10;
        this.f9290j = j11;
        this.f9291k = (int) (j12 - jMin);
        this.f9292l = (int) (j13 - j12);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:59:0x00fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ff  */
    /* JADX INFO: renamed from: X */
    public final InterfaceC2014e<C20221e0>[] m8665X(long j10) {
        long j11;
        long j12;
        long j13;
        long j14;
        InterfaceC2014e<C20221e0>[] interfaceC2014eArr;
        long jMax;
        Object[] objArr;
        AbstractC12884d[] abstractC12884dArr;
        if (j10 > this.f9290j) {
            return C12882c.f73068a;
        }
        long jM8653L = m8653L();
        long j15 = ((long) this.f9291k) + jM8653L;
        if (this.f9286f == 0 && this.f9292l > 0) {
            j15++;
        }
        int i10 = 0;
        if (this.f73065b != 0 && (abstractC12884dArr = this.f73064a) != null) {
            for (AbstractC12884d abstractC12884d : abstractC12884dArr) {
                if (abstractC12884d != null) {
                    long j16 = ((C2027d0) abstractC12884d).f9315a;
                    if (j16 >= 0 && j16 < j15) {
                        j15 = j16;
                    }
                }
            }
        }
        if (j15 <= this.f9290j) {
            return C12882c.f73068a;
        }
        long jM8652K = m8652K();
        int iM69712m = m69712m();
        int iMin = this.f9292l;
        if (iM69712m > 0) {
            iMin = Math.min(iMin, this.f9286f - ((int) (jM8652K - j15)));
        }
        InterfaceC2014e<C20221e0>[] interfaceC2014eArr2 = C12882c.f73068a;
        long j17 = ((long) this.f9292l) + jM8652K;
        if (iMin > 0) {
            interfaceC2014eArr2 = new InterfaceC2014e[iMin];
            Object[] objArr2 = this.f9288h;
            objArr2.getClass();
            j13 = 1;
            long j18 = jM8652K;
            while (true) {
                if (jM8652K >= j17) {
                    j11 = jM8653L;
                    j12 = j15;
                    interfaceC2014eArr = interfaceC2014eArr2;
                    j14 = j18;
                    break;
                }
                Object objM8680f = C2025c0.m8680f(objArr2, jM8652K);
                j11 = jM8653L;
                C13185e0 c13185e0 = C2025c0.f9314a;
                if (objM8680f != c13185e0) {
                    objM8680f.getClass();
                    a aVar = (a) objM8680f;
                    int i11 = i10 + 1;
                    j12 = j15;
                    interfaceC2014eArr2[i10] = aVar.f9296d;
                    C2025c0.m8681g(objArr2, jM8652K, c13185e0);
                    C2025c0.m8681g(objArr2, j18, aVar.f9295c);
                    j14 = j18 + 1;
                    if (i11 < iMin) {
                        i10 = i11;
                        j18 = j14;
                    }
                } else {
                    j12 = j15;
                }
                jM8652K++;
                jM8653L = j11;
                j15 = j12;
            }
            int i12 = (int) (j14 - j11);
            if (m69712m() == 0) {
                j12 = j14;
            }
            jMax = Math.max(this.f9289i, j14 - ((long) Math.min(this.f9285e, i12)));
            if (this.f9286f == 0 && jMax < j17) {
                objArr = this.f9288h;
                objArr.getClass();
                if (C15526s.m79938b(C2025c0.m8680f(objArr, jMax), C2025c0.f9314a)) {
                    j14 += j13;
                    jMax += j13;
                }
            }
            m8664W(jMax, j12, j14, j17);
            m8644A();
            if (interfaceC2014eArr.length == 0) {
                return interfaceC2014eArr;
            }
            return m8651J(interfaceC2014eArr);
        }
        j11 = jM8653L;
        j12 = j15;
        j13 = 1;
        j14 = jM8652K;
        interfaceC2014eArr = interfaceC2014eArr2;
        int i13 = (int) (j14 - j11);
        if (m69712m() == 0) {
            j12 = j14;
        }
        jMax = Math.max(this.f9289i, j14 - ((long) Math.min(this.f9285e, i13)));
        if (this.f9286f == 0) {
            objArr = this.f9288h;
            objArr.getClass();
            if (C15526s.m79938b(C2025c0.m8680f(objArr, jMax), C2025c0.f9314a)) {
                j14 += j13;
                jMax += j13;
            }
        }
        m8664W(jMax, j12, j14, j17);
        m8644A();
        if (interfaceC2014eArr.length == 0) {
            return interfaceC2014eArr;
        }
        return m8651J(interfaceC2014eArr);
    }

    /* JADX INFO: renamed from: Y */
    public final long m8666Y() {
        long j10 = this.f9289i;
        if (j10 < this.f9290j) {
            this.f9290j = j10;
        }
        return j10;
    }

    @Override // p035bp.InterfaceC2021a0, p035bp.InterfaceC2026d
    /* JADX INFO: renamed from: a */
    public Object mo1397a(InterfaceC2028e<? super T> interfaceC2028e, InterfaceC2014e<?> interfaceC2014e) {
        return m8632B(this, interfaceC2028e, interfaceC2014e);
    }

    @Override // p035bp.InterfaceC2057v
    /* JADX INFO: renamed from: b */
    public boolean mo8667b(T t10) {
        int i10;
        boolean z10;
        InterfaceC2014e<C20221e0>[] interfaceC2014eArrM8651J = C12882c.f73068a;
        synchronized (this) {
            if (m8660S(t10)) {
                interfaceC2014eArrM8651J = m8651J(interfaceC2014eArrM8651J);
                z10 = true;
            } else {
                z10 = false;
            }
        }
        for (InterfaceC2014e<C20221e0> interfaceC2014e : interfaceC2014eArrM8651J) {
            if (interfaceC2014e != null) {
                C20233o.a aVar = C20233o.f100018b;
                interfaceC2014e.resumeWith(C20233o.m95611b(C20221e0.f100007a));
            }
        }
        return z10;
    }

    @Override // p267cp.InterfaceC12897q
    /* JADX INFO: renamed from: c */
    public InterfaceC2026d<T> mo8668c(InterfaceC2018i interfaceC2018i, int i10, EnumC1304a enumC1304a) {
        return C2025c0.m8679e(this, interfaceC2018i, i10, enumC1304a);
    }

    @Override // p035bp.InterfaceC2057v, p035bp.InterfaceC2028e
    public Object emit(T t10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return m8633G(this, t10, interfaceC2014e);
    }

    @Override // p035bp.InterfaceC2057v
    /* JADX INFO: renamed from: f */
    public void mo8669f() throws Throwable {
        synchronized (this) {
            try {
                try {
                    m8664W(m8652K(), this.f9290j, m8652K(), m8656O());
                    C20221e0 c20221e0 = C20221e0.f100007a;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public final Object m8672y(C2027d0 c2027d0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
        c20876n.m97993G();
        synchronized (this) {
            try {
                if (m8662U(c2027d0) < 0) {
                    c2027d0.f9316b = c20876n;
                } else {
                    C20233o.a aVar = C20233o.f100018b;
                    c20876n.resumeWith(C20233o.m95611b(C20221e0.f100007a));
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Object objM97990A = c20876n.m97990A();
        if (objM97990A == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97990A == C2524c.m10689f() ? objM97990A : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: z */
    public final void m8673z(a aVar) {
        synchronized (this) {
            if (aVar.f9294b < m8653L()) {
                return;
            }
            Object[] objArr = this.f9288h;
            objArr.getClass();
            if (C2025c0.m8680f(objArr, aVar.f9294b) != aVar) {
                return;
            }
            C2025c0.m8681g(objArr, aVar.f9294b, C2025c0.f9314a);
            m8644A();
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }
}
