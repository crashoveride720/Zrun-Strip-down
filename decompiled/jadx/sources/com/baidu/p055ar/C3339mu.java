package com.baidu.p055ar;

import android.opengl.Matrix;
import com.baidu.p055ar.arplay.representation.Vector4f;

/* JADX INFO: renamed from: com.baidu.ar.mu */
/* JADX INFO: loaded from: classes.dex */
public class C3339mu implements InterfaceC3332mn {

    /* JADX INFO: renamed from: FU */
    public float[] f15749FU = new float[16];

    /* JADX INFO: renamed from: FP */
    public Vector4f f15748FP = new Vector4f();

    /* JADX INFO: renamed from: FV */
    public Vector4f f15750FV = new Vector4f();

    /* JADX INFO: renamed from: FW */
    public float[] f15751FW = new float[16];

    @Override // com.baidu.p055ar.InterfaceC3332mn
    /* JADX INFO: renamed from: b */
    public void mo14716b(float[] fArr, float[] fArr2, float[] fArr3) {
        this.f15749FU = fArr;
        this.f15748FP = C3390nq.m14819J(fArr2);
        this.f15750FV = C3390nq.m14819J(fArr3);
        float[] fArr4 = new float[16];
        Matrix.setIdentityM(fArr4, 0);
        float[] fArrM14806G = C3359nn.m14806G(fArr4);
        Vector4f vector4fM14807H = C3359nn.m14807H(fArr4);
        float[] fArr5 = new float[16];
        Matrix.multiplyMM(fArr5, 0, this.f15749FU, 0, fArrM14806G, 0);
        vector4fM14807H.add(C3359nn.m14811b(this.f15750FV));
        float[] fArr6 = new float[4];
        Matrix.multiplyMV(fArr6, 0, this.f15749FU, 0, vector4fM14807H.toArray(), 0);
        Vector4f vector4fM14819J = C3390nq.m14819J(fArr6);
        vector4fM14819J.add(this.f15748FP);
        fArr5[12] = vector4fM14819J.getX();
        fArr5[13] = vector4fM14819J.getY();
        fArr5[14] = vector4fM14819J.getZ();
        this.f15751FW = fArr5;
    }

    @Override // com.baidu.p055ar.InterfaceC3332mn
    /* JADX INFO: renamed from: iw */
    public float[] mo14717iw() {
        return this.f15751FW;
    }

    @Override // com.baidu.p055ar.InterfaceC3332mn
    /* JADX INFO: renamed from: w */
    public float[] mo14718w(float[] fArr) {
        float[] fArr2 = new float[16];
        Matrix.multiplyMM(fArr2, 0, this.f15751FW, 0, fArr, 0);
        return fArr2;
    }
}
