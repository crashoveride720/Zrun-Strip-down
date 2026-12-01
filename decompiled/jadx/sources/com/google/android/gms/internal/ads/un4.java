package com.google.android.gms.internal.ads;

import com.qix.library.command.CommandCode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.Arrays;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class un4 {

    /* JADX INFO: renamed from: a */
    public static final int[] f58024a = m56655d(new byte[]{101, 120, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_RET_BIND, 110, 100, CommandCode.COMMAND_SET_REAL_SYNCH, CommandCode.COMMAND_REQ_TEMP_TEST, 50, CommandCode.COMMAND_REQ_SPORT_DATA, CommandCode.COMMAND_REQ_UNBIND, 121, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, 101, CommandCode.COMMAND_SET_REAL_SYNCH, 107});

    /* JADX INFO: renamed from: a */
    public static void m56652a(int[] iArr, int[] iArr2) {
        int[] iArr3 = f58024a;
        int length = iArr3.length;
        System.arraycopy(iArr3, 0, iArr, 0, length);
        System.arraycopy(iArr2, 0, iArr, length, 8);
    }

    /* JADX INFO: renamed from: b */
    public static void m56653b(int[] iArr) {
        for (int i10 = 0; i10 < 10; i10++) {
            m56654c(iArr, 0, 4, 8, 12);
            m56654c(iArr, 1, 5, 9, 13);
            m56654c(iArr, 2, 6, 10, 14);
            m56654c(iArr, 3, 7, 11, 15);
            m56654c(iArr, 0, 5, 10, 15);
            m56654c(iArr, 1, 6, 11, 12);
            m56654c(iArr, 2, 7, 8, 13);
            m56654c(iArr, 3, 4, 9, 14);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m56654c(int[] iArr, int i10, int i11, int i12, int i13) {
        int i14 = iArr[i10] + iArr[i11];
        iArr[i10] = i14;
        int i15 = i14 ^ iArr[i13];
        int i16 = (i15 >>> (-16)) | (i15 << 16);
        iArr[i13] = i16;
        int i17 = iArr[i12] + i16;
        iArr[i12] = i17;
        int i18 = iArr[i11] ^ i17;
        int i19 = (i18 >>> (-12)) | (i18 << 12);
        iArr[i11] = i19;
        int i20 = iArr[i10] + i19;
        iArr[i10] = i20;
        int i21 = iArr[i13] ^ i20;
        int i22 = (i21 >>> (-8)) | (i21 << 8);
        iArr[i13] = i22;
        int i23 = iArr[i12] + i22;
        iArr[i12] = i23;
        int i24 = iArr[i11] ^ i23;
        iArr[i11] = (i24 >>> (-7)) | (i24 << 7);
    }

    /* JADX INFO: renamed from: d */
    public static int[] m56655d(byte[] bArr) {
        if ((bArr.length & 3) != 0) {
            C16412h0.m82600a("invalid input length");
            return null;
        }
        IntBuffer intBufferAsIntBuffer = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] iArr = new int[intBufferAsIntBuffer.remaining()];
        intBufferAsIntBuffer.get(iArr);
        return iArr;
    }

    /* JADX INFO: renamed from: e */
    public static int[] m56656e(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        m56652a(iArr3, iArr);
        iArr3[12] = iArr2[0];
        iArr3[13] = iArr2[1];
        iArr3[14] = iArr2[2];
        iArr3[15] = iArr2[3];
        m56653b(iArr3);
        iArr3[4] = iArr3[12];
        iArr3[5] = iArr3[13];
        iArr3[6] = iArr3[14];
        iArr3[7] = iArr3[15];
        return Arrays.copyOf(iArr3, 8);
    }
}
