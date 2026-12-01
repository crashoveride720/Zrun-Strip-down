package kotlin.jvm.internal;

import java.util.Arrays;
import p739xn.C20219d0;
import p739xn.C20226h;

/* JADX INFO: renamed from: kotlin.jvm.internal.s */
/* JADX INFO: loaded from: classes5.dex */
public class C15526s {
    /* JADX INFO: renamed from: a */
    public static boolean m79937a(Float f10, Float f11) {
        if (f10 == null) {
            return f11 == null;
        }
        return f11 != null && f10.floatValue() == f11.floatValue();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m79938b(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: c */
    public static int m79939c(int i10, int i11) {
        if (i10 < i11) {
            return -1;
        }
        return i10 == i11 ? 0 : 1;
    }

    /* JADX INFO: renamed from: d */
    public static int m79940d(long j10, long j11) {
        if (j10 < j11) {
            return -1;
        }
        return j10 == j11 ? 0 : 1;
    }

    /* JADX INFO: renamed from: e */
    public static void m79941e(int i10, String str) {
        m79946j();
    }

    /* JADX INFO: renamed from: f */
    public static <T extends Throwable> T m79942f(T t10) {
        return (T) m79943g(t10, C15526s.class.getName());
    }

    /* JADX INFO: renamed from: g */
    public static <T extends Throwable> T m79943g(T t10, String str) {
        StackTraceElement[] stackTrace = t10.getStackTrace();
        int length = stackTrace.length;
        int i10 = -1;
        for (int i11 = 0; i11 < length; i11++) {
            if (str.equals(stackTrace[i11].getClassName())) {
                i10 = i11;
            }
        }
        t10.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i10 + 1, length));
        return t10;
    }

    /* JADX INFO: renamed from: h */
    public static String m79944h(String str, Object obj) {
        return str + obj;
    }

    /* JADX INFO: renamed from: i */
    public static void m79945i() {
        throw ((C20226h) m79942f(new C20226h()));
    }

    /* JADX INFO: renamed from: j */
    public static void m79946j() {
        m79947k("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    /* JADX INFO: renamed from: k */
    public static void m79947k(String str) {
        throw new UnsupportedOperationException(str);
    }

    /* JADX INFO: renamed from: l */
    public static void m79948l(String str) {
        throw ((C20219d0) m79942f(new C20219d0(str)));
    }

    /* JADX INFO: renamed from: m */
    public static void m79949m(String str) {
        m79948l("lateinit property " + str + " has not been initialized");
    }
}
