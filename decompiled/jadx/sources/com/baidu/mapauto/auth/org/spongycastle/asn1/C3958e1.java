package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.e1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3958e1 extends AbstractC4010w {
    public C3958e1(boolean z10, int i10, InterfaceC3953d interfaceC3953d) {
        super(z10, i10, interfaceC3953d);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final void mo17307a(C3989p c3989p) throws IOException {
        AbstractC3996r abstractC3996rMo17313g = this.f20051c.mo17312c().mo17313g();
        if (!this.f20050b) {
            c3989p.m17343a(abstractC3996rMo17313g.mo17310f() ? 160 : 128, this.f20049a);
            c3989p.m17344a(abstractC3996rMo17313g);
        } else {
            c3989p.m17343a(160, this.f20049a);
            c3989p.m17347b(abstractC3996rMo17313g.mo17309e());
            c3989p.mo17330a((InterfaceC3953d) abstractC3996rMo17313g);
        }
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: e */
    public final int mo17309e() throws IOException {
        int iMo17309e = this.f20051c.mo17312c().mo17313g().mo17309e();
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
