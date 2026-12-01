package com.google.android.gms.internal.ads;

import java.nio.charset.Charset;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class k45 {

    /* JADX INFO: renamed from: a */
    public static final Charset f51153a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public static byte[] m51646a(String str, int i10) {
        byte[] bytes = str.getBytes(f51153a);
        int length = bytes.length;
        j45 j45Var = new j45(2, new byte[(length * 3) / 4]);
        if (!j45Var.m51103a(bytes, 0, length, true)) {
            C16412h0.m82600a("bad base-64");
            return null;
        }
        int i11 = j45Var.f49751b;
        byte[] bArr = j45Var.f49750a;
        if (i11 == bArr.length) {
            return bArr;
        }
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, 0, bArr2, 0, i11);
        return bArr2;
    }
}
