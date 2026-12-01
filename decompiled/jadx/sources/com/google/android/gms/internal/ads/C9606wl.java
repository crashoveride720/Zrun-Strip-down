package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.wl */
/* JADX INFO: loaded from: classes4.dex */
public final class C9606wl {
    /* JADX INFO: renamed from: a */
    public static final boolean m57474a(short s10, int i10, byte[] bArr) {
        bArr.getClass();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(6);
        byteBufferAllocate.getClass();
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putShort(s10);
        byteBufferAllocate.putInt(i10);
        byte[] bArrArray = byteBufferAllocate.array();
        bArrArray.getClass();
        return Arrays.equals(bArrArray, bArr);
    }
}
