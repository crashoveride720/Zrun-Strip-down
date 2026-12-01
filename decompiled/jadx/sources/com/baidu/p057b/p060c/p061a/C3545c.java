package com.baidu.p057b.p060c.p061a;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.b.c.a.c */
/* JADX INFO: loaded from: classes.dex */
public class C3545c {

    /* JADX INFO: renamed from: a */
    public static final SecureRandom f16374a = new SecureRandom();

    /* JADX INFO: renamed from: b */
    private C3547e f16375b;

    public C3545c() {
        this.f16375b = null;
        this.f16375b = new C3547e(new C3544b(), 16);
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m15378a(byte[] bArr) throws BadPaddingException, IllegalBlockSizeException {
        if (bArr != null) {
            return this.f16375b.m15389a(bArr, 0, bArr.length);
        }
        C16412h0.m82600a("Null input buffer");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m15377a(int i10, byte[] bArr, byte[] bArr2) throws InvalidKeyException, InvalidAlgorithmParameterException {
        this.f16375b.m15388a(i10, bArr, bArr2, f16374a);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m15376a(byte[] bArr, byte[] bArr2, byte[] bArr3) throws Exception {
        C3545c c3545c = new C3545c();
        c3545c.m15377a(2, bArr, bArr2);
        return c3545c.m15378a(bArr3);
    }
}
