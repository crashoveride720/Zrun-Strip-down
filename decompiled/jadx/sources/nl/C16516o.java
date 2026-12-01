package nl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.o */
/* JADX INFO: loaded from: classes5.dex */
public final class C16516o {

    /* JADX INFO: renamed from: a */
    public int f86137a;

    /* JADX INFO: renamed from: b */
    public final String f86138b;

    /* JADX INFO: renamed from: c */
    public final String f86139c;

    /* JADX INFO: renamed from: d */
    public final int f86140d;

    /* JADX INFO: renamed from: e */
    public final String f86141e;

    /* JADX INFO: renamed from: f */
    public final long f86142f;

    public C16516o(int i10, String str, String str2, int i11, String str3, long j10) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.f86137a = i10;
        this.f86138b = str;
        this.f86139c = str2;
        this.f86140d = i11;
        this.f86141e = str3;
        this.f86142f = j10;
    }

    /* JADX INFO: renamed from: a */
    public final int m83035a() {
        return this.f86137a;
    }

    /* JADX INFO: renamed from: b */
    public final long m83036b() {
        return this.f86142f;
    }

    /* JADX INFO: renamed from: c */
    public final String m83037c() {
        return this.f86138b;
    }

    /* JADX INFO: renamed from: d */
    public final int m83038d() {
        return this.f86140d;
    }

    /* JADX INFO: renamed from: e */
    public final String m83039e() {
        return this.f86141e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16516o)) {
            return false;
        }
        C16516o c16516o = (C16516o) obj;
        return this.f86137a == c16516o.f86137a && C15526s.m79938b(this.f86138b, c16516o.f86138b) && C15526s.m79938b(this.f86139c, c16516o.f86139c) && this.f86140d == c16516o.f86140d && C15526s.m79938b(this.f86141e, c16516o.f86141e) && this.f86142f == c16516o.f86142f;
    }

    /* JADX INFO: renamed from: f */
    public final String m83040f() {
        return this.f86139c;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.f86137a) * 31) + this.f86138b.hashCode()) * 31) + this.f86139c.hashCode()) * 31) + Integer.hashCode(this.f86140d)) * 31) + this.f86141e.hashCode()) * 31) + Long.hashCode(this.f86142f);
    }

    public String toString() {
        return "ImportedTrackEntity(id=" + this.f86137a + ", name=" + this.f86138b + ", sourceFormat=" + this.f86139c + ", pointCount=" + this.f86140d + ", pointsJson=" + this.f86141e + ", importTime=" + this.f86142f + ")";
    }

    public /* synthetic */ C16516o(int i10, String str, String str2, int i11, String str3, long j10, int i12, C15509j c15509j) {
        this((i12 & 1) != 0 ? 0 : i10, str, str2, i11, str3, (i12 & 32) != 0 ? System.currentTimeMillis() : j10);
    }
}
