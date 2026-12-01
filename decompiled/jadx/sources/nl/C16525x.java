package nl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.x */
/* JADX INFO: loaded from: classes5.dex */
public final class C16525x {

    /* JADX INFO: renamed from: a */
    public int f86201a;

    /* JADX INFO: renamed from: b */
    public final int f86202b;

    /* JADX INFO: renamed from: c */
    public final long f86203c;

    /* JADX INFO: renamed from: d */
    public final int f86204d;

    /* JADX INFO: renamed from: e */
    public final int f86205e;

    /* JADX INFO: renamed from: f */
    public final int f86206f;

    /* JADX INFO: renamed from: g */
    public final String f86207g;

    /* JADX INFO: renamed from: h */
    public final boolean f86208h;

    public /* synthetic */ C16525x(int i10, int i11, long j10, int i12, int i13, int i14, String str, boolean z10, int i15, C15509j c15509j) {
        this((i15 & 1) != 0 ? 0 : i10, i11, j10, i12, i13, i14, (i15 & 64) != 0 ? null : str, (i15 & 128) != 0 ? false : z10);
    }

    /* JADX INFO: renamed from: a */
    public final int m83101a() {
        return this.f86206f;
    }

    /* JADX INFO: renamed from: b */
    public final int m83102b() {
        return this.f86205e;
    }

    /* JADX INFO: renamed from: c */
    public final int m83103c() {
        return this.f86204d;
    }

    /* JADX INFO: renamed from: d */
    public final int m83104d() {
        return this.f86201a;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m83105e() {
        return this.f86208h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16525x)) {
            return false;
        }
        C16525x c16525x = (C16525x) obj;
        return this.f86201a == c16525x.f86201a && this.f86202b == c16525x.f86202b && this.f86203c == c16525x.f86203c && this.f86204d == c16525x.f86204d && this.f86205e == c16525x.f86205e && this.f86206f == c16525x.f86206f && C15526s.m79938b(this.f86207g, c16525x.f86207g) && this.f86208h == c16525x.f86208h;
    }

    /* JADX INFO: renamed from: f */
    public final int m83106f() {
        return this.f86202b;
    }

    /* JADX INFO: renamed from: g */
    public final long m83107g() {
        return this.f86203c;
    }

    /* JADX INFO: renamed from: h */
    public final String m83108h() {
        return this.f86207g;
    }

    public int hashCode() {
        int iHashCode = ((((((((((Integer.hashCode(this.f86201a) * 31) + Integer.hashCode(this.f86202b)) * 31) + Long.hashCode(this.f86203c)) * 31) + Integer.hashCode(this.f86204d)) * 31) + Integer.hashCode(this.f86205e)) * 31) + Integer.hashCode(this.f86206f)) * 31;
        String str = this.f86207g;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.f86208h);
    }

    public String toString() {
        return "SportRecordEntity(id=" + this.f86201a + ", sportType=" + this.f86202b + ", startTime=" + this.f86203c + ", durationSec=" + this.f86204d + ", distanceMeter=" + this.f86205e + ", caloriesKcal=" + this.f86206f + ", trackJson=" + this.f86207g + ", indoor=" + this.f86208h + ")";
    }

    public C16525x(int i10, int i11, long j10, int i12, int i13, int i14, String str, boolean z10) {
        this.f86201a = i10;
        this.f86202b = i11;
        this.f86203c = j10;
        this.f86204d = i12;
        this.f86205e = i13;
        this.f86206f = i14;
        this.f86207g = str;
        this.f86208h = z10;
    }
}
