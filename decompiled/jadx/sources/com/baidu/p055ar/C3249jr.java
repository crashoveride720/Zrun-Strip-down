package com.baidu.p055ar;

import com.baidu.p055ar.algotrack2d.AR2DJniClient;
import com.baidu.p055ar.arplay.core.pixel.FramePixels;
import com.baidu.p055ar.callback.ICallbackWith;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.baidu.ar.jr */
/* JADX INFO: loaded from: classes.dex */
public class C3249jr {
    private static final String TAG = "jr";

    /* JADX INFO: renamed from: Bm */
    private C3251jt f15412Bm;

    /* JADX INFO: renamed from: Bo */
    private float[][] f15414Bo;

    /* JADX INFO: renamed from: Bq */
    private C3254jw f15416Bq;

    /* JADX INFO: renamed from: Bn */
    private boolean f15413Bn = false;

    /* JADX INFO: renamed from: Bp */
    private long f15415Bp = 0;

    /* JADX INFO: renamed from: m */
    private float[] m14314m(int i10, int i11) {
        float f10 = i10;
        float f11 = f10 / 2.0f;
        float f12 = (f10 * 600.0f) / 640.0f;
        return new float[]{f12, LlmConfig.TEMPERATURE_MIN, f11, LlmConfig.TEMPERATURE_MIN, f12, i11 / 2.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f};
    }

    /* JADX INFO: renamed from: a */
    public void m14315a(FramePixels framePixels, ICallbackWith<C3252ju> iCallbackWith) {
        C3251jt c3251jt;
        if (framePixels == null || !this.f15413Bn || (c3251jt = this.f15412Bm) == null) {
            return;
        }
        int cacheSize = (int) (this.f15415Bp % ((long) c3251jt.getCacheSize()));
        float[] fArr = this.f15414Bo[cacheSize];
        this.f15415Bp = cacheSize + 1;
        ByteBuffer pixelsAddress = framePixels.getPixelsAddress();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iArTracking = AR2DJniClient.arTracking(pixelsAddress, fArr);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        boolean z10 = iArTracking == 1;
        int[] iArr = new int[2];
        if (AR2DJniClient.arGetMarkerSize(iArr)) {
            this.f15412Bm.setTargetWidth(iArr[0]);
            this.f15412Bm.setTargetHeight(iArr[1]);
        } else {
            C3264kf.m14459c(TAG, "arGetMarkerSize fail");
        }
        float fM14313a = m14313a(z10, fArr);
        C3250js c3250js = new C3250js();
        c3250js.m14317C(z10);
        c3250js.setMatrix(fArr);
        c3250js.m14318D(z10);
        c3250js.m14319T(this.f15416Bq.m14342X(z10));
        c3250js.m14320U(this.f15416Bq.m14343gC());
        c3250js.m14321V(this.f15416Bq.m14344gD());
        c3250js.m14322d(fM14313a);
        c3250js.m14323f(jCurrentTimeMillis2);
        c3250js.setTimestamp(framePixels.getTimestamp());
        if (iCallbackWith != null) {
            iCallbackWith.run(new C3252ju(c3250js));
        }
    }

    public void release() {
        if (this.f15413Bn) {
            AR2DJniClient.arRelease();
            this.f15413Bn = false;
        }
        C3254jw c3254jw = this.f15416Bq;
        if (c3254jw != null) {
            c3254jw.reset();
        }
    }

    /* JADX INFO: renamed from: a */
    private float m14313a(boolean z10, float[] fArr) {
        if (!z10 || fArr == null) {
            return Float.NaN;
        }
        float f10 = fArr[9];
        float f11 = fArr[10];
        float f12 = fArr[11];
        return m14312a(this.f15412Bm.getTargetWidth(), this.f15412Bm.getTargetHeight(), (float) Math.sqrt((f10 * f10) + (f11 * f11) + (f12 * f12)));
    }

    /* JADX INFO: renamed from: a */
    private float m14312a(int i10, int i11, float f10) {
        if (Float.isNaN(f10)) {
            return f10;
        }
        return (f10 * 500.0f) / ((float) Math.sqrt((i10 * i10) + (i11 * i11)));
    }

    /* JADX INFO: renamed from: a */
    public void m14316a(C3251jt c3251jt) {
        try {
            C3135fn.require("dumixar");
            this.f15412Bm = c3251jt;
            boolean z10 = AR2DJniClient.arInit(c3251jt.m14331gz(), c3251jt.m14329gA(), m14314m(c3251jt.m14331gz(), c3251jt.m14329gA()), c3251jt.m14330gp()) == 1;
            this.f15413Bn = z10;
            if (z10) {
                this.f15414Bo = (float[][]) Array.newInstance((Class<?>) Float.TYPE, c3251jt.getCacheSize(), 12);
            } else {
                AR2DJniClient.arRelease();
            }
            this.f15416Bq = new C3254jw();
        } catch (UnsatisfiedLinkError e10) {
            C3264kf.m14458b(TAG, "track2d algo UnsatisfiedLinkError " + e10.getMessage());
        }
    }
}
