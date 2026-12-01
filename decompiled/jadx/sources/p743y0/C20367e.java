package p743y0;

import kotlin.jvm.internal.C15526s;
import p769z0.C20932a;

/* JADX INFO: renamed from: y0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C20367e {
    /* JADX INFO: renamed from: a */
    public static final <E> void m96012a(C20365c<E> c20365c, int i10) {
        c20365c.getClass();
        c20365c.m96008r(new int[i10]);
        c20365c.m96007q(new Object[i10]);
    }

    /* JADX INFO: renamed from: b */
    public static final <E> int m96013b(C20365c<E> c20365c, int i10) {
        c20365c.getClass();
        try {
            return C20932a.m98103a(c20365c.m96003h(), c20365c.m96005j(), i10);
        } catch (IndexOutOfBoundsException unused) {
            C20364b.m96000a();
            return 0;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final <E> int m96014c(C20365c<E> c20365c, Object obj, int i10) {
        c20365c.getClass();
        int iM96005j = c20365c.m96005j();
        if (iM96005j == 0) {
            return -1;
        }
        int iM96013b = m96013b(c20365c, i10);
        if (iM96013b < 0 || C15526s.m79938b(obj, c20365c.m96002g()[iM96013b])) {
            return iM96013b;
        }
        int i11 = iM96013b + 1;
        while (i11 < iM96005j && c20365c.m96003h()[i11] == i10) {
            if (C15526s.m79938b(obj, c20365c.m96002g()[i11])) {
                return i11;
            }
            i11++;
        }
        for (int i12 = iM96013b - 1; i12 >= 0 && c20365c.m96003h()[i12] == i10; i12--) {
            if (C15526s.m79938b(obj, c20365c.m96002g()[i12])) {
                return i12;
            }
        }
        return ~i11;
    }

    /* JADX INFO: renamed from: d */
    public static final <E> int m96015d(C20365c<E> c20365c) {
        c20365c.getClass();
        return m96014c(c20365c, null, 0);
    }
}
