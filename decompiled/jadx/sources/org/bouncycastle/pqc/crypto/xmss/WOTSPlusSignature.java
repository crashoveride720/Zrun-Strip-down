package org.bouncycastle.pqc.crypto.xmss;

import com.baidu.p057b.C3582i;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
final class WOTSPlusSignature {
    private byte[][] signature;

    public WOTSPlusSignature(WOTSPlusParameters wOTSPlusParameters, byte[][] bArr) {
        if (wOTSPlusParameters == null) {
            C3582i.m15514a("params == null");
            throw null;
        }
        if (bArr == null) {
            C3582i.m15514a("signature == null");
            throw null;
        }
        if (XMSSUtil.hasNullPointer(bArr)) {
            C3582i.m15514a("signature byte array == null");
            throw null;
        }
        if (bArr.length != wOTSPlusParameters.getLen()) {
            C16412h0.m82600a("wrong signature size");
            throw null;
        }
        for (byte[] bArr2 : bArr) {
            if (bArr2.length != wOTSPlusParameters.getTreeDigestSize()) {
                C16412h0.m82600a("wrong signature format");
                throw null;
            }
        }
        this.signature = XMSSUtil.cloneArray(bArr);
    }

    public byte[][] toByteArray() {
        return XMSSUtil.cloneArray(this.signature);
    }
}
