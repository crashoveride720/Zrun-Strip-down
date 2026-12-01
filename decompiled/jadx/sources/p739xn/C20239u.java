package p739xn;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: xn.u */
/* JADX INFO: loaded from: classes5.dex */
public final class C20239u implements Comparable<C20239u> {

    /* JADX INFO: renamed from: b */
    public static final a f100032b = new a(null);

    /* JADX INFO: renamed from: a */
    public final byte f100033a;

    public /* synthetic */ C20239u(byte b10) {
        this.f100033a = b10;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C20239u m95629a(byte b10) {
        return new C20239u(b10);
    }

    /* JADX INFO: renamed from: b */
    public static byte m95630b(byte b10) {
        return b10;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m95631c(byte b10, Object obj) {
        return (obj instanceof C20239u) && b10 == ((C20239u) obj).m95634f();
    }

    /* JADX INFO: renamed from: d */
    public static int m95632d(byte b10) {
        return Byte.hashCode(b10);
    }

    /* JADX INFO: renamed from: e */
    public static String m95633e(byte b10) {
        return String.valueOf(b10 & 255);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(C20239u c20239u) {
        return C15526s.m79939c(m95634f() & 255, c20239u.m95634f() & 255);
    }

    public boolean equals(Object obj) {
        return m95631c(this.f100033a, obj);
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ byte m95634f() {
        return this.f100033a;
    }

    public int hashCode() {
        return m95632d(this.f100033a);
    }

    public String toString() {
        return m95633e(this.f100033a);
    }

    /* JADX INFO: renamed from: xn.u$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
