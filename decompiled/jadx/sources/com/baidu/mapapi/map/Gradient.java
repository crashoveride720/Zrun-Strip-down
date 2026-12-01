package com.baidu.mapapi.map;

import android.graphics.Color;
import com.baidu.platform.comapi.util.C7691d;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.HashMap;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes2.dex */
public class Gradient {

    /* JADX INFO: renamed from: a */
    private final int f18386a;

    /* JADX INFO: renamed from: b */
    private final int[] f18387b;

    /* JADX INFO: renamed from: c */
    private final float[] f18388c;

    /* JADX INFO: renamed from: d */
    float[] f18389d;

    /* JADX INFO: renamed from: com.baidu.mapapi.map.Gradient$b */
    public class C3801b {

        /* JADX INFO: renamed from: a */
        private final int f18390a;

        /* JADX INFO: renamed from: b */
        private final int f18391b;

        /* JADX INFO: renamed from: c */
        private final float f18392c;

        private C3801b(int i10, int i11, float f10) {
            this.f18390a = i10;
            this.f18391b = i11;
            this.f18392c = f10;
        }
    }

    private Gradient(int[] iArr, float[] fArr, int i10) {
        int[] iArrM40980a = C7691d.m40980a(iArr);
        if (iArrM40980a == null || fArr == null) {
            C16412h0.m82600a("BDMapSDKException: colors and startPoints should not be null");
            throw null;
        }
        if (iArrM40980a.length != fArr.length) {
            C16412h0.m82600a("BDMapSDKException: colors and startPoints should be same length");
            throw null;
        }
        if (iArrM40980a.length == 0) {
            C16412h0.m82600a("BDMapSDKException: No colors have been defined");
            throw null;
        }
        for (int i11 = 1; i11 < fArr.length; i11++) {
            if (fArr[i11] <= fArr[i11 - 1]) {
                C16412h0.m82600a("BDMapSDKException: startPoints should be in increasing order");
                throw null;
            }
        }
        this.f18386a = i10;
        int[] iArr2 = new int[iArrM40980a.length];
        this.f18387b = iArr2;
        float[] fArr2 = new float[fArr.length];
        this.f18388c = fArr2;
        System.arraycopy(iArrM40980a, 0, iArr2, 0, iArrM40980a.length);
        System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
    }

    /* JADX INFO: renamed from: a */
    private HashMap<Integer, C3801b> m16747a() {
        HashMap<Integer, C3801b> map = new HashMap<>();
        if (this.f18388c[0] != LlmConfig.TEMPERATURE_MIN) {
            map.put(0, new C3801b(Color.argb(0, Color.red(this.f18387b[0]), Color.green(this.f18387b[0]), Color.blue(this.f18387b[0])), this.f18387b[0], this.f18386a * this.f18388c[0]));
        }
        for (int i10 = 1; i10 < this.f18387b.length; i10++) {
            int i11 = i10 - 1;
            Integer numValueOf = Integer.valueOf((int) (this.f18386a * this.f18388c[i11]));
            int[] iArr = this.f18387b;
            int i12 = iArr[i11];
            int i13 = iArr[i10];
            float f10 = this.f18386a;
            float[] fArr = this.f18388c;
            map.put(numValueOf, new C3801b(i12, i13, f10 * (fArr[i10] - fArr[i11])));
        }
        float[] fArr2 = this.f18388c;
        if (fArr2[fArr2.length - 1] != 1.0f) {
            int length = fArr2.length - 1;
            Integer numValueOf2 = Integer.valueOf((int) (this.f18386a * fArr2[length]));
            int i14 = this.f18387b[length];
            map.put(numValueOf2, new C3801b(i14, i14, this.f18386a * (1.0f - this.f18388c[length])));
        }
        return map;
    }

    /* JADX INFO: renamed from: b */
    public float[] m16749b() {
        float[] fArr = this.f18389d;
        if (fArr != null) {
            return fArr;
        }
        this.f18389d = new float[this.f18386a];
        int i10 = 0;
        while (true) {
            int i11 = this.f18386a;
            float[] fArr2 = this.f18389d;
            if (i10 >= i11) {
                return fArr2;
            }
            int i12 = i10 + 1;
            fArr2[i10] = i12 * 0.001f;
            i10 = i12;
        }
    }

    public int[] getColors() {
        return this.f18387b;
    }

    public float[] getStartPoints() {
        return this.f18388c;
    }

    public Gradient(int[] iArr, float[] fArr) {
        this(iArr, fArr, 1000);
    }

    /* JADX INFO: renamed from: a */
    public int[] m16748a(double d10) {
        HashMap<Integer, C3801b> mapM16747a = m16747a();
        int[] iArr = new int[this.f18386a];
        C3801b c3801b = mapM16747a.get(0);
        int i10 = 0;
        for (int i11 = 0; i11 < this.f18386a; i11++) {
            if (mapM16747a.containsKey(Integer.valueOf(i11))) {
                c3801b = mapM16747a.get(Integer.valueOf(i11));
                i10 = i11;
            }
            iArr[i11] = m16746a(c3801b.f18390a, c3801b.f18391b, (i11 - i10) / c3801b.f18392c);
        }
        if (d10 != 1.0d) {
            for (int i12 = 0; i12 < this.f18386a; i12++) {
                int i13 = iArr[i12];
                iArr[i12] = Color.argb((int) (((double) Color.alpha(i13)) * d10), Color.red(i13), Color.green(i13), Color.blue(i13));
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: a */
    private static int m16746a(int i10, int i11, float f10) {
        int iAlpha = (int) (((Color.alpha(i11) - Color.alpha(i10)) * f10) + Color.alpha(i10));
        float[] fArr = new float[3];
        Color.RGBToHSV(Color.red(i10), Color.green(i10), Color.blue(i10), fArr);
        float[] fArr2 = new float[3];
        Color.RGBToHSV(Color.red(i11), Color.green(i11), Color.blue(i11), fArr2);
        float f11 = fArr[0];
        float f12 = fArr2[0];
        if (f11 - f12 > 180.0f) {
            fArr2[0] = f12 + 360.0f;
        } else if (f12 - f11 > 180.0f) {
            fArr[0] = f11 + 360.0f;
        }
        float[] fArr3 = new float[3];
        for (int i12 = 0; i12 < 3; i12++) {
            float f13 = fArr2[i12];
            float f14 = fArr[i12];
            fArr3[i12] = ((f13 - f14) * f10) + f14;
        }
        return Color.HSVToColor(iAlpha, fArr3);
    }
}
