package p378hp;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2523b;
import co.C2524c;
import gp.InterfaceC14076b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.sync.Mutex;
import no.InterfaceC16567l;
import no.InterfaceC16572q;
import p002a1.C0063b;
import p290dp.AbstractC13179b0;
import p314eo.C13437h;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p766yo.AbstractC20858j0;
import p766yo.C20850h2;
import p766yo.C20876n;
import p766yo.C20884p;
import p766yo.C20893r0;
import p766yo.InterfaceC20861j3;
import p766yo.InterfaceC20867l;

/* JADX INFO: renamed from: hp.f */
/* JADX INFO: loaded from: classes5.dex */
public class C14409f extends C14413j implements Mutex {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f79207i = AtomicReferenceFieldUpdater.newUpdater(C14409f.class, Object.class, "owner$volatile");

    /* JADX INFO: renamed from: h */
    public final InterfaceC16572q<InterfaceC14076b<?>, Object, Object, InterfaceC16572q<Throwable, Object, InterfaceC2018i, C20221e0>> f79208h;
    private volatile /* synthetic */ Object owner$volatile;

    /* JADX INFO: renamed from: hp.f$a */
    public final class a implements InterfaceC20867l<C20221e0>, InterfaceC20861j3 {

        /* JADX INFO: renamed from: a */
        public final C20876n<C20221e0> f79209a;

        /* JADX INFO: renamed from: b */
        public final Object f79210b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(C20876n<? super C20221e0> c20876n, Object obj) {
            this.f79209a = c20876n;
            this.f79210b = obj;
        }

        /* JADX INFO: renamed from: b */
        public static C20221e0 m75275b(C14409f c14409f, a aVar, Throwable th2, C20221e0 c20221e0, InterfaceC2018i interfaceC2018i) {
            C14409f.m75268w().set(c14409f, aVar.f79210b);
            c14409f.mo73557d(aVar.f79210b);
            return C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: c */
        public static C20221e0 m75276c(C14409f c14409f, a aVar, Throwable th2) {
            c14409f.mo73557d(aVar.f79210b);
            return C20221e0.f100007a;
        }

        @Override // p766yo.InterfaceC20861j3
        /* JADX INFO: renamed from: a */
        public void mo7059a(AbstractC13179b0<?> abstractC13179b0, int i10) {
            this.f79209a.mo7059a(abstractC13179b0, i10);
        }

        @Override // p766yo.InterfaceC20867l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo75281h(C20221e0 c20221e0, InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l) {
            this.f79209a.mo75281h(c20221e0, interfaceC16567l);
        }

        @Override // p766yo.InterfaceC20867l
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public <R extends C20221e0> void mo75285o(R r10, InterfaceC16572q<? super Throwable, ? super R, ? super InterfaceC2018i, C20221e0> interfaceC16572q) {
            C14409f.m75268w().set(C14409f.this, this.f79210b);
            C20876n<C20221e0> c20876n = this.f79209a;
            final C14409f c14409f = C14409f.this;
            c20876n.mo75281h(r10, new InterfaceC16567l() { // from class: hp.e
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return C14409f.a.m75276c(c14409f, this, (Throwable) obj);
                }
            });
        }

        @Override // p766yo.InterfaceC20867l
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo75286p(AbstractC20858j0 abstractC20858j0, C20221e0 c20221e0) {
            this.f79209a.mo75286p(abstractC20858j0, c20221e0);
        }

        @Override // p766yo.InterfaceC20867l
        /* JADX INFO: renamed from: g */
        public boolean mo75280g() {
            return this.f79209a.mo75280g();
        }

        @Override // bo.InterfaceC2014e
        public InterfaceC2018i getContext() {
            return this.f79209a.getContext();
        }

        @Override // p766yo.InterfaceC20867l
        public boolean isActive() {
            return this.f79209a.isActive();
        }

        @Override // p766yo.InterfaceC20867l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public <R extends C20221e0> Object mo75282i(R r10, Object obj, InterfaceC16572q<? super Throwable, ? super R, ? super InterfaceC2018i, C20221e0> interfaceC16572q) {
            C20876n<C20221e0> c20876n = this.f79209a;
            final C14409f c14409f = C14409f.this;
            Object objMo75282i = c20876n.mo75282i(r10, obj, new InterfaceC16572q() { // from class: hp.d
                @Override // no.InterfaceC16572q
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return C14409f.a.m75275b(c14409f, this, (Throwable) obj2, (C20221e0) obj3, (InterfaceC2018i) obj4);
                }
            });
            if (objMo75282i != null) {
                C14409f.m75268w().set(C14409f.this, this.f79210b);
            }
            return objMo75282i;
        }

        @Override // p766yo.InterfaceC20867l
        /* JADX INFO: renamed from: l */
        public boolean mo75284l(Throwable th2) {
            return this.f79209a.mo75284l(th2);
        }

        @Override // p766yo.InterfaceC20867l
        /* JADX INFO: renamed from: q */
        public void mo75287q(InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l) {
            this.f79209a.mo75287q(interfaceC16567l);
        }

        @Override // bo.InterfaceC2014e
        public void resumeWith(Object obj) {
            this.f79209a.resumeWith(obj);
        }

        @Override // p766yo.InterfaceC20867l
        /* JADX INFO: renamed from: u */
        public void mo75288u(Object obj) {
            this.f79209a.mo75288u(obj);
        }
    }

    public C14409f(boolean z10) {
        super(1, z10 ? 1 : 0);
        this.owner$volatile = z10 ? null : C14410g.f79212a;
        this.f79208h = new InterfaceC16572q() { // from class: hp.b
            @Override // no.InterfaceC16572q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C14409f.m75266u(this.f79200a, (InterfaceC14076b) obj, obj2, obj3);
            }
        };
    }

    /* JADX INFO: renamed from: t */
    public static C20221e0 m75265t(C14409f c14409f, Object obj, Throwable th2, Object obj2, InterfaceC2018i interfaceC2018i) {
        c14409f.mo73557d(obj);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: u */
    public static InterfaceC16572q m75266u(final C14409f c14409f, InterfaceC14076b interfaceC14076b, final Object obj, Object obj2) {
        return new InterfaceC16572q() { // from class: hp.c
            @Override // no.InterfaceC16572q
            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                return C14409f.m75265t(this.f79201a, obj, (Throwable) obj3, obj4, (InterfaceC2018i) obj5);
            }
        };
    }

    /* JADX INFO: renamed from: w */
    public static final /* synthetic */ AtomicReferenceFieldUpdater m75268w() {
        return f79207i;
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ Object m75269z(C14409f c14409f, Object obj, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM75270A;
        return (!c14409f.m75271B(obj) && (objM75270A = c14409f.m75270A(obj, interfaceC2014e)) == C2524c.m10689f()) ? objM75270A : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: A */
    public final Object m75270A(Object obj, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        C20876n c20876nM98029b = C20884p.m98029b(C2523b.m10686c(interfaceC2014e));
        try {
            m75303g(new a(c20876nM98029b, obj));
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

    /* JADX INFO: renamed from: B */
    public boolean m75271B(Object obj) {
        int iM75272C = m75272C(obj);
        if (iM75272C == 0) {
            return true;
        }
        if (iM75272C == 1) {
            return false;
        }
        if (iM75272C != 2) {
            C18248r0.m88772a("unexpected");
            return false;
        }
        C20850h2.m97858a("This mutex is already locked by the specified owner: ", obj);
        return false;
    }

    /* JADX INFO: renamed from: C */
    public final int m75272C(Object obj) {
        while (!m75308q()) {
            if (obj == null) {
                return 1;
            }
            int iM75273x = m75273x(obj);
            if (iM75273x == 1) {
                return 2;
            }
            if (iM75273x == 2) {
                return 1;
            }
        }
        f79207i.set(this, obj);
        return 0;
    }

    @Override // kotlinx.coroutines.sync.Mutex
    /* JADX INFO: renamed from: c */
    public Object mo73556c(Object obj, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return m75269z(this, obj, interfaceC2014e);
    }

    @Override // kotlinx.coroutines.sync.Mutex
    /* JADX INFO: renamed from: d */
    public void mo73557d(Object obj) {
        while (m75274y()) {
            Object obj2 = f79207i.get(this);
            if (obj2 != C14410g.f79212a) {
                if (obj2 != obj && obj != null) {
                    C14404a.m75264a("This mutex is locked by ", obj2, ", but ", obj, " is expected");
                    return;
                } else if (C0063b.m260a(f79207i, this, obj2, C14410g.f79212a)) {
                    release();
                    return;
                }
            }
        }
        C18248r0.m88772a("This mutex is not locked");
    }

    public String toString() {
        return "Mutex@" + C20893r0.m98039b(this) + "[isLocked=" + m75274y() + ",owner=" + f79207i.get(this) + ']';
    }

    /* JADX INFO: renamed from: x */
    public final int m75273x(Object obj) {
        while (m75274y()) {
            Object obj2 = f79207i.get(this);
            if (obj2 != C14410g.f79212a) {
                return obj2 == obj ? 1 : 2;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: y */
    public boolean m75274y() {
        return m75301a() == 0;
    }
}
