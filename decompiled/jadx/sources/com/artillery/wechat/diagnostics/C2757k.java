package com.artillery.wechat.diagnostics;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.artillery.wechat.diagnostics.k */
/* JADX INFO: loaded from: classes.dex */
public final class C2757k {

    /* JADX INFO: renamed from: a */
    public final String f13101a;

    /* JADX INFO: renamed from: b */
    public final boolean f13102b;

    /* JADX INFO: renamed from: c */
    public final long f13103c;

    /* JADX INFO: renamed from: d */
    public final String f13104d;

    /* JADX INFO: renamed from: e */
    public final int f13105e;

    /* JADX INFO: renamed from: f */
    public final long f13106f;

    public /* synthetic */ C2757k(String str, boolean z10, long j10, String str2, int i10, long j11, int i11, C15509j c15509j) {
        this(str, z10, j10, str2, (i11 & 16) != 0 ? 0 : i10, (i11 & 32) != 0 ? j10 : j11);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C2757k m11923a(C2757k c2757k, String str, boolean z10, long j10, String str2, int i10, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = c2757k.f13101a;
        }
        if ((i11 & 2) != 0) {
            z10 = c2757k.f13102b;
        }
        if ((i11 & 4) != 0) {
            j10 = c2757k.f13103c;
        }
        if ((i11 & 8) != 0) {
            str2 = c2757k.f13104d;
        }
        if ((i11 & 16) != 0) {
            i10 = c2757k.f13105e;
        }
        if ((i11 & 32) != 0) {
            j11 = c2757k.f13106f;
        }
        long j12 = j10;
        return c2757k.m11925a(str, z10, j12, str2, i10, j11);
    }

    /* JADX INFO: renamed from: b */
    public final long m11926b() {
        return this.f13103c;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m11927c() {
        return this.f13102b;
    }

    /* JADX INFO: renamed from: d */
    public final String m11928d() {
        return this.f13101a;
    }

    /* JADX INFO: renamed from: e */
    public final long m11929e() {
        return this.f13106f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2757k)) {
            return false;
        }
        C2757k c2757k = (C2757k) obj;
        return C15526s.m79938b(this.f13101a, c2757k.f13101a) && this.f13102b == c2757k.f13102b && this.f13103c == c2757k.f13103c && C15526s.m79938b(this.f13104d, c2757k.f13104d) && this.f13105e == c2757k.f13105e && this.f13106f == c2757k.f13106f;
    }

    /* JADX INFO: renamed from: f */
    public final String m11930f() {
        return this.f13104d;
    }

    public int hashCode() {
        return (((((((((this.f13101a.hashCode() * 31) + Boolean.hashCode(this.f13102b)) * 31) + Long.hashCode(this.f13103c)) * 31) + this.f13104d.hashCode()) * 31) + Integer.hashCode(this.f13105e)) * 31) + Long.hashCode(this.f13106f);
    }

    public String toString() {
        return "PendingReport(id=" + this.f13101a + ", debug=" + this.f13102b + ", createdAt=" + this.f13103c + ", payload=" + this.f13104d + ", attempts=" + this.f13105e + ", nextAt=" + this.f13106f + ")";
    }

    public C2757k(String str, boolean z10, long j10, String str2, int i10, long j11) {
        str.getClass();
        str2.getClass();
        this.f13101a = str;
        this.f13102b = z10;
        this.f13103c = j10;
        this.f13104d = str2;
        this.f13105e = i10;
        this.f13106f = j11;
    }

    /* JADX INFO: renamed from: a */
    public final C2757k m11925a(String str, boolean z10, long j10, String str2, int i10, long j11) {
        str.getClass();
        str2.getClass();
        return new C2757k(str, z10, j10, str2, i10, j11);
    }

    /* JADX INFO: renamed from: a */
    public final int m11924a() {
        return this.f13105e;
    }
}
