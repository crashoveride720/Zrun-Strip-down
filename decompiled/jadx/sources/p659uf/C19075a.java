package p659uf;

/* JADX INFO: renamed from: uf.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C19075a {
    /* JADX INFO: renamed from: a */
    public static float m92465a(float f10, float f11, float f12, float f13) {
        return (float) Math.hypot(f12 - f10, f13 - f11);
    }

    /* JADX INFO: renamed from: b */
    public static float m92466b(float f10, float f11, float f12, float f13, float f14, float f15) {
        return m92468d(m92465a(f10, f11, f12, f13), m92465a(f10, f11, f14, f13), m92465a(f10, f11, f14, f15), m92465a(f10, f11, f12, f15));
    }

    /* JADX INFO: renamed from: c */
    public static float m92467c(float f10, float f11, float f12) {
        return ((1.0f - f12) * f10) + (f12 * f11);
    }

    /* JADX INFO: renamed from: d */
    public static float m92468d(float f10, float f11, float f12, float f13) {
        if (f10 > f11 && f10 > f12 && f10 > f13) {
            return f10;
        }
        if (f11 <= f12 || f11 <= f13) {
            return f12 > f13 ? f12 : f13;
        }
        return f11;
    }
}
