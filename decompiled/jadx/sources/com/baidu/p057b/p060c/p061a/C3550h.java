package com.baidu.p057b.p060c.p061a;

import javax.crypto.ShortBufferException;

/* JADX INFO: renamed from: com.baidu.b.c.a.h */
/* JADX INFO: loaded from: classes.dex */
final class C3550h implements InterfaceC3551i {

    /* JADX INFO: renamed from: a */
    private int f16393a;

    public C3550h(int i10) {
        this.f16393a = i10;
    }

    @Override // com.baidu.p057b.p060c.p061a.InterfaceC3551i
    /* JADX INFO: renamed from: a */
    public void mo15394a(byte[] bArr, int i10, int i11) throws ShortBufferException {
        if (bArr == null) {
            return;
        }
        if (i10 + i11 > bArr.length) {
            throw new ShortBufferException("Buffer too small to hold padding");
        }
        byte b10 = (byte) (i11 & 255);
        for (int i12 = 0; i12 < i11; i12++) {
            bArr[i12 + i10] = b10;
        }
    }

    @Override // com.baidu.p057b.p060c.p061a.InterfaceC3551i
    /* JADX INFO: renamed from: b */
    public int mo15395b(byte[] bArr, int i10, int i11) {
        int i12;
        if (bArr == null || i11 == 0) {
            return 0;
        }
        int i13 = i11 + i10;
        int i14 = bArr[i13 - 1];
        int i15 = i14 & 255;
        if (i15 < 1 || i15 > this.f16393a || (i12 = i13 - i15) < i10) {
            return -1;
        }
        for (int i16 = 0; i16 < i15; i16++) {
            if (bArr[i12 + i16] != i14) {
                return -1;
            }
        }
        return i12;
    }

    @Override // com.baidu.p057b.p060c.p061a.InterfaceC3551i
    /* JADX INFO: renamed from: a */
    public int mo15393a(int i10) {
        int i11 = this.f16393a;
        return i11 - (i10 % i11);
    }
}
