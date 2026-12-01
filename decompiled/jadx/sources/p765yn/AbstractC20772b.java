package p765yn;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.C15507i;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import p527oo.InterfaceC16999a;

/* JADX INFO: renamed from: yn.b */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC20772b<E> implements Collection<E>, InterfaceC16999a {
    /* JADX INFO: renamed from: e */
    public static CharSequence m97561e(AbstractC20772b abstractC20772b, Object obj) {
        return obj == abstractC20772b ? "(this Collection)" : String.valueOf(obj);
    }

    @Override // java.util.Collection
    public boolean add(E e10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (isEmpty()) {
            return false;
        }
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            if (C15526s.m79938b(it.next(), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        collection.getClass();
        Collection<?> collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public abstract int mo73171g();

    @Override // java.util.Collection
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return mo73171g();
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        tArr.getClass();
        return (T[]) C15507i.m79891b(this, tArr);
    }

    public String toString() {
        return C20771a0.m97542h0(this, ", ", "[", "]", 0, null, new InterfaceC16567l() { // from class: yn.a
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return AbstractC20772b.m97561e(this.f101988a, obj);
            }
        }, 24, null);
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return C15507i.m79890a(this);
    }
}
