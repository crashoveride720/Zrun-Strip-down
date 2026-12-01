package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.e0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3957e0 implements InterfaceC4002t {

    /* JADX INFO: renamed from: a */
    public final C4008v f19981a;

    public C3957e0(C4008v c4008v) {
        this.f19981a = c4008v;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.InterfaceC3991p1
    /* JADX INFO: renamed from: a */
    public final AbstractC3996r mo17311a() throws IOException {
        return new C3954d0(this.f19981a.m17361b());
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.InterfaceC3953d
    /* JADX INFO: renamed from: c */
    public final AbstractC3996r mo17312c() {
        try {
            return mo17311a();
        } catch (IOException e10) {
            C18248r0.m88772a(e10.getMessage());
            return null;
        }
    }
}
