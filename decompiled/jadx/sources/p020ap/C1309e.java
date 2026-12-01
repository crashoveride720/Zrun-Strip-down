package p020ap;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2523b;
import co.C2524c;
import gp.C14075a;
import gp.EnumC14078d;
import gp.InterfaceC14076b;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.C15521p;
import kotlin.jvm.internal.C15526s;
import kotlin.reflect.InterfaceC15541g;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import no.InterfaceC16572q;
import p002a1.C0063b;
import p290dp.AbstractC13179b0;
import p290dp.AbstractC13180c;
import p290dp.C13178b;
import p290dp.C13181c0;
import p290dp.C13183d0;
import p290dp.C13196k;
import p290dp.C13213s0;
import p290dp.C13218x;
import p314eo.AbstractC13433d;
import p314eo.C13431b;
import p314eo.C13437h;
import p314eo.InterfaceC13435f;
import p348g7.C13877d;
import p614rp.C18237m;
import p614rp.C18248r0;
import p614rp.C18254u0;
import p687vo.C19618i0;
import p739xn.C20220e;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;
import p765yn.C20803r;
import p766yo.C20850h2;
import p766yo.C20876n;
import p766yo.C20884p;
import p766yo.InterfaceC20861j3;
import p766yo.InterfaceC20867l;
import retrofit2.C18109a0;

/* JADX INFO: renamed from: ap.e */
/* JADX INFO: loaded from: classes5.dex */
public class C1309e<E> implements InterfaceC1311g<E> {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicLongFieldUpdater f6153d = AtomicLongFieldUpdater.newUpdater(C1309e.class, "sendersAndCloseStatus$volatile");

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicLongFieldUpdater f6154e = AtomicLongFieldUpdater.newUpdater(C1309e.class, "receivers$volatile");

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicLongFieldUpdater f6155f = AtomicLongFieldUpdater.newUpdater(C1309e.class, "bufferEnd$volatile");

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ AtomicLongFieldUpdater f6156g = AtomicLongFieldUpdater.newUpdater(C1309e.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6157h = AtomicReferenceFieldUpdater.newUpdater(C1309e.class, Object.class, "sendSegment$volatile");

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6158i = AtomicReferenceFieldUpdater.newUpdater(C1309e.class, Object.class, "receiveSegment$volatile");

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6159j = AtomicReferenceFieldUpdater.newUpdater(C1309e.class, Object.class, "bufferEndSegment$volatile");

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6160k = AtomicReferenceFieldUpdater.newUpdater(C1309e.class, Object.class, "_closeCause$volatile");

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6161l = AtomicReferenceFieldUpdater.newUpdater(C1309e.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* JADX INFO: renamed from: a */
    public final int f6162a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16567l<E, C20221e0> f6163b;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;

    /* JADX INFO: renamed from: c */
    public final InterfaceC16572q<InterfaceC14076b<?>, Object, Object, InterfaceC16572q<Throwable, Object, InterfaceC2018i, C20221e0>> f6164c;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* JADX INFO: renamed from: ap.e$a */
    public final class a implements InterfaceC1313i<E>, InterfaceC20861j3 {

        /* JADX INFO: renamed from: a */
        public Object f6165a = C1310f.f6193p;

        /* JADX INFO: renamed from: b */
        public C20876n<? super Boolean> f6166b;

        public a() {
        }

        @Override // p766yo.InterfaceC20861j3
        /* JADX INFO: renamed from: a */
        public void mo7059a(AbstractC13179b0<?> abstractC13179b0, int i10) {
            C20876n<? super Boolean> c20876n = this.f6166b;
            if (c20876n != null) {
                c20876n.mo7059a(abstractC13179b0, i10);
            }
        }

        @Override // p020ap.InterfaceC1313i
        /* JADX INFO: renamed from: b */
        public Object mo7060b(InterfaceC2014e<? super Boolean> interfaceC2014e) throws Throwable {
            C1317m<E> c1317mM7012U;
            boolean zM7062g = true;
            if (this.f6165a == C1310f.f6193p || this.f6165a == C1310f.m7097z()) {
                C1309e<E> c1309e = C1309e.this;
                C1317m<E> c1317m = (C1317m) C1309e.m6958d0().get(c1309e);
                while (!c1309e.m7045r0()) {
                    long andIncrement = C1309e.m6959e0().getAndIncrement(c1309e);
                    int i10 = C1310f.f6179b;
                    long j10 = andIncrement / ((long) i10);
                    int i11 = (int) (andIncrement % ((long) i10));
                    if (c1317m.f74279c != j10) {
                        c1317mM7012U = c1309e.m7012U(j10, c1317m);
                        if (c1317mM7012U == null) {
                            continue;
                        }
                    } else {
                        c1317mM7012U = c1317m;
                    }
                    Object objM7027d1 = c1309e.m7027d1(c1317mM7012U, i11, andIncrement, null);
                    if (objM7027d1 == C1310f.f6190m) {
                        C18248r0.m88772a("unreachable");
                        return null;
                    }
                    if (objM7027d1 == C1310f.f6192o) {
                        if (andIncrement < c1309e.m7037j0()) {
                            c1317mM7012U.m70829c();
                        }
                        c1317m = c1317mM7012U;
                    } else {
                        if (objM7027d1 == C1310f.f6191n) {
                            return m7061f(c1317mM7012U, i11, andIncrement, interfaceC2014e);
                        }
                        c1317mM7012U.m70829c();
                        this.f6165a = objM7027d1;
                    }
                }
                zM7062g = m7062g();
            }
            return C13431b.m71954a(zM7062g);
        }

        /* JADX INFO: renamed from: f */
        public final Object m7061f(C1317m<E> c1317m, int i10, long j10, InterfaceC2014e<? super Boolean> interfaceC2014e) throws Throwable {
            Boolean boolM71954a;
            InterfaceC16567l<E, C20221e0> interfaceC16567l;
            C1317m c1317mM7012U;
            C1309e<E> c1309e = C1309e.this;
            C20876n c20876nM98029b = C20884p.m98029b(C2523b.m10686c(interfaceC2014e));
            try {
                this.f6166b = c20876nM98029b;
                try {
                    Object objM7027d1 = c1309e.m7027d1(c1317m, i10, j10, this);
                    if (objM7027d1 == C1310f.f6190m) {
                        c1309e.m6997L0(this, c1317m, i10);
                    } else {
                        InterfaceC16572q interfaceC16572qM6988H = null;
                        if (objM7027d1 == C1310f.f6192o) {
                            if (j10 < c1309e.m7037j0()) {
                                c1317m.m70829c();
                            }
                            C1317m c1317m2 = (C1317m) C1309e.m6958d0().get(c1309e);
                            while (true) {
                                if (c1309e.m7045r0()) {
                                    m7063h();
                                } else {
                                    long andIncrement = C1309e.m6959e0().getAndIncrement(c1309e);
                                    int i11 = C1310f.f6179b;
                                    long j11 = andIncrement / ((long) i11);
                                    int i12 = (int) (andIncrement % ((long) i11));
                                    if (c1317m2.f74279c != j11) {
                                        c1317mM7012U = c1309e.m7012U(j11, c1317m2);
                                        if (c1317mM7012U == null) {
                                        }
                                    } else {
                                        c1317mM7012U = c1317m2;
                                    }
                                    objM7027d1 = c1309e.m7027d1(c1317mM7012U, i12, andIncrement, this);
                                    if (objM7027d1 == C1310f.f6190m) {
                                        c1309e.m6997L0(this, c1317mM7012U, i12);
                                    } else if (objM7027d1 == C1310f.f6192o) {
                                        if (andIncrement < c1309e.m7037j0()) {
                                            c1317mM7012U.m70829c();
                                        }
                                        c1317m2 = c1317mM7012U;
                                    } else {
                                        if (objM7027d1 == C1310f.f6191n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        c1317mM7012U.m70829c();
                                        this.f6165a = objM7027d1;
                                        this.f6166b = null;
                                        boolM71954a = C13431b.m71954a(true);
                                        interfaceC16567l = c1309e.f6163b;
                                        if (interfaceC16567l != null) {
                                            interfaceC16572qM6988H = c1309e.m6988H(interfaceC16567l, objM7027d1);
                                        }
                                        c20876nM98029b.mo75285o(boolM71954a, interfaceC16572qM6988H);
                                    }
                                }
                            }
                        } else {
                            c1317m.m70829c();
                            this.f6165a = objM7027d1;
                            this.f6166b = null;
                            boolM71954a = C13431b.m71954a(true);
                            interfaceC16567l = c1309e.f6163b;
                            if (interfaceC16567l != null) {
                                interfaceC16572qM6988H = c1309e.m6988H(interfaceC16567l, objM7027d1);
                            }
                            c20876nM98029b.mo75285o(boolM71954a, interfaceC16572qM6988H);
                        }
                    }
                    Object objM97990A = c20876nM98029b.m97990A();
                    if (objM97990A == C2524c.m10689f()) {
                        C13437h.m71971c(interfaceC2014e);
                    }
                    return objM97990A;
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    c20876nM98029b.m98000O();
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }

        /* JADX INFO: renamed from: g */
        public final boolean m7062g() throws Throwable {
            this.f6165a = C1310f.m7097z();
            Throwable thM7019Z = C1309e.this.m7019Z();
            if (thM7019Z == null) {
                return false;
            }
            throw C13183d0.m70844a(thM7019Z);
        }

        /* JADX INFO: renamed from: h */
        public final void m7063h() {
            C20876n<? super Boolean> c20876n = this.f6166b;
            c20876n.getClass();
            this.f6166b = null;
            this.f6165a = C1310f.m7097z();
            Throwable thM7019Z = C1309e.this.m7019Z();
            if (thM7019Z == null) {
                C20233o.a aVar = C20233o.f100018b;
                c20876n.resumeWith(C20233o.m95611b(Boolean.FALSE));
            } else {
                C20233o.a aVar2 = C20233o.f100018b;
                c20876n.resumeWith(C20233o.m95611b(C20234p.m95620a(thM7019Z)));
            }
        }

        /* JADX INFO: renamed from: i */
        public final boolean m7064i(E e10) {
            C20876n<? super Boolean> c20876n = this.f6166b;
            c20876n.getClass();
            this.f6166b = null;
            this.f6165a = e10;
            Boolean bool = Boolean.TRUE;
            C1309e<E> c1309e = C1309e.this;
            InterfaceC16567l<E, C20221e0> interfaceC16567l = c1309e.f6163b;
            return C1310f.m7070B(c20876n, bool, interfaceC16567l != null ? c1309e.m6988H(interfaceC16567l, e10) : null);
        }

        /* JADX INFO: renamed from: j */
        public final void m7065j() {
            C20876n<? super Boolean> c20876n = this.f6166b;
            c20876n.getClass();
            this.f6166b = null;
            this.f6165a = C1310f.m7097z();
            Throwable thM7019Z = C1309e.this.m7019Z();
            if (thM7019Z == null) {
                C20233o.a aVar = C20233o.f100018b;
                c20876n.resumeWith(C20233o.m95611b(Boolean.FALSE));
            } else {
                C20233o.a aVar2 = C20233o.f100018b;
                c20876n.resumeWith(C20233o.m95611b(C20234p.m95620a(thM7019Z)));
            }
        }

        @Override // p020ap.InterfaceC1313i
        public E next() throws Throwable {
            E e10 = (E) this.f6165a;
            if (e10 == C1310f.f6193p) {
                C18248r0.m88772a("`hasNext()` has not been invoked");
                return null;
            }
            this.f6165a = C1310f.f6193p;
            if (e10 != C1310f.m7097z()) {
                return e10;
            }
            throw C13183d0.m70844a(C1309e.this.m7025c0());
        }
    }

    /* JADX INFO: renamed from: ap.e$b */
    public static final class b implements InterfaceC20861j3 {
        /* JADX INFO: renamed from: b */
        public final InterfaceC20867l<Boolean> m7066b() {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ap.e$c */
    public /* synthetic */ class c extends C15521p implements InterfaceC16572q<Throwable, E, InterfaceC2018i, C20221e0> {
        public c(Object obj) {
            super(3, obj, C1309e.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        /* JADX INFO: renamed from: i */
        public final void m7067i(Throwable th2, E e10, InterfaceC2018i interfaceC2018i) throws IllegalAccessException, InvocationTargetException {
            ((C1309e) this.receiver).m6983D0(th2, e10, interfaceC2018i);
        }

        @Override // no.InterfaceC16572q
        public /* bridge */ /* synthetic */ C20221e0 invoke(Throwable th2, Object obj, InterfaceC2018i interfaceC2018i) throws IllegalAccessException, InvocationTargetException {
            m7067i(th2, obj, interfaceC2018i);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ap.e$d */
    public /* synthetic */ class d extends C15521p implements InterfaceC16572q<Throwable, C1315k<? extends E>, InterfaceC2018i, C20221e0> {
        public d(Object obj) {
            super(3, obj, C1309e.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        /* JADX INFO: renamed from: i */
        public final void m7068i(Throwable th2, Object obj, InterfaceC2018i interfaceC2018i) throws IllegalAccessException, InvocationTargetException {
            ((C1309e) this.receiver).m6982C0(th2, obj, interfaceC2018i);
        }

        @Override // no.InterfaceC16572q
        public /* bridge */ /* synthetic */ C20221e0 invoke(Throwable th2, Object obj, InterfaceC2018i interfaceC2018i) throws IllegalAccessException, InvocationTargetException {
            m7068i(th2, ((C1315k) obj).m7116l(), interfaceC2018i);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: ap.e$e */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.channels.BufferedChannel", m71961f = "BufferedChannel.kt", m71962l = {759}, m71963m = "receiveCatching-JP2dKIU$suspendImpl")
    public static final class e<E> extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public /* synthetic */ Object f6168h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C1309e<E> f6169i;

        /* JADX INFO: renamed from: j */
        public int f6170j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C1309e<E> c1309e, InterfaceC2014e<? super e> interfaceC2014e) {
            super(interfaceC2014e);
            this.f6169i = c1309e;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.f6168h = obj;
            this.f6170j |= Integer.MIN_VALUE;
            Object objM6950O0 = C1309e.m6950O0(this.f6169i, this);
            return objM6950O0 == C2524c.m10689f() ? objM6950O0 : C1315k.m7106b(objM6950O0);
        }
    }

    /* JADX INFO: renamed from: ap.e$f */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.channels.BufferedChannel", m71961f = "BufferedChannel.kt", m71962l = {3117}, m71963m = "receiveCatchingOnNoWaiterSuspend-GKJJFZk")
    public static final class f extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f6171h;

        /* JADX INFO: renamed from: i */
        public Object f6172i;

        /* JADX INFO: renamed from: j */
        public int f6173j;

        /* JADX INFO: renamed from: k */
        public long f6174k;

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f6175l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C1309e<E> f6176m;

        /* JADX INFO: renamed from: n */
        public int f6177n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C1309e<E> c1309e, InterfaceC2014e<? super f> interfaceC2014e) {
            super(interfaceC2014e);
            this.f6176m = c1309e;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.f6175l = obj;
            this.f6177n |= Integer.MIN_VALUE;
            Object objM7003P0 = this.f6176m.m7003P0(null, 0, 0L, this);
            return objM7003P0 == C2524c.m10689f() ? objM7003P0 : C1315k.m7106b(objM7003P0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1309e(int i10, InterfaceC16567l<? super E, C20221e0> interfaceC16567l) {
        this.f6162a = i10;
        this.f6163b = interfaceC16567l;
        if (i10 < 0) {
            C18254u0.m88793a("Invalid channel capacity: ", i10, ", should be >=0");
            throw null;
        }
        this.bufferEnd$volatile = C1310f.m7069A(i10);
        this.completedExpandBuffersAndPauseFlag$volatile = m7016X();
        C1317m c1317m = new C1317m(0L, null, this, 3);
        this.sendSegment$volatile = c1317m;
        this.receiveSegment$volatile = c1317m;
        if (m7052w0()) {
            c1317m = C1310f.f6178a;
            c1317m.getClass();
        }
        this.bufferEndSegment$volatile = c1317m;
        this.f6164c = interfaceC16567l != 0 ? new InterfaceC16572q() { // from class: ap.b
            @Override // no.InterfaceC16572q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C1309e.m6957d(this.f6147a, (InterfaceC14076b) obj, obj2, obj3);
            }
        } : null;
        this._closeCause$volatile = C1310f.f6196s;
    }

    /* JADX INFO: renamed from: N0 */
    public static /* synthetic */ <E> Object m6949N0(C1309e<E> c1309e, InterfaceC2014e<? super E> interfaceC2014e) throws Throwable {
        C1317m<E> c1317m;
        C1317m<E> c1317m2 = (C1317m) m6958d0().get(c1309e);
        while (!c1309e.m7045r0()) {
            long andIncrement = m6959e0().getAndIncrement(c1309e);
            int i10 = C1310f.f6179b;
            long j10 = andIncrement / ((long) i10);
            int i11 = (int) (andIncrement % ((long) i10));
            if (c1317m2.f74279c != j10) {
                C1317m<E> c1317mM7012U = c1309e.m7012U(j10, c1317m2);
                if (c1317mM7012U == null) {
                    continue;
                } else {
                    c1317m = c1317mM7012U;
                }
            } else {
                c1317m = c1317m2;
            }
            C1309e<E> c1309e2 = c1309e;
            Object objM7027d1 = c1309e2.m7027d1(c1317m, i11, andIncrement, null);
            if (objM7027d1 == C1310f.f6190m) {
                C18248r0.m88772a("unexpected");
                return null;
            }
            if (objM7027d1 != C1310f.f6192o) {
                if (objM7027d1 == C1310f.f6191n) {
                    return c1309e2.m7005Q0(c1317m, i11, andIncrement, interfaceC2014e);
                }
                c1317m.m70829c();
                return objM7027d1;
            }
            if (andIncrement < c1309e2.m7037j0()) {
                c1317m.m70829c();
            }
            c1309e = c1309e2;
            c1317m2 = c1317m;
        }
        throw C13183d0.m70844a(c1309e.m7025c0());
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: O0 */
    public static /* synthetic */ <E> Object m6950O0(C1309e<E> c1309e, InterfaceC2014e<? super C1315k<? extends E>> interfaceC2014e) throws Throwable {
        e eVar;
        C1317m<E> c1317m;
        if (interfaceC2014e instanceof e) {
            eVar = (e) interfaceC2014e;
            int i10 = eVar.f6170j;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f6170j = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(c1309e, interfaceC2014e);
            }
        } else {
            eVar = new e(c1309e, interfaceC2014e);
        }
        e eVar2 = eVar;
        Object obj = eVar2.f6168h;
        Object objM10689f = C2524c.m10689f();
        int i11 = eVar2.f6170j;
        if (i11 != 0) {
            if (i11 == 1) {
                C20234p.m95621b(obj);
                return ((C1315k) obj).m7116l();
            }
            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        C20234p.m95621b(obj);
        C1317m<E> c1317m2 = (C1317m) m6958d0().get(c1309e);
        while (!c1309e.m7045r0()) {
            long andIncrement = m6959e0().getAndIncrement(c1309e);
            int i12 = C1310f.f6179b;
            long j10 = andIncrement / ((long) i12);
            int i13 = (int) (andIncrement % ((long) i12));
            if (c1317m2.f74279c != j10) {
                C1317m<E> c1317mM7012U = c1309e.m7012U(j10, c1317m2);
                if (c1317mM7012U == null) {
                    continue;
                } else {
                    c1317m = c1317mM7012U;
                }
            } else {
                c1317m = c1317m2;
            }
            C1309e<E> c1309e2 = c1309e;
            Object objM7027d1 = c1309e2.m7027d1(c1317m, i13, andIncrement, null);
            if (objM7027d1 == C1310f.f6190m) {
                C18248r0.m88772a("unexpected");
                return null;
            }
            if (objM7027d1 != C1310f.f6192o) {
                if (objM7027d1 != C1310f.f6191n) {
                    c1317m.m70829c();
                    return C1315k.f6202b.m7119c(objM7027d1);
                }
                eVar2.f6170j = 1;
                Object objM7003P0 = c1309e2.m7003P0(c1317m, i13, andIncrement, eVar2);
                return objM7003P0 == objM10689f ? objM10689f : objM7003P0;
            }
            if (andIncrement < c1309e2.m7037j0()) {
                c1317m.m70829c();
            }
            c1309e = c1309e2;
            c1317m2 = c1317m;
        }
        return C1315k.f6202b.m7117a(c1309e.m7019Z());
    }

    /* JADX INFO: renamed from: V0 */
    public static /* synthetic */ <E> Object m6951V0(C1309e<E> c1309e, E e10, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws IllegalAccessException, InvocationTargetException {
        C1317m<E> c1317m;
        C1317m<E> c1317m2 = (C1317m) m6962h0().get(c1309e);
        while (true) {
            long andIncrement = m6964i0().getAndIncrement(c1309e);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zM7050u0 = c1309e.m7050u0(andIncrement);
            int i10 = C1310f.f6179b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (c1317m2.f74279c != j11) {
                C1317m<E> c1317mM7014V = c1309e.m7014V(j11, c1317m2);
                if (c1317mM7014V != null) {
                    c1317m = c1317mM7014V;
                } else if (zM7050u0) {
                    Object objM6989H0 = c1309e.m6989H0(e10, interfaceC2014e);
                    if (objM6989H0 != C2524c.m10689f()) {
                        break;
                    }
                    return objM6989H0;
                }
            } else {
                c1317m = c1317m2;
            }
            C1309e<E> c1309e2 = c1309e;
            E e11 = e10;
            int iM7032f1 = c1309e2.m7032f1(c1317m, i11, e11, j10, null, zM7050u0);
            if (iM7032f1 == 0) {
                c1317m.m70829c();
                break;
            }
            if (iM7032f1 != 1) {
                if (iM7032f1 == 2) {
                    if (!zM7050u0) {
                        break;
                    }
                    c1317m.m70824t();
                    Object objM6989H1 = c1309e2.m6989H0(e11, interfaceC2014e);
                    if (objM6989H1 != C2524c.m10689f()) {
                        break;
                    }
                    return objM6989H1;
                }
                if (iM7032f1 == 3) {
                    Object objM7015W0 = c1309e2.m7015W0(c1317m, i11, e11, j10, interfaceC2014e);
                    if (objM7015W0 != C2524c.m10689f()) {
                        break;
                    }
                    return objM7015W0;
                }
                if (iM7032f1 == 4) {
                    if (j10 < c1309e2.m7031f0()) {
                        c1317m.m70829c();
                    }
                    Object objM6989H2 = c1309e2.m6989H0(e11, interfaceC2014e);
                    if (objM6989H2 != C2524c.m10689f()) {
                        break;
                    }
                    return objM6989H2;
                }
                if (iM7032f1 == 5) {
                    c1317m.m70829c();
                }
                c1309e = c1309e2;
                c1317m2 = c1317m;
                e10 = e11;
            } else {
                break;
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: c */
    public static C20221e0 m6956c(Object obj, C1309e c1309e, InterfaceC14076b interfaceC14076b, Throwable th2, Object obj2, InterfaceC2018i interfaceC2018i) throws IllegalAccessException, InvocationTargetException {
        if (obj != C1310f.m7097z()) {
            C13218x.m70974a(c1309e.f6163b, obj, interfaceC14076b.getContext());
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC16572q m6957d(final C1309e c1309e, final InterfaceC14076b interfaceC14076b, Object obj, final Object obj2) {
        return new InterfaceC16572q() { // from class: ap.d
            @Override // no.InterfaceC16572q
            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                return C1309e.m6956c(obj2, c1309e, interfaceC14076b, (Throwable) obj3, obj4, (InterfaceC2018i) obj5);
            }
        };
    }

    /* JADX INFO: renamed from: d0 */
    public static final /* synthetic */ AtomicReferenceFieldUpdater m6958d0() {
        return f6158i;
    }

    /* JADX INFO: renamed from: e0 */
    public static final /* synthetic */ AtomicLongFieldUpdater m6959e0() {
        return f6154e;
    }

    /* JADX INFO: renamed from: g */
    public static C20221e0 m6960g(InterfaceC16567l interfaceC16567l, Object obj, Throwable th2, Object obj2, InterfaceC2018i interfaceC2018i) throws IllegalAccessException, InvocationTargetException {
        C13218x.m70974a(interfaceC16567l, obj, interfaceC2018i);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: h0 */
    public static final /* synthetic */ AtomicReferenceFieldUpdater m6962h0() {
        return f6157h;
    }

    /* JADX INFO: renamed from: i0 */
    public static final /* synthetic */ AtomicLongFieldUpdater m6964i0() {
        return f6153d;
    }

    /* JADX INFO: renamed from: n0 */
    public static /* synthetic */ void m6970n0(C1309e c1309e, long j10, int i10, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
            return;
        }
        if ((i10 & 1) != 0) {
            j10 = 1;
        }
        c1309e.m7040m0(j10);
    }

    /* JADX INFO: renamed from: A0 */
    public final void m6980A0() {
        long j10;
        long jM7094w;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6153d;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            int i10 = (int) (j10 >> 60);
            if (i10 == 0) {
                jM7094w = C1310f.m7094w(1152921504606846975L & j10, 2);
            } else if (i10 != 1) {
                return;
            } else {
                jM7094w = C1310f.m7094w(1152921504606846975L & j10, 3);
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, jM7094w));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: B0 */
    public final void m6981B0(long j10, C1317m<E> c1317m) {
        C1317m<E> c1317m2;
        C1317m<E> c1317m3;
        while (c1317m.f74279c < j10 && (c1317m3 = (C1317m) c1317m.m70832f()) != null) {
            c1317m = c1317m3;
        }
        while (true) {
            if (!c1317m.mo70822k() || (c1317m2 = (C1317m) c1317m.m70832f()) == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6159j;
                while (true) {
                    AbstractC13179b0 abstractC13179b0 = (AbstractC13179b0) atomicReferenceFieldUpdater.get(this);
                    if (abstractC13179b0.f74279c >= c1317m.f74279c) {
                        return;
                    }
                    if (!c1317m.m70825u()) {
                        break;
                    }
                    if (C0063b.m260a(atomicReferenceFieldUpdater, this, abstractC13179b0, c1317m)) {
                        if (abstractC13179b0.m70823p()) {
                            abstractC13179b0.m70837n();
                            return;
                        }
                        return;
                    } else if (c1317m.m70823p()) {
                        c1317m.m70837n();
                    }
                }
            } else {
                c1317m = c1317m2;
            }
        }
    }

    /* JADX INFO: renamed from: C0 */
    public final void m6982C0(Throwable th2, Object obj, InterfaceC2018i interfaceC2018i) throws IllegalAccessException, InvocationTargetException {
        InterfaceC16567l<E, C20221e0> interfaceC16567l = this.f6163b;
        interfaceC16567l.getClass();
        Object objM7110f = C1315k.m7110f(obj);
        objM7110f.getClass();
        C13218x.m70974a(interfaceC16567l, objM7110f, interfaceC2018i);
    }

    /* JADX INFO: renamed from: D0 */
    public final void m6983D0(Throwable th2, E e10, InterfaceC2018i interfaceC2018i) throws IllegalAccessException, InvocationTargetException {
        InterfaceC16567l<E, C20221e0> interfaceC16567l = this.f6163b;
        interfaceC16567l.getClass();
        C13218x.m70974a(interfaceC16567l, e10, interfaceC2018i);
    }

    /* JADX INFO: renamed from: E0 */
    public void m6984E0() {
    }

    /* JADX INFO: renamed from: F0 */
    public final void m6985F0(InterfaceC20867l<? super C1315k<? extends E>> interfaceC20867l) {
        C20233o.a aVar = C20233o.f100018b;
        interfaceC20867l.resumeWith(C20233o.m95611b(C1315k.m7106b(C1315k.f6202b.m7117a(m7019Z()))));
    }

    /* JADX INFO: renamed from: G */
    public final InterfaceC15541g<C20221e0> m6986G(InterfaceC16567l<? super E, C20221e0> interfaceC16567l) {
        return new c(this);
    }

    /* JADX INFO: renamed from: G0 */
    public final void m6987G0(InterfaceC20867l<? super E> interfaceC20867l) {
        C20233o.a aVar = C20233o.f100018b;
        interfaceC20867l.resumeWith(C20233o.m95611b(C20234p.m95620a(m7025c0())));
    }

    /* JADX INFO: renamed from: H */
    public final InterfaceC16572q<Throwable, Object, InterfaceC2018i, C20221e0> m6988H(final InterfaceC16567l<? super E, C20221e0> interfaceC16567l, final E e10) {
        return new InterfaceC16572q() { // from class: ap.c
            @Override // no.InterfaceC16572q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C1309e.m6960g(interfaceC16567l, e10, (Throwable) obj, obj2, (InterfaceC2018i) obj3);
            }
        };
    }

    /* JADX INFO: renamed from: H0 */
    public final Object m6989H0(E e10, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws IllegalAccessException, InvocationTargetException {
        C13213s0 c13213s0M70976c;
        C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
        c20876n.m97993G();
        InterfaceC16567l<E, C20221e0> interfaceC16567l = this.f6163b;
        if (interfaceC16567l == null || (c13213s0M70976c = C13218x.m70976c(interfaceC16567l, e10, null, 2, null)) == null) {
            Throwable thM7033g0 = m7033g0();
            C20233o.a aVar = C20233o.f100018b;
            c20876n.resumeWith(C20233o.m95611b(C20234p.m95620a(thM7033g0)));
        } else {
            C20220e.m95598a(c13213s0M70976c, m7033g0());
            C20233o.a aVar2 = C20233o.f100018b;
            c20876n.resumeWith(C20233o.m95611b(C20234p.m95620a(c13213s0M70976c)));
        }
        Object objM97990A = c20876n.m97990A();
        if (objM97990A == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97990A == C2524c.m10689f() ? objM97990A : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: I */
    public final InterfaceC15541g<C20221e0> m6990I(InterfaceC16567l<? super E, C20221e0> interfaceC16567l) {
        return new d(this);
    }

    /* JADX INFO: renamed from: I0 */
    public final void m6991I0(E e10, InterfaceC20867l<? super C20221e0> interfaceC20867l) throws IllegalAccessException, InvocationTargetException {
        InterfaceC16567l<E, C20221e0> interfaceC16567l = this.f6163b;
        if (interfaceC16567l != null) {
            C13218x.m70974a(interfaceC16567l, e10, interfaceC20867l.getContext());
        }
        Throwable thM7033g0 = m7033g0();
        C20233o.a aVar = C20233o.f100018b;
        interfaceC20867l.resumeWith(C20233o.m95611b(C20234p.m95620a(thM7033g0)));
    }

    /* JADX INFO: renamed from: J */
    public final boolean m6992J(long j10) {
        return j10 < m7016X() || j10 < m7031f0() + ((long) this.f6162a);
    }

    /* JADX INFO: renamed from: J0 */
    public void m6993J0() {
    }

    /* JADX INFO: renamed from: K */
    public boolean m6994K(Throwable th2) {
        if (th2 == null) {
            th2 = new CancellationException("Channel was cancelled");
        }
        return m7000N(th2, true);
    }

    /* JADX INFO: renamed from: K0 */
    public void m6995K0() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: L */
    public final void m6996L(C1317m<E> c1317m, long j10) {
        Object objM70881b = C13196k.m70881b(null, 1, null);
        loop0: while (c1317m != null) {
            for (int i10 = C1310f.f6179b - 1; -1 < i10; i10--) {
                if ((c1317m.f74279c * ((long) C1310f.f6179b)) + ((long) i10) < j10) {
                    break loop0;
                }
                while (true) {
                    Object objM7122B = c1317m.m7122B(i10);
                    if (objM7122B != null && objM7122B != C1310f.f6182e) {
                        if (!(objM7122B instanceof C1305a0)) {
                            if (!(objM7122B instanceof InterfaceC20861j3)) {
                                break;
                            }
                            if (c1317m.m7130v(i10, objM7122B, C1310f.m7097z())) {
                                objM70881b = C13196k.m70882c(objM70881b, objM7122B);
                                c1317m.m7123C(i10, true);
                                break;
                            }
                        } else {
                            if (c1317m.m7130v(i10, objM7122B, C1310f.m7097z())) {
                                objM70881b = C13196k.m70882c(objM70881b, ((C1305a0) objM7122B).f6146a);
                                c1317m.m7123C(i10, true);
                                break;
                            }
                        }
                    } else {
                        if (c1317m.m7130v(i10, objM7122B, C1310f.m7097z())) {
                            c1317m.m70824t();
                            break;
                        }
                    }
                }
            }
            c1317m = (C1317m) c1317m.m70834h();
        }
        if (objM70881b != null) {
            if (!(objM70881b instanceof ArrayList)) {
                m7009S0((InterfaceC20861j3) objM70881b);
                return;
            }
            ArrayList arrayList = (ArrayList) objM70881b;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                m7009S0((InterfaceC20861j3) arrayList.get(size));
            }
        }
    }

    /* JADX INFO: renamed from: L0 */
    public final void m6997L0(InterfaceC20861j3 interfaceC20861j3, C1317m<E> c1317m, int i10) {
        m6995K0();
        interfaceC20861j3.mo7059a(c1317m, i10);
    }

    /* JADX INFO: renamed from: M */
    public final C1317m<E> m6998M() {
        Object obj = f6159j.get(this);
        C1317m c1317m = (C1317m) f6157h.get(this);
        if (c1317m.f74279c > ((C1317m) obj).f74279c) {
            obj = c1317m;
        }
        C1317m c1317m2 = (C1317m) f6158i.get(this);
        if (c1317m2.f74279c > ((C1317m) obj).f74279c) {
            obj = c1317m2;
        }
        return (C1317m) C13178b.m70819b((AbstractC13180c) obj);
    }

    /* JADX INFO: renamed from: M0 */
    public final void m6999M0(InterfaceC20861j3 interfaceC20861j3, C1317m<E> c1317m, int i10) {
        interfaceC20861j3.mo7059a(c1317m, i10 + C1310f.f6179b);
    }

    /* JADX INFO: renamed from: N */
    public boolean m7000N(Throwable th2, boolean z10) {
        if (z10) {
            m7054y0();
        }
        boolean zM260a = C0063b.m260a(f6160k, this, C1310f.f6196s, th2);
        if (z10) {
            m7055z0();
        } else {
            m6980A0();
        }
        m7004Q();
        m6984E0();
        if (zM260a) {
            m7041o0();
        }
        return zM260a;
    }

    /* JADX INFO: renamed from: O */
    public final void m7001O(long j10) throws IllegalAccessException, InvocationTargetException {
        m7007R0(m7002P(j10));
    }

    /* JADX INFO: renamed from: P */
    public final C1317m<E> m7002P(long j10) {
        C1317m<E> c1317mM6998M = m6998M();
        if (mo7051v0()) {
            long jM7053x0 = m7053x0(c1317mM6998M);
            if (jM7053x0 != -1) {
                m7006R(jM7053x0);
            }
        }
        m6996L(c1317mM6998M, j10);
        return c1317mM6998M;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: P0 */
    public final Object m7003P0(C1317m<E> c1317m, int i10, long j10, InterfaceC2014e<? super C1315k<? extends E>> interfaceC2014e) throws Throwable {
        f fVar;
        C1315k c1315kM7106b;
        C1317m c1317m2;
        if (interfaceC2014e instanceof f) {
            fVar = (f) interfaceC2014e;
            int i11 = fVar.f6177n;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                fVar.f6177n = i11 - Integer.MIN_VALUE;
            } else {
                fVar = new f(this, interfaceC2014e);
            }
        } else {
            fVar = new f(this, interfaceC2014e);
        }
        Object objM97990A = fVar.f6175l;
        Object objM10689f = C2524c.m10689f();
        int i12 = fVar.f6177n;
        if (i12 == 0) {
            C20234p.m95621b(objM97990A);
            fVar.f6171h = this;
            fVar.f6172i = c1317m;
            fVar.f6173j = i10;
            fVar.f6174k = j10;
            fVar.f6177n = 1;
            C20876n c20876nM98029b = C20884p.m98029b(C2523b.m10686c(fVar));
            try {
                c20876nM98029b.getClass();
                C1326v c1326v = new C1326v(c20876nM98029b);
                try {
                    Object objM7027d1 = m7027d1(c1317m, i10, j10, c1326v);
                    if (objM7027d1 == C1310f.f6190m) {
                        m6997L0(c1326v, c1317m, i10);
                    } else {
                        InterfaceC15541g interfaceC15541gM6990I = null;
                        if (objM7027d1 == C1310f.f6192o) {
                            if (j10 < m7037j0()) {
                                c1317m.m70829c();
                            }
                            C1317m c1317m3 = (C1317m) m6958d0().get(this);
                            while (true) {
                                if (m7045r0()) {
                                    m6985F0(c20876nM98029b);
                                } else {
                                    long andIncrement = m6959e0().getAndIncrement(this);
                                    int i13 = C1310f.f6179b;
                                    long j11 = andIncrement / ((long) i13);
                                    int i14 = (int) (andIncrement % ((long) i13));
                                    if (c1317m3.f74279c != j11) {
                                        C1317m c1317mM7012U = m7012U(j11, c1317m3);
                                        if (c1317mM7012U != null) {
                                            c1317m2 = c1317mM7012U;
                                        }
                                    } else {
                                        c1317m2 = c1317m3;
                                    }
                                    Object objM7027d2 = m7027d1(c1317m2, i14, andIncrement, c1326v);
                                    C1317m c1317m4 = c1317m2;
                                    if (objM7027d2 == C1310f.f6190m) {
                                        m6997L0(c1326v, c1317m4, i14);
                                    } else if (objM7027d2 == C1310f.f6192o) {
                                        if (andIncrement < m7037j0()) {
                                            c1317m4.m70829c();
                                        }
                                        c1317m3 = c1317m4;
                                    } else {
                                        if (objM7027d2 == C1310f.f6191n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        c1317m4.m70829c();
                                        c1315kM7106b = C1315k.m7106b(C1315k.f6202b.m7119c(objM7027d2));
                                        InterfaceC16567l<E, C20221e0> interfaceC16567l = this.f6163b;
                                        if (interfaceC16567l != null) {
                                            interfaceC15541gM6990I = m6990I(interfaceC16567l);
                                        }
                                    }
                                }
                            }
                        } else {
                            c1317m.m70829c();
                            c1315kM7106b = C1315k.m7106b(C1315k.f6202b.m7119c(objM7027d1));
                            InterfaceC16567l<E, C20221e0> interfaceC16567l2 = this.f6163b;
                            if (interfaceC16567l2 != null) {
                                interfaceC15541gM6990I = m6990I(interfaceC16567l2);
                            }
                        }
                        c20876nM98029b.mo75285o(c1315kM7106b, (InterfaceC16572q) interfaceC15541gM6990I);
                    }
                    objM97990A = c20876nM98029b.m97990A();
                    if (objM97990A == C2524c.m10689f()) {
                        C13437h.m71971c(fVar);
                    }
                    if (objM97990A == objM10689f) {
                        return objM10689f;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    c20876nM98029b.m98000O();
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } else {
            if (i12 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(objM97990A);
        }
        return ((C1315k) objM97990A).m7116l();
    }

    /* JADX INFO: renamed from: Q */
    public final void m7004Q() {
        m7049t0();
    }

    /* JADX INFO: renamed from: Q0 */
    public final Object m7005Q0(C1317m<E> c1317m, int i10, long j10, InterfaceC2014e<? super E> interfaceC2014e) {
        C1317m c1317m2;
        C20876n c20876nM98029b = C20884p.m98029b(C2523b.m10686c(interfaceC2014e));
        try {
            Object objM7027d1 = m7027d1(c1317m, i10, j10, c20876nM98029b);
            if (objM7027d1 != C1310f.f6190m) {
                InterfaceC15541g interfaceC15541gM6986G = null;
                interfaceC15541gM6986G = null;
                if (objM7027d1 == C1310f.f6192o) {
                    if (j10 < m7037j0()) {
                        c1317m.m70829c();
                    }
                    C1317m c1317m3 = (C1317m) m6958d0().get(this);
                    while (true) {
                        if (m7045r0()) {
                            m6987G0(c20876nM98029b);
                            break;
                        }
                        long andIncrement = m6959e0().getAndIncrement(this);
                        int i11 = C1310f.f6179b;
                        long j11 = andIncrement / ((long) i11);
                        int i12 = (int) (andIncrement % ((long) i11));
                        if (c1317m3.f74279c != j11) {
                            C1317m c1317mM7012U = m7012U(j11, c1317m3);
                            if (c1317mM7012U != null) {
                                c1317m2 = c1317mM7012U;
                            }
                        } else {
                            c1317m2 = c1317m3;
                        }
                        objM7027d1 = m7027d1(c1317m2, i12, andIncrement, c20876nM98029b);
                        C1317m c1317m4 = c1317m2;
                        if (objM7027d1 == C1310f.f6190m) {
                            C20876n c20876n = c20876nM98029b != null ? c20876nM98029b : null;
                            if (c20876n == null) {
                                break;
                            }
                            m6997L0(c20876n, c1317m4, i12);
                            break;
                        }
                        if (objM7027d1 == C1310f.f6192o) {
                            if (andIncrement < m7037j0()) {
                                c1317m4.m70829c();
                            }
                            c1317m3 = c1317m4;
                        } else {
                            if (objM7027d1 == C1310f.f6191n) {
                                throw new IllegalStateException("unexpected");
                            }
                            c1317m4.m70829c();
                            InterfaceC16567l<E, C20221e0> interfaceC16567l = this.f6163b;
                            if (interfaceC16567l != null) {
                                interfaceC15541gM6986G = m6986G(interfaceC16567l);
                            }
                        }
                    }
                } else {
                    c1317m.m70829c();
                    InterfaceC16567l<E, C20221e0> interfaceC16567l2 = this.f6163b;
                    if (interfaceC16567l2 != null) {
                        interfaceC15541gM6986G = m6986G(interfaceC16567l2);
                    }
                }
                c20876nM98029b.mo75285o(objM7027d1, (InterfaceC16572q) interfaceC15541gM6986G);
                break;
            }
            m6997L0(c20876nM98029b, c1317m, i10);
            Object objM97990A = c20876nM98029b.m97990A();
            if (objM97990A == C2524c.m10689f()) {
                C13437h.m71971c(interfaceC2014e);
            }
            return objM97990A;
        } catch (Throwable th2) {
            c20876nM98029b.m98000O();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m7006R(long j10) {
        C1317m<E> c1317mM7012U;
        C13213s0 c13213s0M70976c;
        C1317m<E> c1317m = (C1317m) f6158i.get(this);
        while (true) {
            long j11 = f6154e.get(this);
            if (j10 < Math.max(((long) this.f6162a) + j11, m7016X())) {
                return;
            }
            if (f6154e.compareAndSet(this, j11, 1 + j11)) {
                int i10 = C1310f.f6179b;
                long j12 = j11 / ((long) i10);
                int i11 = (int) (j11 % ((long) i10));
                if (c1317m.f74279c != j12) {
                    c1317mM7012U = m7012U(j12, c1317m);
                    if (c1317mM7012U == null) {
                        continue;
                    }
                } else {
                    c1317mM7012U = c1317m;
                }
                Object objM7027d1 = m7027d1(c1317mM7012U, i11, j11, null);
                if (objM7027d1 != C1310f.f6192o) {
                    c1317mM7012U.m70829c();
                    InterfaceC16567l<E, C20221e0> interfaceC16567l = this.f6163b;
                    if (interfaceC16567l != null && (c13213s0M70976c = C13218x.m70976c(interfaceC16567l, objM7027d1, null, 2, null)) != null) {
                        throw c13213s0M70976c;
                    }
                } else if (j11 < m7037j0()) {
                    c1317mM7012U.m70829c();
                }
                c1317m = c1317mM7012U;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: R0 */
    public final void m7007R0(C1317m<E> c1317m) throws IllegalAccessException, InvocationTargetException {
        InterfaceC16567l<E, C20221e0> interfaceC16567l = this.f6163b;
        C13213s0 c13213s0M70975b = null;
        Object objM70881b = C13196k.m70881b(null, 1, null);
        loop0: do {
            for (int i10 = C1310f.f6179b - 1; -1 < i10; i10--) {
                long j10 = (c1317m.f74279c * ((long) C1310f.f6179b)) + ((long) i10);
                while (true) {
                    Object objM7122B = c1317m.m7122B(i10);
                    if (objM7122B == C1310f.f6186i) {
                        break loop0;
                    }
                    if (objM7122B != C1310f.f6181d) {
                        if (objM7122B != C1310f.f6182e && objM7122B != null) {
                            if (!(objM7122B instanceof InterfaceC20861j3) && !(objM7122B instanceof C1305a0)) {
                                if (objM7122B != C1310f.f6184g && objM7122B != C1310f.f6183f) {
                                    if (objM7122B != C1310f.f6184g) {
                                        break;
                                    }
                                } else {
                                    break loop0;
                                }
                            } else {
                                if (j10 < m7031f0()) {
                                    break loop0;
                                }
                                InterfaceC20861j3 interfaceC20861j3 = objM7122B instanceof C1305a0 ? ((C1305a0) objM7122B).f6146a : (InterfaceC20861j3) objM7122B;
                                if (c1317m.m7130v(i10, objM7122B, C1310f.m7097z())) {
                                    if (interfaceC16567l != null) {
                                        c13213s0M70975b = C13218x.m70975b(interfaceC16567l, c1317m.m7121A(i10), c13213s0M70975b);
                                    }
                                    objM70881b = C13196k.m70882c(objM70881b, interfaceC20861j3);
                                    c1317m.m7131w(i10);
                                    c1317m.m70824t();
                                    break;
                                }
                            }
                        } else {
                            if (c1317m.m7130v(i10, objM7122B, C1310f.m7097z())) {
                                c1317m.m70824t();
                                break;
                            }
                        }
                    } else {
                        if (j10 < m7031f0()) {
                            break loop0;
                        }
                        if (c1317m.m7130v(i10, objM7122B, C1310f.m7097z())) {
                            if (interfaceC16567l != null) {
                                c13213s0M70975b = C13218x.m70975b(interfaceC16567l, c1317m.m7121A(i10), c13213s0M70975b);
                            }
                            c1317m.m7131w(i10);
                            c1317m.m70824t();
                            break;
                        }
                    }
                }
            }
            c1317m = (C1317m) c1317m.m70834h();
        } while (c1317m != null);
        if (objM70881b != null) {
            if (objM70881b instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) objM70881b;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    m7011T0((InterfaceC20861j3) arrayList.get(size));
                }
            } else {
                m7011T0((InterfaceC20861j3) objM70881b);
            }
        }
        if (c13213s0M70975b != null) {
            throw c13213s0M70975b;
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m7008S() {
        if (m7052w0()) {
            return;
        }
        C1317m<E> c1317m = (C1317m) f6159j.get(this);
        while (true) {
            long andIncrement = f6155f.getAndIncrement(this);
            int i10 = C1310f.f6179b;
            long j10 = andIncrement / ((long) i10);
            if (m7037j0() <= andIncrement) {
                if (c1317m.f74279c < j10 && c1317m.m70832f() != 0) {
                    m6981B0(j10, c1317m);
                }
                m6970n0(this, 0L, 1, null);
                return;
            }
            if (c1317m.f74279c != j10) {
                C1317m<E> c1317mM7010T = m7010T(j10, c1317m, andIncrement);
                if (c1317mM7010T == null) {
                    continue;
                } else {
                    c1317m = c1317mM7010T;
                }
            }
            if (m7024b1(c1317m, (int) (andIncrement % ((long) i10)), andIncrement)) {
                m6970n0(this, 0L, 1, null);
                return;
            }
            m6970n0(this, 0L, 1, null);
        }
    }

    /* JADX INFO: renamed from: S0 */
    public final void m7009S0(InterfaceC20861j3 interfaceC20861j3) {
        m7013U0(interfaceC20861j3, true);
    }

    /* JADX INFO: renamed from: T */
    public final C1317m<E> m7010T(long j10, C1317m<E> c1317m, long j11) {
        Object objM70820c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6159j;
        InterfaceC16571p interfaceC16571p = (InterfaceC16571p) C1310f.m7096y();
        loop0: while (true) {
            objM70820c = C13178b.m70820c(c1317m, j10, interfaceC16571p);
            if (!C13181c0.m70841c(objM70820c)) {
                AbstractC13179b0 abstractC13179b0M70840b = C13181c0.m70840b(objM70820c);
                while (true) {
                    AbstractC13179b0 abstractC13179b0 = (AbstractC13179b0) atomicReferenceFieldUpdater.get(this);
                    if (abstractC13179b0.f74279c >= abstractC13179b0M70840b.f74279c) {
                        break loop0;
                    }
                    if (!abstractC13179b0M70840b.m70825u()) {
                        break;
                    }
                    if (C0063b.m260a(atomicReferenceFieldUpdater, this, abstractC13179b0, abstractC13179b0M70840b)) {
                        if (!abstractC13179b0.m70823p()) {
                            break loop0;
                        }
                        abstractC13179b0.m70837n();
                        break loop0;
                    }
                    if (abstractC13179b0M70840b.m70823p()) {
                        abstractC13179b0M70840b.m70837n();
                    }
                }
            } else {
                break;
            }
        }
        if (C13181c0.m70841c(objM70820c)) {
            m7004Q();
            m6981B0(j10, c1317m);
            m6970n0(this, 0L, 1, null);
            return null;
        }
        C1317m<E> c1317m2 = (C1317m) C13181c0.m70840b(objM70820c);
        if (c1317m2.f74279c <= j10) {
            return c1317m2;
        }
        long j12 = c1317m2.f74279c;
        int i10 = C1310f.f6179b;
        if (f6155f.compareAndSet(this, j11 + 1, j12 * ((long) i10))) {
            m7040m0((c1317m2.f74279c * ((long) i10)) - j11);
        } else {
            m6970n0(this, 0L, 1, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: T0 */
    public final void m7011T0(InterfaceC20861j3 interfaceC20861j3) {
        m7013U0(interfaceC20861j3, false);
    }

    /* JADX INFO: renamed from: U */
    public final C1317m<E> m7012U(long j10, C1317m<E> c1317m) {
        Object objM70820c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6158i;
        InterfaceC16571p interfaceC16571p = (InterfaceC16571p) C1310f.m7096y();
        loop0: while (true) {
            objM70820c = C13178b.m70820c(c1317m, j10, interfaceC16571p);
            if (!C13181c0.m70841c(objM70820c)) {
                AbstractC13179b0 abstractC13179b0M70840b = C13181c0.m70840b(objM70820c);
                while (true) {
                    AbstractC13179b0 abstractC13179b0 = (AbstractC13179b0) atomicReferenceFieldUpdater.get(this);
                    if (abstractC13179b0.f74279c >= abstractC13179b0M70840b.f74279c) {
                        break loop0;
                    }
                    if (!abstractC13179b0M70840b.m70825u()) {
                        break;
                    }
                    if (C0063b.m260a(atomicReferenceFieldUpdater, this, abstractC13179b0, abstractC13179b0M70840b)) {
                        if (!abstractC13179b0.m70823p()) {
                            break loop0;
                        }
                        abstractC13179b0.m70837n();
                        break loop0;
                    }
                    if (abstractC13179b0M70840b.m70823p()) {
                        abstractC13179b0M70840b.m70837n();
                    }
                }
            } else {
                break;
            }
        }
        if (C13181c0.m70841c(objM70820c)) {
            m7004Q();
            if (c1317m.f74279c * ((long) C1310f.f6179b) < m7037j0()) {
                c1317m.m70829c();
            }
            return null;
        }
        C1317m<E> c1317m2 = (C1317m) C13181c0.m70840b(objM70820c);
        if (!m7052w0() && j10 <= m7016X() / ((long) C1310f.f6179b)) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f6159j;
            while (true) {
                AbstractC13179b0 abstractC13179b1 = (AbstractC13179b0) atomicReferenceFieldUpdater2.get(this);
                if (abstractC13179b1.f74279c >= c1317m2.f74279c || !c1317m2.m70825u()) {
                    break;
                }
                if (C0063b.m260a(atomicReferenceFieldUpdater2, this, abstractC13179b1, c1317m2)) {
                    if (!abstractC13179b1.m70823p()) {
                        break;
                    }
                    abstractC13179b1.m70837n();
                    break;
                }
                if (c1317m2.m70823p()) {
                    c1317m2.m70837n();
                }
            }
        }
        long j11 = c1317m2.f74279c;
        if (j11 <= j10) {
            return c1317m2;
        }
        int i10 = C1310f.f6179b;
        m7035h1(j11 * ((long) i10));
        if (c1317m2.f74279c * ((long) i10) < m7037j0()) {
            c1317m2.m70829c();
        }
        return null;
    }

    /* JADX INFO: renamed from: U0 */
    public final void m7013U0(InterfaceC20861j3 interfaceC20861j3, boolean z10) {
        if (interfaceC20861j3 instanceof b) {
            InterfaceC20867l<Boolean> interfaceC20867lM7066b = ((b) interfaceC20861j3).m7066b();
            C20233o.a aVar = C20233o.f100018b;
            interfaceC20867lM7066b.resumeWith(C20233o.m95611b(Boolean.FALSE));
            return;
        }
        if (interfaceC20861j3 instanceof InterfaceC20867l) {
            InterfaceC2014e interfaceC2014e = (InterfaceC2014e) interfaceC20861j3;
            C20233o.a aVar2 = C20233o.f100018b;
            interfaceC2014e.resumeWith(C20233o.m95611b(C20234p.m95620a(z10 ? m7025c0() : m7033g0())));
        } else if (interfaceC20861j3 instanceof C1326v) {
            C20876n<C1315k<? extends E>> c20876n = ((C1326v) interfaceC20861j3).f6210a;
            C20233o.a aVar3 = C20233o.f100018b;
            c20876n.resumeWith(C20233o.m95611b(C1315k.m7106b(C1315k.f6202b.m7117a(m7019Z()))));
        } else if (interfaceC20861j3 instanceof a) {
            ((a) interfaceC20861j3).m7065j();
        } else if (interfaceC20861j3 instanceof InterfaceC14076b) {
            ((InterfaceC14076b) interfaceC20861j3).mo74047d(this, C1310f.m7097z());
        } else {
            C20850h2.m97858a("Unexpected waiter: ", interfaceC20861j3);
        }
    }

    /* JADX INFO: renamed from: V */
    public final C1317m<E> m7014V(long j10, C1317m<E> c1317m) {
        Object objM70820c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6157h;
        InterfaceC16571p interfaceC16571p = (InterfaceC16571p) C1310f.m7096y();
        loop0: while (true) {
            objM70820c = C13178b.m70820c(c1317m, j10, interfaceC16571p);
            if (!C13181c0.m70841c(objM70820c)) {
                AbstractC13179b0 abstractC13179b0M70840b = C13181c0.m70840b(objM70820c);
                while (true) {
                    AbstractC13179b0 abstractC13179b0 = (AbstractC13179b0) atomicReferenceFieldUpdater.get(this);
                    if (abstractC13179b0.f74279c >= abstractC13179b0M70840b.f74279c) {
                        break loop0;
                    }
                    if (!abstractC13179b0M70840b.m70825u()) {
                        break;
                    }
                    if (C0063b.m260a(atomicReferenceFieldUpdater, this, abstractC13179b0, abstractC13179b0M70840b)) {
                        if (!abstractC13179b0.m70823p()) {
                            break loop0;
                        }
                        abstractC13179b0.m70837n();
                        break loop0;
                    }
                    if (abstractC13179b0M70840b.m70823p()) {
                        abstractC13179b0M70840b.m70837n();
                    }
                }
            } else {
                break;
            }
        }
        if (C13181c0.m70841c(objM70820c)) {
            m7004Q();
            if (c1317m.f74279c * ((long) C1310f.f6179b) < m7031f0()) {
                c1317m.m70829c();
            }
            return null;
        }
        C1317m<E> c1317m2 = (C1317m) C13181c0.m70840b(objM70820c);
        long j11 = c1317m2.f74279c;
        if (j11 <= j10) {
            return c1317m2;
        }
        int i10 = C1310f.f6179b;
        m7036i1(j11 * ((long) i10));
        if (c1317m2.f74279c * ((long) i10) < m7031f0()) {
            c1317m2.m70829c();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x00fe  */
    /* JADX INFO: renamed from: W0 */
    public final Object m7015W0(C1317m<E> c1317m, int i10, E e10, long j10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        C20221e0 c20221e0;
        Object objM97990A;
        C1317m c1317mM7014V;
        C20876n c20876nM98029b = C20884p.m98029b(C2523b.m10686c(interfaceC2014e));
        try {
            int iM7032f1 = m7032f1(c1317m, i10, e10, j10, c20876nM98029b, false);
            if (iM7032f1 == 0) {
                c1317m.m70829c();
                C20233o.a aVar = C20233o.f100018b;
                c20221e0 = C20221e0.f100007a;
            } else {
                if (iM7032f1 != 1) {
                    if (iM7032f1 != 2) {
                        if (iM7032f1 != 4) {
                            String str = "unexpected";
                            if (iM7032f1 != 5) {
                                throw new IllegalStateException("unexpected");
                            }
                            c1317m.m70829c();
                            C1317m c1317m2 = (C1317m) m6962h0().get(this);
                            while (true) {
                                long andIncrement = m6964i0().getAndIncrement(this);
                                long j11 = 1152921504606846975L & andIncrement;
                                boolean zM7050u0 = m7050u0(andIncrement);
                                int i11 = C1310f.f6179b;
                                long j12 = j11 / ((long) i11);
                                int i12 = (int) (j11 % ((long) i11));
                                str = str;
                                if (c1317m2.f74279c != j12) {
                                    c1317mM7014V = m7014V(j12, c1317m2);
                                    if (c1317mM7014V == null) {
                                        if (zM7050u0) {
                                        }
                                    }
                                } else {
                                    c1317mM7014V = c1317m2;
                                }
                                int iM7032f2 = m7032f1(c1317mM7014V, i12, e10, j11, c20876nM98029b, zM7050u0);
                                if (iM7032f2 == 0) {
                                    c1317mM7014V.m70829c();
                                    C20233o.a aVar2 = C20233o.f100018b;
                                    c20221e0 = C20221e0.f100007a;
                                } else if (iM7032f2 == 1) {
                                    C20233o.a aVar3 = C20233o.f100018b;
                                    c20221e0 = C20221e0.f100007a;
                                } else if (iM7032f2 == 2) {
                                    if (!zM7050u0) {
                                        C20876n c20876n = c20876nM98029b != null ? c20876nM98029b : null;
                                        if (c20876n == null) {
                                            break;
                                        }
                                        m6999M0(c20876n, c1317mM7014V, i12);
                                        break;
                                    }
                                    c1317mM7014V.m70824t();
                                } else {
                                    if (iM7032f2 == 3) {
                                        throw new IllegalStateException(str);
                                    }
                                    if (iM7032f2 != 4) {
                                        if (iM7032f2 == 5) {
                                            c1317mM7014V.m70829c();
                                        }
                                        c1317m2 = c1317mM7014V;
                                    } else if (j11 < m7031f0()) {
                                        c1317mM7014V.m70829c();
                                    }
                                }
                            }
                        } else if (j10 < m7031f0()) {
                            c1317m.m70829c();
                        }
                        m6991I0(e10, c20876nM98029b);
                        break;
                    } else {
                        m6999M0(c20876nM98029b, c1317m, i10);
                    }
                    objM97990A = c20876nM98029b.m97990A();
                    if (objM97990A == C2524c.m10689f()) {
                        C13437h.m71971c(interfaceC2014e);
                    }
                    if (objM97990A == C2524c.m10689f()) {
                        return objM97990A;
                    }
                    return C20221e0.f100007a;
                }
                C20233o.a aVar4 = C20233o.f100018b;
                c20221e0 = C20221e0.f100007a;
            }
            c20876nM98029b.resumeWith(C20233o.m95611b(c20221e0));
            objM97990A = c20876nM98029b.m97990A();
            if (objM97990A == C2524c.m10689f()) {
                C13437h.m71971c(interfaceC2014e);
            }
            if (objM97990A == C2524c.m10689f()) {
                return objM97990A;
            }
            return C20221e0.f100007a;
        } catch (Throwable th2) {
            c20876nM98029b.m98000O();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: X */
    public final long m7016X() {
        return f6155f.get(this);
    }

    /* JADX INFO: renamed from: X0 */
    public final boolean m7017X0(long j10) {
        if (m7050u0(j10)) {
            return false;
        }
        return !m6992J(j10 & 1152921504606846975L);
    }

    /* JADX INFO: renamed from: Y0 */
    public final boolean m7018Y0(Object obj, E e10) {
        if (obj instanceof InterfaceC14076b) {
            return ((InterfaceC14076b) obj).mo74047d(this, e10);
        }
        if (obj instanceof C1326v) {
            C20876n<C1315k<? extends E>> c20876n = ((C1326v) obj).f6210a;
            C1315k c1315kM7106b = C1315k.m7106b(C1315k.f6202b.m7119c(e10));
            InterfaceC16567l<E, C20221e0> interfaceC16567l = this.f6163b;
            return C1310f.m7070B(c20876n, c1315kM7106b, (InterfaceC16572q) (interfaceC16567l != null ? m6990I(interfaceC16567l) : null));
        }
        if (obj instanceof a) {
            return ((a) obj).m7064i(e10);
        }
        if (!(obj instanceof InterfaceC20867l)) {
            C20850h2.m97858a("Unexpected receiver type: ", obj);
            return false;
        }
        InterfaceC20867l interfaceC20867l = (InterfaceC20867l) obj;
        InterfaceC16567l<E, C20221e0> interfaceC16567l2 = this.f6163b;
        return C1310f.m7070B(interfaceC20867l, e10, (InterfaceC16572q) (interfaceC16567l2 != null ? m6986G(interfaceC16567l2) : null));
    }

    /* JADX INFO: renamed from: Z */
    public final Throwable m7019Z() {
        return (Throwable) f6160k.get(this);
    }

    /* JADX INFO: renamed from: Z0 */
    public final boolean m7020Z0(Object obj, C1317m<E> c1317m, int i10) {
        if (obj instanceof InterfaceC20867l) {
            return C1310f.m7071C((InterfaceC20867l) obj, C20221e0.f100007a, null, 2, null);
        }
        if (obj instanceof InterfaceC14076b) {
            EnumC14078d enumC14078dM74049g = ((C14075a) obj).m74049g(this, C20221e0.f100007a);
            if (enumC14078dM74049g == EnumC14078d.REREGISTER) {
                c1317m.m7131w(i10);
            }
            return enumC14078dM74049g == EnumC14078d.SUCCESSFUL;
        }
        if (obj instanceof b) {
            return C1310f.m7071C(((b) obj).m7066b(), Boolean.TRUE, null, 2, null);
        }
        C20850h2.m97858a("Unexpected waiter: ", obj);
        return false;
    }

    @Override // p020ap.InterfaceC1328x
    /* JADX INFO: renamed from: a */
    public Object mo7021a(E e10) {
        C1317m c1317m;
        if (m7017X0(f6153d.get(this))) {
            return C1315k.f6202b.m7118b();
        }
        Object obj = C1310f.f6187j;
        C1317m c1317m2 = (C1317m) m6962h0().get(this);
        while (true) {
            long andIncrement = m6964i0().getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zM7050u0 = m7050u0(andIncrement);
            int i10 = C1310f.f6179b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (c1317m2.f74279c != j11) {
                C1317m c1317mM7014V = m7014V(j11, c1317m2);
                if (c1317mM7014V != null) {
                    c1317m = c1317mM7014V;
                } else if (zM7050u0) {
                    return C1315k.f6202b.m7117a(m7033g0());
                }
            } else {
                c1317m = c1317m2;
            }
            int iM7032f1 = m7032f1(c1317m, i11, e10, j10, obj, zM7050u0);
            c1317m2 = c1317m;
            if (iM7032f1 == 0) {
                c1317m2.m70829c();
                return C1315k.f6202b.m7119c(C20221e0.f100007a);
            }
            if (iM7032f1 == 1) {
                return C1315k.f6202b.m7119c(C20221e0.f100007a);
            }
            if (iM7032f1 == 2) {
                if (zM7050u0) {
                    c1317m2.m70824t();
                    return C1315k.f6202b.m7117a(m7033g0());
                }
                InterfaceC20861j3 interfaceC20861j3 = obj instanceof InterfaceC20861j3 ? (InterfaceC20861j3) obj : null;
                if (interfaceC20861j3 != null) {
                    m6999M0(interfaceC20861j3, c1317m2, i11);
                }
                c1317m2.m70824t();
                return C1315k.f6202b.m7118b();
            }
            if (iM7032f1 == 3) {
                C18248r0.m88772a("unexpected");
                return null;
            }
            if (iM7032f1 == 4) {
                if (j10 < m7031f0()) {
                    c1317m2.m70829c();
                }
                return C1315k.f6202b.m7117a(m7033g0());
            }
            if (iM7032f1 == 5) {
                c1317m2.m70829c();
            }
            e10 = e10;
        }
    }

    /* JADX INFO: renamed from: a1 */
    public final Object m7022a1(E e10) {
        C1317m c1317mM7014V;
        Object obj = C1310f.f6181d;
        C1317m c1317m = (C1317m) m6962h0().get(this);
        while (true) {
            long andIncrement = m6964i0().getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zM7050u0 = m7050u0(andIncrement);
            int i10 = C1310f.f6179b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (c1317m.f74279c != j11) {
                c1317mM7014V = m7014V(j11, c1317m);
                if (c1317mM7014V == null) {
                    if (zM7050u0) {
                        return C1315k.f6202b.m7117a(m7033g0());
                    }
                }
            } else {
                c1317mM7014V = c1317m;
            }
            E e11 = e10;
            int iM7032f1 = m7032f1(c1317mM7014V, i11, e11, j10, obj, zM7050u0);
            c1317m = c1317mM7014V;
            if (iM7032f1 == 0) {
                c1317m.m70829c();
                return C1315k.f6202b.m7119c(C20221e0.f100007a);
            }
            if (iM7032f1 == 1) {
                return C1315k.f6202b.m7119c(C20221e0.f100007a);
            }
            if (iM7032f1 == 2) {
                if (zM7050u0) {
                    c1317m.m70824t();
                    return C1315k.f6202b.m7117a(m7033g0());
                }
                InterfaceC20861j3 interfaceC20861j3 = obj instanceof InterfaceC20861j3 ? (InterfaceC20861j3) obj : null;
                if (interfaceC20861j3 != null) {
                    m6999M0(interfaceC20861j3, c1317m, i11);
                }
                m7006R((c1317m.f74279c * ((long) i10)) + ((long) i11));
                return C1315k.f6202b.m7119c(C20221e0.f100007a);
            }
            if (iM7032f1 == 3) {
                C18248r0.m88772a("unexpected");
                return null;
            }
            if (iM7032f1 == 4) {
                if (j10 < m7031f0()) {
                    c1317m.m70829c();
                }
                return C1315k.f6202b.m7117a(m7033g0());
            }
            if (iM7032f1 == 5) {
                c1317m.m70829c();
            }
            e10 = e11;
        }
    }

    @Override // p020ap.InterfaceC1328x
    /* JADX INFO: renamed from: b */
    public boolean mo7023b(Throwable th2) {
        return m7000N(th2, false);
    }

    /* JADX INFO: renamed from: b1 */
    public final boolean m7024b1(C1317m<E> c1317m, int i10, long j10) {
        Object objM7122B = c1317m.m7122B(i10);
        if (!(objM7122B instanceof InterfaceC20861j3) || j10 < f6154e.get(this) || !c1317m.m7130v(i10, objM7122B, C1310f.f6184g)) {
            return m7026c1(c1317m, i10, j10);
        }
        if (m7020Z0(objM7122B, c1317m, i10)) {
            c1317m.m7126F(i10, C1310f.f6181d);
            return true;
        }
        c1317m.m7126F(i10, C1310f.f6187j);
        c1317m.m7123C(i10, false);
        return false;
    }

    /* JADX INFO: renamed from: c0 */
    public final Throwable m7025c0() {
        Throwable thM7019Z = m7019Z();
        return thM7019Z == null ? new C1320p("Channel was closed") : thM7019Z;
    }

    /* JADX INFO: renamed from: c1 */
    public final boolean m7026c1(C1317m<E> c1317m, int i10, long j10) {
        while (true) {
            Object objM7122B = c1317m.m7122B(i10);
            if (objM7122B instanceof InterfaceC20861j3) {
                if (j10 < f6154e.get(this)) {
                    if (c1317m.m7130v(i10, objM7122B, new C1305a0((InterfaceC20861j3) objM7122B))) {
                        return true;
                    }
                } else if (c1317m.m7130v(i10, objM7122B, C1310f.f6184g)) {
                    if (m7020Z0(objM7122B, c1317m, i10)) {
                        c1317m.m7126F(i10, C1310f.f6181d);
                        return true;
                    }
                    c1317m.m7126F(i10, C1310f.f6187j);
                    c1317m.m7123C(i10, false);
                    return false;
                }
            } else {
                if (objM7122B == C1310f.f6187j) {
                    return false;
                }
                if (objM7122B == null) {
                    if (c1317m.m7130v(i10, objM7122B, C1310f.f6182e)) {
                        return true;
                    }
                } else {
                    if (objM7122B == C1310f.f6181d || objM7122B == C1310f.f6185h || objM7122B == C1310f.f6186i || objM7122B == C1310f.f6188k || objM7122B == C1310f.m7097z()) {
                        return true;
                    }
                    if (objM7122B != C1310f.f6183f) {
                        C20850h2.m97858a("Unexpected cell state: ", objM7122B);
                        return false;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: d1 */
    public final Object m7027d1(C1317m<E> c1317m, int i10, long j10, Object obj) {
        Object objM7122B = c1317m.m7122B(i10);
        if (objM7122B == null) {
            if (j10 >= (f6153d.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return C1310f.f6191n;
                }
                if (c1317m.m7130v(i10, objM7122B, obj)) {
                    m7008S();
                    return C1310f.f6190m;
                }
            }
        } else if (objM7122B == C1310f.f6181d && c1317m.m7130v(i10, objM7122B, C1310f.f6186i)) {
            m7008S();
            return c1317m.m7124D(i10);
        }
        return m7029e1(c1317m, i10, j10, obj);
    }

    @Override // p020ap.InterfaceC1327w
    /* JADX INFO: renamed from: e */
    public final void mo7028e(CancellationException cancellationException) {
        m6994K(cancellationException);
    }

    /* JADX INFO: renamed from: e1 */
    public final Object m7029e1(C1317m<E> c1317m, int i10, long j10, Object obj) {
        while (true) {
            Object objM7122B = c1317m.m7122B(i10);
            if (objM7122B == null || objM7122B == C1310f.f6182e) {
                if (j10 < (f6153d.get(this) & 1152921504606846975L)) {
                    if (c1317m.m7130v(i10, objM7122B, C1310f.f6185h)) {
                        m7008S();
                        return C1310f.f6192o;
                    }
                } else {
                    if (obj == null) {
                        return C1310f.f6191n;
                    }
                    if (c1317m.m7130v(i10, objM7122B, obj)) {
                        m7008S();
                        return C1310f.f6190m;
                    }
                }
            } else {
                if (objM7122B != C1310f.f6181d) {
                    if (objM7122B != C1310f.f6187j && objM7122B != C1310f.f6185h) {
                        if (objM7122B == C1310f.m7097z()) {
                            m7008S();
                            return C1310f.f6192o;
                        }
                        if (objM7122B != C1310f.f6184g && c1317m.m7130v(i10, objM7122B, C1310f.f6183f)) {
                            boolean z10 = objM7122B instanceof C1305a0;
                            if (z10) {
                                objM7122B = ((C1305a0) objM7122B).f6146a;
                            }
                            if (m7020Z0(objM7122B, c1317m, i10)) {
                                c1317m.m7126F(i10, C1310f.f6186i);
                                m7008S();
                                return c1317m.m7124D(i10);
                            }
                            c1317m.m7126F(i10, C1310f.f6187j);
                            c1317m.m7123C(i10, false);
                            if (z10) {
                                m7008S();
                            }
                            return C1310f.f6192o;
                        }
                    }
                    return C1310f.f6192o;
                }
                if (c1317m.m7130v(i10, objM7122B, C1310f.f6186i)) {
                    m7008S();
                    return c1317m.m7124D(i10);
                }
            }
        }
    }

    @Override // p020ap.InterfaceC1327w
    /* JADX INFO: renamed from: f */
    public Object mo7030f(InterfaceC2014e<? super C1315k<? extends E>> interfaceC2014e) {
        return m6950O0(this, interfaceC2014e);
    }

    /* JADX INFO: renamed from: f0 */
    public final long m7031f0() {
        return f6154e.get(this);
    }

    /* JADX INFO: renamed from: f1 */
    public final int m7032f1(C1317m<E> c1317m, int i10, E e10, long j10, Object obj, boolean z10) {
        c1317m.m7127G(i10, e10);
        if (z10) {
            return m7034g1(c1317m, i10, e10, j10, obj, z10);
        }
        Object objM7122B = c1317m.m7122B(i10);
        if (objM7122B == null) {
            if (m6992J(j10)) {
                if (c1317m.m7130v(i10, null, C1310f.f6181d)) {
                    return 1;
                }
            } else {
                if (obj == null) {
                    return 3;
                }
                if (c1317m.m7130v(i10, null, obj)) {
                    return 2;
                }
            }
        } else if (objM7122B instanceof InterfaceC20861j3) {
            c1317m.m7131w(i10);
            if (m7018Y0(objM7122B, e10)) {
                c1317m.m7126F(i10, C1310f.f6186i);
                m6993J0();
                return 0;
            }
            if (c1317m.m7132x(i10, C1310f.f6188k) == C1310f.f6188k) {
                return 5;
            }
            c1317m.m7123C(i10, true);
            return 5;
        }
        return m7034g1(c1317m, i10, e10, j10, obj, z10);
    }

    /* JADX INFO: renamed from: g0 */
    public final Throwable m7033g0() {
        Throwable thM7019Z = m7019Z();
        return thM7019Z == null ? new C1321q("Channel was closed") : thM7019Z;
    }

    /* JADX INFO: renamed from: g1 */
    public final int m7034g1(C1317m<E> c1317m, int i10, E e10, long j10, Object obj, boolean z10) {
        while (true) {
            Object objM7122B = c1317m.m7122B(i10);
            if (objM7122B == null) {
                if (!m6992J(j10) || z10) {
                    if (z10) {
                        if (c1317m.m7130v(i10, null, C1310f.f6187j)) {
                            c1317m.m7123C(i10, false);
                            return 4;
                        }
                    } else {
                        if (obj == null) {
                            return 3;
                        }
                        if (c1317m.m7130v(i10, null, obj)) {
                            return 2;
                        }
                    }
                } else if (c1317m.m7130v(i10, null, C1310f.f6181d)) {
                    return 1;
                }
            } else {
                if (objM7122B != C1310f.f6182e) {
                    if (objM7122B == C1310f.f6188k) {
                        c1317m.m7131w(i10);
                        return 5;
                    }
                    if (objM7122B == C1310f.f6185h) {
                        c1317m.m7131w(i10);
                        return 5;
                    }
                    if (objM7122B == C1310f.m7097z()) {
                        c1317m.m7131w(i10);
                        m7004Q();
                        return 4;
                    }
                    c1317m.m7131w(i10);
                    if (objM7122B instanceof C1305a0) {
                        objM7122B = ((C1305a0) objM7122B).f6146a;
                    }
                    if (m7018Y0(objM7122B, e10)) {
                        c1317m.m7126F(i10, C1310f.f6186i);
                        m6993J0();
                        return 0;
                    }
                    if (c1317m.m7132x(i10, C1310f.f6188k) != C1310f.f6188k) {
                        c1317m.m7123C(i10, true);
                    }
                    return 5;
                }
                if (c1317m.m7130v(i10, objM7122B, C1310f.f6181d)) {
                    return 1;
                }
            }
        }
    }

    /* JADX INFO: renamed from: h1 */
    public final void m7035h1(long j10) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6154e;
        while (true) {
            long j11 = atomicLongFieldUpdater.get(this);
            if (j11 >= j10) {
                return;
            }
            long j12 = j10;
            if (f6154e.compareAndSet(this, j11, j12)) {
                return;
            } else {
                j10 = j12;
            }
        }
    }

    /* JADX INFO: renamed from: i1 */
    public final void m7036i1(long j10) {
        long j11;
        long j12;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6153d;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            j12 = 1152921504606846975L & j11;
            if (j12 >= j10) {
                return;
            }
        } while (!f6153d.compareAndSet(this, j11, C1310f.m7094w(j12, (int) (j11 >> 60))));
    }

    @Override // p020ap.InterfaceC1327w
    public InterfaceC1313i<E> iterator() {
        return new a();
    }

    /* JADX INFO: renamed from: j0 */
    public final long m7037j0() {
        return f6153d.get(this) & 1152921504606846975L;
    }

    /* JADX INFO: renamed from: j1 */
    public final void m7038j1(long j10) {
        C1309e<E> c1309e = this;
        if (c1309e.m7052w0()) {
            return;
        }
        while (c1309e.m7016X() <= j10) {
            c1309e = this;
        }
        int i10 = C1310f.f6180c;
        for (int i11 = 0; i11 < i10; i11++) {
            long jM7016X = c1309e.m7016X();
            if (jM7016X == (4611686018427387903L & f6156g.get(c1309e)) && jM7016X == c1309e.m7016X()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6156g;
        while (true) {
            long j11 = atomicLongFieldUpdater.get(c1309e);
            if (atomicLongFieldUpdater.compareAndSet(c1309e, j11, C1310f.m7093v(j11 & 4611686018427387903L, true))) {
                break;
            } else {
                c1309e = this;
            }
        }
        while (true) {
            long jM7016X2 = c1309e.m7016X();
            long j12 = f6156g.get(c1309e);
            long j13 = j12 & 4611686018427387903L;
            boolean z10 = (4611686018427387904L & j12) != 0;
            if (jM7016X2 == j13 && jM7016X2 == c1309e.m7016X()) {
                break;
            }
            if (z10) {
                c1309e = this;
            } else {
                c1309e = this;
                f6156g.compareAndSet(c1309e, j12, C1310f.m7093v(j13, true));
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f6156g;
        while (true) {
            long j14 = atomicLongFieldUpdater2.get(c1309e);
            boolean zCompareAndSet = atomicLongFieldUpdater2.compareAndSet(c1309e, j14, C1310f.m7093v(j14 & 4611686018427387903L, false));
            AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
            if (zCompareAndSet) {
                return;
            }
            atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
            c1309e = this;
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final boolean m7039l0() {
        while (true) {
            C1317m<E> c1317mM7012U = (C1317m) f6158i.get(this);
            long jM7031f0 = m7031f0();
            if (m7037j0() <= jM7031f0) {
                return false;
            }
            int i10 = C1310f.f6179b;
            long j10 = jM7031f0 / ((long) i10);
            if (c1317mM7012U.f74279c == j10 || (c1317mM7012U = m7012U(j10, c1317mM7012U)) != null) {
                c1317mM7012U.m70829c();
                if (m7042p0(c1317mM7012U, (int) (jM7031f0 % ((long) i10)), jM7031f0)) {
                    return true;
                }
                f6154e.compareAndSet(this, jM7031f0, 1 + jM7031f0);
            } else if (((C1317m) f6158i.get(this)).f74279c < j10) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: m0 */
    public final void m7040m0(long j10) {
        if ((f6156g.addAndGet(this, j10) & 4611686018427387904L) != 0) {
            while ((f6156g.get(this) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final void m7041o0() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6161l;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!C0063b.m260a(atomicReferenceFieldUpdater, this, obj, obj == null ? C1310f.f6194q : C1310f.f6195r));
        if (obj == null) {
            return;
        }
        ((InterfaceC16567l) obj).invoke(m7019Z());
    }

    /* JADX INFO: renamed from: p0 */
    public final boolean m7042p0(C1317m<E> c1317m, int i10, long j10) {
        Object objM7122B;
        do {
            objM7122B = c1317m.m7122B(i10);
            if (objM7122B != null && objM7122B != C1310f.f6182e) {
                if (objM7122B == C1310f.f6181d) {
                    return true;
                }
                if (objM7122B == C1310f.f6187j || objM7122B == C1310f.m7097z() || objM7122B == C1310f.f6186i || objM7122B == C1310f.f6185h) {
                    return false;
                }
                if (objM7122B == C1310f.f6184g) {
                    return true;
                }
                return objM7122B != C1310f.f6183f && j10 == m7031f0();
            }
        } while (!c1317m.m7130v(i10, objM7122B, C1310f.f6185h));
        m7008S();
        return false;
    }

    /* JADX INFO: renamed from: q0 */
    public final boolean m7043q0(long j10, boolean z10) throws IllegalAccessException, InvocationTargetException {
        int i10 = (int) (j10 >> 60);
        if (i10 == 0 || i10 == 1) {
            return false;
        }
        if (i10 == 2) {
            m7002P(j10 & 1152921504606846975L);
            return (z10 && m7039l0()) ? false : true;
        }
        if (i10 == 3) {
            m7001O(j10 & 1152921504606846975L);
            return true;
        }
        C13877d.m73623a("unexpected close status: ", i10);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p020ap.InterfaceC1327w
    /* JADX INFO: renamed from: r */
    public Object mo7044r() {
        C1317m c1317mM7012U;
        long j10 = f6154e.get(this);
        long j11 = f6153d.get(this);
        if (m7047s0(j11)) {
            return C1315k.f6202b.m7117a(m7019Z());
        }
        if (j10 >= (j11 & 1152921504606846975L)) {
            return C1315k.f6202b.m7118b();
        }
        Object obj = C1310f.f6188k;
        C1317m c1317m = (C1317m) m6958d0().get(this);
        while (!m7045r0()) {
            long andIncrement = m6959e0().getAndIncrement(this);
            int i10 = C1310f.f6179b;
            long j12 = andIncrement / ((long) i10);
            int i11 = (int) (andIncrement % ((long) i10));
            if (c1317m.f74279c != j12) {
                c1317mM7012U = m7012U(j12, c1317m);
                if (c1317mM7012U == null) {
                    continue;
                }
            } else {
                c1317mM7012U = c1317m;
            }
            Object objM7027d1 = m7027d1(c1317mM7012U, i11, andIncrement, obj);
            if (objM7027d1 == C1310f.f6190m) {
                InterfaceC20861j3 interfaceC20861j3 = obj instanceof InterfaceC20861j3 ? (InterfaceC20861j3) obj : null;
                if (interfaceC20861j3 != null) {
                    m6997L0(interfaceC20861j3, c1317mM7012U, i11);
                }
                m7038j1(andIncrement);
                c1317mM7012U.m70824t();
                return C1315k.f6202b.m7118b();
            }
            if (objM7027d1 != C1310f.f6192o) {
                if (objM7027d1 != C1310f.f6191n) {
                    c1317mM7012U.m70829c();
                    return C1315k.f6202b.m7119c(objM7027d1);
                }
                C18248r0.m88772a("unexpected");
                return null;
            }
            if (andIncrement < m7037j0()) {
                c1317mM7012U.m70829c();
            }
            c1317m = c1317mM7012U;
        }
        return C1315k.f6202b.m7117a(m7019Z());
    }

    /* JADX INFO: renamed from: r0 */
    public boolean m7045r0() {
        return m7047s0(f6153d.get(this));
    }

    @Override // p020ap.InterfaceC1327w
    /* JADX INFO: renamed from: s */
    public Object mo7046s(InterfaceC2014e<? super E> interfaceC2014e) {
        return m6949N0(this, interfaceC2014e);
    }

    /* JADX INFO: renamed from: s0 */
    public final boolean m7047s0(long j10) {
        return m7043q0(j10, true);
    }

    @Override // p020ap.InterfaceC1328x
    /* JADX INFO: renamed from: t */
    public Object mo7048t(E e10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return m6951V0(this, e10, interfaceC2014e);
    }

    /* JADX INFO: renamed from: t0 */
    public boolean m7049t0() {
        return m7050u0(f6153d.get(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toString() {
        String string;
        StringBuilder sb2 = new StringBuilder();
        int i10 = (int) (f6153d.get(this) >> 60);
        if (i10 == 2) {
            sb2.append("closed,");
        } else if (i10 == 3) {
            sb2.append("cancelled,");
        }
        sb2.append("capacity=" + this.f6162a + ',');
        sb2.append("data=[");
        int i11 = 0;
        boolean z10 = true;
        List listM97728o = C20803r.m97728o(f6158i.get(this), f6157h.get(this), f6159j.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM97728o) {
            if (((C1317m) obj) != C1310f.f6178a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            C18109a0.m88300a();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j10 = ((C1317m) next).f74279c;
            do {
                Object next2 = it.next();
                long j11 = ((C1317m) next2).f74279c;
                if (j10 > j11) {
                    next = next2;
                    j10 = j11;
                }
            } while (it.hasNext());
        }
        C1317m c1317m = (C1317m) next;
        long jM7031f0 = m7031f0();
        long jM7037j0 = m7037j0();
        loop2: while (true) {
            int i12 = C1310f.f6179b;
            int i13 = i11;
            while (i13 < i12) {
                long j12 = (c1317m.f74279c * ((long) C1310f.f6179b)) + ((long) i13);
                if (j12 >= jM7037j0 && j12 >= jM7031f0) {
                    break loop2;
                }
                Object objM7122B = c1317m.m7122B(i13);
                Object objM7121A = c1317m.m7121A(i13);
                boolean z11 = z10;
                if (objM7122B instanceof InterfaceC20867l) {
                    string = (j12 >= jM7031f0 || j12 < jM7037j0) ? (j12 >= jM7037j0 || j12 < jM7031f0) ? "cont" : "send" : "receive";
                } else if (objM7122B instanceof InterfaceC14076b) {
                    string = (j12 >= jM7031f0 || j12 < jM7037j0) ? (j12 >= jM7037j0 || j12 < jM7031f0) ? "select" : "onSend" : "onReceive";
                } else if (objM7122B instanceof C1326v) {
                    string = "receiveCatching";
                } else if (objM7122B instanceof b) {
                    string = "sendBroadcast";
                } else if (objM7122B instanceof C1305a0) {
                    string = "EB(" + objM7122B + ')';
                } else if (C15526s.m79938b(objM7122B, C1310f.f6183f) || C15526s.m79938b(objM7122B, C1310f.f6184g)) {
                    string = "resuming_sender";
                } else {
                    if (objM7122B != null && !C15526s.m79938b(objM7122B, C1310f.f6182e) && !C15526s.m79938b(objM7122B, C1310f.f6186i) && !C15526s.m79938b(objM7122B, C1310f.f6185h) && !C15526s.m79938b(objM7122B, C1310f.f6188k) && !C15526s.m79938b(objM7122B, C1310f.f6187j) && !C15526s.m79938b(objM7122B, C1310f.m7097z())) {
                        string = objM7122B.toString();
                    }
                    i13++;
                    z10 = z11;
                }
                if (objM7121A != null) {
                    sb2.append("(" + string + ',' + objM7121A + "),");
                } else {
                    sb2.append(string + ',');
                }
                i13++;
                z10 = z11;
            }
            boolean z12 = z10;
            c1317m = (C1317m) c1317m.m70832f();
            if (c1317m == null) {
                break;
            }
            z10 = z12;
            i11 = 0;
        }
        if (C19618i0.m93940s1(sb2) == ',') {
            sb2.deleteCharAt(sb2.length() - 1).getClass();
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u0 */
    public final boolean m7050u0(long j10) {
        return m7043q0(j10, false);
    }

    /* JADX INFO: renamed from: v0 */
    public boolean mo7051v0() {
        return false;
    }

    /* JADX INFO: renamed from: w0 */
    public final boolean m7052w0() {
        long jM7016X = m7016X();
        return jM7016X == 0 || jM7016X == Long.MAX_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: x0 */
    public final long m7053x0(C1317m<E> c1317m) {
        do {
            int i10 = C1310f.f6179b;
            while (true) {
                i10--;
                if (-1 < i10) {
                    long j10 = (c1317m.f74279c * ((long) C1310f.f6179b)) + ((long) i10);
                    if (j10 >= m7031f0()) {
                        while (true) {
                            Object objM7122B = c1317m.m7122B(i10);
                            if (objM7122B != null && objM7122B != C1310f.f6182e) {
                                if (objM7122B != C1310f.f6181d) {
                                    break;
                                }
                                return j10;
                            }
                            if (c1317m.m7130v(i10, objM7122B, C1310f.m7097z())) {
                                c1317m.m70824t();
                                break;
                            }
                        }
                    } else {
                        return -1L;
                    }
                }
            }
            c1317m = (C1317m) c1317m.m70834h();
        } while (c1317m != null);
        return -1L;
    }

    /* JADX INFO: renamed from: y0 */
    public final void m7054y0() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6153d;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if (((int) (j10 >> 60)) != 0) {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, C1310f.m7094w(1152921504606846975L & j10, 1)));
    }

    /* JADX INFO: renamed from: z0 */
    public final void m7055z0() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6153d;
        do {
            j10 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, C1310f.m7094w(1152921504606846975L & j10, 3)));
    }
}
