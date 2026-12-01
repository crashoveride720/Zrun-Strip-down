package p509o7;

import android.graphics.PointF;

/* JADX INFO: renamed from: o7.b */
/* JADX INFO: loaded from: classes.dex */
public class C16694b {

    /* JADX INFO: renamed from: a */
    public String f86642a;

    /* JADX INFO: renamed from: b */
    public String f86643b;

    /* JADX INFO: renamed from: c */
    public float f86644c;

    /* JADX INFO: renamed from: d */
    public a f86645d;

    /* JADX INFO: renamed from: e */
    public int f86646e;

    /* JADX INFO: renamed from: f */
    public float f86647f;

    /* JADX INFO: renamed from: g */
    public float f86648g;

    /* JADX INFO: renamed from: h */
    public int f86649h;

    /* JADX INFO: renamed from: i */
    public int f86650i;

    /* JADX INFO: renamed from: j */
    public float f86651j;

    /* JADX INFO: renamed from: k */
    public boolean f86652k;

    /* JADX INFO: renamed from: l */
    public PointF f86653l;

    /* JADX INFO: renamed from: m */
    public PointF f86654m;

    /* JADX INFO: renamed from: o7.b$a */
    public enum a {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public C16694b(String str, String str2, float f10, a aVar, int i10, float f11, float f12, int i11, int i12, float f13, boolean z10, PointF pointF, PointF pointF2) {
        m83550a(str, str2, f10, aVar, i10, f11, f12, i11, i12, f13, z10, pointF, pointF2);
    }

    /* JADX INFO: renamed from: a */
    public void m83550a(String str, String str2, float f10, a aVar, int i10, float f11, float f12, int i11, int i12, float f13, boolean z10, PointF pointF, PointF pointF2) {
        this.f86642a = str;
        this.f86643b = str2;
        this.f86644c = f10;
        this.f86645d = aVar;
        this.f86646e = i10;
        this.f86647f = f11;
        this.f86648g = f12;
        this.f86649h = i11;
        this.f86650i = i12;
        this.f86651j = f13;
        this.f86652k = z10;
        this.f86653l = pointF;
        this.f86654m = pointF2;
    }

    public int hashCode() {
        int iHashCode = (((((int) ((((this.f86642a.hashCode() * 31) + this.f86643b.hashCode()) * 31) + this.f86644c)) * 31) + this.f86645d.ordinal()) * 31) + this.f86646e;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f86647f);
        return (((iHashCode * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.f86649h;
    }

    public C16694b() {
    }
}
