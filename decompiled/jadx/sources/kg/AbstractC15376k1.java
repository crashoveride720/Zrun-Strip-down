package kg;

import java.util.ListIterator;

/* JADX INFO: renamed from: kg.k1 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC15376k1<F, T> extends AbstractC15373j1<F, T> implements ListIterator<T> {
    public AbstractC15376k1(ListIterator<? extends F> listIterator) {
        super(listIterator);
    }

    @Override // java.util.ListIterator
    public void add(T t10) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: b */
    public final ListIterator<? extends F> m79554b() {
        return (ListIterator) this.f83041a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return m79554b().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return m79554b().nextIndex();
    }

    @Override // java.util.ListIterator
    public final T previous() {
        return mo79548a(m79554b().previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return m79554b().previousIndex();
    }

    @Override // java.util.ListIterator
    public void set(T t10) {
        throw new UnsupportedOperationException();
    }
}
