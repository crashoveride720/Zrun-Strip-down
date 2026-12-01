package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.C3930a;
import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.h0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3966h0 extends AbstractC4010w {
    public C3966h0(boolean z10, int i10, InterfaceC3953d interfaceC3953d) {
        super(z10, i10, interfaceC3953d);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final void mo17307a(C3989p c3989p) throws IOException {
        Enumeration enumerationElements;
        c3989p.m17343a(160, this.f20049a);
        c3989p.mo17342a(128);
        boolean z10 = this.f20050b;
        InterfaceC3953d interfaceC3953d = this.f20051c;
        if (z10) {
            c3989p.mo17330a(interfaceC3953d);
        } else {
            if (interfaceC3953d instanceof AbstractC3983n) {
                enumerationElements = interfaceC3953d instanceof C3948b0 ? ((C3948b0) interfaceC3953d).m17317j() : new C3948b0(((AbstractC3983n) interfaceC3953d).mo17316i()).m17317j();
            } else if (interfaceC3953d instanceof AbstractC3999s) {
                enumerationElements = ((AbstractC3999s) interfaceC3953d).mo17353i();
            } else {
                if (!(interfaceC3953d instanceof AbstractC4005u)) {
                    StringBuilder sbM17285a = C3930a.m17285a("not implemented: ");
                    sbM17285a.append(this.f20051c.getClass().getName());
                    throw new C3962g(sbM17285a.toString());
                }
                enumerationElements = ((AbstractC4005u) interfaceC3953d).f20042a.elements();
            }
            while (enumerationElements.hasMoreElements()) {
                c3989p.mo17330a((InterfaceC3953d) enumerationElements.nextElement());
            }
        }
        c3989p.mo17342a(0);
        c3989p.mo17342a(0);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: e */
    public final int mo17309e() throws IOException {
        int iMo17309e = this.f20051c.mo17312c().mo17309e();
        boolean z10 = this.f20050b;
        int i10 = this.f20049a;
        if (z10) {
            return C4007u1.m17356a(iMo17309e) + C4007u1.m17358b(i10) + iMo17309e;
        }
        return C4007u1.m17358b(i10) + (iMo17309e - 1);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: f */
    public final boolean mo17310f() {
        if (this.f20050b) {
            return true;
        }
        return this.f20051c.mo17312c().mo17313g().mo17310f();
    }
}
