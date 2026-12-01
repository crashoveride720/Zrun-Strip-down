package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.s1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4001s1 extends AbstractC3999s {

    /* JADX INFO: renamed from: b */
    public byte[] f20037b;

    public C4001s1(byte[] bArr) throws IOException {
        this.f20037b = bArr;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3999s
    /* JADX INFO: renamed from: a */
    public final synchronized InterfaceC3953d mo17352a(int i10) {
        try {
            byte[] bArr = this.f20037b;
            if (bArr != null) {
                C3998r1 c3998r1 = new C3998r1(bArr);
                while (c3998r1.hasMoreElements()) {
                    this.f20035a.addElement(c3998r1.nextElement());
                }
                this.f20037b = null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return super.mo17352a(i10);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: e */
    public final int mo17309e() throws IOException {
        byte[] bArr = this.f20037b;
        return bArr != null ? C4007u1.m17356a(bArr.length) + 1 + this.f20037b.length : super.mo17314h().mo17309e();
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3999s, com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: g */
    public final AbstractC3996r mo17313g() {
        byte[] bArr = this.f20037b;
        if (bArr != null) {
            C3998r1 c3998r1 = new C3998r1(bArr);
            while (c3998r1.hasMoreElements()) {
                this.f20035a.addElement(c3998r1.nextElement());
            }
            this.f20037b = null;
        }
        return super.mo17313g();
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3999s, com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: h */
    public final AbstractC3996r mo17314h() {
        byte[] bArr = this.f20037b;
        if (bArr != null) {
            C3998r1 c3998r1 = new C3998r1(bArr);
            while (c3998r1.hasMoreElements()) {
                this.f20035a.addElement(c3998r1.nextElement());
            }
            this.f20037b = null;
        }
        return super.mo17314h();
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3999s
    /* JADX INFO: renamed from: i */
    public final synchronized Enumeration mo17353i() {
        byte[] bArr = this.f20037b;
        if (bArr == null) {
            return this.f20035a.elements();
        }
        return new C3998r1(bArr);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3999s
    public final synchronized int size() {
        try {
            byte[] bArr = this.f20037b;
            if (bArr != null) {
                C3998r1 c3998r1 = new C3998r1(bArr);
                while (c3998r1.hasMoreElements()) {
                    this.f20035a.addElement(c3998r1.nextElement());
                }
                this.f20037b = null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f20035a.size();
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final void mo17307a(C3989p c3989p) throws IOException {
        byte[] bArr = this.f20037b;
        if (bArr != null) {
            c3989p.m17345a(bArr, 48);
        } else {
            super.mo17314h().mo17307a(c3989p);
        }
    }
}
