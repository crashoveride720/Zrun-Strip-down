package cm;

/* JADX INFO: renamed from: cm.n */
/* JADX INFO: loaded from: classes5.dex */
public final class C2278n {

    /* JADX INFO: renamed from: a */
    public final float f10216a;

    /* JADX INFO: renamed from: b */
    public final float f10217b;

    /* JADX INFO: renamed from: c */
    public final float f10218c;

    /* JADX INFO: renamed from: d */
    public final float f10219d;

    /* JADX INFO: renamed from: e */
    public final float f10220e;

    /* JADX INFO: renamed from: f */
    public final float f10221f;

    /* JADX INFO: renamed from: g */
    public final float f10222g;

    /* JADX INFO: renamed from: h */
    public final float f10223h;

    public C2278n(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        this.f10216a = f10;
        this.f10217b = f11;
        this.f10218c = f12;
        this.f10219d = f13;
        this.f10220e = f14;
        this.f10221f = f15;
        this.f10222g = f16;
        this.f10223h = f17;
    }

    /* JADX INFO: renamed from: a */
    public final float m9511a() {
        return this.f10220e;
    }

    /* JADX INFO: renamed from: b */
    public final float m9512b() {
        return this.f10222g;
    }

    /* JADX INFO: renamed from: c */
    public final float m9513c() {
        return this.f10216a;
    }

    /* JADX INFO: renamed from: d */
    public final float m9514d() {
        return this.f10218c;
    }

    /* JADX INFO: renamed from: e */
    public final float m9515e() {
        return this.f10221f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2278n)) {
            return false;
        }
        C2278n c2278n = (C2278n) obj;
        return Float.compare(this.f10216a, c2278n.f10216a) == 0 && Float.compare(this.f10217b, c2278n.f10217b) == 0 && Float.compare(this.f10218c, c2278n.f10218c) == 0 && Float.compare(this.f10219d, c2278n.f10219d) == 0 && Float.compare(this.f10220e, c2278n.f10220e) == 0 && Float.compare(this.f10221f, c2278n.f10221f) == 0 && Float.compare(this.f10222g, c2278n.f10222g) == 0 && Float.compare(this.f10223h, c2278n.f10223h) == 0;
    }

    /* JADX INFO: renamed from: f */
    public final float m9516f() {
        return this.f10223h;
    }

    /* JADX INFO: renamed from: g */
    public final float m9517g() {
        return this.f10217b;
    }

    /* JADX INFO: renamed from: h */
    public final float m9518h() {
        return this.f10219d;
    }

    public int hashCode() {
        return (((((((((((((Float.hashCode(this.f10216a) * 31) + Float.hashCode(this.f10217b)) * 31) + Float.hashCode(this.f10218c)) * 31) + Float.hashCode(this.f10219d)) * 31) + Float.hashCode(this.f10220e)) * 31) + Float.hashCode(this.f10221f)) * 31) + Float.hashCode(this.f10222g)) * 31) + Float.hashCode(this.f10223h);
    }

    public String toString() {
        return "BloodFatDayOverview(maxTotalCholesterol=" + this.f10216a + ", minTotalCholesterol=" + this.f10217b + ", maxTriglycerides=" + this.f10218c + ", minTriglycerides=" + this.f10219d + ", maxHdlCholesterol=" + this.f10220e + ", minHdlCholesterol=" + this.f10221f + ", maxLdlCholesterol=" + this.f10222g + ", minLdlCholesterol=" + this.f10223h + ")";
    }
}
