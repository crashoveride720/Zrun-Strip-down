package p739xn;

import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: xn.w */
/* JADX INFO: loaded from: classes5.dex */
public final class C20241w implements Comparable<C20241w> {

    /* JADX INFO: renamed from: b */
    public static final a f100037b = new a(null);

    /* JADX INFO: renamed from: a */
    public final int f100038a;

    public /* synthetic */ C20241w(int i10) {
        this.f100038a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C20241w m95652a(int i10) {
        return new C20241w(i10);
    }

    /* JADX INFO: renamed from: b */
    public static int m95653b(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m95654c(int i10, Object obj) {
        return (obj instanceof C20241w) && i10 == ((C20241w) obj).m95657f();
    }

    /* JADX INFO: renamed from: d */
    public static int m95655d(int i10) {
        return Integer.hashCode(i10);
    }

    /* JADX INFO: renamed from: e */
    public static String m95656e(int i10) {
        return String.valueOf(((long) i10) & 4294967295L);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(C20241w c20241w) {
        return C20225g0.m95600a(m95657f(), c20241w.m95657f());
    }

    public boolean equals(Object obj) {
        return m95654c(this.f100038a, obj);
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int m95657f() {
        return this.f100038a;
    }

    public int hashCode() {
        return m95655d(this.f100038a);
    }

    public String toString() {
        return m95656e(this.f100038a);
    }

    /* JADX INFO: renamed from: xn.w$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
