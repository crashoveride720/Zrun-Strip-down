package p666uo;

import java.util.Iterator;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p527oo.InterfaceC16999a;
import retrofit2.C18109a0;

/* JADX INFO: renamed from: uo.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C19123g<T> implements InterfaceC19125i<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16556a<T> f96909a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16567l<T, T> f96910b;

    /* JADX INFO: renamed from: uo.g$a */
    public static final class a implements Iterator<T>, InterfaceC16999a {

        /* JADX INFO: renamed from: a */
        public T f96911a;

        /* JADX INFO: renamed from: b */
        public int f96912b = -2;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C19123g<T> f96913c;

        public a(C19123g<T> c19123g) {
            this.f96913c = c19123g;
        }

        /* JADX INFO: renamed from: a */
        private final void m92566a() {
            T t10;
            int i10 = this.f96912b;
            C19123g<T> c19123g = this.f96913c;
            if (i10 == -2) {
                t10 = (T) c19123g.f96909a.invoke();
            } else {
                InterfaceC16567l interfaceC16567l = c19123g.f96910b;
                T t11 = this.f96911a;
                t11.getClass();
                t10 = (T) interfaceC16567l.invoke(t11);
            }
            this.f96911a = t10;
            this.f96912b = t10 == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f96912b < 0) {
                m92566a();
            }
            return this.f96912b == 1;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f96912b < 0) {
                m92566a();
            }
            if (this.f96912b == 0) {
                C18109a0.m88300a();
                return null;
            }
            T t10 = this.f96911a;
            t10.getClass();
            this.f96912b = -1;
            return t10;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19123g(InterfaceC16556a<? extends T> interfaceC16556a, InterfaceC16567l<? super T, ? extends T> interfaceC16567l) {
        interfaceC16556a.getClass();
        interfaceC16567l.getClass();
        this.f96909a = interfaceC16556a;
        this.f96910b = interfaceC16567l;
    }

    @Override // p666uo.InterfaceC19125i
    public Iterator<T> iterator() {
        return new a(this);
    }
}
