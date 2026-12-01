package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.org.spongycastle.util.C4020a;
import com.baidu.mapauto.auth.org.spongycastle.util.C4023d;
import java.io.IOException;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C4012x extends AbstractC3996r {

    /* JADX INFO: renamed from: a */
    public byte[] f20053a;

    public C4012x(byte[] bArr) {
        this.f20053a = bArr;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final void mo17307a(C3989p c3989p) throws IOException {
        c3989p.mo17342a(23);
        int length = this.f20053a.length;
        c3989p.m17347b(length);
        for (int i10 = 0; i10 != length; i10++) {
            c3989p.mo17342a(this.f20053a[i10]);
        }
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: e */
    public final int mo17309e() {
        int length = this.f20053a.length;
        return C4007u1.m17356a(length) + 1 + length;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: f */
    public final boolean mo17310f() {
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r, com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3977l
    public final int hashCode() {
        return C4020a.m17369b(this.f20053a);
    }

    public final String toString() {
        return C4023d.m17371a(this.f20053a);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final boolean mo17308a(AbstractC3996r abstractC3996r) {
        if (abstractC3996r instanceof C4012x) {
            return C4020a.m17367a(this.f20053a, ((C4012x) abstractC3996r).f20053a);
        }
        return false;
    }
}
