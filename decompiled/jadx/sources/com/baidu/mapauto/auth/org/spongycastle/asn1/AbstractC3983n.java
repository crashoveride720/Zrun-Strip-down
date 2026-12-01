package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.C3930a;
import com.baidu.mapauto.auth.org.spongycastle.util.C4020a;
import com.baidu.mapauto.auth.org.spongycastle.util.C4023d;
import com.baidu.mapauto.auth.org.spongycastle.util.encoders.C4026c;
import com.baidu.mapauto.auth.org.spongycastle.util.encoders.C4027d;
import com.baidu.mapauto.auth.org.spongycastle.util.encoders.C4028e;
import com.baidu.p057b.C3582i;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.n */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3983n extends AbstractC3996r implements InterfaceC3986o {

    /* JADX INFO: renamed from: a */
    public byte[] f20010a;

    public AbstractC3983n(byte[] bArr) {
        if (bArr != null) {
            this.f20010a = bArr;
        } else {
            C3582i.m15514a("string cannot be null");
            throw null;
        }
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final boolean mo17308a(AbstractC3996r abstractC3996r) {
        if (abstractC3996r instanceof AbstractC3983n) {
            return C4020a.m17367a(this.f20010a, ((AbstractC3983n) abstractC3996r).f20010a);
        }
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.InterfaceC3986o
    /* JADX INFO: renamed from: b */
    public final InputStream mo17318b() {
        return new ByteArrayInputStream(this.f20010a);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: g */
    public final AbstractC3996r mo17313g() {
        return new C4009v0(this.f20010a);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: h */
    public final AbstractC3996r mo17314h() {
        return new C4009v0(this.f20010a);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r, com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3977l
    public final int hashCode() {
        return C4020a.m17369b(mo17316i());
    }

    /* JADX INFO: renamed from: i */
    public byte[] mo17316i() {
        return this.f20010a;
    }

    public final String toString() {
        StringBuilder sbM17285a = C3930a.m17285a("#");
        byte[] bArr = this.f20010a;
        C4028e c4028e = C4027d.f20071a;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            c4028e.getClass();
            for (byte b10 : bArr) {
                byteArrayOutputStream.write(c4028e.f20072a[(b10 & 255) >>> 4]);
                byteArrayOutputStream.write(c4028e.f20072a[b10 & 15]);
            }
            sbM17285a.append(C4023d.m17371a(byteArrayOutputStream.toByteArray()));
            return sbM17285a.toString();
        } catch (Exception e10) {
            StringBuilder sbM17285a2 = C3930a.m17285a("exception encoding Hex string: ");
            sbM17285a2.append(e10.getMessage());
            throw new C4026c(sbM17285a2.toString(), e10);
        }
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.InterfaceC3991p1
    /* JADX INFO: renamed from: a */
    public final AbstractC3996r mo17311a() {
        return this;
    }
}
