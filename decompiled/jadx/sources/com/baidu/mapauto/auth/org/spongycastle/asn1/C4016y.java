package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.bouncycastle.asn1.ASN1Encoding;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C4016y extends AbstractC3944a {
    public C4016y(int i10, C3956e c3956e) {
        super(true, i10, m17365a(c3956e));
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m17365a(C3956e c3956e) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i10 = 0; i10 != c3956e.f19980a.size(); i10++) {
            try {
                byteArrayOutputStream.write(((AbstractC3977l) c3956e.m17320a(i10)).m17331a(ASN1Encoding.BER));
            } catch (IOException e10) {
                throw new C3993q("malformed object: " + e10, e10);
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3944a, com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final void mo17307a(C3989p c3989p) throws IOException {
        c3989p.m17343a(this.f19960a ? 96 : 64, this.f19961b);
        c3989p.mo17342a(128);
        c3989p.f20020a.write(this.f19962c);
        c3989p.mo17342a(0);
        c3989p.mo17342a(0);
    }
}
