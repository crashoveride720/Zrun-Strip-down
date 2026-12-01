package com.artillery.wechat.helper;

import kotlin.jvm.internal.C15509j;
import to.C18912h;

/* JADX INFO: renamed from: com.artillery.wechat.helper.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2796o0 {

    /* JADX INFO: renamed from: a */
    public final long f13444a;

    /* JADX INFO: renamed from: b */
    public final long f13445b;

    /* JADX INFO: renamed from: c */
    public final boolean f13446c;

    /* JADX INFO: renamed from: d */
    public final boolean f13447d;

    public /* synthetic */ C2796o0(long j10, long j11, boolean z10, boolean z11, int i10, C15509j c15509j) {
        this(j10, (i10 & 2) != 0 ? 240000L : j11, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? false : z11);
    }

    /* JADX INFO: renamed from: a */
    public final C2796o0 m12357a(Long l10, long j10, boolean z10) {
        if (l10 != null) {
            Long l11 = l10.longValue() > 0 ? l10 : null;
            if (l11 != null) {
                long jM91897i = C18912h.m91897i(l11.longValue(), 9223372036854775L) * 1000;
                if (!this.f13446c || m12359a(z10, l11)) {
                    return new C2796o0(j10, jM91897i, true, this.f13447d || z10);
                }
                long jM91893e = C18912h.m91893e(j10 - this.f13444a, 0L);
                return m12353a(this, 0L, Math.min(this.f13445b, jM91893e + C18912h.m91897i(jM91897i, Long.MAX_VALUE - jM91893e)), false, false, 13, null);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final long m12360b() {
        return this.f13445b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2796o0)) {
            return false;
        }
        C2796o0 c2796o0 = (C2796o0) obj;
        return this.f13444a == c2796o0.f13444a && this.f13445b == c2796o0.f13445b && this.f13446c == c2796o0.f13446c && this.f13447d == c2796o0.f13447d;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.f13444a) * 31) + Long.hashCode(this.f13445b)) * 31) + Boolean.hashCode(this.f13446c)) * 31) + Boolean.hashCode(this.f13447d);
    }

    public String toString() {
        return "QrLoginTimeout(startedAtMillis=" + this.f13444a + ", timeoutMillis=" + this.f13445b + ", serverTimeReceived=" + this.f13446c + ", scanStarted=" + this.f13447d + ")";
    }

    public C2796o0(long j10, long j11, boolean z10, boolean z11) {
        this.f13444a = j10;
        this.f13445b = j11;
        this.f13446c = z10;
        this.f13447d = z11;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C2796o0 m12353a(C2796o0 c2796o0, long j10, long j11, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = c2796o0.f13444a;
        }
        long j12 = j10;
        if ((i10 & 2) != 0) {
            j11 = c2796o0.f13445b;
        }
        long j13 = j11;
        if ((i10 & 4) != 0) {
            z10 = c2796o0.f13446c;
        }
        boolean z12 = z10;
        if ((i10 & 8) != 0) {
            z11 = c2796o0.f13447d;
        }
        return c2796o0.m12356a(j12, j13, z12, z11);
    }

    /* JADX INFO: renamed from: a */
    public final long m12354a() {
        return this.f13444a;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12359a(boolean z10, Long l10) {
        return z10 && !this.f13447d && l10 != null && l10.longValue() > 0;
    }

    /* JADX INFO: renamed from: a */
    public final C2796o0 m12355a(long j10, long j11, Long l10) {
        if (this.f13447d || !m12358a(j10) || j11 <= 0) {
            return null;
        }
        Long lValueOf = l10 != null ? Long.valueOf(C18912h.m91897i(l10.longValue(), 9223372036854775L) * 1000) : null;
        return new C2796o0(j10, Math.min(j11, lValueOf != null ? lValueOf.longValue() : j11), true, true);
    }

    /* JADX INFO: renamed from: a */
    public final C2796o0 m12356a(long j10, long j11, boolean z10, boolean z11) {
        return new C2796o0(j10, j11, z10, z11);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12358a(long j10) {
        return j10 - this.f13444a >= this.f13445b;
    }
}
