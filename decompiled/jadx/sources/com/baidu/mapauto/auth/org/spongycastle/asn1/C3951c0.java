package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.C3930a;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3951c0 implements InterfaceC3986o {

    /* JADX INFO: renamed from: a */
    public final C4008v f19977a;

    public C3951c0(C4008v c4008v) {
        this.f19977a = c4008v;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.InterfaceC3991p1
    /* JADX INFO: renamed from: a */
    public final AbstractC3996r mo17311a() throws IOException {
        InputStream inputStreamMo17318b = mo17318b();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int i10 = inputStreamMo17318b.read(bArr, 0, 4096);
            if (i10 < 0) {
                return new C3948b0(byteArrayOutputStream.toByteArray());
            }
            byteArrayOutputStream.write(bArr, 0, i10);
        }
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.InterfaceC3986o
    /* JADX INFO: renamed from: b */
    public final InputStream mo17318b() {
        return new C3972j0(this.f19977a);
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
