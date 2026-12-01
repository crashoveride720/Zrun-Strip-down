package p739xn;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C15507i;
import kotlin.jvm.internal.C15526s;
import p527oo.InterfaceC16999a;
import p765yn.C20796n;

/* JADX INFO: renamed from: xn.z */
/* JADX INFO: loaded from: classes5.dex */
public final class C20244z implements Collection<C20243y>, InterfaceC16999a {

    /* JADX INFO: renamed from: a */
    public final long[] f100044a;

    /* JADX INFO: renamed from: xn.z$a */
    public static final class a implements Iterator<C20243y>, InterfaceC16999a {

        /* JADX INFO: renamed from: a */
        public final long[] f100045a;

        /* JADX INFO: renamed from: b */
        public int f100046b;

        public a(long[] jArr) {
            jArr.getClass();
            this.f100045a = jArr;
        }

        /* JADX INFO: renamed from: a */
        public long m95697a() {
            int i10 = this.f100046b;
            long[] jArr = this.f100045a;
            if (i10 >= jArr.length) {
                throw new NoSuchElementException(String.valueOf(i10));
            }
            this.f100046b = i10 + 1;
            return C20243y.m95676b(jArr[i10]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f100046b < this.f100045a.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ C20243y next() {
            return C20243y.m95675a(m95697a());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public /* synthetic */ C20244z(long[] jArr) {
        this.f100044a = jArr;
    }

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ C20244z m95681e(long[] jArr) {
        return new C20244z(jArr);
    }

    /* JADX INFO: renamed from: g */
    public static long[] m95682g(int i10) {
        return m95683h(new long[i10]);
    }

    /* JADX INFO: renamed from: h */
    public static long[] m95683h(long[] jArr) {
        jArr.getClass();
        return jArr;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m95684j(long[] jArr, long j10) {
        return C20796n.m97660B(jArr, j10);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m95685o(long[] jArr, Collection<C20243y> collection) {
        collection.getClass();
        Collection<C20243y> collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        for (Object obj : collection2) {
            if (!(obj instanceof C20243y) || !C20796n.m97660B(jArr, ((C20243y) obj).m95680f())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m95686q(long[] jArr, Object obj) {
        return (obj instanceof C20244z) && C15526s.m79938b(jArr, ((C20244z) obj).m95696z());
    }

    /* JADX INFO: renamed from: r */
    public static final long m95687r(long[] jArr, int i10) {
        return C20243y.m95676b(jArr[i10]);
    }

    /* JADX INFO: renamed from: t */
    public static int m95688t(long[] jArr) {
        return jArr.length;
    }

    /* JADX INFO: renamed from: u */
    public static int m95689u(long[] jArr) {
        return Arrays.hashCode(jArr);
    }

    /* JADX INFO: renamed from: v */
    public static boolean m95690v(long[] jArr) {
        return jArr.length == 0;
    }

    /* JADX INFO: renamed from: w */
    public static Iterator<C20243y> m95691w(long[] jArr) {
        return new a(jArr);
    }

    /* JADX INFO: renamed from: x */
    public static final void m95692x(long[] jArr, int i10, long j10) {
        jArr[i10] = j10;
    }

    /* JADX INFO: renamed from: y */
    public static String m95693y(long[] jArr) {
        return "ULongArray(storage=" + Arrays.toString(jArr) + ')';
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(C20243y c20243y) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends C20243y> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C20243y) {
            return m95694i(((C20243y) obj).m95680f());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        collection.getClass();
        return m95685o(this.f100044a, collection);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return m95686q(this.f100044a, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return m95689u(this.f100044a);
    }

    /* JADX INFO: renamed from: i */
    public boolean m95694i(long j10) {
        return m95684j(this.f100044a, j10);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m95690v(this.f100044a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<C20243y> iterator() {
        return m95691w(this.f100044a);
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
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public int size() {
        return m95688t(this.f100044a);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        tArr.getClass();
        return (T[]) C15507i.m79891b(this, tArr);
    }

    public String toString() {
        return m95693y(this.f100044a);
    }

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ long[] m95696z() {
        return this.f100044a;
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return C15507i.m79890a(this);
    }
}
