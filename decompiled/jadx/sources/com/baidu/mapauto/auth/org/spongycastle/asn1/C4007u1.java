package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.u1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4007u1 {

    /* JADX INFO: renamed from: a */
    public static final long f20045a = Runtime.getRuntime().maxMemory();

    /* JADX INFO: renamed from: a */
    public static int m17357a(InputStream inputStream) {
        if (inputStream instanceof AbstractC4004t1) {
            return ((AbstractC4004t1) inputStream).mo17339a();
        }
        if (inputStream instanceof C3968i) {
            return ((C3968i) inputStream).f19991a;
        }
        if (inputStream instanceof ByteArrayInputStream) {
            return ((ByteArrayInputStream) inputStream).available();
        }
        if (inputStream instanceof FileInputStream) {
            try {
                FileChannel channel = ((FileInputStream) inputStream).getChannel();
                long size = channel != null ? channel.size() : 2147483647L;
                if (size < 2147483647L) {
                    return (int) size;
                }
            } catch (IOException unused) {
            }
        }
        long j10 = f20045a;
        if (j10 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) j10;
    }

    /* JADX INFO: renamed from: b */
    public static int m17358b(int i10) throws IOException {
        if (i10 < 31) {
            return 1;
        }
        if (i10 < 128) {
            return 2;
        }
        byte[] bArr = new byte[5];
        int i11 = 4;
        do {
            i10 >>= 7;
            i11--;
            bArr[i11] = (byte) ((i10 & 127) | 128);
        } while (i10 > 127);
        return 6 - i11;
    }

    /* JADX INFO: renamed from: a */
    public static int m17356a(int i10) {
        int i11 = 1;
        if (i10 > 127) {
            int i12 = 1;
            while (true) {
                i10 >>>= 8;
                if (i10 == 0) {
                    break;
                }
                i12++;
            }
            for (int i13 = (i12 - 1) * 8; i13 >= 0; i13 -= 8) {
                i11++;
            }
        }
        return i11;
    }
}
