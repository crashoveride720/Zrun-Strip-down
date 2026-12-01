package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.org.spongycastle.util.C4020a;
import com.baidu.mapauto.auth.org.spongycastle.util.C4022c;
import java.io.IOException;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C3959f extends AbstractC3996r {

    /* JADX INFO: renamed from: b */
    public static C3959f[] f19982b = new C3959f[12];

    /* JADX INFO: renamed from: a */
    public final byte[] f19983a;

    public C3959f(byte[] bArr) {
        if (C4022c.m17370a() || !C3971j.m17328b(bArr)) {
            this.f19983a = C4020a.m17368a(bArr);
        } else {
            C16412h0.m82600a("malformed enumerated");
            throw null;
        }
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final boolean mo17308a(AbstractC3996r abstractC3996r) {
        if (abstractC3996r instanceof C3959f) {
            return C4020a.m17367a(this.f19983a, ((C3959f) abstractC3996r).f19983a);
        }
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: e */
    public final int mo17309e() {
        return C4007u1.m17356a(this.f19983a.length) + 1 + this.f19983a.length;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: f */
    public final boolean mo17310f() {
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r, com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3977l
    public final int hashCode() {
        return C4020a.m17369b(this.f19983a);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final void mo17307a(C3989p c3989p) throws IOException {
        c3989p.m17345a(this.f19983a, 10);
    }
}
