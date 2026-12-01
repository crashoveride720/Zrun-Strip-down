package p640tb;

import p456ld.C15678a;
import p456ld.C15703m0;

/* JADX INFO: renamed from: tb.d3 */
/* JADX INFO: loaded from: classes3.dex */
public final class C18769d3 {

    /* JADX INFO: renamed from: c */
    public static final C18769d3 f95324c;

    /* JADX INFO: renamed from: d */
    public static final C18769d3 f95325d;

    /* JADX INFO: renamed from: e */
    public static final C18769d3 f95326e;

    /* JADX INFO: renamed from: f */
    public static final C18769d3 f95327f;

    /* JADX INFO: renamed from: g */
    public static final C18769d3 f95328g;

    /* JADX INFO: renamed from: a */
    public final long f95329a;

    /* JADX INFO: renamed from: b */
    public final long f95330b;

    static {
        C18769d3 c18769d3 = new C18769d3(0L, 0L);
        f95324c = c18769d3;
        f95325d = new C18769d3(Long.MAX_VALUE, Long.MAX_VALUE);
        f95326e = new C18769d3(Long.MAX_VALUE, 0L);
        f95327f = new C18769d3(0L, Long.MAX_VALUE);
        f95328g = c18769d3;
    }

    public C18769d3(long j10, long j11) {
        C15678a.m80389a(j10 >= 0);
        C15678a.m80389a(j11 >= 0);
        this.f95329a = j10;
        this.f95330b = j11;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0051 A[RETURN] */
    /* JADX INFO: renamed from: a */
    public long m91056a(long j10, long j11, long j12) {
        long j13 = this.f95329a;
        if (j13 == 0 && this.f95330b == 0) {
            return j10;
        }
        long jM80592I0 = C15703m0.m80592I0(j10, j13, Long.MIN_VALUE);
        long jM80618b = C15703m0.m80618b(j10, this.f95330b, Long.MAX_VALUE);
        boolean z10 = false;
        boolean z11 = jM80592I0 <= j11 && j11 <= jM80618b;
        if (jM80592I0 <= j12 && j12 <= jM80618b) {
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
            return jM80592I0;
        }
        return j11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C18769d3.class == obj.getClass()) {
            C18769d3 c18769d3 = (C18769d3) obj;
            if (this.f95329a == c18769d3.f95329a && this.f95330b == c18769d3.f95330b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.f95329a) * 31) + ((int) this.f95330b);
    }
}
