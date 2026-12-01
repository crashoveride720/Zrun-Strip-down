package com.google.android.gms.internal.ads;

import com.baidu.p055ar.C3050d0;
import java.security.InvalidKeyException;

/* JADX INFO: loaded from: classes4.dex */
public final class vn4 extends wn4 {
    public vn4(byte[] bArr, int i10) throws InvalidKeyException {
        super(bArr, i10);
    }

    @Override // com.google.android.gms.internal.ads.wn4
    /* JADX INFO: renamed from: a */
    public final int[] mo57046a(int[] iArr, int i10) {
        int length = iArr.length;
        if (length != 3) {
            C3050d0.m13405a("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", new Object[]{Integer.valueOf(length * 32)});
            return null;
        }
        int[] iArr2 = new int[16];
        un4.m56652a(iArr2, this.f59186a);
        iArr2[12] = i10;
        System.arraycopy(iArr, 0, iArr2, 13, 3);
        return iArr2;
    }

    @Override // com.google.android.gms.internal.ads.wn4
    /* JADX INFO: renamed from: b */
    public final int mo57047b() {
        return 12;
    }
}
