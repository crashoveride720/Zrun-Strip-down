package p765yn;

import com.baidu.p055ar.C3091e0;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p614rp.C18248r0;
import to.C18912h;

/* JADX INFO: renamed from: yn.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C20786i<E> extends AbstractC20780f<E> {

    /* JADX INFO: renamed from: d */
    public static final a f102010d = new a(null);

    /* JADX INFO: renamed from: e */
    public static final Object[] f102011e = new Object[0];

    /* JADX INFO: renamed from: a */
    public int f102012a;

    /* JADX INFO: renamed from: b */
    public Object[] f102013b;

    /* JADX INFO: renamed from: c */
    public int f102014c;

    public C20786i(int i10) {
        Object[] objArr;
        if (i10 == 0) {
            objArr = f102011e;
        } else {
            if (i10 <= 0) {
                C3091e0.m13616a("Illegal Capacity: ", i10);
                throw null;
            }
            objArr = new Object[i10];
        }
        this.f102013b = objArr;
    }

    /* JADX INFO: renamed from: o */
    private final void m97598o(int i10) {
        if (i10 < 0) {
            C18248r0.m88772a("Deque is too big.");
            return;
        }
        Object[] objArr = this.f102013b;
        if (i10 <= objArr.length) {
            return;
        }
        if (objArr == f102011e) {
            this.f102013b = new Object[C18912h.m91892d(i10, 10)];
        } else {
            m97600i(AbstractC20776d.f101994a.m97576e(objArr.length, i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, E e10) {
        AbstractC20776d.f101994a.m97574c(i10, size());
        if (i10 == size()) {
            addLast(e10);
            return;
        }
        if (i10 == 0) {
            addFirst(e10);
            return;
        }
        m97607v();
        m97598o(size() + 1);
        int iM97606u = m97606u(this.f102012a + i10);
        if (i10 < ((size() + 1) >> 1)) {
            int iM97601j = m97601j(iM97606u);
            int iM97601j2 = m97601j(this.f102012a);
            int i11 = this.f102012a;
            Object[] objArr = this.f102013b;
            if (iM97601j >= i11) {
                objArr[iM97601j2] = objArr[i11];
                C20792l.m97620g(objArr, objArr, i11, i11 + 1, iM97601j + 1);
            } else {
                C20792l.m97620g(objArr, objArr, i11 - 1, i11, objArr.length);
                Object[] objArr2 = this.f102013b;
                objArr2[objArr2.length - 1] = objArr2[0];
                C20792l.m97620g(objArr2, objArr2, 0, 1, iM97601j + 1);
            }
            this.f102013b[iM97601j] = e10;
            this.f102012a = iM97601j2;
        } else {
            int iM97606u2 = m97606u(this.f102012a + size());
            Object[] objArr3 = this.f102013b;
            if (iM97606u < iM97606u2) {
                C20792l.m97620g(objArr3, objArr3, iM97606u + 1, iM97606u, iM97606u2);
            } else {
                C20792l.m97620g(objArr3, objArr3, 1, 0, iM97606u2);
                Object[] objArr4 = this.f102013b;
                objArr4[0] = objArr4[objArr4.length - 1];
                C20792l.m97620g(objArr4, objArr4, iM97606u + 1, iM97606u, objArr4.length - 1);
            }
            this.f102013b[iM97606u] = e10;
        }
        this.f102014c = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection<? extends E> collection) {
        collection.getClass();
        AbstractC20776d.f101994a.m97574c(i10, size());
        if (collection.isEmpty()) {
            return false;
        }
        if (i10 == size()) {
            return addAll(collection);
        }
        m97607v();
        m97598o(size() + collection.size());
        int iM97606u = m97606u(this.f102012a + size());
        int iM97606u2 = m97606u(this.f102012a + i10);
        int size = collection.size();
        if (i10 < ((size() + 1) >> 1)) {
            int i11 = this.f102012a;
            int length = i11 - size;
            if (iM97606u2 >= i11) {
                Object[] objArr = this.f102013b;
                if (length >= 0) {
                    C20792l.m97620g(objArr, objArr, length, i11, iM97606u2);
                } else {
                    length += objArr.length;
                    int i12 = iM97606u2 - i11;
                    int length2 = objArr.length - length;
                    if (length2 >= i12) {
                        C20792l.m97620g(objArr, objArr, length, i11, iM97606u2);
                    } else {
                        C20792l.m97620g(objArr, objArr, length, i11, i11 + length2);
                        Object[] objArr2 = this.f102013b;
                        C20792l.m97620g(objArr2, objArr2, 0, this.f102012a + length2, iM97606u2);
                    }
                }
            } else {
                Object[] objArr3 = this.f102013b;
                C20792l.m97620g(objArr3, objArr3, length, i11, objArr3.length);
                Object[] objArr4 = this.f102013b;
                if (size >= iM97606u2) {
                    C20792l.m97620g(objArr4, objArr4, objArr4.length - size, 0, iM97606u2);
                } else {
                    C20792l.m97620g(objArr4, objArr4, objArr4.length - size, 0, size);
                    Object[] objArr5 = this.f102013b;
                    C20792l.m97620g(objArr5, objArr5, 0, size, iM97606u2);
                }
            }
            this.f102012a = length;
            m97599h(m97604s(iM97606u2 - size), collection);
        } else {
            int i13 = iM97606u2 + size;
            Object[] objArr6 = this.f102013b;
            if (iM97606u2 < iM97606u) {
                int i14 = size + iM97606u;
                if (i14 <= objArr6.length) {
                    C20792l.m97620g(objArr6, objArr6, i13, iM97606u2, iM97606u);
                } else if (i13 >= objArr6.length) {
                    C20792l.m97620g(objArr6, objArr6, i13 - objArr6.length, iM97606u2, iM97606u);
                } else {
                    int length3 = iM97606u - (i14 - objArr6.length);
                    C20792l.m97620g(objArr6, objArr6, 0, length3, iM97606u);
                    Object[] objArr7 = this.f102013b;
                    C20792l.m97620g(objArr7, objArr7, i13, iM97606u2, length3);
                }
            } else {
                C20792l.m97620g(objArr6, objArr6, size, 0, iM97606u);
                Object[] objArr8 = this.f102013b;
                if (i13 >= objArr8.length) {
                    C20792l.m97620g(objArr8, objArr8, i13 - objArr8.length, iM97606u2, objArr8.length);
                } else {
                    C20792l.m97620g(objArr8, objArr8, 0, objArr8.length - size, objArr8.length);
                    Object[] objArr9 = this.f102013b;
                    C20792l.m97620g(objArr9, objArr9, i13, iM97606u2, objArr9.length - size);
                }
            }
            m97599h(iM97606u2, collection);
        }
        return true;
    }

    public final void addFirst(E e10) {
        m97607v();
        m97598o(size() + 1);
        int iM97601j = m97601j(this.f102012a);
        this.f102012a = iM97601j;
        this.f102013b[iM97601j] = e10;
        this.f102014c = size() + 1;
    }

    public final void addLast(E e10) {
        m97607v();
        m97598o(size() + 1);
        this.f102013b[m97606u(this.f102012a + size())] = e10;
        this.f102014c = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            m97607v();
            m97605t(this.f102012a, m97606u(this.f102012a + size()));
        }
        this.f102012a = 0;
        this.f102014c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // p765yn.AbstractC20780f
    /* JADX INFO: renamed from: e */
    public int mo97591e() {
        return this.f102014c;
    }

    @Override // p765yn.AbstractC20780f
    /* JADX INFO: renamed from: g */
    public E mo97592g(int i10) {
        AbstractC20776d.f101994a.m97573b(i10, size());
        if (i10 == C20803r.m97727n(this)) {
            return removeLast();
        }
        if (i10 == 0) {
            return removeFirst();
        }
        m97607v();
        int iM97606u = m97606u(this.f102012a + i10);
        E e10 = (E) this.f102013b[iM97606u];
        int size = size() >> 1;
        int i11 = this.f102012a;
        if (i10 < size) {
            Object[] objArr = this.f102013b;
            if (iM97606u >= i11) {
                C20792l.m97620g(objArr, objArr, i11 + 1, i11, iM97606u);
            } else {
                C20792l.m97620g(objArr, objArr, 1, 0, iM97606u);
                Object[] objArr2 = this.f102013b;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i12 = this.f102012a;
                C20792l.m97620g(objArr2, objArr2, i12 + 1, i12, objArr2.length - 1);
            }
            Object[] objArr3 = this.f102013b;
            int i13 = this.f102012a;
            objArr3[i13] = null;
            this.f102012a = m97603r(i13);
        } else {
            int iM97606u2 = m97606u(i11 + C20803r.m97727n(this));
            Object[] objArr4 = this.f102013b;
            if (iM97606u <= iM97606u2) {
                C20792l.m97620g(objArr4, objArr4, iM97606u, iM97606u + 1, iM97606u2 + 1);
            } else {
                C20792l.m97620g(objArr4, objArr4, iM97606u, iM97606u + 1, objArr4.length);
                Object[] objArr5 = this.f102013b;
                objArr5[objArr5.length - 1] = objArr5[0];
                C20792l.m97620g(objArr5, objArr5, 0, 1, iM97606u2 + 1);
            }
            this.f102013b[iM97606u2] = null;
        }
        this.f102014c = size() - 1;
        return e10;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i10) {
        AbstractC20776d.f101994a.m97573b(i10, size());
        return (E) this.f102013b[m97606u(this.f102012a + i10)];
    }

    /* JADX INFO: renamed from: h */
    public final void m97599h(int i10, Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        int length = this.f102013b.length;
        while (i10 < length && it.hasNext()) {
            this.f102013b[i10] = it.next();
            i10++;
        }
        int i11 = this.f102012a;
        for (int i12 = 0; i12 < i11 && it.hasNext(); i12++) {
            this.f102013b[i12] = it.next();
        }
        this.f102014c = size() + collection.size();
    }

    /* JADX INFO: renamed from: i */
    public final void m97600i(int i10) {
        Object[] objArr = new Object[i10];
        Object[] objArr2 = this.f102013b;
        C20792l.m97620g(objArr2, objArr, 0, this.f102012a, objArr2.length);
        Object[] objArr3 = this.f102013b;
        int length = objArr3.length;
        int i11 = this.f102012a;
        C20792l.m97620g(objArr3, objArr, length - i11, 0, i11);
        this.f102012a = 0;
        this.f102013b = objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int i10;
        int iM97606u = m97606u(this.f102012a + size());
        int length = this.f102012a;
        if (length < iM97606u) {
            while (length < iM97606u) {
                if (C15526s.m79938b(obj, this.f102013b[length])) {
                    i10 = this.f102012a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iM97606u) {
            return -1;
        }
        int length2 = this.f102013b.length;
        while (length < length2) {
            if (C15526s.m79938b(obj, this.f102013b[length])) {
                i10 = this.f102012a;
            } else {
                length++;
            }
        }
        for (int i11 = 0; i11 < iM97606u; i11++) {
            if (C15526s.m79938b(obj, this.f102013b[i11])) {
                length = i11 + this.f102013b.length;
                i10 = this.f102012a;
            }
        }
        return -1;
        return length - i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    /* JADX INFO: renamed from: j */
    public final int m97601j(int i10) {
        return i10 == 0 ? C20796n.m97669K(this.f102013b) : i10 - 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        Object[] objArr;
        int iM97669K;
        int i10;
        int iM97606u = m97606u(this.f102012a + size());
        int i11 = this.f102012a;
        if (i11 < iM97606u) {
            iM97669K = iM97606u - 1;
            if (i11 <= iM97669K) {
                while (!C15526s.m79938b(obj, this.f102013b[iM97669K])) {
                    if (iM97669K != i11) {
                        iM97669K--;
                    }
                }
                i10 = this.f102012a;
                return iM97669K - i10;
            }
            return -1;
        }
        if (i11 > iM97606u) {
            do {
                iM97606u--;
                objArr = this.f102013b;
                if (-1 >= iM97606u) {
                    iM97669K = C20796n.m97669K(objArr);
                    int i12 = this.f102012a;
                    if (i12 <= iM97669K) {
                        while (!C15526s.m79938b(obj, this.f102013b[iM97669K])) {
                            if (iM97669K != i12) {
                                iM97669K--;
                            }
                        }
                        i10 = this.f102012a;
                    }
                }
                return iM97669K - i10;
            } while (!C15526s.m79938b(obj, objArr[iM97606u]));
            iM97669K = iM97606u + this.f102013b.length;
            i10 = this.f102012a;
            return iM97669K - i10;
        }
        return -1;
    }

    /* JADX INFO: renamed from: q */
    public final E m97602q() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.f102013b[this.f102012a];
    }

    /* JADX INFO: renamed from: r */
    public final int m97603r(int i10) {
        if (i10 == C20796n.m97669K(this.f102013b)) {
            return 0;
        }
        return i10 + 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        mo97592g(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<?> collection) {
        int iM97606u;
        Object[] objArr;
        collection.getClass();
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.f102013b.length != 0) {
            int iM97606u2 = m97606u(this.f102012a + size());
            int i10 = this.f102012a;
            if (i10 < iM97606u2) {
                iM97606u = i10;
                while (true) {
                    objArr = this.f102013b;
                    if (i10 >= iM97606u2) {
                        break;
                    }
                    Object obj = objArr[i10];
                    if (collection.contains(obj)) {
                        z10 = true;
                    } else {
                        this.f102013b[iM97606u] = obj;
                        iM97606u++;
                    }
                    i10++;
                }
                C20792l.m97628o(objArr, null, iM97606u, iM97606u2);
            } else {
                int length = this.f102013b.length;
                boolean z11 = false;
                int i11 = i10;
                while (i10 < length) {
                    Object[] objArr2 = this.f102013b;
                    Object obj2 = objArr2[i10];
                    objArr2[i10] = null;
                    if (collection.contains(obj2)) {
                        z11 = true;
                    } else {
                        this.f102013b[i11] = obj2;
                        i11++;
                    }
                    i10++;
                }
                iM97606u = m97606u(i11);
                for (int i12 = 0; i12 < iM97606u2; i12++) {
                    Object[] objArr3 = this.f102013b;
                    Object obj3 = objArr3[i12];
                    objArr3[i12] = null;
                    if (collection.contains(obj3)) {
                        z11 = true;
                    } else {
                        this.f102013b[iM97606u] = obj3;
                        iM97606u = m97603r(iM97606u);
                    }
                }
                z10 = z11;
            }
            if (z10) {
                m97607v();
                this.f102014c = m97604s(iM97606u - this.f102012a);
            }
        }
        return z10;
    }

    public final E removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m97607v();
        Object[] objArr = this.f102013b;
        int i10 = this.f102012a;
        E e10 = (E) objArr[i10];
        objArr[i10] = null;
        this.f102012a = m97603r(i10);
        this.f102014c = size() - 1;
        return e10;
    }

    public final E removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m97607v();
        int iM97606u = m97606u(this.f102012a + C20803r.m97727n(this));
        Object[] objArr = this.f102013b;
        E e10 = (E) objArr[iM97606u];
        objArr[iM97606u] = null;
        this.f102014c = size() - 1;
        return e10;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i10, int i11) {
        AbstractC20776d.f101994a.m97575d(i10, i11, size());
        int i12 = i11 - i10;
        if (i12 == 0) {
            return;
        }
        if (i12 == size()) {
            clear();
            return;
        }
        if (i12 == 1) {
            mo97592g(i10);
            return;
        }
        m97607v();
        if (i10 < size() - i11) {
            m97610y(i10, i11);
            int iM97606u = m97606u(this.f102012a + i12);
            m97605t(this.f102012a, iM97606u);
            this.f102012a = iM97606u;
        } else {
            m97611z(i10, i11);
            int iM97606u2 = m97606u(this.f102012a + size());
            m97605t(m97604s(iM97606u2 - i12), iM97606u2);
        }
        this.f102014c = size() - i12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<?> collection) {
        int iM97606u;
        Object[] objArr;
        collection.getClass();
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.f102013b.length != 0) {
            int iM97606u2 = m97606u(this.f102012a + size());
            int i10 = this.f102012a;
            if (i10 < iM97606u2) {
                iM97606u = i10;
                while (true) {
                    objArr = this.f102013b;
                    if (i10 >= iM97606u2) {
                        break;
                    }
                    Object obj = objArr[i10];
                    if (collection.contains(obj)) {
                        this.f102013b[iM97606u] = obj;
                        iM97606u++;
                    } else {
                        z10 = true;
                    }
                    i10++;
                }
                C20792l.m97628o(objArr, null, iM97606u, iM97606u2);
            } else {
                int length = this.f102013b.length;
                boolean z11 = false;
                int i11 = i10;
                while (i10 < length) {
                    Object[] objArr2 = this.f102013b;
                    Object obj2 = objArr2[i10];
                    objArr2[i10] = null;
                    if (collection.contains(obj2)) {
                        this.f102013b[i11] = obj2;
                        i11++;
                    } else {
                        z11 = true;
                    }
                    i10++;
                }
                iM97606u = m97606u(i11);
                for (int i12 = 0; i12 < iM97606u2; i12++) {
                    Object[] objArr3 = this.f102013b;
                    Object obj3 = objArr3[i12];
                    objArr3[i12] = null;
                    if (collection.contains(obj3)) {
                        this.f102013b[iM97606u] = obj3;
                        iM97606u = m97603r(iM97606u);
                    } else {
                        z11 = true;
                    }
                }
                z10 = z11;
            }
            if (z10) {
                m97607v();
                this.f102014c = m97604s(iM97606u - this.f102012a);
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: s */
    public final int m97604s(int i10) {
        return i10 < 0 ? i10 + this.f102013b.length : i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i10, E e10) {
        AbstractC20776d.f101994a.m97573b(i10, size());
        int iM97606u = m97606u(this.f102012a + i10);
        Object[] objArr = this.f102013b;
        E e11 = (E) objArr[iM97606u];
        objArr[iM97606u] = e10;
        return e11;
    }

    /* JADX INFO: renamed from: t */
    public final void m97605t(int i10, int i11) {
        Object[] objArr = this.f102013b;
        if (i10 < i11) {
            C20792l.m97628o(objArr, null, i10, i11);
        } else {
            C20792l.m97628o(objArr, null, i10, objArr.length);
            C20792l.m97628o(this.f102013b, null, 0, i11);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] tArr) {
        tArr.getClass();
        if (tArr.length < size()) {
            tArr = (T[]) C20788j.m97612a(tArr, size());
        }
        T[] tArr2 = tArr;
        int iM97606u = m97606u(this.f102012a + size());
        int i10 = this.f102012a;
        if (i10 < iM97606u) {
            C20792l.m97623j(this.f102013b, tArr2, 0, i10, iM97606u, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr = this.f102013b;
            C20792l.m97620g(objArr, tArr2, 0, this.f102012a, objArr.length);
            Object[] objArr2 = this.f102013b;
            C20792l.m97620g(objArr2, tArr2, objArr2.length - this.f102012a, 0, iM97606u);
        }
        return (T[]) C20802q.m97719f(size(), tArr2);
    }

    /* JADX INFO: renamed from: u */
    public final int m97606u(int i10) {
        Object[] objArr = this.f102013b;
        return i10 >= objArr.length ? i10 - objArr.length : i10;
    }

    /* JADX INFO: renamed from: v */
    public final void m97607v() {
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: w */
    public final E m97608w() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    /* JADX INFO: renamed from: x */
    public final E m97609x() {
        if (isEmpty()) {
            return null;
        }
        return removeLast();
    }

    /* JADX INFO: renamed from: y */
    public final void m97610y(int i10, int i11) {
        int iM97606u = m97606u(this.f102012a + (i10 - 1));
        int iM97606u2 = m97606u(this.f102012a + (i11 - 1));
        while (i10 > 0) {
            int i12 = iM97606u + 1;
            int iMin = Math.min(i10, Math.min(i12, iM97606u2 + 1));
            Object[] objArr = this.f102013b;
            int i13 = iM97606u2 - iMin;
            int i14 = iM97606u - iMin;
            C20792l.m97620g(objArr, objArr, i13 + 1, i14 + 1, i12);
            iM97606u = m97604s(i14);
            iM97606u2 = m97604s(i13);
            i10 -= iMin;
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m97611z(int i10, int i11) {
        int iM97606u = m97606u(this.f102012a + i11);
        int iM97606u2 = m97606u(this.f102012a + i10);
        int size = size();
        while (true) {
            size -= i11;
            if (size <= 0) {
                return;
            }
            Object[] objArr = this.f102013b;
            i11 = Math.min(size, Math.min(objArr.length - iM97606u, objArr.length - iM97606u2));
            Object[] objArr2 = this.f102013b;
            int i12 = iM97606u + i11;
            C20792l.m97620g(objArr2, objArr2, iM97606u2, iM97606u, i12);
            iM97606u = m97606u(i12);
            iM97606u2 = m97606u(iM97606u2 + i11);
        }
    }

    /* JADX INFO: renamed from: yn.i$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    public C20786i() {
        this.f102013b = f102011e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e10) {
        addLast(e10);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends E> collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        m97607v();
        m97598o(size() + collection.size());
        m97599h(m97606u(this.f102012a + size()), collection);
        return true;
    }
}
