package nl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.a0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16498a0 {

    /* JADX INFO: renamed from: a */
    public int f86030a;

    /* JADX INFO: renamed from: b */
    public final int f86031b;

    /* JADX INFO: renamed from: c */
    public final int f86032c;

    /* JADX INFO: renamed from: d */
    public final long f86033d;

    /* JADX INFO: renamed from: e */
    public final String f86034e;

    public C16498a0(int i10, int i11, int i12, long j10, String str) {
        str.getClass();
        this.f86030a = i10;
        this.f86031b = i11;
        this.f86032c = i12;
        this.f86033d = j10;
        this.f86034e = str;
    }

    /* JADX INFO: renamed from: a */
    public final int m82904a() {
        return this.f86032c;
    }

    /* JADX INFO: renamed from: b */
    public final int m82905b() {
        return this.f86030a;
    }

    /* JADX INFO: renamed from: c */
    public final String m82906c() {
        return this.f86034e;
    }

    /* JADX INFO: renamed from: d */
    public final int m82907d() {
        return this.f86031b;
    }

    /* JADX INFO: renamed from: e */
    public final long m82908e() {
        return this.f86033d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16498a0)) {
            return false;
        }
        C16498a0 c16498a0 = (C16498a0) obj;
        return this.f86030a == c16498a0.f86030a && this.f86031b == c16498a0.f86031b && this.f86032c == c16498a0.f86032c && this.f86033d == c16498a0.f86033d && C15526s.m79938b(this.f86034e, c16498a0.f86034e);
    }

    /* JADX INFO: renamed from: f */
    public final void m82909f(int i10) {
        this.f86030a = i10;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f86030a) * 31) + Integer.hashCode(this.f86031b)) * 31) + Integer.hashCode(this.f86032c)) * 31) + Long.hashCode(this.f86033d)) * 31) + this.f86034e.hashCode();
    }

    public String toString() {
        return "TempEntity(id=" + this.f86030a + ", surfaceTemp=" + this.f86031b + ", bodyTemp=" + this.f86032c + ", time=" + this.f86033d + ", mac=" + this.f86034e + ")";
    }

    public /* synthetic */ C16498a0(int i10, int i11, int i12, long j10, String str, int i13, C15509j c15509j) {
        this((i13 & 1) != 0 ? 0 : i10, i11, i12, j10, str);
    }
}
