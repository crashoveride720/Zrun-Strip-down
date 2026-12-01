package nl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.w */
/* JADX INFO: loaded from: classes5.dex */
public final class C16524w {

    /* JADX INFO: renamed from: a */
    public int f86184a;

    /* JADX INFO: renamed from: b */
    public final boolean f86185b;

    /* JADX INFO: renamed from: c */
    public final long f86186c;

    /* JADX INFO: renamed from: d */
    public final long f86187d;

    /* JADX INFO: renamed from: e */
    public final String f86188e;

    /* JADX INFO: renamed from: f */
    public final int f86189f;

    /* JADX INFO: renamed from: g */
    public final int f86190g;

    /* JADX INFO: renamed from: h */
    public final int f86191h;

    /* JADX INFO: renamed from: i */
    public final int f86192i;

    /* JADX INFO: renamed from: j */
    public final int f86193j;

    /* JADX INFO: renamed from: k */
    public final int f86194k;

    /* JADX INFO: renamed from: l */
    public final int f86195l;

    /* JADX INFO: renamed from: m */
    public final int f86196m;

    /* JADX INFO: renamed from: n */
    public final int f86197n;

    /* JADX INFO: renamed from: o */
    public final int f86198o;

    /* JADX INFO: renamed from: p */
    public final int f86199p;

    /* JADX INFO: renamed from: q */
    public final int f86200q;

    public /* synthetic */ C16524w(int i10, boolean z10, long j10, long j11, String str, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, C15509j c15509j) {
        this((i23 & 1) != 0 ? 0 : i10, (i23 & 2) != 0 ? true : z10, j10, j11, str, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22);
    }

    /* JADX INFO: renamed from: a */
    public final int m83083a() {
        return this.f86197n;
    }

    /* JADX INFO: renamed from: b */
    public final int m83084b() {
        return this.f86200q;
    }

    /* JADX INFO: renamed from: c */
    public final int m83085c() {
        return this.f86196m;
    }

    /* JADX INFO: renamed from: d */
    public final int m83086d() {
        return this.f86195l;
    }

    /* JADX INFO: renamed from: e */
    public final int m83087e() {
        return this.f86198o;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16524w)) {
            return false;
        }
        C16524w c16524w = (C16524w) obj;
        return this.f86184a == c16524w.f86184a && this.f86185b == c16524w.f86185b && this.f86186c == c16524w.f86186c && this.f86187d == c16524w.f86187d && C15526s.m79938b(this.f86188e, c16524w.f86188e) && this.f86189f == c16524w.f86189f && this.f86190g == c16524w.f86190g && this.f86191h == c16524w.f86191h && this.f86192i == c16524w.f86192i && this.f86193j == c16524w.f86193j && this.f86194k == c16524w.f86194k && this.f86195l == c16524w.f86195l && this.f86196m == c16524w.f86196m && this.f86197n == c16524w.f86197n && this.f86198o == c16524w.f86198o && this.f86199p == c16524w.f86199p && this.f86200q == c16524w.f86200q;
    }

    /* JADX INFO: renamed from: f */
    public final int m83088f() {
        return this.f86193j;
    }

    /* JADX INFO: renamed from: g */
    public final int m83089g() {
        return this.f86192i;
    }

    /* JADX INFO: renamed from: h */
    public final int m83090h() {
        return this.f86190g;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((Integer.hashCode(this.f86184a) * 31) + Boolean.hashCode(this.f86185b)) * 31) + Long.hashCode(this.f86186c)) * 31) + Long.hashCode(this.f86187d)) * 31) + this.f86188e.hashCode()) * 31) + Integer.hashCode(this.f86189f)) * 31) + Integer.hashCode(this.f86190g)) * 31) + Integer.hashCode(this.f86191h)) * 31) + Integer.hashCode(this.f86192i)) * 31) + Integer.hashCode(this.f86193j)) * 31) + Integer.hashCode(this.f86194k)) * 31) + Integer.hashCode(this.f86195l)) * 31) + Integer.hashCode(this.f86196m)) * 31) + Integer.hashCode(this.f86197n)) * 31) + Integer.hashCode(this.f86198o)) * 31) + Integer.hashCode(this.f86199p)) * 31) + Integer.hashCode(this.f86200q);
    }

    /* JADX INFO: renamed from: i */
    public final long m83091i() {
        return this.f86187d;
    }

    /* JADX INFO: renamed from: j */
    public final int m83092j() {
        return this.f86184a;
    }

    /* JADX INFO: renamed from: k */
    public final String m83093k() {
        return this.f86188e;
    }

    /* JADX INFO: renamed from: l */
    public final int m83094l() {
        return this.f86199p;
    }

    /* JADX INFO: renamed from: m */
    public final int m83095m() {
        return this.f86189f;
    }

    /* JADX INFO: renamed from: n */
    public final int m83096n() {
        return this.f86194k;
    }

    /* JADX INFO: renamed from: o */
    public final long m83097o() {
        return this.f86186c;
    }

    /* JADX INFO: renamed from: p */
    public final int m83098p() {
        return this.f86191h;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m83099q() {
        return this.f86185b;
    }

    /* JADX INFO: renamed from: r */
    public final void m83100r(int i10) {
        this.f86184a = i10;
    }

    public String toString() {
        return "SportEntity(id=" + this.f86184a + ", isWatch=" + this.f86185b + ", startTime=" + this.f86186c + ", endTime=" + this.f86187d + ", mac=" + this.f86188e + ", mode=" + this.f86189f + ", duration=" + this.f86190g + ", step=" + this.f86191h + ", distance=" + this.f86192i + ", calories=" + this.f86193j + ", sportTime=" + this.f86194k + ", avgSpeed=" + this.f86195l + ", avgPace=" + this.f86196m + ", avgCadence=" + this.f86197n + ", avgStride=" + this.f86198o + ", maxHeartRate=" + this.f86199p + ", avgHeartRate=" + this.f86200q + ")";
    }

    public C16524w(int i10, boolean z10, long j10, long j11, String str, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22) {
        str.getClass();
        this.f86184a = i10;
        this.f86185b = z10;
        this.f86186c = j10;
        this.f86187d = j11;
        this.f86188e = str;
        this.f86189f = i11;
        this.f86190g = i12;
        this.f86191h = i13;
        this.f86192i = i14;
        this.f86193j = i15;
        this.f86194k = i16;
        this.f86195l = i17;
        this.f86196m = i18;
        this.f86197n = i19;
        this.f86198o = i20;
        this.f86199p = i21;
        this.f86200q = i22;
    }
}
