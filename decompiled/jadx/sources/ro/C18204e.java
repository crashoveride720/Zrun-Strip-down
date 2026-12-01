package ro;

/* JADX INFO: renamed from: ro.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C18204e {
    /* JADX INFO: renamed from: a */
    public static final String m88506a(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        return "Random range is empty: [" + obj + ", " + obj2 + ").";
    }

    /* JADX INFO: renamed from: b */
    public static final void m88507b(int i10, int i11) {
        if (i11 > i10) {
            return;
        }
        C18203d.m88505a(m88506a(Integer.valueOf(i10), Integer.valueOf(i11)));
    }

    /* JADX INFO: renamed from: c */
    public static final int m88508c(int i10) {
        return 31 - Integer.numberOfLeadingZeros(i10);
    }

    /* JADX INFO: renamed from: d */
    public static final int m88509d(int i10, int i11) {
        return (i10 >>> (32 - i11)) & ((-i11) >> 31);
    }
}
