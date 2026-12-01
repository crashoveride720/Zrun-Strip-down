package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3963g0 implements InterfaceC3953d, InterfaceC3991p1 {

    /* JADX INFO: renamed from: a */
    public final C4008v f19986a;

    public C3963g0(C4008v c4008v) {
        this.f19986a = c4008v;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.InterfaceC3991p1
    /* JADX INFO: renamed from: a */
    public final AbstractC3996r mo17311a() throws IOException {
        return new C3960f0(this.f19986a.m17361b());
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.InterfaceC3953d
    /* JADX INFO: renamed from: c */
    public final AbstractC3996r mo17312c() {
        try {
            return mo17311a();
        } catch (IOException e10) {
            throw new C3993q(e10.getMessage(), e10);
        }
    }
}
