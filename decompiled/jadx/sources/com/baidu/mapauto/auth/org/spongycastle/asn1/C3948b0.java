package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.C3930a;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3948b0 extends AbstractC3983n {

    /* JADX INFO: renamed from: b */
    public AbstractC3983n[] f19968b;

    /* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.b0$a */
    public class a implements Enumeration {

        /* JADX INFO: renamed from: a */
        public int f19969a = 0;

        public a() {
        }

        @Override // java.util.Enumeration
        public final boolean hasMoreElements() {
            return this.f19969a < C3948b0.this.f19968b.length;
        }

        @Override // java.util.Enumeration
        public final Object nextElement() {
            AbstractC3983n[] abstractC3983nArr = C3948b0.this.f19968b;
            int i10 = this.f19969a;
            this.f19969a = i10 + 1;
            return abstractC3983nArr[i10];
        }
    }

    public C3948b0(AbstractC3983n[] abstractC3983nArr) {
        super(m17315a(abstractC3983nArr));
        this.f19968b = abstractC3983nArr;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m17315a(AbstractC3983n[] abstractC3983nArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i10 = 0; i10 != abstractC3983nArr.length; i10++) {
            try {
                byteArrayOutputStream.write(((C4009v0) abstractC3983nArr[i10]).f20010a);
            } catch (IOException e10) {
                StringBuilder sbM17285a = C3930a.m17285a("exception converting octets ");
                sbM17285a.append(e10.toString());
                throw new IllegalArgumentException(sbM17285a.toString());
            } catch (ClassCastException unused) {
                C16412h0.m82600a(abstractC3983nArr[i10].getClass().getName().concat(" found in input should only contain DEROctetString"));
                return null;
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: e */
    public final int mo17309e() throws IOException {
        Enumeration enumerationM17317j = m17317j();
        int iMo17309e = 0;
        while (enumerationM17317j.hasMoreElements()) {
            iMo17309e += ((InterfaceC3953d) enumerationM17317j.nextElement()).mo17312c().mo17309e();
        }
        return iMo17309e + 4;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: f */
    public final boolean mo17310f() {
        return true;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3983n
    /* JADX INFO: renamed from: i */
    public final byte[] mo17316i() {
        return this.f20010a;
    }

    /* JADX INFO: renamed from: j */
    public final Enumeration m17317j() {
        if (this.f19968b != null) {
            return new a();
        }
        Vector vector = new Vector();
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f20010a;
            if (i10 >= bArr.length) {
                return vector.elements();
            }
            int i11 = i10 + 1000;
            int length = (i11 > bArr.length ? bArr.length : i11) - i10;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, i10, bArr2, 0, length);
            vector.addElement(new C4009v0(bArr2));
            i10 = i11;
        }
    }

    public C3948b0(byte[] bArr) {
        super(bArr);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final void mo17307a(C3989p c3989p) throws IOException {
        c3989p.mo17342a(36);
        c3989p.mo17342a(128);
        Enumeration enumerationM17317j = m17317j();
        while (enumerationM17317j.hasMoreElements()) {
            c3989p.mo17330a((InterfaceC3953d) enumerationM17317j.nextElement());
        }
        c3989p.mo17342a(0);
        c3989p.mo17342a(0);
    }
}
