package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.z0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4019z0 extends AbstractC3999s {

    /* JADX INFO: renamed from: b */
    public int f20061b;

    public C4019z0() {
        this.f20061b = -1;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final void mo17307a(C3989p c3989p) throws IOException {
        C4013x0 c4013x0Mo17341a = c3989p.mo17341a();
        int iM17366j = m17366j();
        c3989p.mo17342a(48);
        c3989p.m17347b(iM17366j);
        Enumeration enumerationElements = this.f20035a.elements();
        while (enumerationElements.hasMoreElements()) {
            c4013x0Mo17341a.mo17330a((InterfaceC3953d) enumerationElements.nextElement());
        }
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: e */
    public final int mo17309e() throws IOException {
        int iM17366j = m17366j();
        return C4007u1.m17356a(iM17366j) + 1 + iM17366j;
    }

    /* JADX INFO: renamed from: j */
    public final int m17366j() throws IOException {
        if (this.f20061b < 0) {
            Enumeration enumerationElements = this.f20035a.elements();
            int iMo17309e = 0;
            while (enumerationElements.hasMoreElements()) {
                iMo17309e += ((InterfaceC3953d) enumerationElements.nextElement()).mo17312c().mo17313g().mo17309e();
            }
            this.f20061b = iMo17309e;
        }
        return this.f20061b;
    }

    public C4019z0(C3956e c3956e) {
        super(c3956e);
        this.f20061b = -1;
    }
}
