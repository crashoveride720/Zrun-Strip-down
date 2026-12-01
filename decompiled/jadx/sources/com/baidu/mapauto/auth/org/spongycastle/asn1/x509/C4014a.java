package com.baidu.mapauto.auth.org.spongycastle.asn1.x509;

import com.baidu.mapauto.auth.C3930a;
import com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3977l;
import com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r;
import com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3999s;
import com.baidu.mapauto.auth.org.spongycastle.asn1.C3956e;
import com.baidu.mapauto.auth.org.spongycastle.asn1.C3980m;
import com.baidu.mapauto.auth.org.spongycastle.asn1.C4019z0;
import com.baidu.mapauto.auth.org.spongycastle.asn1.InterfaceC3953d;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.x509.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4014a extends AbstractC3977l {

    /* JADX INFO: renamed from: a */
    public C3980m f20054a;

    /* JADX INFO: renamed from: b */
    public InterfaceC3953d f20055b;

    public C4014a(AbstractC3999s abstractC3999s) {
        if (abstractC3999s.size() < 1 || abstractC3999s.size() > 2) {
            StringBuilder sbM17285a = C3930a.m17285a("Bad sequence size: ");
            sbM17285a.append(abstractC3999s.size());
            throw new IllegalArgumentException(sbM17285a.toString());
        }
        this.f20054a = C3980m.m17333a(abstractC3999s.mo17352a(0));
        this.f20055b = abstractC3999s.size() == 2 ? abstractC3999s.mo17352a(1) : null;
    }

    /* JADX INFO: renamed from: a */
    public static C4014a m17364a(Object obj) {
        if (obj instanceof C4014a) {
            return (C4014a) obj;
        }
        if (obj != null) {
            return new C4014a(AbstractC3999s.m17351a(obj));
        }
        return null;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3977l, com.baidu.mapauto.auth.org.spongycastle.asn1.InterfaceC3953d
    /* JADX INFO: renamed from: c */
    public final AbstractC3996r mo17312c() {
        C3956e c3956e = new C3956e();
        c3956e.f19980a.addElement(this.f20054a);
        InterfaceC3953d interfaceC3953d = this.f20055b;
        if (interfaceC3953d != null) {
            c3956e.f19980a.addElement(interfaceC3953d);
        }
        return new C4019z0(c3956e);
    }
}
