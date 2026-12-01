package com.baidu.mapauto.auth.org.spongycastle.asn1.pkcs;

import com.baidu.mapauto.auth.C3930a;
import com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3977l;
import com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r;
import com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3999s;
import com.baidu.mapauto.auth.org.spongycastle.asn1.C3956e;
import com.baidu.mapauto.auth.org.spongycastle.asn1.C3971j;
import com.baidu.mapauto.auth.org.spongycastle.asn1.C4019z0;
import java.math.BigInteger;
import java.util.Enumeration;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.pkcs.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C3992a extends AbstractC3977l {

    /* JADX INFO: renamed from: a */
    public BigInteger f20024a;

    /* JADX INFO: renamed from: b */
    public BigInteger f20025b;

    public C3992a(AbstractC3999s abstractC3999s) {
        if (abstractC3999s.size() != 2) {
            StringBuilder sbM17285a = C3930a.m17285a("Bad sequence size: ");
            sbM17285a.append(abstractC3999s.size());
            throw new IllegalArgumentException(sbM17285a.toString());
        }
        Enumeration enumerationMo17353i = abstractC3999s.mo17353i();
        this.f20024a = C3971j.m17327a(enumerationMo17353i.nextElement()).m17329i();
        this.f20025b = C3971j.m17327a(enumerationMo17353i.nextElement()).m17329i();
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3977l, com.baidu.mapauto.auth.org.spongycastle.asn1.InterfaceC3953d
    /* JADX INFO: renamed from: c */
    public final AbstractC3996r mo17312c() {
        C3956e c3956e = new C3956e();
        c3956e.f19980a.addElement(new C3971j(this.f20024a));
        c3956e.f19980a.addElement(new C3971j(this.f20025b));
        return new C4019z0(c3956e);
    }
}
