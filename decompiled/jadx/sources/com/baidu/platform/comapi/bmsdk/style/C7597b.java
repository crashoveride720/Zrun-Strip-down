package com.baidu.platform.comapi.bmsdk.style;

import com.p259uc.crashsdk.p260a.C11738i;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.baidu.platform.comapi.bmsdk.style.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7597b {

    /* JADX INFO: renamed from: a */
    public int[] f36663a = new int[4];

    /* JADX INFO: renamed from: b */
    public int[] f36664b;

    /* JADX INFO: renamed from: c */
    public int[] f36665c;

    /* JADX INFO: renamed from: d */
    public int[] f36666d;

    /* JADX INFO: renamed from: a */
    public static C7597b m40572a(byte[] bArr) {
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder());
        if (byteBufferOrder.get() == 0) {
            return null;
        }
        C7597b c7597b = new C7597b();
        c7597b.f36664b = new int[byteBufferOrder.get()];
        c7597b.f36665c = new int[byteBufferOrder.get()];
        c7597b.f36666d = new int[byteBufferOrder.get()];
        m40573a(c7597b.f36664b.length);
        m40573a(c7597b.f36665c.length);
        byteBufferOrder.getInt();
        byteBufferOrder.getInt();
        c7597b.f36663a[0] = byteBufferOrder.getInt();
        c7597b.f36663a[1] = byteBufferOrder.getInt();
        c7597b.f36663a[2] = byteBufferOrder.getInt();
        c7597b.f36663a[3] = byteBufferOrder.getInt();
        byteBufferOrder.getInt();
        m40574a(c7597b.f36664b, byteBufferOrder);
        m40574a(c7597b.f36665c, byteBufferOrder);
        m40574a(c7597b.f36666d, byteBufferOrder);
        return c7597b;
    }

    /* JADX INFO: renamed from: a */
    private static void m40573a(int i10) {
        if (i10 == 0 || (i10 & 1) != 0) {
            C11738i.m64094a("invalid nine-patch: ", i10);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m40574a(int[] iArr, ByteBuffer byteBuffer) {
        int length = iArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = byteBuffer.getInt();
        }
    }
}
