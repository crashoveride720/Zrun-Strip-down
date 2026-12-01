package p739xn;

import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: xn.y */
/* JADX INFO: loaded from: classes5.dex */
public final class C20243y implements Comparable<C20243y> {

    /* JADX INFO: renamed from: b */
    public static final a f100042b = new a(null);

    /* JADX INFO: renamed from: a */
    public final long f100043a;

    public /* synthetic */ C20243y(long j10) {
        this.f100043a = j10;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C20243y m95675a(long j10) {
        return new C20243y(j10);
    }

    /* JADX INFO: renamed from: b */
    public static long m95676b(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m95677c(long j10, Object obj) {
        return (obj instanceof C20243y) && j10 == ((C20243y) obj).m95680f();
    }

    /* JADX INFO: renamed from: d */
    public static int m95678d(long j10) {
        return Long.hashCode(j10);
    }

    /* JADX INFO: renamed from: e */
    public static String m95679e(long j10) {
        return C20225g0.m95602c(j10, 10);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(C20243y c20243y) {
        return C20225g0.m95601b(m95680f(), c20243y.m95680f());
    }

    public boolean equals(Object obj) {
        return m95677c(this.f100043a, obj);
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ long m95680f() {
        return this.f100043a;
    }

    public int hashCode() {
        return m95678d(this.f100043a);
    }

    public String toString() {
        return m95679e(this.f100043a);
    }

    /* JADX INFO: renamed from: xn.y$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
