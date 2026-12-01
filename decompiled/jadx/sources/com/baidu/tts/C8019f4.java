package com.baidu.tts;

/* JADX INFO: renamed from: com.baidu.tts.f4 */
/* JADX INFO: loaded from: classes3.dex */
public class C8019f4 {

    /* JADX INFO: renamed from: a */
    public static final String f38819a = C8132x3.class.getSimpleName();

    /* JADX INFO: renamed from: com.baidu.tts.f4$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f38820a;

        /* JADX INFO: renamed from: b */
        public byte f38821b;

        /* JADX INFO: renamed from: c */
        public byte[] f38822c;
    }

    /* JADX INFO: renamed from: a */
    public static int m42923a(byte[] bArr, int i10) {
        int i11 = 0;
        for (int i12 = i10; i12 < i10 + 4; i12++) {
            i11 += (bArr[i12] & 255) << (i12 * 8);
        }
        return i11;
    }
}
