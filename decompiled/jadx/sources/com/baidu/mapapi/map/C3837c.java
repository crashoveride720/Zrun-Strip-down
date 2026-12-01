package com.baidu.mapapi.map;

/* JADX INFO: renamed from: com.baidu.mapapi.map.c */
/* JADX INFO: loaded from: classes2.dex */
class C3837c {

    /* JADX INFO: renamed from: a */
    public final double f19187a;

    /* JADX INFO: renamed from: b */
    public final double f19188b;

    /* JADX INFO: renamed from: c */
    public final double f19189c;

    /* JADX INFO: renamed from: d */
    public final double f19190d;

    /* JADX INFO: renamed from: e */
    public final double f19191e;

    /* JADX INFO: renamed from: f */
    public final double f19192f;

    public C3837c(double d10, double d11, double d12, double d13) {
        this.f19187a = d10;
        this.f19188b = d12;
        this.f19189c = d11;
        this.f19190d = d13;
        this.f19191e = (d10 + d11) / 2.0d;
        this.f19192f = (d12 + d13) / 2.0d;
    }

    /* JADX INFO: renamed from: a */
    public boolean m16959a(double d10, double d11) {
        return this.f19187a <= d10 && d10 <= this.f19189c && this.f19188b <= d11 && d11 <= this.f19190d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("minX: " + this.f19187a);
        sb2.append(" minY: " + this.f19188b);
        sb2.append(" maxX: " + this.f19189c);
        sb2.append(" maxY: " + this.f19190d);
        sb2.append(" midX: " + this.f19191e);
        sb2.append(" midY: " + this.f19192f);
        return sb2.toString();
    }
}
