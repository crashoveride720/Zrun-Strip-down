package il;

import com.baidu.p055ar.C3091e0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.zip.CRC32;
import okhttp3.internal.p524ws.WebSocketProtocol;
import p490n6.C16412h0;

/* JADX INFO: renamed from: il.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14647b {
    /* JADX INFO: renamed from: a */
    public static byte[] m76242a() {
        return m76248g(5, 0);
    }

    /* JADX INFO: renamed from: b */
    public static ByteBuffer m76243b(int i10) {
        return ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
    }

    /* JADX INFO: renamed from: c */
    public static long m76244c(byte[] bArr) {
        CRC32 crc32 = new CRC32();
        crc32.update(bArr, 0, bArr.length);
        return crc32.getValue() & 4294967295L;
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m76245d(int i10, int i11, byte[] bArr, int i12) {
        if (i10 < 0 || i10 > 65535) {
            C3091e0.m13616a("sequence 越界: ", i10);
            return null;
        }
        if (i11 < 0 || i11 > 65535) {
            C3091e0.m13616a("offset 越界: ", i11);
            return null;
        }
        if (i12 <= 0 || i11 + i12 > bArr.length) {
            C3091e0.m13616a("count 非法: ", i12);
            return null;
        }
        ByteBuffer byteBufferM76243b = m76243b(i12 + 12);
        byteBufferM76243b.putInt(1178818387);
        byteBufferM76243b.put((byte) 1);
        byteBufferM76243b.put((byte) 3);
        byteBufferM76243b.putShort((short) i10);
        byteBufferM76243b.putShort((short) i11);
        byteBufferM76243b.putShort((short) i12);
        byteBufferM76243b.put(bArr, i11, i12);
        return byteBufferM76243b.array();
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m76246e(long j10, byte[] bArr, long j11, int i10) {
        if (j10 == 0 || j10 > 4294967295L) {
            C16412h0.m82600a("frameId 必须为非 0 的 32 位无符号数");
            return null;
        }
        if (i10 < 0 || i10 > bArr.length) {
            C3091e0.m13616a("inlineBytes 越界: ", i10);
            return null;
        }
        ByteBuffer byteBufferM76243b = m76243b(i10 + 18);
        byteBufferM76243b.putInt(1178818387);
        byteBufferM76243b.put((byte) 1);
        byteBufferM76243b.put((byte) 2);
        byteBufferM76243b.putInt((int) j10);
        byteBufferM76243b.putInt(bArr.length);
        byteBufferM76243b.putInt((int) j11);
        if (i10 > 0) {
            byteBufferM76243b.put(bArr, 0, i10);
        }
        return byteBufferM76243b.array();
    }

    /* JADX INFO: renamed from: f */
    public static byte[] m76247f(long j10) {
        ByteBuffer byteBufferM76243b = m76243b(10);
        byteBufferM76243b.putInt(1178818387);
        byteBufferM76243b.put((byte) 1);
        byteBufferM76243b.put((byte) 4);
        byteBufferM76243b.putInt((int) j10);
        return byteBufferM76243b.array();
    }

    /* JADX INFO: renamed from: g */
    public static byte[] m76248g(int i10, int i11) {
        ByteBuffer byteBufferM76243b = m76243b(i11 + 6);
        byteBufferM76243b.putInt(1178818387);
        byteBufferM76243b.put((byte) 1);
        byteBufferM76243b.put((byte) i10);
        return byteBufferM76243b.array();
    }

    /* JADX INFO: renamed from: h */
    public static byte[] m76249h() {
        return m76248g(1, 0);
    }

    /* JADX INFO: renamed from: i */
    public static C14646a m76250i(C14662q c14662q) {
        if (c14662q == null || c14662q.f80198a != 129) {
            C16412h0.m82600a("不是 CAPABILITY 状态包");
            return null;
        }
        C14646a c14646a = new C14646a();
        c14646a.f80130a = (int) c14662q.f80201d;
        c14646a.f80131b = c14662q.f80202e;
        int i10 = c14662q.f80203f;
        c14646a.f80132c = i10 & 8191;
        c14646a.f80133d = (32768 & i10) != 0;
        c14646a.f80134e = (i10 & 16384) != 0;
        c14646a.f80135f = (i10 & 8192) != 0;
        long j10 = c14662q.f80204g;
        c14646a.f80136g = (int) (WebSocketProtocol.PAYLOAD_SHORT_MAX & j10);
        c14646a.f80137h = (int) ((j10 >> 16) & 255);
        c14646a.f80138i = (int) ((j10 >> 24) & 255);
        return c14646a;
    }

    /* JADX INFO: renamed from: j */
    public static C14662q m76251j(byte[] bArr) {
        int i10;
        if (bArr == null || bArr.length != 20) {
            return null;
        }
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        if (byteBufferOrder.getInt() != 1178818387 || (byteBufferOrder.get() & 255) != 1 || (i10 = byteBufferOrder.get() & 255) < 129 || i10 > 136) {
            return null;
        }
        C14662q c14662q = new C14662q();
        c14662q.f80198a = i10;
        c14662q.f80199b = byteBufferOrder.get() & 255;
        c14662q.f80200c = byteBufferOrder.get() & 255;
        c14662q.f80201d = ((long) byteBufferOrder.getInt()) & 4294967295L;
        c14662q.f80202e = byteBufferOrder.getShort() & 65535;
        c14662q.f80203f = byteBufferOrder.getShort() & 65535;
        c14662q.f80204g = ((long) byteBufferOrder.getInt()) & 4294967295L;
        return c14662q;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m76252k(byte[] bArr) {
        return bArr != null && bArr.length >= 4 && bArr.length <= 40960 && bArr[0] == -1 && bArr[1] == -40 && bArr[bArr.length + (-2)] == -1 && bArr[bArr.length - 1] == -39;
    }
}
