package com.baidu.p057b.p065d;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;

/* JADX INFO: renamed from: com.baidu.b.d.c */
/* JADX INFO: loaded from: classes.dex */
public final class C3572c {
    /* JADX INFO: renamed from: a */
    public static byte[] m15455a(byte[] bArr) {
        try {
            return MessageDigest.getInstance(McElieceCCA2KeyGenParameterSpec.SHA1).digest(bArr);
        } catch (NoSuchAlgorithmException e10) {
            C3573d.m15456a(e10);
            return null;
        }
    }
}
