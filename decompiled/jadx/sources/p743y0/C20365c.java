package p743y0;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.C15509j;
import p527oo.InterfaceC17000b;
import p765yn.C20771a0;
import p765yn.C20792l;
import p769z0.C20932a;

/* JADX INFO: renamed from: y0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C20365c<E> implements Collection<E>, Set<E>, InterfaceC17000b {

    /* JADX INFO: renamed from: a */
    public int[] f100374a;

    /* JADX INFO: renamed from: b */
    public Object[] f100375b;

    /* JADX INFO: renamed from: c */
    public int f100376c;

    /* JADX INFO: renamed from: y0.c$a */
    public final class a extends AbstractC20370h<E> {
        public a() {
            super(C20365c.this.m96005j());
        }

        @Override // p743y0.AbstractC20370h
        /* JADX INFO: renamed from: a */
        public E mo95997a(int i10) {
            return C20365c.this.m96010t(i10);
        }

        @Override // p743y0.AbstractC20370h
        /* JADX INFO: renamed from: b */
        public void mo95998b(int i10) {
            C20365c.this.m96006o(i10);
        }
    }

    public C20365c(int i10) {
        this.f100374a = C20932a.f102151a;
        this.f100375b = C20932a.f102153c;
        if (i10 > 0) {
            C20367e.m96012a(this, i10);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e10) {
        int i10;
        int iM96014c;
        int iM96005j = m96005j();
        if (e10 == null) {
            iM96014c = C20367e.m96015d(this);
            i10 = 0;
        } else {
            int iHashCode = e10.hashCode();
            i10 = iHashCode;
            iM96014c = C20367e.m96014c(this, e10, iHashCode);
        }
        if (iM96014c >= 0) {
            return false;
        }
        int i11 = ~iM96014c;
        if (iM96005j >= m96003h().length) {
            int i12 = 8;
            if (iM96005j >= 8) {
                i12 = (iM96005j >> 1) + iM96005j;
            } else if (iM96005j < 4) {
                i12 = 4;
            }
            int[] iArrM96003h = m96003h();
            Object[] objArrM96002g = m96002g();
            C20367e.m96012a(this, i12);
            if (iM96005j != m96005j()) {
                C20364b.m96000a();
                return false;
            }
            if (!(m96003h().length == 0)) {
                C20792l.m97622i(iArrM96003h, m96003h(), 0, 0, iArrM96003h.length, 6, null);
                C20792l.m97623j(objArrM96002g, m96002g(), 0, 0, objArrM96002g.length, 6, null);
            }
        }
        if (i11 < iM96005j) {
            int i13 = i11 + 1;
            C20792l.m97618e(m96003h(), m96003h(), i13, i11, iM96005j);
            C20792l.m97620g(m96002g(), m96002g(), i13, i11, iM96005j);
        }
        if (iM96005j != m96005j() || i11 >= m96003h().length) {
            C20364b.m96000a();
            return false;
        }
        m96003h()[i11] = i10;
        m96002g()[i11] = e10;
        m96009s(m96005j() + 1);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        collection.getClass();
        m96001e(m96005j() + collection.size());
        Iterator<? extends E> it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        if (m96005j() != 0) {
            m96008r(C20932a.f102151a);
            m96007q(C20932a.f102153c);
            m96009s(0);
        }
        if (m96005j() == 0) {
            return;
        }
        C20364b.m96000a();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<? extends Object> collection) {
        collection.getClass();
        Iterator<? extends Object> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final void m96001e(int i10) {
        int iM96005j = m96005j();
        if (m96003h().length < i10) {
            int[] iArrM96003h = m96003h();
            Object[] objArrM96002g = m96002g();
            C20367e.m96012a(this, i10);
            if (m96005j() > 0) {
                C20792l.m97622i(iArrM96003h, m96003h(), 0, 0, m96005j(), 6, null);
                C20792l.m97623j(objArrM96002g, m96002g(), 0, 0, m96005j(), 6, null);
            }
        }
        if (m96005j() == iM96005j) {
            return;
        }
        C20364b.m96000a();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || size() != ((Set) obj).size()) {
            return false;
        }
        try {
            int iM96005j = m96005j();
            for (int i10 = 0; i10 < iM96005j; i10++) {
                if (!((Set) obj).contains(m96010t(i10))) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    public final Object[] m96002g() {
        return this.f100375b;
    }

    /* JADX INFO: renamed from: h */
    public final int[] m96003h() {
        return this.f100374a;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArrM96003h = m96003h();
        int iM96005j = m96005j();
        int i10 = 0;
        for (int i11 = 0; i11 < iM96005j; i11++) {
            i10 += iArrM96003h[i11];
        }
        return i10;
    }

    /* JADX INFO: renamed from: i */
    public int m96004i() {
        return this.f100376c;
    }

    public final int indexOf(Object obj) {
        return obj == null ? C20367e.m96015d(this) : C20367e.m96014c(this, obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return m96005j() <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return new a();
    }

    /* JADX INFO: renamed from: j */
    public final int m96005j() {
        return this.f100376c;
    }

    /* JADX INFO: renamed from: o */
    public final E m96006o(int i10) {
        int i11;
        Object[] objArr;
        int iM96005j = m96005j();
        E e10 = (E) m96002g()[i10];
        if (iM96005j <= 1) {
            clear();
            return e10;
        }
        int i12 = iM96005j - 1;
        if (m96003h().length <= 8 || m96005j() >= m96003h().length / 3) {
            if (i10 < i12) {
                int i13 = i10 + 1;
                C20792l.m97618e(m96003h(), m96003h(), i10, i13, iM96005j);
                C20792l.m97620g(m96002g(), m96002g(), i10, i13, iM96005j);
            }
            m96002g()[i12] = null;
        } else {
            int iM96005j2 = m96005j() > 8 ? m96005j() + (m96005j() >> 1) : 8;
            int[] iArrM96003h = m96003h();
            Object[] objArrM96002g = m96002g();
            C20367e.m96012a(this, iM96005j2);
            if (i10 > 0) {
                C20792l.m97622i(iArrM96003h, m96003h(), 0, 0, i10, 6, null);
                objArr = objArrM96002g;
                C20792l.m97623j(objArr, m96002g(), 0, 0, i10, 6, null);
                i11 = i10;
            } else {
                i11 = i10;
                objArr = objArrM96002g;
            }
            if (i11 < i12) {
                int i14 = i11 + 1;
                C20792l.m97618e(iArrM96003h, m96003h(), i11, i14, iM96005j);
                C20792l.m97620g(objArr, m96002g(), i11, i14, iM96005j);
            }
        }
        if (iM96005j == m96005j()) {
            m96009s(i12);
            return e10;
        }
        C20364b.m96000a();
        return null;
    }

    /* JADX INFO: renamed from: q */
    public final void m96007q(Object[] objArr) {
        objArr.getClass();
        this.f100375b = objArr;
    }

    /* JADX INFO: renamed from: r */
    public final void m96008r(int[] iArr) {
        iArr.getClass();
        this.f100374a = iArr;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        m96006o(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<? extends Object> collection) {
        collection.getClass();
        Iterator<? extends Object> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<? extends Object> collection) {
        collection.getClass();
        boolean z10 = false;
        for (int iM96005j = m96005j() - 1; -1 < iM96005j; iM96005j--) {
            if (!C20771a0.m97525Q(collection, m96002g()[iM96005j])) {
                m96006o(iM96005j);
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: s */
    public final void m96009s(int i10) {
        this.f100376c = i10;
    }

    @Override // java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return m96004i();
    }

    /* JADX INFO: renamed from: t */
    public final E m96010t(int i10) {
        return (E) m96002g()[i10];
    }

    @Override // java.util.Collection, java.util.Set
    public final <T> T[] toArray(T[] tArr) {
        tArr.getClass();
        T[] tArr2 = (T[]) C20366d.m96011a(tArr, this.f100376c);
        C20792l.m97620g(this.f100375b, tArr2, 0, 0, this.f100376c);
        tArr2.getClass();
        return tArr2;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(m96005j() * 14);
        sb2.append('{');
        int iM96005j = m96005j();
        for (int i10 = 0; i10 < iM96005j; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            E eM96010t = m96010t(i10);
            if (eM96010t != this) {
                sb2.append(eM96010t);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public C20365c() {
        this(0, 1, null);
    }

    public /* synthetic */ C20365c(int i10, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 0 : i10);
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return C20792l.m97626m(this.f100375b, 0, this.f100376c);
    }
}
