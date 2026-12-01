package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p061a.C3552j;
import com.qix.library.sdk.BTConstants;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ql */
/* JADX INFO: loaded from: classes4.dex */
public final class C9382ql {
    /* JADX INFO: renamed from: a */
    public static long m54728a(ByteBuffer byteBuffer) {
        long j10 = byteBuffer.getInt();
        return j10 < 0 ? j10 + 4294967296L : j10;
    }

    /* JADX INFO: renamed from: b */
    public static int m54729b(ByteBuffer byteBuffer) {
        return (m54730c(byteBuffer.get()) << 8) + m54730c(byteBuffer.get());
    }

    /* JADX INFO: renamed from: c */
    public static int m54730c(byte b10) {
        return b10 < 0 ? b10 + 256 : b10;
    }

    /* JADX INFO: renamed from: d */
    public static long m54731d(ByteBuffer byteBuffer) {
        long jM54728a = m54728a(byteBuffer) << 32;
        if (jM54728a >= 0) {
            return jM54728a + m54728a(byteBuffer);
        }
        C3552j.m15396a("I don't know how to deal with UInt64! long is not sufficient and I don't want to use BigInt");
        return 0L;
    }

    /* JADX INFO: renamed from: e */
    public static double m54732e(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[4];
        byteBuffer.get(bArr);
        return ((double) (((((bArr[0] << BTConstants.NOTIFY_TYPE_MEITUAN) & (-16777216)) | ((bArr[1] << 16) & 16711680)) | (65280 & (bArr[2] << 8))) | (bArr[3] & 255))) / 65536.0d;
    }

    /* JADX INFO: renamed from: f */
    public static double m54733f(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[4];
        byteBuffer.get(bArr);
        return ((double) (((((bArr[0] << BTConstants.NOTIFY_TYPE_MEITUAN) & (-16777216)) | ((bArr[1] << 16) & 16711680)) | (65280 & (bArr[2] << 8))) | (bArr[3] & 255))) / 1.073741824E9d;
    }
}
