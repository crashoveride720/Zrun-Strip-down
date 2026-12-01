package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.j1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3973j1 extends AbstractC3947b {
    public C3973j1(byte[] bArr, int i10) {
        super(bArr, i10);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final void mo17307a(C3989p c3989p) throws IOException {
        byte[] bArr = this.f19966a;
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 1];
        bArr2[0] = (byte) this.f19967b;
        System.arraycopy(bArr, 0, bArr2, 1, length);
        c3989p.m17345a(bArr2, 3);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: e */
    public final int mo17309e() {
        return C4007u1.m17356a(this.f19966a.length + 1) + 1 + this.f19966a.length + 1;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: f */
    public final boolean mo17310f() {
        return false;
    }
}
