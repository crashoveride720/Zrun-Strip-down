package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.bouncycastle.asn1.ASN1Encoding;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.l */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3977l implements InterfaceC3953d {
    /* JADX INFO: renamed from: a */
    public final byte[] m17331a(String str) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        if (str.equals(ASN1Encoding.DER)) {
            byteArrayOutputStream = new ByteArrayOutputStream();
            new C4013x0(byteArrayOutputStream).mo17330a(this);
        } else {
            if (!str.equals(ASN1Encoding.f87675DL)) {
                return m17332d();
            }
            byteArrayOutputStream = new ByteArrayOutputStream();
            new C3976k1(byteArrayOutputStream).mo17330a(this);
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.InterfaceC3953d
    /* JADX INFO: renamed from: c */
    public abstract AbstractC3996r mo17312c();

    /* JADX INFO: renamed from: d */
    public final byte[] m17332d() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        new C3989p(byteArrayOutputStream).mo17330a(this);
        return byteArrayOutputStream.toByteArray();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InterfaceC3953d) {
            return mo17312c().equals(((InterfaceC3953d) obj).mo17312c());
        }
        return false;
    }

    public int hashCode() {
        return mo17312c().hashCode();
    }
}
