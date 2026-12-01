package p459lg;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;
import mg.C15987c;
import p416jg.C14892o;

/* JADX INFO: renamed from: lg.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C15726a {

    /* JADX INFO: renamed from: a */
    public static final OutputStream f83931a = new a();

    /* JADX INFO: renamed from: a */
    public static byte[] m80778a(Queue<byte[]> queue, int i10) {
        if (queue.isEmpty()) {
            return new byte[0];
        }
        byte[] bArrRemove = queue.remove();
        if (bArrRemove.length == i10) {
            return bArrRemove;
        }
        int length = i10 - bArrRemove.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArrRemove, i10);
        while (length > 0) {
            byte[] bArrRemove2 = queue.remove();
            int iMin = Math.min(length, bArrRemove2.length);
            System.arraycopy(bArrRemove2, 0, bArrCopyOf, i10 - length, iMin);
            length -= iMin;
        }
        return bArrCopyOf;
    }

    /* JADX INFO: renamed from: b */
    public static long m80779b(InputStream inputStream, OutputStream outputStream) throws IOException {
        C14892o.m77294l(inputStream);
        C14892o.m77294l(outputStream);
        byte[] bArrM80780c = m80780c();
        long j10 = 0;
        while (true) {
            int i10 = inputStream.read(bArrM80780c);
            if (i10 == -1) {
                return j10;
            }
            outputStream.write(bArrM80780c, 0, i10);
            j10 += (long) i10;
        }
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m80780c() {
        return new byte[8192];
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m80781d(InputStream inputStream) throws IOException {
        C14892o.m77294l(inputStream);
        return m80782e(inputStream, new ArrayDeque(20), 0);
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m80782e(InputStream inputStream, Queue<byte[]> queue, int i10) throws IOException {
        int iMin = Math.min(8192, Math.max(128, Integer.highestOneBit(i10) * 2));
        while (i10 < 2147483639) {
            int iMin2 = Math.min(iMin, 2147483639 - i10);
            byte[] bArr = new byte[iMin2];
            queue.add(bArr);
            int i11 = 0;
            while (i11 < iMin2) {
                int i12 = inputStream.read(bArr, i11, iMin2 - i11);
                if (i12 == -1) {
                    return m80778a(queue, i10);
                }
                i11 += i12;
                i10 += i12;
            }
            iMin = C15987c.m81617c(iMin, iMin < 4096 ? 4 : 2);
        }
        if (inputStream.read() == -1) {
            return m80778a(queue, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }

    /* JADX INFO: renamed from: lg.a$a */
    public class a extends OutputStream {
        public String toString() {
            return "ByteStreams.nullOutputStream()";
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) {
            C14892o.m77294l(bArr);
            C14892o.m77298p(i10, i11 + i10, bArr.length);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) {
            C14892o.m77294l(bArr);
        }

        @Override // java.io.OutputStream
        public void write(int i10) {
        }
    }
}
