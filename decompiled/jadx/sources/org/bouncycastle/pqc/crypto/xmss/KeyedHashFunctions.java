package org.bouncycastle.pqc.crypto.xmss;

import com.baidu.p057b.C3582i;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.Xof;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
final class KeyedHashFunctions {
    private final Digest digest;
    private final int digestSize;

    public KeyedHashFunctions(ASN1ObjectIdentifier aSN1ObjectIdentifier, int i10) {
        if (aSN1ObjectIdentifier == null) {
            C3582i.m15514a("digest == null");
            throw null;
        }
        this.digest = DigestUtil.getDigest(aSN1ObjectIdentifier);
        this.digestSize = i10;
    }

    private byte[] coreDigest(int i10, byte[] bArr, byte[] bArr2) {
        byte[] bytesBigEndian = XMSSUtil.toBytesBigEndian(i10, this.digestSize);
        this.digest.update(bytesBigEndian, 0, bytesBigEndian.length);
        this.digest.update(bArr, 0, bArr.length);
        this.digest.update(bArr2, 0, bArr2.length);
        int i11 = this.digestSize;
        byte[] bArr3 = new byte[i11];
        Digest digest = this.digest;
        if (digest instanceof Xof) {
            ((Xof) digest).doFinal(bArr3, 0, i11);
            return bArr3;
        }
        digest.doFinal(bArr3, 0);
        return bArr3;
    }

    /* JADX INFO: renamed from: F */
    public byte[] m84806F(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i10 = this.digestSize;
        if (length != i10) {
            C16412h0.m82600a("wrong key length");
            return null;
        }
        if (bArr2.length == i10) {
            return coreDigest(0, bArr, bArr2);
        }
        C16412h0.m82600a("wrong in length");
        return null;
    }

    /* JADX INFO: renamed from: H */
    public byte[] m84807H(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i10 = this.digestSize;
        if (length != i10) {
            C16412h0.m82600a("wrong key length");
            return null;
        }
        if (bArr2.length == i10 * 2) {
            return coreDigest(1, bArr, bArr2);
        }
        C16412h0.m82600a("wrong in length");
        return null;
    }

    public byte[] HMsg(byte[] bArr, byte[] bArr2) {
        if (bArr.length == this.digestSize * 3) {
            return coreDigest(2, bArr, bArr2);
        }
        C16412h0.m82600a("wrong key length");
        return null;
    }

    public byte[] PRF(byte[] bArr, byte[] bArr2) {
        if (bArr.length != this.digestSize) {
            C16412h0.m82600a("wrong key length");
            return null;
        }
        if (bArr2.length == 32) {
            return coreDigest(3, bArr, bArr2);
        }
        C16412h0.m82600a("wrong address length");
        return null;
    }
}
