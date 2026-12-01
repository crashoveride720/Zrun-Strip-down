package p739xn;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C15507i;
import kotlin.jvm.internal.C15526s;
import p527oo.InterfaceC16999a;
import p765yn.C20796n;

/* JADX INFO: renamed from: xn.c0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20217c0 implements Collection<C20215b0>, InterfaceC16999a {

    /* JADX INFO: renamed from: a */
    public final short[] f100000a;

    /* JADX INFO: renamed from: xn.c0$a */
    public static final class a implements Iterator<C20215b0>, InterfaceC16999a {

        /* JADX INFO: renamed from: a */
        public final short[] f100001a;

        /* JADX INFO: renamed from: b */
        public int f100002b;

        public a(short[] sArr) {
            sArr.getClass();
            this.f100001a = sArr;
        }

        /* JADX INFO: renamed from: a */
        public short m95596a() {
            int i10 = this.f100002b;
            short[] sArr = this.f100001a;
            if (i10 >= sArr.length) {
                throw new NoSuchElementException(String.valueOf(i10));
            }
            this.f100002b = i10 + 1;
            return C20215b0.m95574b(sArr[i10]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f100002b < this.f100001a.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ C20215b0 next() {
            return C20215b0.m95573a(m95596a());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public /* synthetic */ C20217c0(short[] sArr) {
        this.f100000a = sArr;
    }

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ C20217c0 m95580e(short[] sArr) {
        return new C20217c0(sArr);
    }

    /* JADX INFO: renamed from: g */
    public static short[] m95581g(int i10) {
        return m95582h(new short[i10]);
    }

    /* JADX INFO: renamed from: h */
    public static short[] m95582h(short[] sArr) {
        sArr.getClass();
        return sArr;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m95583j(short[] sArr, short s10) {
        return C20796n.m97662D(sArr, s10);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m95584o(short[] sArr, Collection<C20215b0> collection) {
        collection.getClass();
        Collection<C20215b0> collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        for (Object obj : collection2) {
            if (!(obj instanceof C20215b0) || !C20796n.m97662D(sArr, ((C20215b0) obj).m95578f())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m95585q(short[] sArr, Object obj) {
        return (obj instanceof C20217c0) && C15526s.m79938b(sArr, ((C20217c0) obj).m95595z());
    }

    /* JADX INFO: renamed from: r */
    public static final short m95586r(short[] sArr, int i10) {
        return C20215b0.m95574b(sArr[i10]);
    }

    /* JADX INFO: renamed from: t */
    public static int m95587t(short[] sArr) {
        return sArr.length;
    }

    /* JADX INFO: renamed from: u */
    public static int m95588u(short[] sArr) {
        return Arrays.hashCode(sArr);
    }

    /* JADX INFO: renamed from: v */
    public static boolean m95589v(short[] sArr) {
        return sArr.length == 0;
    }

    /* JADX INFO: renamed from: w */
    public static Iterator<C20215b0> m95590w(short[] sArr) {
        return new a(sArr);
    }

    /* JADX INFO: renamed from: x */
    public static final void m95591x(short[] sArr, int i10, short s10) {
        sArr[i10] = s10;
    }

    /* JADX INFO: renamed from: y */
    public static String m95592y(short[] sArr) {
        return "UShortArray(storage=" + Arrays.toString(sArr) + ')';
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(C20215b0 c20215b0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends C20215b0> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C20215b0) {
            return m95593i(((C20215b0) obj).m95578f());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        collection.getClass();
        return m95584o(this.f100000a, collection);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return m95585q(this.f100000a, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return m95588u(this.f100000a);
    }

    /* JADX INFO: renamed from: i */
    public boolean m95593i(short s10) {
        return m95583j(this.f100000a, s10);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m95589v(this.f100000a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<C20215b0> iterator() {
        return m95590w(this.f100000a);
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
        return m95587t(this.f100000a);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        tArr.getClass();
        return (T[]) C15507i.m79891b(this, tArr);
    }

    public String toString() {
        return m95592y(this.f100000a);
    }

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ short[] m95595z() {
        return this.f100000a;
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return C15507i.m79890a(this);
    }
}
