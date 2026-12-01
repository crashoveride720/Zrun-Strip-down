package p679vb;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: vb.f0 */
/* JADX INFO: loaded from: classes3.dex */
public class C19295f0 {
    /* JADX INFO: renamed from: a */
    public static List<byte[]> m93231a(byte[] bArr) {
        long jM93235e = m93235e(m93234d(bArr));
        long jM93235e2 = m93235e(3840L);
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(m93232b(jM93235e));
        arrayList.add(m93232b(jM93235e2));
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m93232b(long j10) {
        return ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j10).array();
    }

    /* JADX INFO: renamed from: c */
    public static int m93233c(byte[] bArr) {
        return bArr[9] & 255;
    }

    /* JADX INFO: renamed from: d */
    public static int m93234d(byte[] bArr) {
        return (bArr[10] & 255) | ((bArr[11] & 255) << 8);
    }

    /* JADX INFO: renamed from: e */
    public static long m93235e(long j10) {
        return (j10 * 1000000000) / 48000;
    }
}
