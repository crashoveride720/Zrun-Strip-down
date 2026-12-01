package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.org.spongycastle.util.C4020a;
import java.io.IOException;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.r0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3997r0 extends AbstractC3996r {

    /* JADX INFO: renamed from: a */
    public final byte[] f20032a;

    public C3997r0(byte[] bArr) {
        this.f20032a = C4020a.m17368a(bArr);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final boolean mo17308a(AbstractC3996r abstractC3996r) {
        if (abstractC3996r instanceof C3997r0) {
            return C4020a.m17367a(this.f20032a, ((C3997r0) abstractC3996r).f20032a);
        }
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: e */
    public final int mo17309e() {
        return C4007u1.m17356a(this.f20032a.length) + 1 + this.f20032a.length;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: f */
    public final boolean mo17310f() {
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r, com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3977l
    public final int hashCode() {
        return C4020a.m17369b(this.f20032a);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final void mo17307a(C3989p c3989p) throws IOException {
        c3989p.m17345a(this.f20032a, 25);
    }
}
