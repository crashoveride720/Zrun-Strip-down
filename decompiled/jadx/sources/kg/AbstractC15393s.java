package kg;

import java.util.Iterator;
import p416jg.AbstractC14889l;
import p416jg.C14892o;

/* JADX INFO: renamed from: kg.s */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC15393s<E> implements Iterable<E> {

    /* JADX INFO: renamed from: a */
    public final AbstractC14889l<Iterable<E>> f83093a = AbstractC14889l.m77278a();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: kg.s$a */
    public class a<T> extends AbstractC15393s<T> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Iterable[] f83094b;

        /* JADX INFO: renamed from: kg.s$a$a, reason: collision with other inner class name */
        public class C21738a extends AbstractC15344a<Iterator<? extends T>> {
            public C21738a(int i10) {
                super(i10);
            }

            @Override // kg.AbstractC15344a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Iterator<? extends T> mo79313a(int i10) {
                return a.this.f83094b[i10].iterator();
            }
        }

        public a(Iterable[] iterableArr) {
            this.f83094b = iterableArr;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return C15372j0.m79529d(new C21738a(this.f83094b.length));
        }
    }

    /* JADX INFO: renamed from: e */
    public static <T> AbstractC15393s<T> m79676e(Iterable<? extends T> iterable, Iterable<? extends T> iterable2) {
        return m79677g(iterable, iterable2);
    }

    /* JADX INFO: renamed from: g */
    public static <T> AbstractC15393s<T> m79677g(Iterable<? extends T>... iterableArr) {
        for (Iterable<? extends T> iterable : iterableArr) {
            C14892o.m77294l(iterable);
        }
        return new a(iterableArr);
    }

    /* JADX INFO: renamed from: h */
    public final Iterable<E> m79678h() {
        return this.f83093a.mo77242c(this);
    }

    public String toString() {
        return C15369i0.m79522o(m79678h());
    }
}
