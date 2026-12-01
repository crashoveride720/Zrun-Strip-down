package com.baidu.navisdk.model.datastruct;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.r */
/* JADX INFO: loaded from: classes2.dex */
public class C4912r {

    /* JADX INFO: renamed from: e */
    private static final int[] f23437e = {-10647319, -12202902, -20992, -43949, -4248030};

    /* JADX INFO: renamed from: f */
    private static final int[] f23438f = {-10647319, -14629239, -16640, -45747, -3211250};

    /* JADX INFO: renamed from: a */
    public int f23439a;

    /* JADX INFO: renamed from: b */
    public int f23440b;

    /* JADX INFO: renamed from: c */
    public int f23441c;

    /* JADX INFO: renamed from: d */
    public int f23442d;

    /* JADX INFO: renamed from: b */
    public static int m22418b(int i10) {
        if (i10 < 0 || i10 > 4) {
            i10 = 0;
        }
        return f23437e[i10];
    }

    /* JADX INFO: renamed from: a */
    public int m22419a() {
        int i10 = this.f23440b;
        if (i10 < 0 || i10 > 4) {
            this.f23440b = 0;
        }
        return f23437e[this.f23440b];
    }

    public String toString() {
        return "RoadConditionItem{curItemEndIndex=" + this.f23439a + ", roadConditionType=" + this.f23440b + ", endAddDist=" + this.f23441c + ", endTravelTime=" + this.f23442d + '}';
    }

    /* JADX INFO: renamed from: a */
    public static int m22417a(int i10) {
        if (i10 < 0 || i10 > 4) {
            i10 = 0;
        }
        return f23438f[i10];
    }
}
