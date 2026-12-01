package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.r1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3998r1 implements Enumeration {

    /* JADX INFO: renamed from: a */
    public C3968i f20033a;

    /* JADX INFO: renamed from: b */
    public AbstractC3996r f20034b = m17350a();

    public C3998r1(byte[] bArr) {
        this.f20033a = new C3968i(bArr, 0);
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC3996r m17350a() {
        try {
            return this.f20033a.m17325a();
        } catch (IOException e10) {
            throw new C3993q("malformed DER construction: " + e10, e10);
        }
    }

    @Override // java.util.Enumeration
    public final boolean hasMoreElements() {
        return this.f20034b != null;
    }

    @Override // java.util.Enumeration
    public final Object nextElement() {
        AbstractC3996r abstractC3996r = this.f20034b;
        this.f20034b = m17350a();
        return abstractC3996r;
    }
}
