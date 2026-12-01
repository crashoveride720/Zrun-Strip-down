package nl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C16497a {

    /* JADX INFO: renamed from: a */
    public final int f86025a;

    /* JADX INFO: renamed from: b */
    public final String f86026b;

    /* JADX INFO: renamed from: c */
    public final long f86027c;

    /* JADX INFO: renamed from: d */
    public final String f86028d;

    /* JADX INFO: renamed from: e */
    public final String f86029e;

    public C16497a(int i10, String str, long j10, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.f86025a = i10;
        this.f86026b = str;
        this.f86027c = j10;
        this.f86028d = str2;
        this.f86029e = str3;
    }

    /* JADX INFO: renamed from: a */
    public final int m82899a() {
        return this.f86025a;
    }

    /* JADX INFO: renamed from: b */
    public final String m82900b() {
        return this.f86026b;
    }

    /* JADX INFO: renamed from: c */
    public final String m82901c() {
        return this.f86028d;
    }

    /* JADX INFO: renamed from: d */
    public final String m82902d() {
        return this.f86029e;
    }

    /* JADX INFO: renamed from: e */
    public final long m82903e() {
        return this.f86027c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16497a)) {
            return false;
        }
        C16497a c16497a = (C16497a) obj;
        return this.f86025a == c16497a.f86025a && C15526s.m79938b(this.f86026b, c16497a.f86026b) && this.f86027c == c16497a.f86027c && C15526s.m79938b(this.f86028d, c16497a.f86028d) && C15526s.m79938b(this.f86029e, c16497a.f86029e);
    }

    public int hashCode() {
        int iHashCode = ((((((Integer.hashCode(this.f86025a) * 31) + this.f86026b.hashCode()) * 31) + Long.hashCode(this.f86027c)) * 31) + this.f86028d.hashCode()) * 31;
        String str = this.f86029e;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "AiDialHistoryEntity(id=" + this.f86025a + ", mac=" + this.f86026b + ", time=" + this.f86027c + ", path=" + this.f86028d + ", styleID=" + this.f86029e + ")";
    }

    public /* synthetic */ C16497a(int i10, String str, long j10, String str2, String str3, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 0 : i10, str, j10, str2, (i11 & 16) != 0 ? null : str3);
    }
}
