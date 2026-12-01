package p745y2;

import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: y2.c4 */
/* JADX INFO: loaded from: classes.dex */
public final class C20397c4 {

    /* JADX INFO: renamed from: c */
    public static final C20397c4 f100592c;

    /* JADX INFO: renamed from: d */
    public static final C20397c4 f100593d;

    /* JADX INFO: renamed from: e */
    public static final C20397c4 f100594e;

    /* JADX INFO: renamed from: f */
    public static final C20397c4 f100595f;

    /* JADX INFO: renamed from: g */
    public static final C20397c4 f100596g;

    /* JADX INFO: renamed from: a */
    public final long f100597a;

    /* JADX INFO: renamed from: b */
    public final long f100598b;

    static {
        C20397c4 c20397c4 = new C20397c4(0L, 0L);
        f100592c = c20397c4;
        f100593d = new C20397c4(Long.MAX_VALUE, Long.MAX_VALUE);
        f100594e = new C20397c4(Long.MAX_VALUE, 0L);
        f100595f = new C20397c4(0L, Long.MAX_VALUE);
        f100596g = c20397c4;
    }

    public C20397c4(long j10, long j11) {
        C18598a.m90012a(j10 >= 0);
        C18598a.m90012a(j11 >= 0);
        this.f100597a = j10;
        this.f100598b = j11;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0051 A[RETURN] */
    /* JADX INFO: renamed from: a */
    public long m96333a(long j10, long j11, long j12) {
        long j13 = this.f100597a;
        if (j13 == 0 && this.f100598b == 0) {
            return j10;
        }
        long jM90413d1 = C18643w0.m90413d1(j10, j13, Long.MIN_VALUE);
        long jM90408c = C18643w0.m90408c(j10, this.f100598b, Long.MAX_VALUE);
        boolean z10 = false;
        boolean z11 = jM90413d1 <= j11 && j11 <= jM90408c;
        if (jM90413d1 <= j12 && j12 <= jM90408c) {
            z10 = true;
        }
        if (z11 && z10) {
            if (Math.abs(j11 - j10) <= Math.abs(j12 - j10)) {
                return j11;
            }
            return j12;
        }
        if (!z11) {
            if (z10) {
                return j12;
            }
            return jM90413d1;
        }
        return j11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C20397c4.class == obj.getClass()) {
            C20397c4 c20397c4 = (C20397c4) obj;
            if (this.f100597a == c20397c4.f100597a && this.f100598b == c20397c4.f100598b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.f100597a) * 31) + ((int) this.f100598b);
    }
}
