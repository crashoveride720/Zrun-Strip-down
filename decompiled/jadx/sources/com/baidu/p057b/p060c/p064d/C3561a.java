package com.baidu.p057b.p060c.p064d;

import java.security.InvalidKeyException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.b.c.d.a */
/* JADX INFO: loaded from: classes.dex */
public class C3561a {

    /* JADX INFO: renamed from: a */
    private C3563c f16404a;

    private C3561a() {
    }

    /* JADX INFO: renamed from: a */
    public static C3561a m15419a() throws NoSuchPaddingException {
        C3561a c3561a = new C3561a();
        C3563c c3563c = new C3563c();
        c3561a.f16404a = c3563c;
        c3563c.m15432a("PKCS1Padding");
        return c3561a;
    }

    /* JADX INFO: renamed from: a */
    public void m15420a(int i10, InterfaceC3564d interfaceC3564d) throws InvalidKeyException {
        this.f16404a.m15431a(i10, interfaceC3564d, C3562b.f16405a);
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m15421a(byte[] bArr) throws BadPaddingException, IllegalBlockSizeException {
        if (bArr != null) {
            return this.f16404a.m15433a(bArr, 0, bArr.length);
        }
        C16412h0.m82600a("Null input buffer");
        return null;
    }
}
