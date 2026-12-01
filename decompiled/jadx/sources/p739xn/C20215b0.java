package p739xn;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: xn.b0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20215b0 implements Comparable<C20215b0> {

    /* JADX INFO: renamed from: b */
    public static final a f99998b = new a(null);

    /* JADX INFO: renamed from: a */
    public final short f99999a;

    public /* synthetic */ C20215b0(short s10) {
        this.f99999a = s10;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C20215b0 m95573a(short s10) {
        return new C20215b0(s10);
    }

    /* JADX INFO: renamed from: b */
    public static short m95574b(short s10) {
        return s10;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m95575c(short s10, Object obj) {
        return (obj instanceof C20215b0) && s10 == ((C20215b0) obj).m95578f();
    }

    /* JADX INFO: renamed from: d */
    public static int m95576d(short s10) {
        return Short.hashCode(s10);
    }

    /* JADX INFO: renamed from: e */
    public static String m95577e(short s10) {
        return String.valueOf(s10 & 65535);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(C20215b0 c20215b0) {
        return C15526s.m79939c(m95578f() & 65535, c20215b0.m95578f() & 65535);
    }

    public boolean equals(Object obj) {
        return m95575c(this.f99999a, obj);
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ short m95578f() {
        return this.f99999a;
    }

    public int hashCode() {
        return m95576d(this.f99999a);
    }

    public String toString() {
        return m95577e(this.f99999a);
    }

    /* JADX INFO: renamed from: xn.b0$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
