package com.baidu.p055ar;

import android.util.Log;

/* JADX INFO: renamed from: com.baidu.ar.mk */
/* JADX INFO: loaded from: classes.dex */
public class C3329mk {

    /* JADX INFO: renamed from: FI */
    private float[] f15735FI;

    /* JADX INFO: renamed from: FK */
    private float f15737FK;

    /* JADX INFO: renamed from: FJ */
    private float f15736FJ = -1.0f;

    /* JADX INFO: renamed from: dK */
    private long f15739dK = System.currentTimeMillis();

    /* JADX INFO: renamed from: FL */
    private long f15738FL = 60000;

    /* JADX INFO: renamed from: a */
    public boolean m14706a(float[] fArr, float f10) {
        if (this.f15735FI == null) {
            this.f15735FI = fArr;
        }
        if (f10 < this.f15737FK) {
            Log.e("CoordinateStrategy", "The condition of rebinding coordinate system is satisfied: accuracy < mLatlonAcuracy: accuracy:" + f10 + ", mLatlonAcuracy:" + this.f15737FK);
            this.f15737FK = f10;
            return true;
        }
        float[] fArr2 = this.f15735FI;
        float fM14812d = C3359nn.m14812d(fArr2[0], fArr2[1], fArr[0], fArr[1]);
        Log.e("CoordinateStrategy", "distance:" + fM14812d);
        if (fM14812d < 20.0f) {
            return false;
        }
        this.f15735FI = fArr;
        Log.e("CoordinateStrategy", "The condition of rebinding coordinate system is satisfied: latlng diatance >=20");
        return true;
    }

    /* JADX INFO: renamed from: g */
    public boolean m14707g(float f10) {
        float f11 = this.f15736FJ;
        if (f11 == -1.0f) {
            this.f15736FJ = f10;
            return false;
        }
        if (f10 <= f11) {
            return false;
        }
        Log.e("CoordinateStrategy", "The condition of rebinding coordinate system is satisfied: heading accuracy > localAccuracy");
        this.f15736FJ = f10;
        return true;
    }
}
