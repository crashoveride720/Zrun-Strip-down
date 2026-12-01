package kg;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import p416jg.C14892o;
import retrofit2.C18109a0;

/* JADX INFO: renamed from: kg.b1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C15349b1<E> extends AbstractC15366h0<E> {

    /* JADX INFO: renamed from: f */
    public static final C15349b1<Comparable> f82943f = new C15349b1<>(AbstractC15407z.m79719C(), AbstractC15400v0.m79694d());

    /* JADX INFO: renamed from: e */
    public final transient AbstractC15407z<E> f82944e;

    public C15349b1(AbstractC15407z<E> abstractC15407z, Comparator<? super E> comparator) {
        super(comparator);
        this.f82944e = abstractC15407z;
    }

    @Override // kg.AbstractC15366h0
    /* JADX INFO: renamed from: F */
    public AbstractC15366h0<E> mo79356F() {
        Comparator comparatorReverseOrder = Collections.reverseOrder(this.f83020c);
        return isEmpty() ? AbstractC15366h0.m79498H(comparatorReverseOrder) : new C15349b1(this.f82944e.mo79739L(), comparatorReverseOrder);
    }

    @Override // kg.AbstractC15366h0
    /* JADX INFO: renamed from: K */
    public AbstractC15366h0<E> mo79357K(E e10, boolean z10) {
        return m79361U(0, m79362V(e10, z10));
    }

    @Override // kg.AbstractC15366h0
    /* JADX INFO: renamed from: N */
    public AbstractC15366h0<E> mo79358N(E e10, boolean z10, E e11, boolean z11) {
        return mo79359Q(e10, z10).mo79357K(e11, z11);
    }

    @Override // kg.AbstractC15366h0
    /* JADX INFO: renamed from: Q */
    public AbstractC15366h0<E> mo79359Q(E e10, boolean z10) {
        return m79361U(m79363W(e10, z10), size());
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public AbstractC15379l1<E> descendingIterator() {
        return this.f82944e.mo79739L().iterator();
    }

    /* JADX INFO: renamed from: U */
    public C15349b1<E> m79361U(int i10, int i11) {
        if (i10 == 0 && i11 == size()) {
            return this;
        }
        return i10 < i11 ? new C15349b1<>(this.f82944e.subList(i10, i11), this.f83020c) : AbstractC15366h0.m79498H(this.f83020c);
    }

    /* JADX INFO: renamed from: V */
    public int m79362V(E e10, boolean z10) {
        int iBinarySearch = Collections.binarySearch(this.f82944e, C14892o.m77294l(e10), comparator());
        if (iBinarySearch >= 0) {
            return z10 ? iBinarySearch + 1 : iBinarySearch;
        }
        return ~iBinarySearch;
    }

    /* JADX INFO: renamed from: W */
    public int m79363W(E e10, boolean z10) {
        int iBinarySearch = Collections.binarySearch(this.f82944e, C14892o.m77294l(e10), comparator());
        if (iBinarySearch >= 0) {
            return z10 ? iBinarySearch : iBinarySearch + 1;
        }
        return ~iBinarySearch;
    }

    /* JADX INFO: renamed from: X */
    public final int m79364X(Object obj) throws ClassCastException {
        return Collections.binarySearch(this.f82944e, obj, m79365Y());
    }

    /* JADX INFO: renamed from: Y */
    public Comparator<Object> m79365Y() {
        return this.f83020c;
    }

    @Override // java.util.NavigableSet
    public E ceiling(E e10) {
        int iM79363W = m79363W(e10, true);
        if (iM79363W == size()) {
            return null;
        }
        return this.f82944e.get(iM79363W);
    }

    @Override // kg.AbstractC15403x, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (m79364X(obj) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        if (collection instanceof InterfaceC15392r0) {
            collection = ((InterfaceC15392r0) collection).m79675l();
        }
        if (!C15370i1.m79525b(comparator(), collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        AbstractC15379l1<E> it = iterator();
        Iterator<?> it2 = collection.iterator();
        if (!it.hasNext()) {
            return false;
        }
        Object next = it2.next();
        E next2 = it.next();
        while (true) {
            try {
                int iM79507R = m79507R(next2, next);
                if (iM79507R < 0) {
                    if (!it.hasNext()) {
                        return false;
                    }
                    next2 = it.next();
                } else if (iM79507R == 0) {
                    if (!it2.hasNext()) {
                        return true;
                    }
                    next = it2.next();
                } else if (iM79507R > 0) {
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
    }

    @Override // kg.AbstractC15357e0, kg.AbstractC15403x
    /* JADX INFO: renamed from: e */
    public AbstractC15407z<E> mo79366e() {
        return this.f82944e;
    }

    @Override // kg.AbstractC15357e0, java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        if (!C15370i1.m79525b(this.f83020c, set)) {
            return containsAll(set);
        }
        Iterator<E> it = set.iterator();
        try {
            AbstractC15379l1<E> it2 = iterator();
            while (it2.hasNext()) {
                E next = it2.next();
                E next2 = it.next();
                if (next2 == null || m79507R(next, next2) != 0) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // kg.AbstractC15366h0, java.util.SortedSet
    public E first() {
        if (!isEmpty()) {
            return this.f82944e.get(0);
        }
        C18109a0.m88300a();
        return null;
    }

    @Override // java.util.NavigableSet
    public E floor(E e10) {
        int iM79362V = m79362V(e10, true) - 1;
        if (iM79362V == -1) {
            return null;
        }
        return this.f82944e.get(iM79362V);
    }

    @Override // kg.AbstractC15403x
    /* JADX INFO: renamed from: g */
    public int mo79320g(Object[] objArr, int i10) {
        return this.f82944e.mo79320g(objArr, i10);
    }

    @Override // kg.AbstractC15403x
    /* JADX INFO: renamed from: h */
    public Object[] mo79321h() {
        return this.f82944e.mo79321h();
    }

    @Override // java.util.NavigableSet
    public E higher(E e10) {
        int iM79363W = m79363W(e10, false);
        if (iM79363W == size()) {
            return null;
        }
        return this.f82944e.get(iM79363W);
    }

    @Override // kg.AbstractC15403x
    /* JADX INFO: renamed from: i */
    public int mo79322i() {
        return this.f82944e.mo79322i();
    }

    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        try {
            int iBinarySearch = Collections.binarySearch(this.f82944e, obj, m79365Y());
            if (iBinarySearch >= 0) {
                return iBinarySearch;
            }
            return -1;
        } catch (ClassCastException unused) {
        }
    }

    @Override // kg.AbstractC15403x
    /* JADX INFO: renamed from: j */
    public int mo79323j() {
        return this.f82944e.mo79323j();
    }

    @Override // kg.AbstractC15366h0, java.util.SortedSet
    public E last() {
        if (!isEmpty()) {
            return this.f82944e.get(size() - 1);
        }
        C18109a0.m88300a();
        return null;
    }

    @Override // java.util.NavigableSet
    public E lower(E e10) {
        int iM79362V = m79362V(e10, false) - 1;
        if (iM79362V == -1) {
            return null;
        }
        return this.f82944e.get(iM79362V);
    }

    @Override // kg.AbstractC15403x
    /* JADX INFO: renamed from: m */
    public boolean mo79324m() {
        return this.f82944e.mo79324m();
    }

    @Override // kg.AbstractC15403x, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: o */
    public AbstractC15379l1<E> iterator() {
        return this.f82944e.iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f82944e.size();
    }
}
