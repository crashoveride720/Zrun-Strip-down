package nl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C16501c {

    /* JADX INFO: renamed from: a */
    public int f86047a;

    /* JADX INFO: renamed from: b */
    public int f86048b;

    /* JADX INFO: renamed from: c */
    public long f86049c;

    /* JADX INFO: renamed from: d */
    public final String f86050d;

    public C16501c(int i10, int i11, long j10, String str) {
        str.getClass();
        this.f86047a = i10;
        this.f86048b = i11;
        this.f86049c = j10;
        this.f86050d = str;
    }

    /* JADX INFO: renamed from: a */
    public final int m82929a() {
        return this.f86048b;
    }

    /* JADX INFO: renamed from: b */
    public final int m82930b() {
        return this.f86047a;
    }

    /* JADX INFO: renamed from: c */
    public final String m82931c() {
        return this.f86050d;
    }

    /* JADX INFO: renamed from: d */
    public final long m82932d() {
        return this.f86049c;
    }

    /* JADX INFO: renamed from: e */
    public final void m82933e(int i10) {
        this.f86047a = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16501c)) {
            return false;
        }
        C16501c c16501c = (C16501c) obj;
        return this.f86047a == c16501c.f86047a && this.f86048b == c16501c.f86048b && this.f86049c == c16501c.f86049c && C15526s.m79938b(this.f86050d, c16501c.f86050d);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f86047a) * 31) + Integer.hashCode(this.f86048b)) * 31) + Long.hashCode(this.f86049c)) * 31) + this.f86050d.hashCode();
    }

    public String toString() {
        return "BOEntity(id=" + this.f86047a + ", boValue=" + this.f86048b + ", time=" + this.f86049c + ", mac=" + this.f86050d + ")";
    }

    public /* synthetic */ C16501c(int i10, int i11, long j10, String str, int i12, C15509j c15509j) {
        this((i12 & 1) != 0 ? 0 : i10, i11, j10, str);
    }
}
