package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.m1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3982m1 extends AbstractC4005u {

    /* JADX INFO: renamed from: c */
    public int f20009c;

    public C3982m1() {
        this.f20009c = -1;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final void mo17307a(C3989p c3989p) throws IOException {
        C3989p c3989pMo17346b = c3989p.mo17346b();
        if (this.f20009c < 0) {
            Enumeration enumerationElements = this.f20042a.elements();
            int iMo17309e = 0;
            while (enumerationElements.hasMoreElements()) {
                iMo17309e += ((InterfaceC3953d) enumerationElements.nextElement()).mo17312c().mo17314h().mo17309e();
            }
            this.f20009c = iMo17309e;
        }
        int i10 = this.f20009c;
        c3989p.mo17342a(49);
        c3989p.m17347b(i10);
        Enumeration enumerationElements2 = this.f20042a.elements();
        while (enumerationElements2.hasMoreElements()) {
            c3989pMo17346b.mo17330a((InterfaceC3953d) enumerationElements2.nextElement());
        }
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: e */
    public final int mo17309e() throws IOException {
        if (this.f20009c < 0) {
            Enumeration enumerationElements = this.f20042a.elements();
            int iMo17309e = 0;
            while (enumerationElements.hasMoreElements()) {
                iMo17309e += ((InterfaceC3953d) enumerationElements.nextElement()).mo17312c().mo17314h().mo17309e();
            }
            this.f20009c = iMo17309e;
        }
        int i10 = this.f20009c;
        return C4007u1.m17356a(i10) + 1 + i10;
    }

    public C3982m1(C3956e c3956e) {
        super(c3956e);
        this.f20009c = -1;
    }
}
