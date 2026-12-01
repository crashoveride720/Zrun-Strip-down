package p765yn;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.C15493b;
import kotlin.jvm.internal.C15507i;
import p527oo.InterfaceC16999a;

/* JADX INFO: renamed from: yn.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C20784h<T> implements Collection<T>, InterfaceC16999a {

    /* JADX INFO: renamed from: a */
    public final T[] f102006a;

    /* JADX INFO: renamed from: b */
    public final boolean f102007b;

    public C20784h(T[] tArr, boolean z10) {
        tArr.getClass();
        this.f102006a = tArr;
        this.f102007b = z10;
    }

    @Override // java.util.Collection
    public boolean add(T t10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends T> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return C20796n.m97661C(this.f102006a, obj);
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

    /* JADX INFO: renamed from: e */
    public int m97596e() {
        return this.f102006a.length;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.f102006a.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<T> iterator() {
        return C15493b.m79878a(this.f102006a);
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
        return m97596e();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return C20802q.m97715b(this.f102006a, this.f102007b);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        tArr.getClass();
        return (T[]) C15507i.m79891b(this, tArr);
    }
}
