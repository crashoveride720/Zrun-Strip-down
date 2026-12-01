package com.baidu.p055ar;

import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: renamed from: com.baidu.ar.ln */
/* JADX INFO: loaded from: classes.dex */
public class C3302ln extends C3298lj implements InterfaceC3300ll {

    /* JADX INFO: renamed from: Ej */
    private C3287lb f15620Ej;

    public C3302ln(InterfaceC3301lm interfaceC3301lm, C3287lb c3287lb, int i10, int i11) {
        super(interfaceC3301lm, i10, i11);
        this.f15620Ej = c3287lb;
    }

    @Override // com.baidu.p055ar.C3298lj, com.baidu.p055ar.InterfaceC3300ll
    /* JADX INFO: renamed from: i */
    public boolean mo14601i(float[] fArr) {
        String[] strArrSplit = this.f15620Ej.m14579hI().split(SystemInfoUtil.COMMA);
        String strMo14602a = this.f15615DF.mo14602a(this.f15620Ej);
        int i10 = this.mPreviewWidth / 2;
        int i11 = this.mPreviewHeight / 2;
        try {
            int[] iArrMo14605a = this.f15615DF.mo14605a(Float.parseFloat(strArrSplit[0].trim()), Float.parseFloat(strArrSplit[1].trim()));
            i10 = iArrMo14605a[0];
            i11 = iArrMo14605a[1];
        } catch (NumberFormatException unused) {
            C3264kf.m14463cl("model position is not number !!!");
        }
        this.f15615DF.mo14604a(strMo14602a, i10, i11, C3298lj.f15614Eg, this.f15620Ej.m14580hJ());
        return true;
    }
}
