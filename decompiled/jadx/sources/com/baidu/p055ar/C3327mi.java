package com.baidu.p055ar;

import android.opengl.Matrix;

/* JADX INFO: renamed from: com.baidu.ar.mi */
/* JADX INFO: loaded from: classes.dex */
public class C3327mi extends C3326mh implements InterfaceC3331mm {

    /* JADX INFO: renamed from: FE */
    protected float[] f15731FE;

    /* JADX INFO: renamed from: FF */
    protected float[] f15732FF;

    public C3327mi(String str, int i10) {
        super(str, i10);
        this.f15731FE = new float[16];
        this.f15732FF = new float[16];
    }

    @Override // com.baidu.p055ar.InterfaceC3331mm
    /* JADX INFO: renamed from: iq */
    public boolean mo14698iq() {
        return false;
    }

    /* JADX INFO: renamed from: iu */
    public float[] m14705iu() {
        InterfaceC3332mn interfaceC3332mn = this.f15729Fy;
        float[] fArr = this.f15732FF;
        if (interfaceC3332mn == null) {
            return fArr;
        }
        float[] fArr2 = new float[16];
        Matrix.invertM(fArr2, 0, fArr, 0);
        float[] fArr3 = new float[16];
        Matrix.multiplyMM(fArr3, 0, fArr2, 0, this.f15729Fy.mo14717iw(), 0);
        float[] fArr4 = new float[16];
        Matrix.invertM(fArr4, 0, fArr3, 0);
        return fArr4;
    }

    @Override // com.baidu.p055ar.C3326mh
    public void reset() {
    }
}
