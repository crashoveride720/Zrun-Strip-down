package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.C3930a;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.w0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4011w0 implements InterfaceC3986o {

    /* JADX INFO: renamed from: a */
    public C3988o1 f20052a;

    public C4011w0(C3988o1 c3988o1) {
        this.f20052a = c3988o1;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.InterfaceC3991p1
    /* JADX INFO: renamed from: a */
    public final AbstractC3996r mo17311a() throws IOException {
        return new C4009v0(this.f20052a.m17340c());
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.InterfaceC3986o
    /* JADX INFO: renamed from: b */
    public final InputStream mo17318b() {
        return this.f20052a;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.InterfaceC3953d
    /* JADX INFO: renamed from: c */
    public final AbstractC3996r mo17312c() {
        try {
            return mo17311a();
        } catch (IOException e10) {
            StringBuilder sbM17285a = C3930a.m17285a("IOException converting stream to byte array: ");
            sbM17285a.append(e10.getMessage());
            throw new C3993q(sbM17285a.toString(), e10);
        }
    }
}
