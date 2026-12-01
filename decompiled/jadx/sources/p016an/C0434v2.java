package p016an;

import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: an.v2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C0434v2 implements InterfaceC0380i0 {

    /* JADX INFO: renamed from: a */
    public final int f1638a;

    /* JADX INFO: renamed from: b */
    public final int f1639b;

    /* JADX INFO: renamed from: c */
    public final int f1640c;

    /* JADX INFO: renamed from: d */
    public final int f1641d;

    /* JADX INFO: renamed from: e */
    public final int f1642e;

    /* JADX INFO: renamed from: f */
    public final int f1643f;

    public /* synthetic */ C0434v2(int i10, int i11, int i12, int i13, int i14, int i15, int i16, C15509j c15509j) {
        this((i16 & 1) != 0 ? 0 : i10, (i16 & 2) != 0 ? 0 : i11, (i16 & 4) != 0 ? 0 : i12, (i16 & 8) != 0 ? 10000 : i13, (i16 & 16) != 0 ? -1 : i14, (i16 & 32) != 0 ? 0 : i15);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C0434v2 m1618b(C0434v2 c0434v2, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i10 = c0434v2.f1638a;
        }
        if ((i16 & 2) != 0) {
            i11 = c0434v2.f1639b;
        }
        if ((i16 & 4) != 0) {
            i12 = c0434v2.f1640c;
        }
        if ((i16 & 8) != 0) {
            i13 = c0434v2.f1641d;
        }
        if ((i16 & 16) != 0) {
            i14 = c0434v2.f1642e;
        }
        if ((i16 & 32) != 0) {
            i15 = c0434v2.f1643f;
        }
        int i17 = i14;
        int i18 = i15;
        return c0434v2.m1619a(i10, i11, i12, i13, i17, i18);
    }

    /* JADX INFO: renamed from: a */
    public final C0434v2 m1619a(int i10, int i11, int i12, int i13, int i14, int i15) {
        return new C0434v2(i10, i11, i12, i13, i14, i15);
    }

    /* JADX INFO: renamed from: c */
    public final int m1620c() {
        return this.f1640c;
    }

    /* JADX INFO: renamed from: d */
    public final int m1621d() {
        return this.f1643f;
    }

    /* JADX INFO: renamed from: e */
    public final int m1622e() {
        return this.f1639b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0434v2)) {
            return false;
        }
        C0434v2 c0434v2 = (C0434v2) obj;
        return this.f1638a == c0434v2.f1638a && this.f1639b == c0434v2.f1639b && this.f1640c == c0434v2.f1640c && this.f1641d == c0434v2.f1641d && this.f1642e == c0434v2.f1642e && this.f1643f == c0434v2.f1643f;
    }

    /* JADX INFO: renamed from: f */
    public final int m1623f() {
        return this.f1638a;
    }

    /* JADX INFO: renamed from: g */
    public final int m1624g() {
        return this.f1641d;
    }

    /* JADX INFO: renamed from: h */
    public final int m1625h() {
        return this.f1642e;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.f1638a) * 31) + Integer.hashCode(this.f1639b)) * 31) + Integer.hashCode(this.f1640c)) * 31) + Integer.hashCode(this.f1641d)) * 31) + Integer.hashCode(this.f1642e)) * 31) + Integer.hashCode(this.f1643f);
    }

    public String toString() {
        return "StepCardItem(step=" + this.f1638a + ", distance=" + this.f1639b + ", calories=" + this.f1640c + ", targetStep=" + this.f1641d + ", weatherCode=" + this.f1642e + ", curTemp=" + this.f1643f + ")";
    }

    public C0434v2(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f1638a = i10;
        this.f1639b = i11;
        this.f1640c = i12;
        this.f1641d = i13;
        this.f1642e = i14;
        this.f1643f = i15;
    }

    public C0434v2() {
        this(0, 0, 0, 0, 0, 0, 63, null);
    }
}
