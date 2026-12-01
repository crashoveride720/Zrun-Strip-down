package p472m3;

import com.qix.library.command.CommandCode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: m3.h0 */
/* JADX INFO: loaded from: classes.dex */
public class C15874h0 {
    /* JADX INFO: renamed from: a */
    public static List<byte[]> m81203a(byte[] bArr) {
        long jM81213k = m81213k(m81208f(bArr));
        long jM81213k2 = m81213k(3840L);
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(m81204b(jM81213k));
        arrayList.add(m81204b(jM81213k2));
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m81204b(long j10) {
        return ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j10).array();
    }

    /* JADX INFO: renamed from: c */
    public static int m81205c(byte[] bArr) {
        return bArr[9] & 255;
    }

    /* JADX INFO: renamed from: d */
    public static long m81206d(byte b10, byte b11) {
        int i10;
        int i11;
        int i12 = b10 & 255;
        int i13 = b10 & 3;
        if (i13 != 0) {
            i10 = 2;
            if (i13 != 1 && i13 != 2) {
                i10 = b11 & 63;
            }
        } else {
            i10 = 1;
        }
        int i14 = i12 >> 3;
        int i15 = i14 & 3;
        if (i14 >= 16) {
            i11 = 2500 << i15;
        } else if (i14 >= 12) {
            i11 = 10000 << (i14 & 1);
        } else {
            i11 = i15 == 3 ? 60000 : 10000 << i15;
        }
        return ((long) i10) * ((long) i11);
    }

    /* JADX INFO: renamed from: e */
    public static long m81207e(byte[] bArr) {
        return m81206d(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0);
    }

    /* JADX INFO: renamed from: f */
    public static int m81208f(byte[] bArr) {
        return (bArr[10] & 255) | ((bArr[11] & 255) << 8);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m81209g(long j10, long j11) {
        return j10 - j11 <= m81213k(3840L) / 1000;
    }

    /* JADX INFO: renamed from: h */
    public static int m81210h(ByteBuffer byteBuffer) {
        int iM81211i = m81211i(byteBuffer);
        int i10 = byteBuffer.get(iM81211i + 26) + CommandCode.COMMAND_SET_BRIGHT_SCREEN + iM81211i;
        return (int) ((m81206d(byteBuffer.get(i10), byteBuffer.limit() - i10 > 1 ? byteBuffer.get(i10 + 1) : (byte) 0) * 48000) / 1000000);
    }

    /* JADX INFO: renamed from: i */
    public static int m81211i(ByteBuffer byteBuffer) {
        if ((byteBuffer.get(5) & 2) == 0) {
            return 0;
        }
        byte b10 = byteBuffer.get(26);
        int i10 = 28;
        int i11 = 28;
        for (int i12 = 0; i12 < b10; i12++) {
            i11 += byteBuffer.get(i12 + 27);
        }
        byte b11 = byteBuffer.get(i11 + 26);
        for (int i13 = 0; i13 < b11; i13++) {
            i10 += byteBuffer.get(i11 + 27 + i13);
        }
        return i11 + i10;
    }

    /* JADX INFO: renamed from: j */
    public static int m81212j(ByteBuffer byteBuffer) {
        return (int) ((m81206d(byteBuffer.get(0), byteBuffer.limit() > 1 ? byteBuffer.get(1) : (byte) 0) * 48000) / 1000000);
    }

    /* JADX INFO: renamed from: k */
    public static long m81213k(long j10) {
        return (j10 * 1000000000) / 48000;
    }
}
