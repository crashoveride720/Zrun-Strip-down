package com.baidu.p055ar;

import android.opengl.Matrix;
import com.baidu.p055ar.algovo.ARVOJniClient;
import com.baidu.p055ar.arplay.core.pixel.FramePixels;
import com.baidu.p055ar.callback.ICallbackWith;
import com.baidu.p055ar.slam.TrackModel;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.baidu.ar.le */
/* JADX INFO: loaded from: classes.dex */
public class C3290le implements InterfaceC3288lc, InterfaceC3289ld {

    /* JADX INFO: renamed from: DR */
    private static final float[] f15593DR = {-1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, -1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f};
    private static final String TAG = "le";

    /* JADX INFO: renamed from: DS */
    private C3291lf f15594DS;

    /* JADX INFO: renamed from: DU */
    private float[] f15596DU;

    /* JADX INFO: renamed from: DX */
    private float f15599DX;
    private C3515x mPreviewInfo;

    /* JADX INFO: renamed from: DT */
    private boolean f15595DT = false;

    /* JADX INFO: renamed from: DV */
    private float f15597DV = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: DW */
    private boolean f15598DW = false;

    public C3290le(C3291lf c3291lf) {
        this.f15594DS = c3291lf;
    }

    /* JADX INFO: renamed from: c */
    private void m14586c(float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[16];
        float[] fArr4 = new float[16];
        Matrix.invertM(fArr3, 0, fArr2, 0);
        Matrix.multiplyMM(fArr4, 0, f15593DR, 0, fArr3, 0);
        Matrix.invertM(fArr3, 0, fArr4, 0);
        fArr[0] = fArr3[0];
        fArr[1] = fArr3[1];
        fArr[2] = fArr3[2];
        fArr[4] = fArr3[4];
        fArr[5] = fArr3[5];
        fArr[6] = fArr3[6];
        fArr[8] = fArr3[8];
        fArr[9] = fArr3[9];
        fArr[10] = fArr3[10];
        float scale = this.mPreviewInfo.getScale();
        float f10 = fArr[12];
        float f11 = this.f15599DX;
        float f12 = fArr[13] * f11 * scale;
        float f13 = fArr[14] * f11 * scale;
        fArr[12] = f10 * f11 * scale;
        fArr[13] = f12;
        fArr[14] = f13;
        Matrix.rotateM(fArr, 0, this.f15597DV - 90.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f);
    }

    /* JADX INFO: renamed from: h */
    private float[] m14587h(float[] fArr) {
        if (this.f15597DV == LlmConfig.TEMPERATURE_MIN) {
            this.f15597DV = this.f15594DS.f15602Ea.getAngle();
        }
        float[] fArr2 = new float[16];
        float[] fArr3 = new float[16];
        Matrix.invertM(fArr2, 0, fArr, 0);
        Matrix.multiplyMM(fArr3, 0, f15593DR, 0, fArr2, 0);
        return new float[]{-fArr3[4], -fArr3[5], -fArr3[6], -fArr3[0], -fArr3[1], -fArr3[2], -fArr3[8], -fArr3[9], -fArr3[10], LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN};
    }

    @Override // com.baidu.p055ar.InterfaceC3289ld
    /* JADX INFO: renamed from: a */
    public void mo14585a(FramePixels framePixels, ICallbackWith<C3293lh> iCallbackWith) {
        C3291lf c3291lf;
        float[] fArrMo14588hF;
        if (framePixels == null || !this.f15595DT || (c3291lf = this.f15594DS) == null || (fArrMo14588hF = c3291lf.f15602Ea.mo14588hF()) == null || fArrMo14588hF.length == 0) {
            return;
        }
        if (!this.f15598DW) {
            iCallbackWith.run(new C3293lh(framePixels.getTimestamp()));
            return;
        }
        this.f15596DU = fArrMo14588hF;
        ARVOJniClient.track(framePixels.getPixelsAddress(), m14587h(fArrMo14588hF));
        ArrayList<TrackModel> arrayListFetchModelPose = ARVOJniClient.fetchModelPose();
        Iterator<TrackModel> it = arrayListFetchModelPose.iterator();
        while (it.hasNext()) {
            m14586c(it.next().pose, this.f15596DU);
        }
        C3294li c3294li = new C3294li(framePixels.getTimestamp());
        c3294li.m14597C(true);
        c3294li.m14598D(true);
        c3294li.m14599b(arrayListFetchModelPose);
        iCallbackWith.run(new C3293lh(c3294li));
    }

    @Override // com.baidu.p055ar.InterfaceC3288lc
    /* JADX INFO: renamed from: hM */
    public void mo14584hM() {
        if (this.f15595DT && this.f15598DW) {
            ARVOJniClient.removeAllModel();
            this.f15598DW = false;
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3289ld
    public void init() {
        C3291lf c3291lf = this.f15594DS;
        this.mPreviewInfo = C3515x.m15234a(c3291lf.f15600DY, c3291lf.f15601DZ, false);
        try {
            C3135fn.require("dumixar");
            C3515x c3515x = this.mPreviewInfo;
            this.f15595DT = ARVOJniClient.start(c3515x.width, c3515x.height, c3515x.m15237aw(), this.mPreviewInfo.m15238ax());
        } catch (UnsatisfiedLinkError e10) {
            C3264kf.m14458b(TAG, "slam algo UnsatisfiedLinkError " + e10.getMessage());
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3288lc
    public int insertModel(String str, int i10, int i11, float[] fArr, float f10) {
        if (!this.f15595DT) {
            return -1;
        }
        this.f15599DX = f10;
        if (fArr == null) {
            fArr = f15593DR;
        }
        int iInsertModel = ARVOJniClient.insertModel(str, i10, i11, fArr, 1.0f);
        this.f15598DW = true;
        return iInsertModel;
    }

    public void release() {
        if (this.f15595DT) {
            ARVOJniClient.stop();
            this.f15595DT = false;
        }
        this.f15594DS = null;
    }

    @Override // com.baidu.p055ar.InterfaceC3288lc
    /* JADX INFO: renamed from: a */
    public float[] mo14583a(float f10, float[] fArr) {
        if (!this.f15595DT) {
            return null;
        }
        float[] fArr2 = new float[2];
        return new float[]{ARVOJniClient.calModelPosition(this.mPreviewInfo.m15237aw(), f10, m14587h(fArr), fArr2), fArr2[0], fArr2[1]};
    }
}
