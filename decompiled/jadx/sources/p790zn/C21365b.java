package p790zn;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p527oo.InterfaceC16999a;
import p527oo.InterfaceC17002d;
import p614rp.C18248r0;
import p743y0.C20364b;
import p765yn.AbstractC20776d;
import p765yn.AbstractC20780f;
import p765yn.C20792l;
import p765yn.C20802q;
import retrofit2.C18109a0;

/* JADX INFO: renamed from: zn.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C21365b<E> extends AbstractC20780f<E> implements List<E>, RandomAccess, Serializable, InterfaceC17002d {

    /* JADX INFO: renamed from: d */
    public static final b f103356d = new b(null);

    /* JADX INFO: renamed from: e */
    public static final C21365b f103357e;

    /* JADX INFO: renamed from: a */
    public E[] f103358a;

    /* JADX INFO: renamed from: b */
    public int f103359b;

    /* JADX INFO: renamed from: c */
    public boolean f103360c;

    /* JADX INFO: renamed from: zn.b$c */
    public static final class c<E> implements ListIterator<E>, InterfaceC16999a {

        /* JADX INFO: renamed from: a */
        public final C21365b<E> f103370a;

        /* JADX INFO: renamed from: b */
        public int f103371b;

        /* JADX INFO: renamed from: c */
        public int f103372c;

        /* JADX INFO: renamed from: d */
        public int f103373d;

        public c(C21365b<E> c21365b, int i10) {
            c21365b.getClass();
            this.f103370a = c21365b;
            this.f103371b = i10;
            this.f103372c = -1;
            this.f103373d = ((AbstractList) c21365b).modCount;
        }

        /* JADX INFO: renamed from: a */
        private final void m99515a() {
            if (((AbstractList) this.f103370a).modCount == this.f103373d) {
                return;
            }
            C20364b.m96000a();
        }

        @Override // java.util.ListIterator
        public void add(E e10) {
            m99515a();
            C21365b<E> c21365b = this.f103370a;
            int i10 = this.f103371b;
            this.f103371b = i10 + 1;
            c21365b.add(i10, e10);
            this.f103372c = -1;
            this.f103373d = ((AbstractList) this.f103370a).modCount;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f103371b < this.f103370a.f103359b;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f103371b > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public E next() {
            m99515a();
            if (this.f103371b >= this.f103370a.f103359b) {
                C18109a0.m88300a();
                return null;
            }
            int i10 = this.f103371b;
            this.f103371b = i10 + 1;
            this.f103372c = i10;
            return (E) this.f103370a.f103358a[this.f103372c];
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f103371b;
        }

        @Override // java.util.ListIterator
        public E previous() {
            m99515a();
            int i10 = this.f103371b;
            if (i10 <= 0) {
                C18109a0.m88300a();
                return null;
            }
            int i11 = i10 - 1;
            this.f103371b = i11;
            this.f103372c = i11;
            return (E) this.f103370a.f103358a[this.f103372c];
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f103371b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            m99515a();
            int i10 = this.f103372c;
            if (i10 == -1) {
                C18248r0.m88772a("Call next() or previous() before removing element from the iterator.");
                return;
            }
            this.f103370a.mo97592g(i10);
            this.f103371b = this.f103372c;
            this.f103372c = -1;
            this.f103373d = ((AbstractList) this.f103370a).modCount;
        }

        @Override // java.util.ListIterator
        public void set(E e10) {
            m99515a();
            int i10 = this.f103372c;
            if (i10 != -1) {
                this.f103370a.set(i10, e10);
            } else {
                C18248r0.m88772a("Call next() or previous() before replacing element from the iterator.");
            }
        }
    }

    static {
        C21365b c21365b = new C21365b(0);
        c21365b.f103360c = true;
        f103357e = c21365b;
    }

    public C21365b(int i10) {
        this.f103358a = (E[]) C21366c.m99519d(i10);
    }

    /* JADX INFO: renamed from: E */
    private final void m99478E() {
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public final E m99479F(int i10) {
        m99478E();
        E[] eArr = this.f103358a;
        E e10 = eArr[i10];
        C20792l.m97620g(eArr, eArr, i10, i10 + 1, this.f103359b);
        C21366c.m99521f(this.f103358a, this.f103359b - 1);
        this.f103359b--;
        return e10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public final void m99480G(int i10, int i11) {
        if (i11 > 0) {
            m99478E();
        }
        E[] eArr = this.f103358a;
        C20792l.m97620g(eArr, eArr, i10, i10 + i11, this.f103359b);
        E[] eArr2 = this.f103358a;
        int i12 = this.f103359b;
        C21366c.m99522g(eArr2, i12 - i11, i12);
        this.f103359b -= i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public final int m99481H(int i10, int i11, Collection<? extends E> collection, boolean z10) {
        E[] eArr;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            eArr = this.f103358a;
            if (i12 >= i11) {
                break;
            }
            int i14 = i10 + i12;
            if (collection.contains(eArr[i14]) == z10) {
                E[] eArr2 = this.f103358a;
                i12++;
                eArr2[i13 + i10] = eArr2[i14];
                i13++;
            } else {
                i12++;
            }
        }
        int i15 = i11 - i13;
        C20792l.m97620g(eArr, eArr, i10 + i13, i11 + i10, this.f103359b);
        E[] eArr3 = this.f103358a;
        int i16 = this.f103359b;
        C21366c.m99522g(eArr3, i16 - i15, i16);
        if (i15 > 0) {
            m99478E();
        }
        this.f103359b -= i15;
        return i15;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public final void m99491v(int i10, Collection<? extends E> collection, int i11) {
        m99478E();
        m99497D(i10, i11);
        Iterator<? extends E> it = collection.iterator();
        for (int i12 = 0; i12 < i11; i12++) {
            this.f103358a[i10 + i12] = it.next();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public final void m99492w(int i10, E e10) {
        m99478E();
        m99497D(i10, 1);
        this.f103358a[i10] = e10;
    }

    /* JADX INFO: renamed from: y */
    private final void m99493y() {
        if (this.f103360c) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: z */
    private final boolean m99494z(List<?> list) {
        return C21366c.m99523h(this.f103358a, 0, this.f103359b, list);
    }

    /* JADX INFO: renamed from: A */
    public final void m99495A(int i10) {
        if (i10 < 0) {
            throw new OutOfMemoryError();
        }
        E[] eArr = this.f103358a;
        if (i10 > eArr.length) {
            this.f103358a = (E[]) C21366c.m99520e(this.f103358a, AbstractC20776d.f101994a.m97576e(eArr.length, i10));
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m99496C(int i10) {
        m99495A(this.f103359b + i10);
    }

    /* JADX INFO: renamed from: D */
    public final void m99497D(int i10, int i11) {
        m99496C(i11);
        E[] eArr = this.f103358a;
        C20792l.m97620g(eArr, eArr, i10 + i11, i10, this.f103359b);
        this.f103359b += i11;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, E e10) {
        m99493y();
        AbstractC20776d.f101994a.m97574c(i10, this.f103359b);
        m99492w(i10, e10);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection<? extends E> collection) {
        collection.getClass();
        m99493y();
        AbstractC20776d.f101994a.m97574c(i10, this.f103359b);
        int size = collection.size();
        m99491v(i10, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        m99493y();
        m99480G(0, this.f103359b);
    }

    @Override // p765yn.AbstractC20780f
    /* JADX INFO: renamed from: e */
    public int mo97591e() {
        return this.f103359b;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof List) && m99494z((List) obj);
        }
        return true;
    }

    @Override // p765yn.AbstractC20780f
    /* JADX INFO: renamed from: g */
    public E mo97592g(int i10) {
        m99493y();
        AbstractC20776d.f101994a.m97573b(i10, this.f103359b);
        return m99479F(i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i10) {
        AbstractC20776d.f101994a.m97573b(i10, this.f103359b);
        return this.f103358a[i10];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        return C21366c.m99524i(this.f103358a, 0, this.f103359b);
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        for (int i10 = 0; i10 < this.f103359b; i10++) {
            if (C15526s.m79938b(this.f103358a[i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.f103359b == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        for (int i10 = this.f103359b - 1; i10 >= 0; i10--) {
            if (C15526s.m79938b(this.f103358a[i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator(int i10) {
        AbstractC20776d.f101994a.m97574c(i10, this.f103359b);
        return new c(this, i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        m99493y();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            mo97592g(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<?> collection) {
        collection.getClass();
        m99493y();
        return m99481H(0, this.f103359b, collection, false) > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<?> collection) {
        collection.getClass();
        m99493y();
        return m99481H(0, this.f103359b, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i10, E e10) {
        m99493y();
        AbstractC20776d.f101994a.m97573b(i10, this.f103359b);
        E[] eArr = this.f103358a;
        E e11 = eArr[i10];
        eArr[i10] = e10;
        return e11;
    }

    @Override // java.util.AbstractList, java.util.List
    public List<E> subList(int i10, int i11) {
        AbstractC20776d.f101994a.m97575d(i10, i11, this.f103359b);
        return new a(this.f103358a, i10, i11 - i10, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] tArr) {
        tArr.getClass();
        int length = tArr.length;
        int i10 = this.f103359b;
        E[] eArr = this.f103358a;
        if (length >= i10) {
            C20792l.m97620g(eArr, tArr, 0, 0, i10);
            return (T[]) C20802q.m97719f(this.f103359b, tArr);
        }
        T[] tArr2 = (T[]) Arrays.copyOfRange(eArr, 0, i10, tArr.getClass());
        tArr2.getClass();
        return tArr2;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return C21366c.m99525j(this.f103358a, 0, this.f103359b, this);
    }

    /* JADX INFO: renamed from: x */
    public final List<E> m99498x() {
        m99493y();
        this.f103360c = true;
        return this.f103359b > 0 ? this : f103357e;
    }

    /* JADX INFO: renamed from: zn.b$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        public b() {
        }
    }

    public C21365b() {
        this(0, 1, null);
    }

    public /* synthetic */ C21365b(int i10, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 10 : i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e10) {
        m99493y();
        m99492w(this.f103359b, e10);
        return true;
    }

    /* JADX INFO: renamed from: zn.b$a */
    public static final class a<E> extends AbstractC20780f<E> implements List<E>, RandomAccess, Serializable, InterfaceC17002d {

        /* JADX INFO: renamed from: a */
        public E[] f103361a;

        /* JADX INFO: renamed from: b */
        public final int f103362b;

        /* JADX INFO: renamed from: c */
        public int f103363c;

        /* JADX INFO: renamed from: d */
        public final a<E> f103364d;

        /* JADX INFO: renamed from: e */
        public final C21365b<E> f103365e;

        /* JADX INFO: renamed from: zn.b$a$a, reason: collision with other inner class name */
        public static final class C21801a<E> implements ListIterator<E>, InterfaceC16999a {

            /* JADX INFO: renamed from: a */
            public final a<E> f103366a;

            /* JADX INFO: renamed from: b */
            public int f103367b;

            /* JADX INFO: renamed from: c */
            public int f103368c;

            /* JADX INFO: renamed from: d */
            public int f103369d;

            public C21801a(a<E> aVar, int i10) {
                aVar.getClass();
                this.f103366a = aVar;
                this.f103367b = i10;
                this.f103368c = -1;
                this.f103369d = ((AbstractList) aVar).modCount;
            }

            /* JADX INFO: renamed from: a */
            public final void m99514a() {
                if (((AbstractList) this.f103366a.f103365e).modCount == this.f103369d) {
                    return;
                }
                C20364b.m96000a();
            }

            @Override // java.util.ListIterator
            public void add(E e10) {
                m99514a();
                a<E> aVar = this.f103366a;
                int i10 = this.f103367b;
                this.f103367b = i10 + 1;
                aVar.add(i10, e10);
                this.f103368c = -1;
                this.f103369d = ((AbstractList) this.f103366a).modCount;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                return this.f103367b < this.f103366a.f103363c;
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return this.f103367b > 0;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public E next() {
                m99514a();
                if (this.f103367b >= this.f103366a.f103363c) {
                    C18109a0.m88300a();
                    return null;
                }
                int i10 = this.f103367b;
                this.f103367b = i10 + 1;
                this.f103368c = i10;
                return (E) this.f103366a.f103361a[this.f103366a.f103362b + this.f103368c];
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return this.f103367b;
            }

            @Override // java.util.ListIterator
            public E previous() {
                m99514a();
                int i10 = this.f103367b;
                if (i10 <= 0) {
                    C18109a0.m88300a();
                    return null;
                }
                int i11 = i10 - 1;
                this.f103367b = i11;
                this.f103368c = i11;
                return (E) this.f103366a.f103361a[this.f103366a.f103362b + this.f103368c];
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return this.f103367b - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                m99514a();
                int i10 = this.f103368c;
                if (i10 == -1) {
                    C18248r0.m88772a("Call next() or previous() before removing element from the iterator.");
                    return;
                }
                this.f103366a.mo97592g(i10);
                this.f103367b = this.f103368c;
                this.f103368c = -1;
                this.f103369d = ((AbstractList) this.f103366a).modCount;
            }

            @Override // java.util.ListIterator
            public void set(E e10) {
                m99514a();
                int i10 = this.f103368c;
                if (i10 != -1) {
                    this.f103366a.set(i10, e10);
                } else {
                    C18248r0.m88772a("Call next() or previous() before replacing element from the iterator.");
                }
            }
        }

        public a(E[] eArr, int i10, int i11, a<E> aVar, C21365b<E> c21365b) {
            eArr.getClass();
            c21365b.getClass();
            this.f103361a = eArr;
            this.f103362b = i10;
            this.f103363c = i11;
            this.f103364d = aVar;
            this.f103365e = c21365b;
            ((AbstractList) this).modCount = ((AbstractList) c21365b).modCount;
        }

        /* JADX INFO: renamed from: t */
        private final void m99504t() {
            if (((AbstractList) this.f103365e).modCount == ((AbstractList) this).modCount) {
                return;
            }
            C20364b.m96000a();
        }

        /* JADX INFO: renamed from: x */
        private final void m99505x() {
            ((AbstractList) this).modCount++;
        }

        /* JADX INFO: renamed from: A */
        public final int m99506A(int i10, int i11, Collection<? extends E> collection, boolean z10) {
            a<E> aVar = this.f103364d;
            int iM99506A = aVar != null ? aVar.m99506A(i10, i11, collection, z10) : this.f103365e.m99481H(i10, i11, collection, z10);
            if (iM99506A > 0) {
                m99505x();
            }
            this.f103363c -= iM99506A;
            return iM99506A;
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i10, E e10) {
            m99509u();
            m99504t();
            AbstractC20776d.f101994a.m97574c(i10, this.f103363c);
            m99508s(this.f103362b + i10, e10);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int i10, Collection<? extends E> collection) {
            collection.getClass();
            m99509u();
            m99504t();
            AbstractC20776d.f101994a.m97574c(i10, this.f103363c);
            int size = collection.size();
            m99507r(this.f103362b + i10, collection, size);
            return size > 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            m99509u();
            m99504t();
            m99513z(this.f103362b, this.f103363c);
        }

        @Override // p765yn.AbstractC20780f
        /* JADX INFO: renamed from: e */
        public int mo97591e() {
            m99504t();
            return this.f103363c;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            m99504t();
            if (obj != this) {
                return (obj instanceof List) && m99510v((List) obj);
            }
            return true;
        }

        @Override // p765yn.AbstractC20780f
        /* JADX INFO: renamed from: g */
        public E mo97592g(int i10) {
            m99509u();
            m99504t();
            AbstractC20776d.f101994a.m97573b(i10, this.f103363c);
            return m99512y(this.f103362b + i10);
        }

        @Override // java.util.AbstractList, java.util.List
        public E get(int i10) {
            m99504t();
            AbstractC20776d.f101994a.m97573b(i10, this.f103363c);
            return this.f103361a[this.f103362b + i10];
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            m99504t();
            return C21366c.m99524i(this.f103361a, this.f103362b, this.f103363c);
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            m99504t();
            for (int i10 = 0; i10 < this.f103363c; i10++) {
                if (C15526s.m79938b(this.f103361a[this.f103362b + i10], obj)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            m99504t();
            return this.f103363c == 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<E> iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            m99504t();
            for (int i10 = this.f103363c - 1; i10 >= 0; i10--) {
                if (C15526s.m79938b(this.f103361a[this.f103362b + i10], obj)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<E> listIterator(int i10) {
            m99504t();
            AbstractC20776d.f101994a.m97574c(i10, this.f103363c);
            return new C21801a(this, i10);
        }

        /* JADX INFO: renamed from: r */
        public final void m99507r(int i10, Collection<? extends E> collection, int i11) {
            m99505x();
            a<E> aVar = this.f103364d;
            if (aVar != null) {
                aVar.m99507r(i10, collection, i11);
            } else {
                this.f103365e.m99491v(i10, collection, i11);
            }
            this.f103361a = (E[]) this.f103365e.f103358a;
            this.f103363c += i11;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean remove(Object obj) {
            m99509u();
            m99504t();
            int iIndexOf = indexOf(obj);
            if (iIndexOf >= 0) {
                mo97592g(iIndexOf);
            }
            return iIndexOf >= 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean removeAll(Collection<?> collection) {
            collection.getClass();
            m99509u();
            m99504t();
            return m99506A(this.f103362b, this.f103363c, collection, false) > 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean retainAll(Collection<?> collection) {
            collection.getClass();
            m99509u();
            m99504t();
            return m99506A(this.f103362b, this.f103363c, collection, true) > 0;
        }

        /* JADX INFO: renamed from: s */
        public final void m99508s(int i10, E e10) {
            m99505x();
            a<E> aVar = this.f103364d;
            if (aVar != null) {
                aVar.m99508s(i10, e10);
            } else {
                this.f103365e.m99492w(i10, e10);
            }
            this.f103361a = (E[]) this.f103365e.f103358a;
            this.f103363c++;
        }

        @Override // java.util.AbstractList, java.util.List
        public E set(int i10, E e10) {
            m99509u();
            m99504t();
            AbstractC20776d.f101994a.m97573b(i10, this.f103363c);
            E[] eArr = this.f103361a;
            int i11 = this.f103362b;
            E e11 = eArr[i11 + i10];
            eArr[i11 + i10] = e10;
            return e11;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<E> subList(int i10, int i11) {
            AbstractC20776d.f101994a.m97575d(i10, i11, this.f103363c);
            return new a(this.f103361a, this.f103362b + i10, i11 - i10, this, this.f103365e);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public <T> T[] toArray(T[] tArr) {
            tArr.getClass();
            m99504t();
            int length = tArr.length;
            int i10 = this.f103363c;
            E[] eArr = this.f103361a;
            if (length >= i10) {
                int i11 = this.f103362b;
                C20792l.m97620g(eArr, tArr, 0, i11, i10 + i11);
                return (T[]) C20802q.m97719f(this.f103363c, tArr);
            }
            int i12 = this.f103362b;
            T[] tArr2 = (T[]) Arrays.copyOfRange(eArr, i12, i10 + i12, tArr.getClass());
            tArr2.getClass();
            return tArr2;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            m99504t();
            return C21366c.m99525j(this.f103361a, this.f103362b, this.f103363c, this);
        }

        /* JADX INFO: renamed from: u */
        public final void m99509u() {
            if (m99511w()) {
                throw new UnsupportedOperationException();
            }
        }

        /* JADX INFO: renamed from: v */
        public final boolean m99510v(List<?> list) {
            return C21366c.m99523h(this.f103361a, this.f103362b, this.f103363c, list);
        }

        /* JADX INFO: renamed from: w */
        public final boolean m99511w() {
            return this.f103365e.f103360c;
        }

        /* JADX INFO: renamed from: y */
        public final E m99512y(int i10) {
            m99505x();
            a<E> aVar = this.f103364d;
            E eM99512y = aVar != null ? aVar.m99512y(i10) : (E) this.f103365e.m99479F(i10);
            this.f103363c--;
            return eM99512y;
        }

        /* JADX INFO: renamed from: z */
        public final void m99513z(int i10, int i11) {
            if (i11 > 0) {
                m99505x();
            }
            a<E> aVar = this.f103364d;
            if (aVar != null) {
                aVar.m99513z(i10, i11);
            } else {
                this.f103365e.m99480G(i10, i11);
            }
            this.f103363c -= i11;
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<E> listIterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(E e10) {
            m99509u();
            m99504t();
            m99508s(this.f103362b + this.f103363c, e10);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean addAll(Collection<? extends E> collection) {
            collection.getClass();
            m99509u();
            m99504t();
            int size = collection.size();
            m99507r(this.f103362b + this.f103363c, collection, size);
            return size > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray() {
            m99504t();
            E[] eArr = this.f103361a;
            int i10 = this.f103362b;
            return C20792l.m97626m(eArr, i10, this.f103363c + i10);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends E> collection) {
        collection.getClass();
        m99493y();
        int size = collection.size();
        m99491v(this.f103359b, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return C20792l.m97626m(this.f103358a, 0, this.f103359b);
    }
}
