package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes4.dex */
public final class yb4 {
    /* JADX INFO: renamed from: a */
    public static xb4 m58194a(Set set, Set set2) {
        g64.m49639j(set, "set1");
        g64.m49639j(set2, "set2");
        return new tb4(set, set2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static Set m58195b(Set set, i64 i64Var) {
        if (set instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) set;
            if (!(sortedSet instanceof ub4)) {
                return new vb4(sortedSet, i64Var);
            }
            ub4 ub4Var = (ub4) sortedSet;
            return new vb4((SortedSet) ub4Var.f49151a, l64.m52153b(ub4Var.f49152b, i64Var));
        }
        if (!(set instanceof ub4)) {
            set.getClass();
            return new ub4(set, i64Var);
        }
        ub4 ub4Var2 = (ub4) set;
        return new ub4((Set) ub4Var2.f49151a, l64.m52153b(ub4Var2.f49152b, i64Var));
    }

    /* JADX INFO: renamed from: c */
    public static int m58196c(Set set) {
        Iterator it = set.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m58197d(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size() && set.containsAll(set2)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m58198e(Set set, Iterator it) {
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= set.remove(it.next());
        }
        return zRemove;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m58199f(Set set, Collection collection) {
        collection.getClass();
        if (collection instanceof eb4) {
            collection = ((eb4) collection).m48645k();
        }
        if (!(collection instanceof Set) || collection.size() <= set.size()) {
            return m58198e(set, collection.iterator());
        }
        Iterator it = set.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z10 = true;
            }
        }
        return z10;
    }
}
