package cm;

/* JADX INFO: renamed from: cm.h1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2262h1 extends C2275m {

    /* JADX INFO: renamed from: a */
    public final EnumC2289r f10136a;

    /* JADX INFO: renamed from: b */
    public int f10137b;

    /* JADX INFO: renamed from: c */
    public int f10138c;

    /* JADX INFO: renamed from: d */
    public int f10139d;

    /* JADX INFO: renamed from: e */
    public int f10140e;

    /* JADX INFO: renamed from: f */
    public int f10141f;

    /* JADX INFO: renamed from: g */
    public int f10142g;

    /* JADX INFO: renamed from: a */
    public final int m9445a() {
        return this.f10137b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2262h1)) {
            return false;
        }
        C2262h1 c2262h1 = (C2262h1) obj;
        return this.f10136a == c2262h1.f10136a && this.f10137b == c2262h1.f10137b && this.f10138c == c2262h1.f10138c && this.f10139d == c2262h1.f10139d && this.f10140e == c2262h1.f10140e && this.f10141f == c2262h1.f10141f && this.f10142g == c2262h1.f10142g;
    }

    public int hashCode() {
        return (((((((((((this.f10136a.hashCode() * 31) + Integer.hashCode(this.f10137b)) * 31) + Integer.hashCode(this.f10138c)) * 31) + Integer.hashCode(this.f10139d)) * 31) + Integer.hashCode(this.f10140e)) * 31) + Integer.hashCode(this.f10141f)) * 31) + Integer.hashCode(this.f10142g);
    }

    public String toString() {
        return "StepCardDataModel(type=" + this.f10136a + ", step=" + this.f10137b + ", distance=" + this.f10138c + ", calories=" + this.f10139d + ", targetStep=" + this.f10140e + ", weatherCode=" + this.f10141f + ", curTemp=" + this.f10142g + ")";
    }
}
