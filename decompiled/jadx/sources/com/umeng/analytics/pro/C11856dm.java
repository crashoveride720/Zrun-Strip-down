package com.umeng.analytics.pro;

import java.util.BitSet;

/* JADX INFO: renamed from: com.umeng.analytics.pro.dm */
/* JADX INFO: loaded from: classes3.dex */
public final class C11856dm extends C11844da {

    /* JADX INFO: renamed from: com.umeng.analytics.pro.dm$a */
    public static class a implements InterfaceC11852di {
        @Override // com.umeng.analytics.pro.InterfaceC11852di
        /* JADX INFO: renamed from: a */
        public AbstractC11850dg mo64986a(AbstractC11864du abstractC11864du) {
            return new C11856dm(abstractC11864du);
        }
    }

    public C11856dm(AbstractC11864du abstractC11864du) {
        super(abstractC11864du);
    }

    /* JADX INFO: renamed from: a */
    public static BitSet m65025a(byte[] bArr) {
        BitSet bitSet = new BitSet();
        for (int i10 = 0; i10 < bArr.length * 8; i10++) {
            if ((bArr[(bArr.length - (i10 / 8)) - 1] & (1 << (i10 % 8))) > 0) {
                bitSet.set(i10);
            }
        }
        return bitSet;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m65026b(BitSet bitSet, int i10) {
        int iCeil = (int) Math.ceil(((double) i10) / 8.0d);
        byte[] bArr = new byte[iCeil];
        for (int i11 = 0; i11 < bitSet.length(); i11++) {
            if (bitSet.get(i11)) {
                int i12 = (iCeil - (i11 / 8)) - 1;
                bArr[i12] = (byte) ((1 << (i11 % 8)) | bArr[i12]);
            }
        }
        return bArr;
    }

    @Override // com.umeng.analytics.pro.AbstractC11850dg
    /* JADX INFO: renamed from: D */
    public Class<? extends InterfaceC11858do> mo65019D() {
        return AbstractC11861dr.class;
    }

    /* JADX INFO: renamed from: a */
    public void m65027a(BitSet bitSet, int i10) throws C11829cn {
        for (byte b10 : m65026b(bitSet, i10)) {
            mo64944a(b10);
        }
    }

    /* JADX INFO: renamed from: b */
    public BitSet m65028b(int i10) throws C11829cn {
        int iCeil = (int) Math.ceil(((double) i10) / 8.0d);
        byte[] bArr = new byte[iCeil];
        for (int i11 = 0; i11 < iCeil; i11++) {
            bArr[i11] = mo64980u();
        }
        return m65025a(bArr);
    }
}
