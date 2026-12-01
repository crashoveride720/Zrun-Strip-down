package com.baidu.p057b.p060c.p062b;

import com.baidu.p055ar.C3050d0;
import com.baidu.p057b.p060c.p063c.C3560b;
import com.qix.library.command.CommandCode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.security.GeneralSecurityException;
import java.util.Random;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.b.c.b.b */
/* JADX INFO: loaded from: classes.dex */
public class C3556b {

    /* JADX INFO: renamed from: a */
    private static final int[] f16394a = m15405a(new byte[]{101, 120, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_RET_BIND, 110, 100, CommandCode.COMMAND_SET_REAL_SYNCH, CommandCode.COMMAND_REQ_TEMP_TEST, 50, CommandCode.COMMAND_REQ_SPORT_DATA, CommandCode.COMMAND_REQ_UNBIND, 121, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, 101, CommandCode.COMMAND_SET_REAL_SYNCH, 107});

    /* JADX INFO: renamed from: b */
    private final int f16395b;

    public C3556b(int i10) {
        this.f16395b = i10;
    }

    /* JADX INFO: renamed from: a */
    public static void m15403a(int[] iArr, int i10, int i11, int i12, int i13) {
        int i14 = iArr[i10] + iArr[i11];
        iArr[i10] = i14;
        int iM15400a = m15400a(i14 ^ iArr[i13], 16);
        iArr[i13] = iM15400a;
        int i15 = iArr[i12] + iM15400a;
        iArr[i12] = i15;
        int iM15400a2 = m15400a(iArr[i11] ^ i15, 12);
        iArr[i11] = iM15400a2;
        int i16 = iArr[i10] + iM15400a2;
        iArr[i10] = i16;
        int iM15400a3 = m15400a(iArr[i13] ^ i16, 8);
        iArr[i13] = iM15400a3;
        int i17 = iArr[i12] + iM15400a3;
        iArr[i12] = i17;
        iArr[i11] = m15400a(iArr[i11] ^ i17, 7);
    }

    /* JADX INFO: renamed from: b */
    public byte[] m15412b(byte[] bArr) throws GeneralSecurityException {
        return m15410a(bArr, (byte[]) null);
    }

    /* JADX INFO: renamed from: c */
    public byte[] m15413c(byte[] bArr) throws GeneralSecurityException {
        return m15409a(ByteBuffer.wrap(bArr));
    }

    /* JADX INFO: renamed from: a */
    private static int m15400a(int i10, int i11) {
        return (i10 >>> (-i11)) | (i10 << i11);
    }

    /* JADX INFO: renamed from: a */
    public ByteBuffer m15407a(byte[] bArr, byte[] bArr2, int i10) {
        int[] iArrM15411a = m15411a(m15405a(bArr), m15405a(bArr2), i10);
        int[] iArr = (int[]) iArrM15411a.clone();
        m15402a(iArr);
        for (int i11 = 0; i11 < iArrM15411a.length; i11++) {
            iArrM15411a[i11] = iArrM15411a[i11] + iArr[i11];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrM15411a, 0, 16);
        return byteBufferOrder;
    }

    /* JADX INFO: renamed from: a */
    public void m15408a(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (byteBuffer.remaining() - m15406a() < bArr.length) {
            C16412h0.m82600a("data output is too small");
            return;
        }
        if (bArr2 == null) {
            bArr2 = new byte[m15406a()];
            new Random().nextBytes(bArr2);
        }
        byteBuffer.put(bArr2);
        m15401a(bArr2, C3560b.m15417a(), byteBuffer, ByteBuffer.wrap(bArr));
    }

    /* JADX INFO: renamed from: a */
    private void m15401a(byte[] bArr, byte[] bArr2, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) throws GeneralSecurityException {
        int iRemaining = byteBuffer2.remaining();
        int i10 = iRemaining / 64;
        int i11 = i10 + 1;
        for (int i12 = 0; i12 < i11; i12++) {
            ByteBuffer byteBufferM15407a = m15407a(bArr, bArr2, this.f16395b + i12);
            int i13 = 64;
            if (i12 == i10) {
                i13 = iRemaining % 64;
            }
            C3555a.m15399a(byteBuffer, byteBuffer2, byteBufferM15407a, i13);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m15402a(int[] iArr) {
        for (int i10 = 0; i10 < 10; i10++) {
            m15403a(iArr, 0, 4, 8, 12);
            m15403a(iArr, 1, 5, 9, 13);
            m15403a(iArr, 2, 6, 10, 14);
            m15403a(iArr, 3, 7, 11, 15);
            m15403a(iArr, 0, 5, 10, 15);
            m15403a(iArr, 1, 6, 11, 12);
            m15403a(iArr, 2, 7, 8, 13);
            m15403a(iArr, 3, 4, 9, 14);
        }
    }

    /* JADX INFO: renamed from: a */
    public int m15406a() {
        return 12;
    }

    /* JADX INFO: renamed from: a */
    public static void m15404a(int[] iArr, int[] iArr2) {
        int[] iArr3 = f16394a;
        System.arraycopy(iArr3, 0, iArr, 0, iArr3.length);
        System.arraycopy(iArr2, 0, iArr, iArr3.length, 8);
    }

    /* JADX INFO: renamed from: a */
    public byte[] m15409a(ByteBuffer byteBuffer) throws GeneralSecurityException {
        if (byteBuffer.remaining() < m15406a()) {
            C3558d.m15416a("data too short");
            return null;
        }
        byte[] bArr = new byte[m15406a()];
        byteBuffer.get(bArr);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        m15401a(bArr, C3560b.m15418b(), byteBufferAllocate, byteBuffer);
        return byteBufferAllocate.array();
    }

    /* JADX INFO: renamed from: a */
    public byte[] m15410a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > Integer.MAX_VALUE - m15406a()) {
            C3558d.m15416a("data too long");
            return null;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(m15406a() + bArr.length);
        m15408a(byteBufferAllocate, bArr, bArr2);
        return byteBufferAllocate.array();
    }

    /* JADX INFO: renamed from: a */
    public static int[] m15405a(byte[] bArr) {
        IntBuffer intBufferAsIntBuffer = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] iArr = new int[intBufferAsIntBuffer.remaining()];
        intBufferAsIntBuffer.get(iArr);
        return iArr;
    }

    /* JADX INFO: renamed from: a */
    public int[] m15411a(int[] iArr, int[] iArr2, int i10) {
        if (iArr.length != m15406a() / 4) {
            C3050d0.m13405a("need 96-bit param, but got a %d-bit param", new Object[]{Integer.valueOf(iArr.length * 32)});
            return null;
        }
        int[] iArr3 = new int[16];
        m15404a(iArr3, iArr2);
        iArr3[12] = i10;
        System.arraycopy(iArr, 0, iArr3, 13, iArr.length);
        return iArr3;
    }
}
