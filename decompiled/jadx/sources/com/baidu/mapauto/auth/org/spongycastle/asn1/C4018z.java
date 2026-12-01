package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C4018z implements InterfaceC3953d, InterfaceC3991p1 {

    /* JADX INFO: renamed from: a */
    public final int f20059a;

    /* JADX INFO: renamed from: b */
    public final C4008v f20060b;

    public C4018z(int i10, C4008v c4008v) {
        this.f20059a = i10;
        this.f20060b = c4008v;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.InterfaceC3991p1
    /* JADX INFO: renamed from: a */
    public final AbstractC3996r mo17311a() throws IOException {
        return new C4016y(this.f20059a, this.f20060b.m17361b());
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
