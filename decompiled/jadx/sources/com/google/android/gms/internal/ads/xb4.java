package com.google.android.gms.internal.ads;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract class xb4 extends AbstractSet {
    public /* synthetic */ xb4(byte[] bArr) {
    }

    /* JADX INFO: renamed from: i */
    public static int m57794i(Set set) {
        return set instanceof xb4 ? ((xb4) set).mo56083h() : set.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @Deprecated
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @Deprecated
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: e */
    public abstract cc4 mo56081e();

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        Set set;
        int iM57794i;
        int size;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set) || (iM57794i = m57794i((set = (Set) obj))) < 0) {
            return false;
        }
        if (set instanceof xb4) {
            ((xb4) set).mo56082g();
            size = 0;
        } else {
            size = set.size();
        }
        if (mo56083h() < size) {
            return false;
        }
        cc4 cc4VarMo56081e = mo56081e();
        int i10 = 0;
        while (cc4VarMo56081e.hasNext()) {
            try {
                if (!set.contains(cc4VarMo56081e.next())) {
                    return false;
                }
                i10++;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        if (i10 == iM57794i) {
            return true;
        }
        if (i10 < size) {
            return false;
        }
        Iterator it = set.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            it.next();
            i11++;
            if (i11 > i10) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public abstract int mo56082g();

    /* JADX INFO: renamed from: h */
    public abstract int mo56083h();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @Deprecated
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    @Deprecated
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @Deprecated
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }
}
