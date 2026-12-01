package kg;

import java.util.Comparator;
import java.util.Map;
import p416jg.C14892o;
import p416jg.InterfaceC14884g;

/* JADX INFO: renamed from: kg.v0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC15400v0<T> implements Comparator<T> {
    /* JADX INFO: renamed from: b */
    public static <T> AbstractC15400v0<T> m79693b(Comparator<T> comparator) {
        return comparator instanceof AbstractC15400v0 ? (AbstractC15400v0) comparator : new C15385o(comparator);
    }

    /* JADX INFO: renamed from: d */
    public static <C extends Comparable> AbstractC15400v0<C> m79694d() {
        return C15394s0.f83096a;
    }

    /* JADX INFO: renamed from: a */
    public <U extends T> AbstractC15400v0<U> m79695a(Comparator<? super U> comparator) {
        return new C15389q(this, (Comparator) C14892o.m77294l(comparator));
    }

    /* JADX INFO: renamed from: c */
    public <E extends T> AbstractC15407z<E> m79696c(Iterable<E> iterable) {
        return AbstractC15407z.m79728M(this, iterable);
    }

    @Override // java.util.Comparator
    public abstract int compare(T t10, T t11);

    /* JADX INFO: renamed from: e */
    public <T2 extends T> AbstractC15400v0<Map.Entry<T2, ?>> m79697e() {
        return (AbstractC15400v0<Map.Entry<T2, ?>>) m79698f(C15384n0.m79636e());
    }

    /* JADX INFO: renamed from: f */
    public <F> AbstractC15400v0<F> m79698f(InterfaceC14884g<F, ? extends T> interfaceC14884g) {
        return new C15371j(interfaceC14884g, this);
    }

    /* JADX INFO: renamed from: g */
    public <S extends T> AbstractC15400v0<S> mo79372g() {
        return new C15355d1(this);
    }
}
