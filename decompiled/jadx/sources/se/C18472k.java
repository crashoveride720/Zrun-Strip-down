package se;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: renamed from: se.k */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class C18472k {
    /* JADX INFO: renamed from: a */
    public static void m89649a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public static long m89650b(InputStream inputStream, OutputStream outputStream) throws IOException {
        return m89651c(inputStream, outputStream, false, 1024);
    }

    @Deprecated
    /* JADX INFO: renamed from: c */
    public static long m89651c(InputStream inputStream, OutputStream outputStream, boolean z10, int i10) throws IOException {
        byte[] bArr = new byte[i10];
        long j10 = 0;
        while (true) {
            try {
                int i11 = inputStream.read(bArr, 0, i10);
                if (i11 == -1) {
                    break;
                }
                j10 += (long) i11;
                outputStream.write(bArr, 0, i11);
            } catch (Throwable th2) {
                if (z10) {
                    m89649a(inputStream);
                    m89649a(outputStream);
                }
                throw th2;
            }
        }
        if (z10) {
            m89649a(inputStream);
            m89649a(outputStream);
        }
        return j10;
    }

    @Deprecated
    /* JADX INFO: renamed from: d */
    public static byte[] m89652d(InputStream inputStream, boolean z10) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        m89651c(inputStream, byteArrayOutputStream, z10, 1024);
        return byteArrayOutputStream.toByteArray();
    }
}
