package nl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.z */
/* JADX INFO: loaded from: classes5.dex */
public final class C16527z {

    /* JADX INFO: renamed from: a */
    public int f86217a;

    /* JADX INFO: renamed from: b */
    public int f86218b;

    /* JADX INFO: renamed from: c */
    public long f86219c;

    /* JADX INFO: renamed from: d */
    public final String f86220d;

    public C16527z(int i10, int i11, long j10, String str) {
        str.getClass();
        this.f86217a = i10;
        this.f86218b = i11;
        this.f86219c = j10;
        this.f86220d = str;
    }

    /* JADX INFO: renamed from: a */
    public final int m83122a() {
        return this.f86217a;
    }

    /* JADX INFO: renamed from: b */
    public final String m83123b() {
        return this.f86220d;
    }

    /* JADX INFO: renamed from: c */
    public final int m83124c() {
        return this.f86218b;
    }

    /* JADX INFO: renamed from: d */
    public final long m83125d() {
        return this.f86219c;
    }

    /* JADX INFO: renamed from: e */
    public final void m83126e(int i10) {
        this.f86217a = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16527z)) {
            return false;
        }
        C16527z c16527z = (C16527z) obj;
        return this.f86217a == c16527z.f86217a && this.f86218b == c16527z.f86218b && this.f86219c == c16527z.f86219c && C15526s.m79938b(this.f86220d, c16527z.f86220d);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f86217a) * 31) + Integer.hashCode(this.f86218b)) * 31) + Long.hashCode(this.f86219c)) * 31) + this.f86220d.hashCode();
    }

    public String toString() {
        return "StressEntity(id=" + this.f86217a + ", stressValue=" + this.f86218b + ", time=" + this.f86219c + ", mac=" + this.f86220d + ")";
    }

    public /* synthetic */ C16527z(int i10, int i11, long j10, String str, int i12, C15509j c15509j) {
        this((i12 & 1) != 0 ? 0 : i10, i11, j10, str);
    }
}
