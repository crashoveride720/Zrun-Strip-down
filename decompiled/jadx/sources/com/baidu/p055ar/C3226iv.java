package com.baidu.p055ar;

import java.util.List;

/* JADX INFO: renamed from: com.baidu.ar.iv */
/* JADX INFO: loaded from: classes.dex */
public final class C3226iv extends C3222ir {

    /* JADX INFO: renamed from: zp */
    private long f15289zp;

    public C3226iv(C3216im c3216im, int i10, InterfaceC3218in interfaceC3218in, boolean z10) {
        super(c3216im, i10, interfaceC3218in, z10);
        this.f15289zp = 0L;
    }

    @Override // com.baidu.p055ar.C3222ir
    /* JADX INFO: renamed from: fZ */
    public List<List<C3213ij>> mo14204fZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f15289zp < 1000) {
            return null;
        }
        this.f15289zp = jCurrentTimeMillis;
        List<List<C3213ij>> listMo14204fZ = super.mo14204fZ();
        return listMo14204fZ.size() > 1 ? listMo14204fZ.subList(0, 1) : listMo14204fZ;
    }
}
