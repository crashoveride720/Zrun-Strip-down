package p790zn;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import p527oo.InterfaceC17000b;
import p765yn.AbstractC20782g;

/* JADX INFO: renamed from: zn.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C21369f<E> extends AbstractC20782g<E> implements Set<E>, InterfaceC17000b {

    /* JADX INFO: renamed from: a */
    public final C21367d<E, ?> f103397a;

    public C21369f(C21367d<E, ?> c21367d) {
        c21367d.getClass();
        this.f103397a = c21367d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        collection.getClass();
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f103397a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f103397a.containsKey(obj);
    }

    @Override // p765yn.AbstractC20782g
    /* JADX INFO: renamed from: e */
    public int mo97595e() {
        return this.f103397a.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f103397a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return this.f103397a.m99542F();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        return this.f103397a.m99550O(obj);
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        collection.getClass();
        this.f103397a.m99557o();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        collection.getClass();
        this.f103397a.m99557o();
        return super.retainAll(collection);
    }
}
