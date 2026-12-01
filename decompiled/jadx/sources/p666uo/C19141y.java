package p666uo;

import java.util.Iterator;
import no.InterfaceC16567l;
import p527oo.InterfaceC16999a;

/* JADX INFO: renamed from: uo.y */
/* JADX INFO: loaded from: classes5.dex */
public final class C19141y<T, R> implements InterfaceC19125i<R> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC19125i<T> f96937a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16567l<T, R> f96938b;

    /* JADX INFO: renamed from: uo.y$a */
    public static final class a implements Iterator<R>, InterfaceC16999a {

        /* JADX INFO: renamed from: a */
        public final Iterator<T> f96939a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C19141y<T, R> f96940b;

        public a(C19141y<T, R> c19141y) {
            this.f96940b = c19141y;
            this.f96939a = c19141y.f96937a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f96939a.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            return (R) this.f96940b.f96938b.invoke(this.f96939a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19141y(InterfaceC19125i<? extends T> interfaceC19125i, InterfaceC16567l<? super T, ? extends R> interfaceC16567l) {
        interfaceC19125i.getClass();
        interfaceC16567l.getClass();
        this.f96937a = interfaceC19125i;
        this.f96938b = interfaceC16567l;
    }

    /* JADX INFO: renamed from: e */
    public final <E> InterfaceC19125i<E> m92619e(InterfaceC16567l<? super R, ? extends Iterator<? extends E>> interfaceC16567l) {
        interfaceC16567l.getClass();
        return new C19122f(this.f96937a, this.f96938b, interfaceC16567l);
    }

    @Override // p666uo.InterfaceC19125i
    public Iterator<R> iterator() {
        return new a(this);
    }
}
