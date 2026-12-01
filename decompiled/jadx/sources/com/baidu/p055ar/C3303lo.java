package com.baidu.p055ar;

/* JADX INFO: renamed from: com.baidu.ar.lo */
/* JADX INFO: loaded from: classes.dex */
public class C3303lo extends C3298lj implements InterfaceC3300ll {

    /* JADX INFO: renamed from: Ej */
    private C3287lb f15621Ej;

    /* JADX INFO: renamed from: Ek */
    private InterfaceC3288lc f15622Ek;

    public C3303lo(InterfaceC3301lm interfaceC3301lm, C3287lb c3287lb, int i10, int i11) {
        super(interfaceC3301lm, i10, i11);
        this.f15621Ej = c3287lb;
    }

    /* JADX INFO: renamed from: b */
    private int m14611b(float[] fArr, int i10) {
        return 90.0f - ((float) (((Math.acos((double) (-fArr[10])) * 180.0d) * 1.0d) / 3.141592653589793d)) > ((float) i10) ? 0 : 1;
    }

    /* JADX INFO: renamed from: a */
    public void m14612a(InterfaceC3288lc interfaceC3288lc) {
        this.f15622Ek = interfaceC3288lc;
    }

    @Override // com.baidu.p055ar.C3298lj, com.baidu.p055ar.InterfaceC3300ll
    /* JADX INFO: renamed from: i */
    public boolean mo14601i(float[] fArr) {
        float[] fArrMo14583a = this.f15622Ek.mo14583a(this.f15621Ej.m14581hK(), fArr);
        if (fArrMo14583a != null) {
            String strMo14602a = this.f15615DF.mo14602a(this.f15621Ej);
            int i10 = (int) fArrMo14583a[0];
            if (i10 == 0) {
                int iM14611b = m14611b(fArr, this.f15621Ej.m14581hK());
                if (iM14611b == 0) {
                    this.f15615DF.mo14606hP();
                } else if (iM14611b == 1) {
                    this.f15615DF.mo14607hQ();
                }
                this.f15615DF.mo14610j(new float[16]);
            } else if (i10 == 1) {
                this.f15615DF.mo14604a(strMo14602a, (int) fArrMo14583a[1], (int) fArrMo14583a[2], C3298lj.f15614Eg, this.f15621Ej.m14580hJ());
                this.f15615DF.mo14608hR();
                return true;
            }
        }
        return false;
    }
}
