package com.google.android.gms.internal.ads;

import com.baidu.p055ar.C3050d0;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class n45 {

    /* JADX INFO: renamed from: a */
    public final byte[] f53120a;

    /* JADX INFO: renamed from: b */
    public final byte[] f53121b;

    public n45(byte[] bArr, byte[] bArr2) {
        this.f53120a = bArr;
        this.f53121b = bArr2;
    }

    /* JADX INFO: renamed from: c */
    public static n45 m53266c() throws GeneralSecurityException {
        byte[] bArrM58786a = zr4.m58786a(32);
        if (bArrM58786a.length == 32) {
            return new n45(kp4.m51874a(kp4.m51875b(bArrM58786a)), bArrM58786a);
        }
        C3050d0.m13405a("Given secret seed length is not %s", new Object[]{32});
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m53267a() {
        return Arrays.copyOf(this.f53120a, 32);
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m53268b() {
        byte[] bArr = this.f53121b;
        return Arrays.copyOf(bArr, bArr.length);
    }
}
