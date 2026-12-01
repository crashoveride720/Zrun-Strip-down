package p290dp;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p002a1.C0063b;

/* JADX INFO: renamed from: dp.q */
/* JADX INFO: loaded from: classes5.dex */
public class C13208q<E> {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f74320a = AtomicReferenceFieldUpdater.newUpdater(C13208q.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile;

    public C13208q(boolean z10) {
        this._cur$volatile = new C13210r(8, z10);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m70938a(E e10) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f74320a;
        while (true) {
            C13210r c13210r = (C13210r) atomicReferenceFieldUpdater.get(this);
            int iM70946a = c13210r.m70946a(e10);
            if (iM70946a == 0) {
                return true;
            }
            if (iM70946a == 1) {
                C0063b.m260a(f74320a, this, c13210r, c13210r.m70955l());
            } else if (iM70946a == 2) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m70939b() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f74320a;
        while (true) {
            C13210r c13210r = (C13210r) atomicReferenceFieldUpdater.get(this);
            if (c13210r.m70949d()) {
                return;
            } else {
                C0063b.m260a(f74320a, this, c13210r, c13210r.m70955l());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m70940c() {
        return ((C13210r) f74320a.get(this)).m70952g();
    }

    /* JADX INFO: renamed from: e */
    public final E m70941e() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f74320a;
        while (true) {
            C13210r c13210r = (C13210r) atomicReferenceFieldUpdater.get(this);
            E e10 = (E) c13210r.m70956m();
            if (e10 != C13210r.f74324h) {
                return e10;
            }
            C0063b.m260a(f74320a, this, c13210r, c13210r.m70955l());
        }
    }
}
