package p526on;

import android.graphics.Rect;

/* JADX INFO: renamed from: on.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C16998c {

    /* JADX INFO: renamed from: a */
    public final int f87568a;

    /* JADX INFO: renamed from: b */
    public final int f87569b;

    /* JADX INFO: renamed from: c */
    public final float f87570c;

    /* JADX INFO: renamed from: d */
    public final float f87571d;

    /* JADX INFO: renamed from: e */
    public final float f87572e;

    /* JADX INFO: renamed from: f */
    public final float f87573f;

    public C16998c(int i10, int i11, float f10, float f11, float f12, float f13) {
        this.f87568a = i10;
        this.f87569b = i11;
        this.f87570c = f10;
        this.f87571d = f11;
        this.f87572e = f12;
        this.f87573f = f13;
    }

    /* JADX INFO: renamed from: a */
    public final Rect m84464a() {
        float f10 = this.f87568a / 2.0f;
        float f11 = this.f87571d;
        float f12 = this.f87570c;
        float f13 = f10 - (f11 / f12);
        float f14 = (this.f87569b / 2.0f) + (this.f87572e / f12);
        float f15 = this.f87573f / f12;
        int i10 = (int) (2 * f15);
        int i11 = (int) (f13 - f15);
        int i12 = (int) (f14 - f15);
        return new Rect(i11, i12, i11 + i10, i10 + i12);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m84465b() {
        Rect rectM84464a = m84464a();
        return rectM84464a.left >= 0 && rectM84464a.top >= 0 && rectM84464a.right <= this.f87568a && rectM84464a.bottom <= this.f87569b && rectM84464a.width() >= 100;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16998c)) {
            return false;
        }
        C16998c c16998c = (C16998c) obj;
        return this.f87568a == c16998c.f87568a && this.f87569b == c16998c.f87569b && Float.compare(this.f87570c, c16998c.f87570c) == 0 && Float.compare(this.f87571d, c16998c.f87571d) == 0 && Float.compare(this.f87572e, c16998c.f87572e) == 0 && Float.compare(this.f87573f, c16998c.f87573f) == 0;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.f87568a) * 31) + Integer.hashCode(this.f87569b)) * 31) + Float.hashCode(this.f87570c)) * 31) + Float.hashCode(this.f87571d)) * 31) + Float.hashCode(this.f87572e)) * 31) + Float.hashCode(this.f87573f);
    }

    public String toString() {
        return "VideoCropParam(videoWidth=" + this.f87568a + ", videoHeight=" + this.f87569b + ", scale=" + this.f87570c + ", offsetX=" + this.f87571d + ", offsetY=" + this.f87572e + ", circleRadius=" + this.f87573f + ")";
    }
}
