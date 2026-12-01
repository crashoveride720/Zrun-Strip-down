package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.lj */
/* JADX INFO: loaded from: classes4.dex */
public final class C9193lj {
    /* JADX INFO: renamed from: a */
    public static Pair m52304a(RandomAccessFile randomAccessFile) throws IOException {
        if (randomAccessFile.length() < 22) {
            return null;
        }
        Pair pairM52308e = m52308e(randomAccessFile, 0);
        return pairM52308e != null ? pairM52308e : m52308e(randomAccessFile, 65535);
    }

    /* JADX INFO: renamed from: b */
    public static long m52305b(ByteBuffer byteBuffer) {
        m52309f(byteBuffer);
        return m52310g(byteBuffer, byteBuffer.position() + 16);
    }

    /* JADX INFO: renamed from: c */
    public static void m52306c(ByteBuffer byteBuffer, long j10) {
        m52309f(byteBuffer);
        int iPosition = byteBuffer.position() + 16;
        if (j10 >= 0 && j10 <= 4294967295L) {
            byteBuffer.putInt(byteBuffer.position() + iPosition, (int) j10);
            return;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 27);
        sb2.append("uint32 value of out range: ");
        sb2.append(j10);
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: renamed from: d */
    public static long m52307d(ByteBuffer byteBuffer) {
        m52309f(byteBuffer);
        return m52310g(byteBuffer, byteBuffer.position() + 12);
    }

    /* JADX INFO: renamed from: e */
    public static Pair m52308e(RandomAccessFile randomAccessFile, int i10) throws IOException {
        int i11;
        long length = randomAccessFile.length();
        if (length < 22) {
            return null;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(((int) Math.min(i10, (-22) + length)) + 22);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        long jCapacity = length - ((long) byteBufferAllocate.capacity());
        randomAccessFile.seek(jCapacity);
        randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
        m52309f(byteBufferAllocate);
        int iCapacity = byteBufferAllocate.capacity();
        if (iCapacity >= 22) {
            int i12 = iCapacity - 22;
            int iMin = Math.min(i12, 65535);
            int i13 = 0;
            while (true) {
                if (i13 >= iMin) {
                    i11 = -1;
                    break;
                }
                i11 = i12 - i13;
                if (byteBufferAllocate.getInt(i11) == 101010256 && ((char) byteBufferAllocate.getShort(i11 + 20)) == i13) {
                    break;
                }
                i13++;
            }
        } else {
            i11 = -1;
            break;
        }
        if (i11 == -1) {
            return null;
        }
        byteBufferAllocate.position(i11);
        ByteBuffer byteBufferSlice = byteBufferAllocate.slice();
        byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
        return Pair.create(byteBufferSlice, Long.valueOf(jCapacity + ((long) i11)));
    }

    /* JADX INFO: renamed from: f */
    public static void m52309f(ByteBuffer byteBuffer) {
        if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
            return;
        }
        C16412h0.m82600a("ByteBuffer byte order must be little endian");
    }

    /* JADX INFO: renamed from: g */
    public static long m52310g(ByteBuffer byteBuffer, int i10) {
        return ((long) byteBuffer.getInt(i10)) & 4294967295L;
    }
}
