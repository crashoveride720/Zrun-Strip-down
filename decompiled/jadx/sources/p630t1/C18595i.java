package p630t1;

import java.util.Locale;
import p490n6.C16412h0;
import p614rp.C18246q0;
import p614rp.C18248r0;

/* JADX INFO: renamed from: t1.i */
/* JADX INFO: loaded from: classes.dex */
public final class C18595i {
    /* JADX INFO: renamed from: a */
    public static void m90001a(boolean z10) {
        if (z10) {
            return;
        }
        C18246q0.m88765a();
    }

    /* JADX INFO: renamed from: b */
    public static void m90002b(boolean z10, Object obj) {
        if (!z10) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m90003c(int i10, int i11, int i12, String str) {
        if (i10 < i11) {
            C16412h0.m82600a(String.format(Locale.US, "%s is out of range of [%d, %d] (too low)", str, Integer.valueOf(i11), Integer.valueOf(i12)));
            return 0;
        }
        if (i10 <= i12) {
            return i10;
        }
        C16412h0.m82600a(String.format(Locale.US, "%s is out of range of [%d, %d] (too high)", str, Integer.valueOf(i11), Integer.valueOf(i12)));
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public static int m90004d(int i10) {
        if (i10 >= 0) {
            return i10;
        }
        C18246q0.m88765a();
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public static int m90005e(int i10, String str) {
        if (i10 >= 0) {
            return i10;
        }
        C16412h0.m82600a(str);
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public static int m90006f(int i10, int i11) {
        if ((i10 & i11) == i10) {
            return i10;
        }
        C18594h.m90000a("Requested flags 0x", Integer.toHexString(i10), ", but only 0x", Integer.toHexString(i11), " are allowed");
        return 0;
    }

    /* JADX INFO: renamed from: g */
    public static <T> T m90007g(T t10) {
        t10.getClass();
        return t10;
    }

    /* JADX INFO: renamed from: h */
    public static <T> T m90008h(T t10, Object obj) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    /* JADX INFO: renamed from: i */
    public static void m90009i(boolean z10) {
        m90010j(z10, null);
    }

    /* JADX INFO: renamed from: j */
    public static void m90010j(boolean z10, String str) {
        if (z10) {
            return;
        }
        C18248r0.m88772a(str);
    }
}
