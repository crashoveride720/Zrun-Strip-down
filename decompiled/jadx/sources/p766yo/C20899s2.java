package p766yo;

import p739xn.C20233o;
import p739xn.C20234p;

/* JADX INFO: renamed from: yo.s2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20899s2<T> extends AbstractC20845g2 {

    /* JADX INFO: renamed from: e */
    public final C20876n<T> f102123e;

    /* JADX WARN: Multi-variable type inference failed */
    public C20899s2(C20876n<? super T> c20876n) {
        this.f102123e = c20876n;
    }

    @Override // p766yo.AbstractC20845g2
    /* JADX INFO: renamed from: v */
    public boolean mo97766v() {
        return false;
    }

    @Override // p766yo.AbstractC20845g2
    /* JADX INFO: renamed from: w */
    public void mo97767w(Throwable th2) {
        Object objM97900Y = m97844u().m97900Y();
        boolean z10 = objM97900Y instanceof C20813a0;
        C20876n<T> c20876n = this.f102123e;
        if (z10) {
            C20233o.a aVar = C20233o.f100018b;
            c20876n.resumeWith(C20233o.m95611b(C20234p.m95620a(((C20813a0) objM97900Y).f102020a)));
        } else {
            C20233o.a aVar2 = C20233o.f100018b;
            c20876n.resumeWith(C20233o.m95611b(C20860j2.m97944h(objM97900Y)));
        }
    }
}
