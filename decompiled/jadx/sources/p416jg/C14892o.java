package p416jg;

import com.baidu.p055ar.C3091e0;
import com.umeng.analytics.pro.C11759a0;
import org.bouncycastle.util.C17356a;
import p490n6.C16412h0;
import p614rp.C18246q0;
import p614rp.C18248r0;

/* JADX INFO: renamed from: jg.o */
/* JADX INFO: loaded from: classes4.dex */
public final class C14892o {
    /* JADX INFO: renamed from: a */
    public static String m77283a(int i10, int i11, String str) {
        if (i10 < 0) {
            return C14896s.m77319b("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return C14896s.m77319b("%s (%s) must be less than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        C3091e0.m13616a("negative size: ", i11);
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static String m77284b(int i10, int i11, String str) {
        if (i10 < 0) {
            return C14896s.m77319b("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return C14896s.m77319b("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        C3091e0.m13616a("negative size: ", i11);
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static String m77285c(int i10, int i11, int i12) {
        if (i10 < 0 || i10 > i12) {
            return m77284b(i10, i12, "start index");
        }
        return (i11 < 0 || i11 > i12) ? m77284b(i11, i12, "end index") : C14896s.m77319b("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: d */
    public static void m77286d(boolean z10) {
        if (z10) {
            return;
        }
        C18246q0.m88765a();
    }

    /* JADX INFO: renamed from: e */
    public static void m77287e(boolean z10, Object obj) {
        if (!z10) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m77288f(boolean z10, String str, int i10, int i11) {
        if (z10) {
            return;
        }
        C16412h0.m82600a(C14896s.m77319b(str, Integer.valueOf(i10), Integer.valueOf(i11)));
    }

    /* JADX INFO: renamed from: g */
    public static void m77289g(boolean z10, String str, long j10) {
        if (z10) {
            return;
        }
        C16412h0.m82600a(C14896s.m77319b(str, Long.valueOf(j10)));
    }

    /* JADX INFO: renamed from: h */
    public static void m77290h(boolean z10, String str, Object obj) {
        if (z10) {
            return;
        }
        C16412h0.m82600a(C14896s.m77319b(str, obj));
    }

    /* JADX INFO: renamed from: i */
    public static void m77291i(boolean z10, String str, Object obj, Object obj2) {
        if (z10) {
            return;
        }
        C16412h0.m82600a(C14896s.m77319b(str, obj, obj2));
    }

    /* JADX INFO: renamed from: j */
    public static int m77292j(int i10, int i11) {
        return m77293k(i10, i11, "index");
    }

    /* JADX INFO: renamed from: k */
    public static int m77293k(int i10, int i11, String str) {
        if (i10 >= 0 && i10 < i11) {
            return i10;
        }
        C17356a.m84810a(m77283a(i10, i11, str));
        return 0;
    }

    /* JADX INFO: renamed from: l */
    public static <T> T m77294l(T t10) {
        t10.getClass();
        return t10;
    }

    /* JADX INFO: renamed from: m */
    public static <T> T m77295m(T t10, Object obj) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    /* JADX INFO: renamed from: n */
    public static int m77296n(int i10, int i11) {
        return m77297o(i10, i11, "index");
    }

    /* JADX INFO: renamed from: o */
    public static int m77297o(int i10, int i11, String str) {
        if (i10 >= 0 && i10 <= i11) {
            return i10;
        }
        C17356a.m84810a(m77284b(i10, i11, str));
        return 0;
    }

    /* JADX INFO: renamed from: p */
    public static void m77298p(int i10, int i11, int i12) {
        if (i10 < 0 || i11 < i10 || i11 > i12) {
            C17356a.m84810a(m77285c(i10, i11, i12));
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m77299q(boolean z10) {
        if (z10) {
            return;
        }
        C11759a0.m64510a();
    }

    /* JADX INFO: renamed from: r */
    public static void m77300r(boolean z10, Object obj) {
        if (!z10) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m77301s(boolean z10, String str, Object obj) {
        if (z10) {
            return;
        }
        C18248r0.m88772a(C14896s.m77319b(str, obj));
    }
}
