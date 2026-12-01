package p365h9;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: h9.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C14186a {

    /* JADX INFO: renamed from: a */
    public static final AtomicReference<byte[]> f78293a = new AtomicReference<>();

    /* JADX INFO: renamed from: h9.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f78296a;

        /* JADX INFO: renamed from: b */
        public final int f78297b;

        /* JADX INFO: renamed from: c */
        public final byte[] f78298c;

        public b(byte[] bArr, int i10, int i11) {
            this.f78298c = bArr;
            this.f78296a = i10;
            this.f78297b = i11;
        }
    }

    /* JADX INFO: renamed from: a */
    public static ByteBuffer m74620a(File file) throws Throwable {
        Throwable th2;
        RandomAccessFile randomAccessFile;
        FileChannel fileChannel = null;
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new IOException("File too large to map into memory");
            }
            if (length == 0) {
                throw new IOException("File unsuitable for memory mapping");
            }
            randomAccessFile = new RandomAccessFile(file, "r");
            try {
                FileChannel channel = randomAccessFile.getChannel();
                try {
                    MappedByteBuffer mappedByteBufferLoad = channel.map(FileChannel.MapMode.READ_ONLY, 0L, length).load();
                    try {
                        channel.close();
                    } catch (IOException unused) {
                    }
                    try {
                        randomAccessFile.close();
                    } catch (IOException unused2) {
                    }
                    return mappedByteBufferLoad;
                } catch (Throwable th3) {
                    th2 = th3;
                    fileChannel = channel;
                    if (fileChannel != null) {
                        try {
                            fileChannel.close();
                        } catch (IOException unused3) {
                        }
                    }
                    if (randomAccessFile == null) {
                        throw th2;
                    }
                    try {
                        randomAccessFile.close();
                        throw th2;
                    } catch (IOException unused4) {
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                th2 = th4;
            }
        } catch (Throwable th5) {
            th2 = th5;
            randomAccessFile = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static ByteBuffer m74621b(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        byte[] andSet = f78293a.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[16384];
        }
        while (true) {
            int i10 = inputStream.read(andSet);
            if (i10 < 0) {
                f78293a.set(andSet);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                return m74623d(ByteBuffer.allocateDirect(byteArray.length).put(byteArray));
            }
            byteArrayOutputStream.write(andSet, 0, i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static b m74622c(ByteBuffer byteBuffer) {
        if (byteBuffer.isReadOnly() || !byteBuffer.hasArray()) {
            return null;
        }
        return new b(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
    }

    /* JADX INFO: renamed from: d */
    public static ByteBuffer m74623d(ByteBuffer byteBuffer) {
        return (ByteBuffer) byteBuffer.position(0);
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m74624e(ByteBuffer byteBuffer) {
        b bVarM74622c = m74622c(byteBuffer);
        if (bVarM74622c != null && bVarM74622c.f78296a == 0 && bVarM74622c.f78297b == bVarM74622c.f78298c.length) {
            return byteBuffer.array();
        }
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        byte[] bArr = new byte[byteBufferAsReadOnlyBuffer.limit()];
        m74623d(byteBufferAsReadOnlyBuffer);
        byteBufferAsReadOnlyBuffer.get(bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: f */
    public static void m74625f(ByteBuffer byteBuffer, File file) throws Throwable {
        RandomAccessFile randomAccessFile;
        m74623d(byteBuffer);
        FileChannel channel = null;
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                channel = randomAccessFile.getChannel();
                channel.write(byteBuffer);
                channel.force(false);
                channel.close();
                randomAccessFile.close();
                try {
                    channel.close();
                } catch (IOException unused) {
                }
                try {
                    randomAccessFile.close();
                } catch (IOException unused2) {
                }
            } catch (Throwable th2) {
                th = th2;
                if (channel != null) {
                    try {
                        channel.close();
                    } catch (IOException unused3) {
                    }
                }
                if (randomAccessFile == null) {
                    throw th;
                }
                try {
                    randomAccessFile.close();
                    throw th;
                } catch (IOException unused4) {
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile = null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static InputStream m74626g(ByteBuffer byteBuffer) {
        return new a(byteBuffer);
    }

    /* JADX INFO: renamed from: h9.a$a */
    public static class a extends InputStream {

        /* JADX INFO: renamed from: a */
        public final ByteBuffer f78294a;

        /* JADX INFO: renamed from: b */
        public int f78295b = -1;

        public a(ByteBuffer byteBuffer) {
            this.f78294a = byteBuffer;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f78294a.remaining();
        }

        @Override // java.io.InputStream
        public synchronized void mark(int i10) {
            this.f78295b = this.f78294a.position();
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) {
            if (!this.f78294a.hasRemaining()) {
                return -1;
            }
            int iMin = Math.min(i11, available());
            this.f78294a.get(bArr, i10, iMin);
            return iMin;
        }

        @Override // java.io.InputStream
        public synchronized void reset() throws IOException {
            int i10 = this.f78295b;
            if (i10 == -1) {
                throw new IOException("Cannot reset to unset mark position");
            }
            this.f78294a.position(i10);
        }

        @Override // java.io.InputStream
        public long skip(long j10) {
            if (!this.f78294a.hasRemaining()) {
                return -1L;
            }
            long jMin = Math.min(j10, available());
            ByteBuffer byteBuffer = this.f78294a;
            byteBuffer.position((int) (((long) byteBuffer.position()) + jMin));
            return jMin;
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.f78294a.hasRemaining()) {
                return this.f78294a.get() & 255;
            }
            return -1;
        }
    }
}
