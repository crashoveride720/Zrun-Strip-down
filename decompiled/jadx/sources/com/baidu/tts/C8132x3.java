package com.baidu.tts;

/* JADX INFO: renamed from: com.baidu.tts.x3 */
/* JADX INFO: loaded from: classes3.dex */
public class C8132x3 {

    /* JADX INFO: renamed from: c */
    public static final String f39430c = "x3";

    /* JADX INFO: renamed from: a */
    public InterfaceC8144z3 f39431a;

    /* JADX INFO: renamed from: b */
    public a f39432b;

    /* JADX INFO: renamed from: com.baidu.tts.x3$a */
    public class a {

        /* JADX INFO: renamed from: a */
        public volatile boolean f39433a = false;

        public a() {
        }
    }

    public C8132x3(InterfaceC8144z3 interfaceC8144z3) {
        this.f39432b = null;
        this.f39431a = interfaceC8144z3;
        this.f39432b = new a();
    }

    /* JADX INFO: renamed from: a */
    public byte[] m43047a(int i10, int i11, byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        int i12 = length + 4;
        byte[] bArr2 = new byte[length + 8];
        bArr2[0] = (byte) (i12 & 255);
        bArr2[1] = (byte) ((i12 >> 8) & 255);
        bArr2[2] = (byte) ((i12 >> 16) & 255);
        bArr2[3] = (byte) ((i12 >> 24) & 255);
        bArr2[4] = 1;
        bArr2[5] = (byte) i11;
        bArr2[6] = 0;
        bArr2[7] = (byte) i10;
        System.arraycopy(bArr, 0, bArr2, 8, bArr.length);
        return bArr2;
    }
}
