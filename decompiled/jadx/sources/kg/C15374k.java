package kg;

import p416jg.C14892o;

/* JADX INFO: renamed from: kg.k */
/* JADX INFO: loaded from: classes4.dex */
public final class C15374k {
    /* JADX INFO: renamed from: a */
    public static void m79551a(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + obj2);
        }
        if (obj2 != null) {
            return;
        }
        throw new NullPointerException("null value in entry: " + obj + "=null");
    }

    /* JADX INFO: renamed from: b */
    public static int m79552b(int i10, String str) {
        if (i10 >= 0) {
            return i10;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i10);
    }

    /* JADX INFO: renamed from: c */
    public static void m79553c(boolean z10) {
        C14892o.m77300r(z10, "no calls to next() since the last call to remove()");
    }
}
