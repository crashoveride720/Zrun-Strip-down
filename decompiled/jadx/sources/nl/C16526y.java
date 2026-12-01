package nl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.y */
/* JADX INFO: loaded from: classes5.dex */
public final class C16526y {

    /* JADX INFO: renamed from: a */
    public int f86209a;

    /* JADX INFO: renamed from: b */
    public int f86210b;

    /* JADX INFO: renamed from: c */
    public int f86211c;

    /* JADX INFO: renamed from: d */
    public int f86212d;

    /* JADX INFO: renamed from: e */
    public long f86213e;

    /* JADX INFO: renamed from: f */
    public int f86214f;

    /* JADX INFO: renamed from: g */
    public final String f86215g;

    /* JADX INFO: renamed from: h */
    public final int f86216h;

    public /* synthetic */ C16526y(int i10, int i11, int i12, int i13, long j10, int i14, String str, int i15, int i16, C15509j c15509j) {
        this((i16 & 1) != 0 ? 0 : i10, i11, (i16 & 4) != 0 ? 0 : i12, (i16 & 8) != 0 ? 0 : i13, j10, (i16 & 32) != 0 ? 0 : i14, str, i15);
    }

    /* JADX INFO: renamed from: a */
    public final int m83109a() {
        return this.f86212d;
    }

    /* JADX INFO: renamed from: b */
    public final int m83110b() {
        return this.f86211c;
    }

    /* JADX INFO: renamed from: c */
    public final int m83111c() {
        return this.f86209a;
    }

    /* JADX INFO: renamed from: d */
    public final String m83112d() {
        return this.f86215g;
    }

    /* JADX INFO: renamed from: e */
    public final int m83113e() {
        return this.f86216h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16526y)) {
            return false;
        }
        C16526y c16526y = (C16526y) obj;
        return this.f86209a == c16526y.f86209a && this.f86210b == c16526y.f86210b && this.f86211c == c16526y.f86211c && this.f86212d == c16526y.f86212d && this.f86213e == c16526y.f86213e && this.f86214f == c16526y.f86214f && C15526s.m79938b(this.f86215g, c16526y.f86215g) && this.f86216h == c16526y.f86216h;
    }

    /* JADX INFO: renamed from: f */
    public final int m83114f() {
        return this.f86214f;
    }

    /* JADX INFO: renamed from: g */
    public final int m83115g() {
        return this.f86210b;
    }

    /* JADX INFO: renamed from: h */
    public final long m83116h() {
        return this.f86213e;
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.f86209a) * 31) + Integer.hashCode(this.f86210b)) * 31) + Integer.hashCode(this.f86211c)) * 31) + Integer.hashCode(this.f86212d)) * 31) + Long.hashCode(this.f86213e)) * 31) + Integer.hashCode(this.f86214f)) * 31) + this.f86215g.hashCode()) * 31) + Integer.hashCode(this.f86216h);
    }

    /* JADX INFO: renamed from: i */
    public final void m83117i(int i10) {
        this.f86212d = i10;
    }

    /* JADX INFO: renamed from: j */
    public final void m83118j(int i10) {
        this.f86211c = i10;
    }

    /* JADX INFO: renamed from: k */
    public final void m83119k(int i10) {
        this.f86209a = i10;
    }

    /* JADX INFO: renamed from: l */
    public final void m83120l(int i10) {
        this.f86214f = i10;
    }

    /* JADX INFO: renamed from: m */
    public final void m83121m(int i10) {
        this.f86210b = i10;
    }

    public String toString() {
        return "StepEntity(id=" + this.f86209a + ", step=" + this.f86210b + ", distance=" + this.f86211c + ", cal=" + this.f86212d + ", time=" + this.f86213e + ", sportTime=" + this.f86214f + ", mac=" + this.f86215g + ", model=" + this.f86216h + ")";
    }

    public C16526y(int i10, int i11, int i12, int i13, long j10, int i14, String str, int i15) {
        str.getClass();
        this.f86209a = i10;
        this.f86210b = i11;
        this.f86211c = i12;
        this.f86212d = i13;
        this.f86213e = j10;
        this.f86214f = i14;
        this.f86215g = str;
        this.f86216h = i15;
    }
}
