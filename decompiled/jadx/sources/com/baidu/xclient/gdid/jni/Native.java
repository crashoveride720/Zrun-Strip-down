package com.baidu.xclient.gdid.jni;

import com.baidu.xclient.gdid.p238j.C8175f;

/* JADX INFO: loaded from: classes3.dex */
public class Native {

    /* JADX INFO: renamed from: a */
    public static String f39595a = "";

    static {
        try {
            System.loadLibrary("tiny_magic");
        } catch (Throwable th2) {
            f39595a = C8175f.m43275b(th2).replaceAll("\t", ";").replaceAll("\n", ";");
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m43276a() {
        return f39595a;
    }

    /* JADX INFO: renamed from: ac */
    public native byte[] m43277ac(byte[] bArr, byte[] bArr2);

    public native byte[] acn(byte[] bArr, byte[] bArr2);

    /* JADX INFO: renamed from: dc */
    public native byte[] m43278dc(byte[] bArr, byte[] bArr2);

    public native byte[] dcn(byte[] bArr, byte[] bArr2);

    public native Object jnictl(int i10, Object obj, Object obj2, Object obj3);
}
