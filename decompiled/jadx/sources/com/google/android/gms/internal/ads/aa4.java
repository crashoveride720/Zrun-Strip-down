package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public final class aa4 {
    /* JADX INFO: renamed from: a */
    public static boolean m46134a(Iterable iterable, i64 i64Var) {
        if ((iterable instanceof RandomAccess) && (iterable instanceof List)) {
            i64Var.getClass();
            return m46136c((List) iterable, i64Var);
        }
        Iterator it = iterable.iterator();
        i64Var.getClass();
        boolean z10 = false;
        while (it.hasNext()) {
            if (i64Var.mo48098a(it.next())) {
                it.remove();
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: b */
    public static Object m46135b(Iterable iterable, Object obj) {
        cc4 it = ((tb4) iterable).iterator();
        return it.hasNext() ? it.next() : obj;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m46136c(List list, i64 i64Var) {
        int i10 = 0;
        int i11 = 0;
        while (i10 < list.size()) {
            Object obj = list.get(i10);
            if (!i64Var.mo48098a(obj)) {
                if (i10 > i11) {
                    try {
                        list.set(i11, obj);
                    } catch (IllegalArgumentException unused) {
                        m46137d(list, i64Var, i11, i10);
                        return true;
                    } catch (UnsupportedOperationException unused2) {
                        m46137d(list, i64Var, i11, i10);
                        return true;
                    }
                }
                i11++;
            }
            i10++;
        }
        list.subList(i11, list.size()).clear();
        return i10 != i11;
    }

    /* JADX INFO: renamed from: d */
    public static void m46137d(List list, i64 i64Var, int i10, int i11) {
        int size = list.size();
        while (true) {
            size--;
            if (size <= i11) {
                break;
            } else if (i64Var.mo48098a(list.get(size))) {
                list.remove(size);
            }
        }
        while (true) {
            i11--;
            if (i11 < i10) {
                return;
            } else {
                list.remove(i11);
            }
        }
    }
}
