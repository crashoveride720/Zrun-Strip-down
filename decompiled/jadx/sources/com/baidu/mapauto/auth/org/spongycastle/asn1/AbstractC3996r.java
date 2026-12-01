package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.p055ar.C2923a0;
import java.io.IOException;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.r */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3996r extends AbstractC3977l {
    /* JADX INFO: renamed from: a */
    public static AbstractC3996r m17349a(byte[] bArr) throws IOException {
        C3968i c3968i = new C3968i(bArr);
        try {
            AbstractC3996r abstractC3996rM17325a = c3968i.m17325a();
            if (c3968i.available() == 0) {
                return abstractC3996rM17325a;
            }
            throw new IOException("Extra data detected in stream");
        } catch (ClassCastException unused) {
            C2923a0.m12816a("cannot recognise object in stream");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo17307a(C3989p c3989p) throws IOException;

    /* JADX INFO: renamed from: a */
    public abstract boolean mo17308a(AbstractC3996r abstractC3996r);

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3977l, com.baidu.mapauto.auth.org.spongycastle.asn1.InterfaceC3953d
    /* JADX INFO: renamed from: c */
    public final AbstractC3996r mo17312c() {
        return this;
    }

    /* JADX INFO: renamed from: e */
    public abstract int mo17309e() throws IOException;

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3977l
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InterfaceC3953d) && mo17308a(((InterfaceC3953d) obj).mo17312c());
    }

    /* JADX INFO: renamed from: f */
    public abstract boolean mo17310f();

    /* JADX INFO: renamed from: g */
    public AbstractC3996r mo17313g() {
        return this;
    }

    /* JADX INFO: renamed from: h */
    public AbstractC3996r mo17314h() {
        return this;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3977l
    public abstract int hashCode();
}
