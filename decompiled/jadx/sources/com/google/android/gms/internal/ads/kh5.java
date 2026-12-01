package com.google.android.gms.internal.ads;

import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;

/* JADX INFO: loaded from: classes4.dex */
public final class kh5 {

    /* JADX INFO: renamed from: j */
    public static final kh5 f51422j = new kh5(1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);

    /* JADX INFO: renamed from: k */
    public static final kh5 f51423k = new kh5(0.0d, 1.0d, -1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);

    /* JADX INFO: renamed from: l */
    public static final kh5 f51424l = new kh5(-1.0d, 0.0d, 0.0d, -1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);

    /* JADX INFO: renamed from: m */
    public static final kh5 f51425m = new kh5(0.0d, -1.0d, 1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);

    /* JADX INFO: renamed from: a */
    public final double f51426a;

    /* JADX INFO: renamed from: b */
    public final double f51427b;

    /* JADX INFO: renamed from: c */
    public final double f51428c;

    /* JADX INFO: renamed from: d */
    public final double f51429d;

    /* JADX INFO: renamed from: e */
    public final double f51430e;

    /* JADX INFO: renamed from: f */
    public final double f51431f;

    /* JADX INFO: renamed from: g */
    public final double f51432g;

    /* JADX INFO: renamed from: h */
    public final double f51433h;

    /* JADX INFO: renamed from: i */
    public final double f51434i;

    public kh5(double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18) {
        this.f51426a = d14;
        this.f51427b = d15;
        this.f51428c = d16;
        this.f51429d = d10;
        this.f51430e = d11;
        this.f51431f = d12;
        this.f51432g = d13;
        this.f51433h = d17;
        this.f51434i = d18;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || kh5.class != obj.getClass()) {
            return false;
        }
        kh5 kh5Var = (kh5) obj;
        return Double.compare(kh5Var.f51429d, this.f51429d) == 0 && Double.compare(kh5Var.f51430e, this.f51430e) == 0 && Double.compare(kh5Var.f51431f, this.f51431f) == 0 && Double.compare(kh5Var.f51432g, this.f51432g) == 0 && Double.compare(kh5Var.f51433h, this.f51433h) == 0 && Double.compare(kh5Var.f51434i, this.f51434i) == 0 && Double.compare(kh5Var.f51426a, this.f51426a) == 0 && Double.compare(kh5Var.f51427b, this.f51427b) == 0 && Double.compare(kh5Var.f51428c, this.f51428c) == 0;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f51426a);
        long j10 = jDoubleToLongBits ^ (jDoubleToLongBits >>> 32);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.f51427b);
        long j11 = jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32);
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.f51428c);
        long j12 = jDoubleToLongBits3 ^ (jDoubleToLongBits3 >>> 32);
        long jDoubleToLongBits4 = Double.doubleToLongBits(this.f51429d);
        long j13 = jDoubleToLongBits4 ^ (jDoubleToLongBits4 >>> 32);
        long jDoubleToLongBits5 = Double.doubleToLongBits(this.f51430e);
        long j14 = jDoubleToLongBits5 ^ (jDoubleToLongBits5 >>> 32);
        long jDoubleToLongBits6 = Double.doubleToLongBits(this.f51431f);
        long j15 = jDoubleToLongBits6 ^ (jDoubleToLongBits6 >>> 32);
        long jDoubleToLongBits7 = Double.doubleToLongBits(this.f51432g);
        long jDoubleToLongBits8 = Double.doubleToLongBits(this.f51433h);
        long j16 = jDoubleToLongBits8 ^ (jDoubleToLongBits8 >>> 32);
        long jDoubleToLongBits9 = Double.doubleToLongBits(this.f51434i);
        return (((((((((((((((((int) j10) * 31) + ((int) j11)) * 31) + ((int) j12)) * 31) + ((int) j13)) * 31) + ((int) j14)) * 31) + ((int) j15)) * 31) + ((int) (jDoubleToLongBits7 ^ (jDoubleToLongBits7 >>> 32)))) * 31) + ((int) j16)) * 31) + ((int) (jDoubleToLongBits9 ^ (jDoubleToLongBits9 >>> 32)));
    }

    public final String toString() {
        if (equals(f51422j)) {
            return "Rotate 0°";
        }
        if (equals(f51423k)) {
            return "Rotate 90°";
        }
        if (equals(f51424l)) {
            return "Rotate 180°";
        }
        if (equals(f51425m)) {
            return "Rotate 270°";
        }
        double d10 = this.f51426a;
        double d11 = this.f51427b;
        double d12 = this.f51428c;
        double d13 = this.f51429d;
        double d14 = this.f51430e;
        double d15 = this.f51431f;
        double d16 = this.f51432g;
        double d17 = this.f51433h;
        double d18 = this.f51434i;
        StringBuilder sb2 = new StringBuilder(BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN_BUFFER);
        sb2.append("Matrix{u=");
        sb2.append(d10);
        sb2.append(", v=");
        sb2.append(d11);
        sb2.append(", w=");
        sb2.append(d12);
        sb2.append(", a=");
        sb2.append(d13);
        sb2.append(", b=");
        sb2.append(d14);
        sb2.append(", c=");
        sb2.append(d15);
        sb2.append(", d=");
        sb2.append(d16);
        sb2.append(", tx=");
        sb2.append(d17);
        sb2.append(", ty=");
        sb2.append(d18);
        sb2.append("}");
        return sb2.toString();
    }
}
