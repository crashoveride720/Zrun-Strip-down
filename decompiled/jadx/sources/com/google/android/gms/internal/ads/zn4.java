package com.google.android.gms.internal.ads;

import com.baidu.p055ar.C3050d0;
import java.security.InvalidKeyException;

/* JADX INFO: loaded from: classes4.dex */
public final class zn4 extends wn4 {
    public zn4(byte[] bArr, int i10) throws InvalidKeyException {
        super(bArr, i10);
    }

    @Override // com.google.android.gms.internal.ads.wn4
    /* JADX INFO: renamed from: a */
    public final int[] mo57046a(int[] iArr, int i10) {
        int length = iArr.length;
        if (length != 6) {
            C3050d0.m13405a("XChaCha20 uses 192-bit nonces, but got a %d-bit nonce", new Object[]{Integer.valueOf(length * 32)});
            return null;
        }
        int[] iArr2 = new int[16];
        un4.m56652a(iArr2, un4.m56656e(this.f59186a, iArr));
        iArr2[12] = i10;
        iArr2[13] = 0;
        iArr2[14] = iArr[4];
        iArr2[15] = iArr[5];
        return iArr2;
    }

    @Override // com.google.android.gms.internal.ads.wn4
    /* JADX INFO: renamed from: b */
    public final int mo57047b() {
        return 24;
    }
}
