package p765yn;

import java.util.Iterator;
import p527oo.InterfaceC16999a;

/* JADX INFO: renamed from: yn.h0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20785h0<T> implements Iterator<C20781f0<? extends T>>, InterfaceC16999a {

    /* JADX INFO: renamed from: a */
    public final Iterator<T> f102008a;

    /* JADX INFO: renamed from: b */
    public int f102009b;

    /* JADX WARN: Multi-variable type inference failed */
    public C20785h0(Iterator<? extends T> it) {
        it.getClass();
        this.f102008a = it;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C20781f0<T> next() {
        int i10 = this.f102009b;
        this.f102009b = i10 + 1;
        if (i10 < 0) {
            C20803r.m97734u();
        }
        return new C20781f0<>(i10, this.f102008a.next());
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f102008a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
