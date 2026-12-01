package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.i0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3969i0 implements InterfaceC3953d, InterfaceC3991p1 {

    /* JADX INFO: renamed from: a */
    public final boolean f19994a;

    /* JADX INFO: renamed from: b */
    public final int f19995b;

    /* JADX INFO: renamed from: c */
    public final C4008v f19996c;

    public C3969i0(boolean z10, int i10, C4008v c4008v) {
        this.f19994a = z10;
        this.f19995b = i10;
        this.f19996c = c4008v;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.InterfaceC3991p1
    /* JADX INFO: renamed from: a */
    public final AbstractC3996r mo17311a() throws IOException {
        return this.f19996c.m17360a(this.f19994a, this.f19995b);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.InterfaceC3953d
    /* JADX INFO: renamed from: c */
    public final AbstractC3996r mo17312c() {
        try {
            return mo17311a();
        } catch (IOException e10) {
            throw new C3993q(e10.getMessage());
        }
    }
}
