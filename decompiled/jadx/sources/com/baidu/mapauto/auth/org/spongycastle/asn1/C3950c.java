package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.org.spongycastle.util.C4020a;
import java.io.IOException;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C3950c extends AbstractC3996r {

    /* JADX INFO: renamed from: b */
    public static final byte[] f19972b = {-1};

    /* JADX INFO: renamed from: c */
    public static final byte[] f19973c = {0};

    /* JADX INFO: renamed from: d */
    public static final C3950c f19974d = new C3950c(false);

    /* JADX INFO: renamed from: e */
    public static final C3950c f19975e = new C3950c(true);

    /* JADX INFO: renamed from: a */
    public final byte[] f19976a;

    public C3950c(byte[] bArr) {
        if (bArr.length != 1) {
            C16412h0.m82600a("byte value should have 1 byte in it");
            throw null;
        }
        byte b10 = bArr[0];
        if (b10 == 0) {
            this.f19976a = f19973c;
        } else if ((b10 & 255) == 255) {
            this.f19976a = f19972b;
        } else {
            this.f19976a = C4020a.m17368a(bArr);
        }
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final boolean mo17308a(AbstractC3996r abstractC3996r) {
        return (abstractC3996r instanceof C3950c) && this.f19976a[0] == ((C3950c) abstractC3996r).f19976a[0];
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: e */
    public final int mo17309e() {
        return 3;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: f */
    public final boolean mo17310f() {
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r, com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3977l
    public final int hashCode() {
        return this.f19976a[0];
    }

    public final String toString() {
        return this.f19976a[0] != 0 ? "TRUE" : "FALSE";
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final void mo17307a(C3989p c3989p) throws IOException {
        c3989p.m17345a(this.f19976a, 1);
    }

    @Deprecated
    public C3950c(boolean z10) {
        this.f19976a = z10 ? f19972b : f19973c;
    }
}
