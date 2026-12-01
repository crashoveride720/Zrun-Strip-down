package p298e5;

import com.baidu.p055ar.C2923a0;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.FileLock;
import java.nio.charset.StandardCharsets;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: e5.c */
/* JADX INFO: loaded from: classes.dex */
public class C13273c {
    /* JADX INFO: renamed from: a */
    public static int m71478a(int i10) {
        return ((i10 + 7) & (-8)) / 8;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m71479b(byte[] bArr) throws IOException {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th2) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            deflater.end();
            throw th4;
        }
    }

    /* JADX INFO: renamed from: c */
    public static RuntimeException m71480c(String str) {
        return new IllegalStateException(str);
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m71481d(InputStream inputStream, int i10) throws IOException {
        byte[] bArr = new byte[i10];
        int i11 = 0;
        while (i11 < i10) {
            int i12 = inputStream.read(bArr, i11, i10 - i11);
            if (i12 < 0) {
                throw m71480c("Not enough bytes to read: " + i10);
            }
            i11 += i12;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m71482e(InputStream inputStream, int i10, int i11) throws IOException {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i11];
            byte[] bArr2 = new byte[2048];
            int i12 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i12 < i10) {
                int i13 = inputStream.read(bArr2);
                if (i13 < 0) {
                    throw m71480c("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i10 + " bytes");
                }
                inflater.setInput(bArr2, 0, i13);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i11 - iInflate);
                    i12 += i13;
                } catch (DataFormatException e10) {
                    throw m71480c(e10.getMessage());
                }
            }
            if (i12 == i10) {
                if (!inflater.finished()) {
                    throw m71480c("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw m71480c("Didn't read enough bytes during decompression. expected=" + i10 + " actual=" + i12);
        } catch (Throwable th2) {
            inflater.end();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m71483f(InputStream inputStream, int i10) throws IOException {
        return new String(m71481d(inputStream, i10), StandardCharsets.UTF_8);
    }

    /* JADX INFO: renamed from: g */
    public static long m71484g(InputStream inputStream, int i10) throws IOException {
        byte[] bArrM71481d = m71481d(inputStream, i10);
        long j10 = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            j10 += ((long) (bArrM71481d[i11] & 255)) << (i11 * 8);
        }
        return j10;
    }

    /* JADX INFO: renamed from: h */
    public static int m71485h(InputStream inputStream) throws IOException {
        return (int) m71484g(inputStream, 2);
    }

    /* JADX INFO: renamed from: i */
    public static long m71486i(InputStream inputStream) throws IOException {
        return m71484g(inputStream, 4);
    }

    /* JADX INFO: renamed from: j */
    public static int m71487j(InputStream inputStream) throws IOException {
        return (int) m71484g(inputStream, 1);
    }

    /* JADX INFO: renamed from: k */
    public static int m71488k(String str) {
        return str.getBytes(StandardCharsets.UTF_8).length;
    }

    /* JADX INFO: renamed from: l */
    public static void m71489l(InputStream inputStream, OutputStream outputStream, FileLock fileLock) throws IOException {
        if (fileLock == null || !fileLock.isValid()) {
            C2923a0.m12816a("Unable to acquire a lock on the underlying file channel.");
            return;
        }
        byte[] bArr = new byte[512];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 <= 0) {
                return;
            } else {
                outputStream.write(bArr, 0, i10);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m71490m(OutputStream outputStream, byte[] bArr) throws IOException {
        m71494q(outputStream, bArr.length);
        byte[] bArrM71479b = m71479b(bArr);
        m71494q(outputStream, bArrM71479b.length);
        outputStream.write(bArrM71479b);
    }

    /* JADX INFO: renamed from: n */
    public static void m71491n(OutputStream outputStream, String str) throws IOException {
        outputStream.write(str.getBytes(StandardCharsets.UTF_8));
    }

    /* JADX INFO: renamed from: o */
    public static void m71492o(OutputStream outputStream, long j10, int i10) throws IOException {
        byte[] bArr = new byte[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            bArr[i11] = (byte) ((j10 >> (i11 * 8)) & 255);
        }
        outputStream.write(bArr);
    }

    /* JADX INFO: renamed from: p */
    public static void m71493p(OutputStream outputStream, int i10) throws IOException {
        m71492o(outputStream, i10, 2);
    }

    /* JADX INFO: renamed from: q */
    public static void m71494q(OutputStream outputStream, long j10) throws IOException {
        m71492o(outputStream, j10, 4);
    }

    /* JADX INFO: renamed from: r */
    public static void m71495r(OutputStream outputStream, int i10) throws IOException {
        m71492o(outputStream, i10, 1);
    }
}
