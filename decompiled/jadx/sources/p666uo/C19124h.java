package p666uo;

import java.util.Iterator;
import p527oo.InterfaceC16999a;
import p765yn.C20781f0;
import p765yn.C20803r;

/* JADX INFO: renamed from: uo.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C19124h<T> implements InterfaceC19125i<C20781f0<? extends T>> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC19125i<T> f96914a;

    /* JADX INFO: renamed from: uo.h$a */
    public static final class a implements Iterator<C20781f0<? extends T>>, InterfaceC16999a {

        /* JADX INFO: renamed from: a */
        public final Iterator<T> f96915a;

        /* JADX INFO: renamed from: b */
        public int f96916b;

        public a(C19124h<T> c19124h) {
            this.f96915a = c19124h.f96914a.iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C20781f0<T> next() {
            int i10 = this.f96916b;
            this.f96916b = i10 + 1;
            if (i10 < 0) {
                C20803r.m97734u();
            }
            return new C20781f0<>(i10, this.f96915a.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f96915a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19124h(InterfaceC19125i<? extends T> interfaceC19125i) {
        interfaceC19125i.getClass();
        this.f96914a = interfaceC19125i;
    }

    @Override // p666uo.InterfaceC19125i
    public Iterator<C20781f0<T>> iterator() {
        return new a(this);
    }
}
