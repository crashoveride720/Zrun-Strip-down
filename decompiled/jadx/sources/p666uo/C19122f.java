package p666uo;

import java.util.Iterator;
import no.InterfaceC16567l;
import p527oo.InterfaceC16999a;
import retrofit2.C18109a0;

/* JADX INFO: renamed from: uo.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C19122f<T, R, E> implements InterfaceC19125i<E> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC19125i<T> f96902a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16567l<T, R> f96903b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC16567l<R, Iterator<E>> f96904c;

    /* JADX INFO: renamed from: uo.f$a */
    public static final class a implements Iterator<E>, InterfaceC16999a {

        /* JADX INFO: renamed from: a */
        public final Iterator<T> f96905a;

        /* JADX INFO: renamed from: b */
        public Iterator<? extends E> f96906b;

        /* JADX INFO: renamed from: c */
        public int f96907c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C19122f<T, R, E> f96908d;

        public a(C19122f<T, R, E> c19122f) {
            this.f96908d = c19122f;
            this.f96905a = c19122f.f96902a.iterator();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m92563a() {
            Iterator<? extends E> it = this.f96906b;
            if (it != null && it.hasNext()) {
                this.f96907c = 1;
                return true;
            }
            while (this.f96905a.hasNext()) {
                Iterator<? extends E> it2 = (Iterator) this.f96908d.f96904c.invoke(this.f96908d.f96903b.invoke(this.f96905a.next()));
                if (it2.hasNext()) {
                    this.f96906b = it2;
                    this.f96907c = 1;
                    return true;
                }
            }
            this.f96907c = 2;
            this.f96906b = null;
            return false;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i10 = this.f96907c;
            if (i10 == 1) {
                return true;
            }
            if (i10 == 2) {
                return false;
            }
            return m92563a();
        }

        @Override // java.util.Iterator
        public E next() {
            int i10 = this.f96907c;
            if (i10 == 2) {
                C18109a0.m88300a();
                return null;
            }
            if (i10 == 0 && !m92563a()) {
                C18109a0.m88300a();
                return null;
            }
            this.f96907c = 0;
            Iterator<? extends E> it = this.f96906b;
            it.getClass();
            return it.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19122f(InterfaceC19125i<? extends T> interfaceC19125i, InterfaceC16567l<? super T, ? extends R> interfaceC16567l, InterfaceC16567l<? super R, ? extends Iterator<? extends E>> interfaceC16567l2) {
        interfaceC19125i.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        this.f96902a = interfaceC19125i;
        this.f96903b = interfaceC16567l;
        this.f96904c = interfaceC16567l2;
    }

    @Override // p666uo.InterfaceC19125i
    public Iterator<E> iterator() {
        return new a(this);
    }
}
