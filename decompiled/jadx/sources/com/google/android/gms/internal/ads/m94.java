package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public abstract class m94 extends h94 implements List, RandomAccess {

    /* JADX INFO: renamed from: b */
    public static final dc4 f52503b = new j94(ib4.f49825e, 0);

    /* JADX INFO: renamed from: A */
    public static m94 m52732A(Comparator comparator, Iterable iterable) {
        Object[] array = (iterable instanceof Collection ? (Collection) iterable : oa4.m53776a(((m94) iterable).listIterator(0))).toArray();
        int length = array.length;
        gb4.m49680a(array, length);
        Arrays.sort(array, comparator);
        return m52733C(array, length);
    }

    /* JADX INFO: renamed from: C */
    public static m94 m52733C(Object[] objArr, int i10) {
        return i10 == 0 ? ib4.f49825e : new ib4(objArr, i10);
    }

    /* JADX INFO: renamed from: E */
    public static i94 m52734E(int i10) {
        g84.m49658b(i10, "expectedSize");
        return new i94(i10);
    }

    /* JADX INFO: renamed from: r */
    public static m94 m52735r() {
        return ib4.f49825e;
    }

    /* JADX INFO: renamed from: s */
    public static m94 m52736s(Object obj) {
        Object[] objArr = {obj};
        gb4.m49680a(objArr, 1);
        return m52733C(objArr, 1);
    }

    /* JADX INFO: renamed from: t */
    public static m94 m52737t(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        gb4.m49680a(objArr, 2);
        return m52733C(objArr, 2);
    }

    /* JADX INFO: renamed from: u */
    public static m94 m52738u(Object obj, Object obj2, Object obj3) {
        Object[] objArr = {obj, obj2, obj3};
        gb4.m49680a(objArr, 3);
        return m52733C(objArr, 3);
    }

    /* JADX INFO: renamed from: v */
    public static m94 m52739v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        Object[] objArr = {obj, obj2, obj3, obj4, obj5};
        gb4.m49680a(objArr, 5);
        return m52733C(objArr, 5);
    }

    /* JADX INFO: renamed from: w */
    public static m94 m52740w(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        Object[] objArr = {obj, obj2, obj3, obj4, obj5, obj6};
        gb4.m49680a(objArr, 6);
        return m52733C(objArr, 6);
    }

    @SafeVarargs
    /* JADX INFO: renamed from: x */
    public static m94 m52741x(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object... objArr) {
        int length = objArr.length;
        int i10 = length + 12;
        Object[] objArr2 = new Object[i10];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        objArr2[6] = obj7;
        objArr2[7] = obj8;
        objArr2[8] = obj9;
        objArr2[9] = obj10;
        objArr2[10] = obj11;
        objArr2[11] = obj12;
        System.arraycopy(objArr, 0, objArr2, 12, length);
        gb4.m49680a(objArr2, i10);
        return m52733C(objArr2, i10);
    }

    /* JADX INFO: renamed from: y */
    public static m94 m52742y(Collection collection) {
        if (!(collection instanceof h94)) {
            Object[] array = collection.toArray();
            int length = array.length;
            gb4.m49680a(array, length);
            return m52733C(array, length);
        }
        m94 m94VarMo50274j = ((h94) collection).mo50274j();
        if (!m94VarMo50274j.mo50275m()) {
            return m94VarMo50274j;
        }
        Object[] array2 = m94VarMo50274j.toArray();
        return m52733C(array2, array2.length);
    }

    /* JADX INFO: renamed from: z */
    public static m94 m52743z(Object[] objArr) {
        if (objArr.length == 0) {
            return ib4.f49825e;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        int length = objArr2.length;
        gb4.m49680a(objArr2, length);
        return m52733C(objArr2, length);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public final dc4 listIterator(int i10) {
        g64.m49642m(i10, size(), "index");
        return isEmpty() ? f52503b : new j94(this, i10);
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

    @Override // com.google.android.gms.internal.ads.h94, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: e */
    public final cc4 iterator() {
        return listIterator(0);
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

    @Override // java.util.List
    public final int indexOf(Object obj) {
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

    @Override // com.google.android.gms.internal.ads.h94, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return listIterator(0);
    }

    @Override // com.google.android.gms.internal.ads.h94
    @Deprecated
    /* JADX INFO: renamed from: j */
    public final m94 mo50274j() {
        return this;
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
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

    @Override // com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: o */
    public int mo50276o(Object[] objArr, int i10) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            objArr[i10 + i11] = get(i11);
        }
        return i10 + size;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public m94 subList(int i10, int i11) {
        g64.m49643n(i10, i11, size());
        int i12 = i11 - i10;
        if (i12 == size()) {
            return this;
        }
        return i12 == 0 ? ib4.f49825e : new l94(this, i10, i12);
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
}
