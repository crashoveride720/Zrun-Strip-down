package p035bp;

import bo.InterfaceC2014e;
import co.C2523b;
import co.C2524c;
import java.util.concurrent.atomic.AtomicReference;
import p267cp.AbstractC12884d;
import p267cp.C12882c;
import p290dp.C13182d;
import p290dp.C13185e0;
import p314eo.C13437h;
import p629t0.C18570g;
import p739xn.C20221e0;
import p739xn.C20233o;
import p766yo.C20876n;

/* JADX INFO: renamed from: bp.n0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2047n0 extends AbstractC12884d<C2043l0<?>> {

    /* JADX INFO: renamed from: a */
    public final AtomicReference<Object> f9369a = new AtomicReference<>(null);

    @Override // p267cp.AbstractC12884d
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo8682a(C2043l0<?> c2043l0) {
        if (C13182d.m70842a(this.f9369a) != null) {
            return false;
        }
        C13182d.m70843b(this.f9369a, C2045m0.f9367a);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final Object m8766e(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
        c20876n.m97993G();
        if (!C18570g.m89983a(this.f9369a, C2045m0.f9367a, c20876n)) {
            C20233o.a aVar = C20233o.f100018b;
            c20876n.resumeWith(C20233o.m95611b(C20221e0.f100007a));
        }
        Object objM97990A = c20876n.m97990A();
        if (objM97990A == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97990A == C2524c.m10689f() ? objM97990A : C20221e0.f100007a;
    }

    @Override // p267cp.AbstractC12884d
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public InterfaceC2014e<C20221e0>[] mo8683b(C2043l0<?> c2043l0) {
        C13182d.m70843b(this.f9369a, null);
        return C12882c.f73068a;
    }

    /* JADX INFO: renamed from: g */
    public final void m8768g() {
        AtomicReference<Object> atomicReference = this.f9369a;
        while (true) {
            Object objM70842a = C13182d.m70842a(atomicReference);
            if (objM70842a == null || objM70842a == C2045m0.f9368b) {
                return;
            }
            C13185e0 c13185e0 = C2045m0.f9367a;
            AtomicReference<Object> atomicReference2 = this.f9369a;
            if (objM70842a == c13185e0) {
                if (C18570g.m89983a(atomicReference2, objM70842a, C2045m0.f9368b)) {
                    return;
                }
            } else if (C18570g.m89983a(atomicReference2, objM70842a, C2045m0.f9367a)) {
                C20233o.a aVar = C20233o.f100018b;
                ((C20876n) objM70842a).resumeWith(C20233o.m95611b(C20221e0.f100007a));
                return;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m8769h() {
        Object andSet = this.f9369a.getAndSet(C2045m0.f9367a);
        andSet.getClass();
        return andSet == C2045m0.f9368b;
    }
}
