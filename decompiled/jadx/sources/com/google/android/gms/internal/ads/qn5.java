package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class qn5 {

    /* JADX INFO: renamed from: c */
    public static final qn5 f55073c;

    /* JADX INFO: renamed from: d */
    public static final qn5 f55074d;

    /* JADX INFO: renamed from: e */
    public static final qn5 f55075e;

    /* JADX INFO: renamed from: a */
    public final long f55076a;

    /* JADX INFO: renamed from: b */
    public final long f55077b = 0;

    static {
        qn5 qn5Var = new qn5(0L, 0L);
        f55073c = qn5Var;
        f55074d = new qn5(Long.MAX_VALUE, 0L);
        f55075e = qn5Var;
    }

    public qn5(long j10, long j11) {
        this.f55076a = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && qn5.class == obj.getClass() && this.f55076a == ((qn5) obj).f55076a;
    }

    public final int hashCode() {
        return ((int) this.f55076a) * 31;
    }
}
