package p743y0;

import p769z0.C20932a;

/* JADX INFO: renamed from: y0.n */
/* JADX INFO: loaded from: classes.dex */
public final class C20376n {

    /* JADX INFO: renamed from: a */
    public static final Object f100407a = new Object();

    /* JADX INFO: renamed from: c */
    public static final <E> E m96059c(C20375m<E> c20375m, int i10) {
        E e10;
        c20375m.getClass();
        int iM98103a = C20932a.m98103a(c20375m.f100404b, c20375m.f100406d, i10);
        if (iM98103a < 0 || (e10 = (E) c20375m.f100405c[iM98103a]) == f100407a) {
            return null;
        }
        return e10;
    }

    /* JADX INFO: renamed from: d */
    public static final <E> void m96060d(C20375m<E> c20375m) {
        int i10 = c20375m.f100406d;
        int[] iArr = c20375m.f100404b;
        Object[] objArr = c20375m.f100405c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != f100407a) {
                if (i12 != i11) {
                    iArr[i11] = iArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        c20375m.f100403a = false;
        c20375m.f100406d = i11;
    }
}
