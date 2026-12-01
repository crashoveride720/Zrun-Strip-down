package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3960f0 extends AbstractC4005u {
    public C3960f0() {
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final void mo17307a(C3989p c3989p) throws IOException {
        c3989p.mo17342a(49);
        c3989p.mo17342a(128);
        Enumeration enumerationElements = this.f20042a.elements();
        while (enumerationElements.hasMoreElements()) {
            c3989p.mo17330a((InterfaceC3953d) enumerationElements.nextElement());
        }
        c3989p.mo17342a(0);
        c3989p.mo17342a(0);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: e */
    public final int mo17309e() throws IOException {
        Enumeration enumerationElements = this.f20042a.elements();
        int iMo17309e = 0;
        while (enumerationElements.hasMoreElements()) {
            iMo17309e += ((InterfaceC3953d) enumerationElements.nextElement()).mo17312c().mo17309e();
        }
        return iMo17309e + 4;
    }

    public C3960f0(C3956e c3956e) {
        super(c3956e);
    }
}
