package com.google.android.gms.internal.consent_sdk;

import com.baidu.p057b.C3582i;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.df */
/* JADX INFO: loaded from: classes4.dex */
public final class C9811df extends AbstractC9748af {

    /* JADX INFO: renamed from: h */
    public final OutputStream f61713h;

    public C9811df(OutputStream outputStream, int i10) {
        super(i10);
        if (outputStream != null) {
            this.f61713h = outputStream;
        } else {
            C3582i.m15514a("out");
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: A */
    public final void mo58898A(int i10, int i11) throws IOException {
        m58954K(20);
        m58876H(i10 << 3);
        m58876H(i11);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: B */
    public final void mo58899B(int i10) throws IOException {
        m58954K(5);
        m58876H(i10);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: C */
    public final void mo58900C(int i10, long j10) throws IOException {
        m58954K(20);
        m58876H(i10 << 3);
        m58877I(j10);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: D */
    public final void mo58901D(long j10) throws IOException {
        m58954K(10);
        m58877I(j10);
    }

    /* JADX INFO: renamed from: J */
    public final void m58953J() throws IOException {
        this.f61713h.write(this.f61636d, 0, this.f61638f);
        this.f61638f = 0;
    }

    /* JADX INFO: renamed from: K */
    public final void m58954K(int i10) throws IOException {
        if (this.f61637e - this.f61638f < i10) {
            m58953J();
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m58955L(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f61637e;
        int i13 = this.f61638f;
        int i14 = i12 - i13;
        byte[] bArr2 = this.f61636d;
        if (i14 >= i11) {
            System.arraycopy(bArr, 0, bArr2, i13, i11);
            this.f61638f += i11;
            this.f61639g += i11;
            return;
        }
        System.arraycopy(bArr, 0, bArr2, i13, i14);
        this.f61638f = i12;
        this.f61639g += i14;
        m58953J();
        int i15 = i11 - i14;
        if (i15 <= i12) {
            System.arraycopy(bArr, i14, bArr2, 0, i15);
            this.f61638f = i15;
        } else {
            this.f61713h.write(bArr, i14, i15);
        }
        this.f61639g += i15;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff, com.google.android.gms.internal.consent_sdk.AbstractC10032oe
    /* JADX INFO: renamed from: a */
    public final void mo58903a(byte[] bArr, int i10, int i11) throws IOException {
        m58955L(bArr, 0, i11);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: h */
    public final void mo58904h() throws IOException {
        if (this.f61638f > 0) {
            m58953J();
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: i */
    public final void mo58905i(byte b10) throws IOException {
        if (this.f61638f == this.f61637e) {
            m58953J();
        }
        m58873E(b10);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: j */
    public final void mo58906j(int i10, boolean z10) throws IOException {
        m58954K(11);
        m58876H(i10 << 3);
        m58873E(z10 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: k */
    public final void mo58907k(byte[] bArr, int i10, int i11) throws IOException {
        mo58899B(i11);
        m58955L(bArr, 0, i11);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: m */
    public final void mo58908m(int i10, AbstractC10192we abstractC10192we) throws IOException {
        mo58899B((i10 << 3) | 2);
        mo58909n(abstractC10192we);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: n */
    public final void mo58909n(AbstractC10192we abstractC10192we) throws IOException {
        mo58899B(abstractC10192we.mo59323h());
        abstractC10192we.mo59378m(this);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: o */
    public final void mo58910o(int i10, int i11) throws IOException {
        m58954K(14);
        m58876H((i10 << 3) | 5);
        m58874F(i11);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: p */
    public final void mo58911p(int i10) throws IOException {
        m58954K(4);
        m58874F(i10);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: q */
    public final void mo58912q(int i10, long j10) throws IOException {
        m58954K(18);
        m58876H((i10 << 3) | 1);
        m58875G(j10);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: r */
    public final void mo58913r(long j10) throws IOException {
        m58954K(8);
        m58875G(j10);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: s */
    public final void mo58914s(int i10, int i11) throws IOException {
        m58954K(20);
        m58876H(i10 << 3);
        if (i11 >= 0) {
            m58876H(i11);
        } else {
            m58877I(i11);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: t */
    public final void mo58915t(int i10) throws IOException {
        if (i10 >= 0) {
            mo58899B(i10);
        } else {
            mo58901D(i10);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: u */
    public final void mo58916u(InterfaceC9792ch interfaceC9792ch) throws IOException {
        mo58899B(interfaceC9792ch.mo58938O0());
        interfaceC9792ch.mo58939a(this);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: v */
    public final void mo58917v(int i10, InterfaceC9792ch interfaceC9792ch) throws IOException {
        mo58899B(11);
        mo58898A(2, i10);
        mo58899B(26);
        mo58916u(interfaceC9792ch);
        mo58899B(12);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: w */
    public final void mo58918w(int i10, AbstractC10192we abstractC10192we) throws IOException {
        mo58899B(11);
        mo58898A(2, i10);
        mo58908m(3, abstractC10192we);
        mo58899B(12);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: x */
    public final void mo58919x(int i10, String str) throws IOException {
        mo58899B((i10 << 3) | 2);
        mo58920y(str);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: y */
    public final void mo58920y(String str) throws IOException {
        int iM59193b;
        try {
            int length = str.length() * 3;
            int iM59001d = AbstractC9853ff.m59001d(length);
            int i10 = iM59001d + length;
            int i11 = this.f61637e;
            if (i10 > i11) {
                byte[] bArr = new byte[length];
                int iM59192a = C9976li.m59192a(str, bArr, 0, length);
                mo58899B(iM59192a);
                m58955L(bArr, 0, iM59192a);
                return;
            }
            if (i10 > i11 - this.f61638f) {
                m58953J();
            }
            int iM59001d2 = AbstractC9853ff.m59001d(str.length());
            int i12 = this.f61638f;
            try {
                try {
                    if (iM59001d2 == iM59001d) {
                        int i13 = i12 + iM59001d2;
                        this.f61638f = i13;
                        int iM59192a2 = C9976li.m59192a(str, this.f61636d, i13, i11 - i13);
                        this.f61638f = i12;
                        iM59193b = (iM59192a2 - i12) - iM59001d2;
                        m58876H(iM59193b);
                        this.f61638f = iM59192a2;
                    } else {
                        iM59193b = C9976li.m59193b(str);
                        m58876H(iM59193b);
                        this.f61638f = C9976li.m59192a(str, this.f61636d, this.f61638f, iM59193b);
                    }
                    this.f61639g += iM59193b;
                } catch (C9956ki e10) {
                    this.f61639g -= this.f61638f - i12;
                    this.f61638f = i12;
                    throw e10;
                }
            } catch (ArrayIndexOutOfBoundsException e11) {
                throw new C9790cf(e11);
            }
        } catch (C9956ki e12) {
            m59004f(str, e12);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9853ff
    /* JADX INFO: renamed from: z */
    public final void mo58921z(int i10, int i11) throws IOException {
        mo58899B((i10 << 3) | i11);
    }
}
