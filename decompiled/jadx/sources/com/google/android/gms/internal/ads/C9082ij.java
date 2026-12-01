package com.google.android.gms.internal.ads;

import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ij */
/* JADX INFO: loaded from: classes4.dex */
public final class C9082ij extends C9118jj {

    /* JADX INFO: renamed from: b */
    public final byte[] f49933b;

    public C9082ij(X509Certificate x509Certificate, byte[] bArr) {
        super(x509Certificate);
        this.f49933b = bArr;
    }

    @Override // java.security.cert.Certificate
    public final byte[] getEncoded() throws CertificateEncodingException {
        return this.f49933b;
    }
}
