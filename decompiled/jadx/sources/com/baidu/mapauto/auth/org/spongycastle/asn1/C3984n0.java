package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.p055ar.C3091e0;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.bouncycastle.asn1.ASN1Encoding;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.n0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3984n0 extends AbstractC3996r {

    /* JADX INFO: renamed from: a */
    public C3980m f20011a;

    /* JADX INFO: renamed from: b */
    public C3971j f20012b;

    /* JADX INFO: renamed from: c */
    public AbstractC3996r f20013c;

    /* JADX INFO: renamed from: d */
    public int f20014d;

    /* JADX INFO: renamed from: e */
    public AbstractC3996r f20015e;

    public C3984n0(C3956e c3956e) {
        int i10 = 0;
        AbstractC3996r abstractC3996rM17337a = m17337a(0, c3956e);
        if (abstractC3996rM17337a instanceof C3980m) {
            this.f20011a = (C3980m) abstractC3996rM17337a;
            abstractC3996rM17337a = m17337a(1, c3956e);
            i10 = 1;
        }
        if (abstractC3996rM17337a instanceof C3971j) {
            this.f20012b = (C3971j) abstractC3996rM17337a;
            i10++;
            abstractC3996rM17337a = m17337a(i10, c3956e);
        }
        if (!(abstractC3996rM17337a instanceof AbstractC4010w)) {
            this.f20013c = abstractC3996rM17337a;
            i10++;
            abstractC3996rM17337a = m17337a(i10, c3956e);
        }
        if (c3956e.m17319a() != i10 + 1) {
            C16412h0.m82600a("input vector too large");
            throw null;
        }
        if (!(abstractC3996rM17337a instanceof AbstractC4010w)) {
            C16412h0.m82600a("No tagged object found in vector. Structure doesn't seem to be of type External");
            throw null;
        }
        AbstractC4010w abstractC4010w = (AbstractC4010w) abstractC3996rM17337a;
        m17338a(abstractC4010w.m17363j());
        this.f20015e = abstractC4010w.m17362i();
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final void mo17307a(C3989p c3989p) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C3980m c3980m = this.f20011a;
        if (c3980m != null) {
            byteArrayOutputStream.write(c3980m.m17331a(ASN1Encoding.DER));
        }
        C3971j c3971j = this.f20012b;
        if (c3971j != null) {
            byteArrayOutputStream.write(c3971j.m17331a(ASN1Encoding.DER));
        }
        AbstractC3996r abstractC3996r = this.f20013c;
        if (abstractC3996r != null) {
            byteArrayOutputStream.write(abstractC3996r.m17331a(ASN1Encoding.DER));
        }
        byteArrayOutputStream.write(new C3958e1(true, this.f20014d, this.f20015e).m17331a(ASN1Encoding.DER));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        c3989p.m17343a(32, 8);
        c3989p.m17347b(byteArray.length);
        c3989p.f20020a.write(byteArray);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: e */
    public final int mo17309e() throws IOException {
        return m17332d().length;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: f */
    public final boolean mo17310f() {
        return true;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r, com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3977l
    public final int hashCode() {
        C3980m c3980m = this.f20011a;
        int iHashCode = c3980m != null ? c3980m.f20005a.hashCode() : 0;
        C3971j c3971j = this.f20012b;
        if (c3971j != null) {
            iHashCode ^= c3971j.hashCode();
        }
        AbstractC3996r abstractC3996r = this.f20013c;
        if (abstractC3996r != null) {
            iHashCode ^= abstractC3996r.hashCode();
        }
        return iHashCode ^ this.f20015e.hashCode();
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final boolean mo17308a(AbstractC3996r abstractC3996r) {
        AbstractC3996r abstractC3996r2;
        C3971j c3971j;
        C3980m c3980m;
        if (!(abstractC3996r instanceof C3984n0)) {
            return false;
        }
        if (this == abstractC3996r) {
            return true;
        }
        C3984n0 c3984n0 = (C3984n0) abstractC3996r;
        C3980m c3980m2 = this.f20011a;
        if (c3980m2 != null && ((c3980m = c3984n0.f20011a) == null || !c3980m.equals(c3980m2))) {
            return false;
        }
        C3971j c3971j2 = this.f20012b;
        if (c3971j2 != null && ((c3971j = c3984n0.f20012b) == null || !c3971j.equals(c3971j2))) {
            return false;
        }
        AbstractC3996r abstractC3996r3 = this.f20013c;
        if (abstractC3996r3 == null || ((abstractC3996r2 = c3984n0.f20013c) != null && abstractC3996r2.equals(abstractC3996r3))) {
            return this.f20015e.equals(c3984n0.f20015e);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m17338a(int i10) {
        if (i10 < 0 || i10 > 2) {
            C3091e0.m13616a("invalid encoding value: ", i10);
        } else {
            this.f20014d = i10;
        }
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC3996r m17337a(int i10, C3956e c3956e) {
        if (c3956e.f19980a.size() > i10) {
            return c3956e.m17320a(i10).mo17312c();
        }
        C16412h0.m82600a("too few objects in input vector");
        return null;
    }
}
