package com.jieli.p254bt.decryption;

/* JADX INFO: loaded from: classes4.dex */
public final class HashDecryption {
    static {
        System.loadLibrary("jl_enc");
    }

    public static void decrypt(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3) {
        decryptData(bArr, i10, bArr2, i11, bArr3);
    }

    private static native void decryptData(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3);
}
