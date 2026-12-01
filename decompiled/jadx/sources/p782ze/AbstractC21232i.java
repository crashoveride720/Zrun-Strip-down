package p782ze;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.RandomAccess;

/* JADX INFO: renamed from: ze.i */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC21232i extends AbstractC21227d implements List, RandomAccess {

    /* JADX INFO: renamed from: b */
    public static final AbstractC21236m f102966b = new C21229f(C21234k.f102967e, 0);

    /* JADX INFO: renamed from: o */
    public static AbstractC21232i m99044o() {
        return C21234k.f102967e;
    }

    /* JADX INFO: renamed from: q */
    public static AbstractC21232i m99045q(Object obj) {
        Object[] objArr = {obj};
        C21233j.m99050a(objArr, 1);
        return m99048t(objArr, 1);
    }

    /* JADX INFO: renamed from: r */
    public static AbstractC21232i m99046r(Object obj, Object obj2, Object obj3) {
        Object[] objArr = {obj, obj2, obj3};
        C21233j.m99050a(objArr, 3);
        return m99048t(objArr, 3);
    }

    /* JADX INFO: renamed from: s */
    public static AbstractC21232i m99047s(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        Object[] objArr = {obj, obj2, obj3, obj4, obj5, obj6};
        C21233j.m99050a(objArr, 6);
        return m99048t(objArr, 6);
    }

    /* JADX INFO: renamed from: t */
    public static AbstractC21232i m99048t(Object[] objArr, int i10) {
        return i10 == 0 ? C21234k.f102967e : new C21234k(objArr, i10);
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i10, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i10, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list = (List) obj;
        int size = size();
        if (size != list.size()) {
            return false;
        }
        if (list instanceof RandomAccess) {
            for (int i10 = 0; i10 < size; i10++) {
                if (!Objects.equals(get(i10), list.get(i10))) {
                    return false;
                }
            }
            return true;
        }
        Iterator it = iterator();
        Iterator it2 = list.iterator();
        while (it.hasNext()) {
            if (!it2.hasNext() || !Objects.equals(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int iHashCode = 1;
        for (int i10 = 0; i10 < size; i10++) {
            iHashCode = (iHashCode * 31) + get(i10).hashCode();
        }
        return iHashCode;
    }

    @Override // p782ze.AbstractC21227d
    /* JADX INFO: renamed from: i */
    public int mo99037i(Object[] objArr, int i10) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            objArr[i11] = get(i11);
        }
        return size;
    }

    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (obj.equals(get(i10))) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ Iterator iterator() {
        return listIterator(0);
    }

    /* JADX INFO: renamed from: j */
    public AbstractC21232i mo99041j() {
        return size() <= 1 ? this : new C21230g(this);
    }

    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final /* synthetic */ ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public AbstractC21232i subList(int i10, int i11) {
        C21242s.m99059d(i10, i11, size());
        int i12 = i11 - i10;
        if (i12 == size()) {
            return this;
        }
        return i12 == 0 ? C21234k.f102967e : new C21231h(this, i10, i12);
    }

    @Override // java.util.List
    @Deprecated
    public final Object remove(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final Object set(int i10, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final AbstractC21236m listIterator(int i10) {
        C21242s.m99058c(i10, size(), "index");
        return isEmpty() ? f102966b : new C21229f(this, i10);
    }
}
