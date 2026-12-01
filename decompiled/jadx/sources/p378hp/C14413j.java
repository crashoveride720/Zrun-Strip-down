package p378hp;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2523b;
import co.C2524c;
import gp.InterfaceC14076b;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.C15521p;
import no.InterfaceC16571p;
import no.InterfaceC16572q;
import p002a1.C0063b;
import p020ap.C1316l;
import p290dp.AbstractC13179b0;
import p290dp.C13178b;
import p290dp.C13181c0;
import p314eo.C13437h;
import p614rp.C18211b1;
import p739xn.C20221e0;
import p766yo.C20850h2;
import p766yo.C20876n;
import p766yo.C20884p;
import p766yo.InterfaceC20861j3;
import p766yo.InterfaceC20867l;

/* JADX INFO: renamed from: hp.j */
/* JADX INFO: loaded from: classes5.dex */
public class C14413j {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f79215c = AtomicReferenceFieldUpdater.newUpdater(C14413j.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicLongFieldUpdater f79216d = AtomicLongFieldUpdater.newUpdater(C14413j.class, "deqIdx$volatile");

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f79217e = AtomicReferenceFieldUpdater.newUpdater(C14413j.class, Object.class, "tail$volatile");

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicLongFieldUpdater f79218f = AtomicLongFieldUpdater.newUpdater(C14413j.class, "enqIdx$volatile");

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f79219g = AtomicIntegerFieldUpdater.newUpdater(C14413j.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a */
    public final int f79220a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16572q<Throwable, C20221e0, InterfaceC2018i, C20221e0> f79221b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    /* JADX INFO: renamed from: hp.j$a */
    public /* synthetic */ class a extends C15521p implements InterfaceC16571p<Long, C14416m, C14416m> {

        /* JADX INFO: renamed from: b */
        public static final a f79222b = new a();

        public a() {
            super(2, C14415l.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        /* JADX INFO: renamed from: i */
        public final C14416m m75311i(long j10, C14416m c14416m) {
            return C14415l.m75322j(j10, c14416m);
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ C14416m invoke(Long l10, C14416m c14416m) {
            return m75311i(l10.longValue(), c14416m);
        }
    }

    /* JADX INFO: renamed from: hp.j$b */
    public /* synthetic */ class b extends C15521p implements InterfaceC16571p<Long, C14416m, C14416m> {

        /* JADX INFO: renamed from: b */
        public static final b f79223b = new b();

        public b() {
            super(2, C14415l.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        /* JADX INFO: renamed from: i */
        public final C14416m m75312i(long j10, C14416m c14416m) {
            return C14415l.m75322j(j10, c14416m);
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ C14416m invoke(Long l10, C14416m c14416m) {
            return m75312i(l10.longValue(), c14416m);
        }
    }

    public C14413j(int i10, int i11) {
        this.f79220a = i10;
        if (i10 <= 0) {
            C18211b1.m88531a("Semaphore should have at least 1 permit, but had ", i10);
            throw null;
        }
        if (i11 < 0 || i11 > i10) {
            C18211b1.m88531a("The number of acquired permits should be in 0..", i10);
            throw null;
        }
        C14416m c14416m = new C14416m(0L, null, 2);
        this.head$volatile = c14416m;
        this.tail$volatile = c14416m;
        this._availablePermits$volatile = i10 - i11;
        this.f79221b = new InterfaceC16572q() { // from class: hp.i
            @Override // no.InterfaceC16572q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C14413j.m75294e(this.f79214a, (Throwable) obj, (C20221e0) obj2, (InterfaceC2018i) obj3);
            }
        };
    }

    /* JADX INFO: renamed from: e */
    public static C20221e0 m75294e(C14413j c14413j, Throwable th2, C20221e0 c20221e0, InterfaceC2018i interfaceC2018i) {
        c14413j.release();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: a */
    public final int m75301a() {
        return Math.max(f79219g.get(this), 0);
    }

    /* JADX INFO: renamed from: b */
    public final Object m75302b(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM75304h;
        return (m75307k() <= 0 && (objM75304h = m75304h(interfaceC2014e)) == C2524c.m10689f()) ? objM75304h : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: g */
    public final void m75303g(InterfaceC20867l<? super C20221e0> interfaceC20867l) {
        while (m75307k() <= 0) {
            interfaceC20867l.getClass();
            if (m75305i((InterfaceC20861j3) interfaceC20867l)) {
                return;
            }
        }
        interfaceC20867l.mo75285o(C20221e0.f100007a, this.f79221b);
    }

    /* JADX INFO: renamed from: h */
    public final Object m75304h(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        C20876n c20876nM98029b = C20884p.m98029b(C2523b.m10686c(interfaceC2014e));
        try {
            if (!m75305i(c20876nM98029b)) {
                m75303g(c20876nM98029b);
            }
            Object objM97990A = c20876nM98029b.m97990A();
            if (objM97990A == C2524c.m10689f()) {
                C13437h.m71971c(interfaceC2014e);
            }
            return objM97990A == C2524c.m10689f() ? objM97990A : C20221e0.f100007a;
        } catch (Throwable th2) {
            c20876nM98029b.m98000O();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m75305i(InterfaceC20861j3 interfaceC20861j3) {
        Object objM70820c;
        C14416m c14416m = (C14416m) f79217e.get(this);
        long andIncrement = f79218f.getAndIncrement(this);
        a aVar = a.f79222b;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f79217e;
        long j10 = andIncrement / ((long) C14415l.f79229f);
        loop0: while (true) {
            objM70820c = C13178b.m70820c(c14416m, j10, aVar);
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
        C14416m c14416m2 = (C14416m) C13181c0.m70840b(objM70820c);
        int i10 = (int) (andIncrement % ((long) C14415l.f79229f));
        if (C1316l.m7120a(c14416m2.m75323v(), i10, null, interfaceC20861j3)) {
            interfaceC20861j3.mo7059a(c14416m2, i10);
            return true;
        }
        if (!C1316l.m7120a(c14416m2.m75323v(), i10, C14415l.f79225b, C14415l.f79226c)) {
            return false;
        }
        if (interfaceC20861j3 instanceof InterfaceC20867l) {
            interfaceC20861j3.getClass();
            ((InterfaceC20867l) interfaceC20861j3).mo75285o(C20221e0.f100007a, this.f79221b);
        } else {
            if (!(interfaceC20861j3 instanceof InterfaceC14076b)) {
                C20850h2.m97858a("unexpected: ", interfaceC20861j3);
                return false;
            }
            ((InterfaceC14076b) interfaceC20861j3).mo74046c(C20221e0.f100007a);
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final void m75306j() {
        int i10;
        do {
            i10 = f79219g.get(this);
            if (i10 <= this.f79220a) {
                return;
            }
        } while (!f79219g.compareAndSet(this, i10, this.f79220a));
    }

    /* JADX INFO: renamed from: k */
    public final int m75307k() {
        int andDecrement;
        do {
            andDecrement = f79219g.getAndDecrement(this);
        } while (andDecrement > this.f79220a);
        return andDecrement;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m75308q() {
        while (true) {
            int i10 = f79219g.get(this);
            if (i10 > this.f79220a) {
                m75306j();
            } else {
                if (i10 <= 0) {
                    return false;
                }
                if (f79219g.compareAndSet(this, i10, i10 - 1)) {
                    return true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final boolean m75309r(Object obj) {
        if (!(obj instanceof InterfaceC20867l)) {
            if (obj instanceof InterfaceC14076b) {
                return ((InterfaceC14076b) obj).mo74047d(this, C20221e0.f100007a);
            }
            C20850h2.m97858a("unexpected: ", obj);
            return false;
        }
        InterfaceC20867l interfaceC20867l = (InterfaceC20867l) obj;
        Object objMo75282i = interfaceC20867l.mo75282i(C20221e0.f100007a, null, this.f79221b);
        if (objMo75282i == null) {
            return false;
        }
        interfaceC20867l.mo75288u(objMo75282i);
        return true;
    }

    public final void release() {
        do {
            int andIncrement = f79219g.getAndIncrement(this);
            if (andIncrement >= this.f79220a) {
                m75306j();
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.f79220a).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!m75310s());
    }

    /* JADX INFO: renamed from: s */
    public final boolean m75310s() {
        Object objM70820c;
        C14416m c14416m = (C14416m) f79215c.get(this);
        long andIncrement = f79216d.getAndIncrement(this);
        long j10 = andIncrement / ((long) C14415l.f79229f);
        b bVar = b.f79223b;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f79215c;
        loop0: while (true) {
            objM70820c = C13178b.m70820c(c14416m, j10, bVar);
            if (C13181c0.m70841c(objM70820c)) {
                break;
            }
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
        }
        C14416m c14416m2 = (C14416m) C13181c0.m70840b(objM70820c);
        c14416m2.m70829c();
        if (c14416m2.f74279c > j10) {
            return false;
        }
        int i10 = (int) (andIncrement % ((long) C14415l.f79229f));
        Object andSet = c14416m2.m75323v().getAndSet(i10, C14415l.f79225b);
        if (andSet != null) {
            if (andSet == C14415l.f79228e) {
                return false;
            }
            return m75309r(andSet);
        }
        int i11 = C14415l.f79224a;
        for (int i12 = 0; i12 < i11; i12++) {
            if (c14416m2.m75323v().get(i10) == C14415l.f79226c) {
                return true;
            }
        }
        return !C1316l.m7120a(c14416m2.m75323v(), i10, C14415l.f79225b, C14415l.f79227d);
    }
}
