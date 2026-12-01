package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.o0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3987o0 implements InterfaceC3953d, InterfaceC3991p1 {

    /* JADX INFO: renamed from: a */
    public final C4008v f20016a;

    public C3987o0(C4008v c4008v) {
        this.f20016a = c4008v;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.InterfaceC3991p1
    /* JADX INFO: renamed from: a */
    public final AbstractC3996r mo17311a() throws IOException {
        try {
            return new C3984n0(this.f20016a.m17361b());
        } catch (IllegalArgumentException e10) {
            throw new C3962g(e10.getMessage(), e10);
        }
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.InterfaceC3953d
    /* JADX INFO: renamed from: c */
    public final AbstractC3996r mo17312c() {
        try {
            return mo17311a();
        } catch (IOException e10) {
            throw new C3993q("unable to get DER object", e10);
        } catch (IllegalArgumentException e11) {
            throw new C3993q("unable to get DER object", e11);
        }
    }
}
