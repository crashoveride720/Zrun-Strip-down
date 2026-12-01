package com.baidu.mapauto.auth.org.spongycastle.asn1.x509;

import com.baidu.mapauto.auth.C3930a;
import com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3977l;
import com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r;
import com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3999s;
import com.baidu.mapauto.auth.org.spongycastle.asn1.C3956e;
import com.baidu.mapauto.auth.org.spongycastle.asn1.C3981m0;
import com.baidu.mapauto.auth.org.spongycastle.asn1.C4019z0;
import java.util.Enumeration;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.x509.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4015b extends AbstractC3977l {

    /* JADX INFO: renamed from: a */
    public C4014a f20056a;

    /* JADX INFO: renamed from: b */
    public C3981m0 f20057b;

    @Deprecated
    public C4015b(AbstractC3999s abstractC3999s) {
        if (abstractC3999s.size() != 2) {
            StringBuilder sbM17285a = C3930a.m17285a("Bad sequence size: ");
            sbM17285a.append(abstractC3999s.size());
            throw new IllegalArgumentException(sbM17285a.toString());
        }
        Enumeration enumerationMo17353i = abstractC3999s.mo17353i();
        this.f20056a = C4014a.m17364a(enumerationMo17353i.nextElement());
        this.f20057b = C3981m0.m17336a(enumerationMo17353i.nextElement());
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3977l, com.baidu.mapauto.auth.org.spongycastle.asn1.InterfaceC3953d
    /* JADX INFO: renamed from: c */
    public final AbstractC3996r mo17312c() {
        C3956e c3956e = new C3956e();
        c3956e.f19980a.addElement(this.f20056a);
        c3956e.f19980a.addElement(this.f20057b);
        return new C4019z0(c3956e);
    }
}
