package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.org.spongycastle.util.C4020a;
import java.io.IOException;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3944a extends AbstractC3996r {

    /* JADX INFO: renamed from: a */
    public final boolean f19960a;

    /* JADX INFO: renamed from: b */
    public final int f19961b;

    /* JADX INFO: renamed from: c */
    public final byte[] f19962c;

    public AbstractC3944a(boolean z10, int i10, byte[] bArr) {
        this.f19960a = z10;
        this.f19961b = i10;
        this.f19962c = C4020a.m17368a(bArr);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final boolean mo17308a(AbstractC3996r abstractC3996r) {
        if (!(abstractC3996r instanceof AbstractC3944a)) {
            return false;
        }
        AbstractC3944a abstractC3944a = (AbstractC3944a) abstractC3996r;
        return this.f19960a == abstractC3944a.f19960a && this.f19961b == abstractC3944a.f19961b && C4020a.m17367a(this.f19962c, abstractC3944a.f19962c);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: e */
    public final int mo17309e() throws IOException {
        return C4007u1.m17356a(this.f19962c.length) + C4007u1.m17358b(this.f19961b) + this.f19962c.length;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: f */
    public final boolean mo17310f() {
        return this.f19960a;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r, com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3977l
    public final int hashCode() {
        boolean z10 = this.f19960a;
        return ((z10 ? 1 : 0) ^ this.f19961b) ^ C4020a.m17369b(this.f19962c);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public void mo17307a(C3989p c3989p) throws IOException {
        int i10 = this.f19960a ? 96 : 64;
        int i11 = this.f19961b;
        byte[] bArr = this.f19962c;
        c3989p.m17343a(i10, i11);
        c3989p.m17347b(bArr.length);
        c3989p.f20020a.write(bArr);
    }
}
