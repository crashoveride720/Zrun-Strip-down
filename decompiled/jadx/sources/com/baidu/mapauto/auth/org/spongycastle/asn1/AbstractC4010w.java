package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.C3930a;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.w */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4010w extends AbstractC3996r implements InterfaceC3991p1 {

    /* JADX INFO: renamed from: a */
    public int f20049a;

    /* JADX INFO: renamed from: b */
    public boolean f20050b;

    /* JADX INFO: renamed from: c */
    public InterfaceC3953d f20051c;

    public AbstractC4010w(boolean z10, int i10, InterfaceC3953d interfaceC3953d) {
        this.f20051c = null;
        this.f20050b = z10;
        this.f20049a = i10;
        if (z10) {
            this.f20051c = interfaceC3953d;
        } else {
            interfaceC3953d.mo17312c();
            this.f20051c = interfaceC3953d;
        }
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final boolean mo17308a(AbstractC3996r abstractC3996r) {
        if (!(abstractC3996r instanceof AbstractC4010w)) {
            return false;
        }
        AbstractC4010w abstractC4010w = (AbstractC4010w) abstractC3996r;
        if (this.f20049a != abstractC4010w.f20049a || this.f20050b != abstractC4010w.f20050b) {
            return false;
        }
        InterfaceC3953d interfaceC3953d = this.f20051c;
        if (interfaceC3953d == null) {
            return abstractC4010w.f20051c == null;
        }
        return interfaceC3953d.mo17312c().equals(abstractC4010w.f20051c.mo17312c());
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: g */
    public final AbstractC3996r mo17313g() {
        return new C3958e1(this.f20050b, this.f20049a, this.f20051c);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: h */
    public final AbstractC3996r mo17314h() {
        return new C3985n1(this.f20050b, this.f20049a, this.f20051c);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r, com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3977l
    public final int hashCode() {
        int i10 = this.f20049a;
        InterfaceC3953d interfaceC3953d = this.f20051c;
        return interfaceC3953d != null ? i10 ^ interfaceC3953d.hashCode() : i10;
    }

    /* JADX INFO: renamed from: i */
    public final AbstractC3996r m17362i() {
        InterfaceC3953d interfaceC3953d = this.f20051c;
        if (interfaceC3953d != null) {
            return interfaceC3953d.mo17312c();
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final int m17363j() {
        return this.f20049a;
    }

    public final String toString() {
        StringBuilder sbM17285a = C3930a.m17285a("[");
        sbM17285a.append(this.f20049a);
        sbM17285a.append("]");
        sbM17285a.append(this.f20051c);
        return sbM17285a.toString();
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.InterfaceC3991p1
    /* JADX INFO: renamed from: a */
    public final AbstractC3996r mo17311a() {
        return this;
    }
}
