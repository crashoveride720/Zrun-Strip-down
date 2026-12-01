package com.baidu.p055ar;

import com.baidu.p057b.C3582i;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import p490n6.C16412h0;
import p614rp.C18221f;

/* JADX INFO: renamed from: com.baidu.ar.gn */
/* JADX INFO: loaded from: classes.dex */
public class C3162gn implements Closeable {
    private byte[] buf;
    private int end;

    /* JADX INFO: renamed from: in */
    private final InputStream f15034in;
    private int pos;

    /* JADX INFO: renamed from: rS */
    private final Charset f15035rS;

    public C3162gn(InputStream inputStream, int i10, Charset charset) {
        if (inputStream == null) {
            C3582i.m15514a("in == null");
            throw null;
        }
        if (charset == null) {
            C3582i.m15514a("charset == null");
            throw null;
        }
        if (i10 < 0) {
            C16412h0.m82600a("capacity <= 0");
            throw null;
        }
        if (!charset.equals(C3154gf.US_ASCII) && !charset.equals(C3154gf.UTF_8) && !charset.equals(C3154gf.ISO_8859_1)) {
            C16412h0.m82600a("Unsupported encoding");
            throw null;
        }
        this.f15034in = inputStream;
        this.f15035rS = charset;
        this.buf = new byte[i10];
    }

    /* JADX INFO: renamed from: eO */
    private void m13886eO() throws IOException {
        InputStream inputStream = this.f15034in;
        byte[] bArr = this.buf;
        int i10 = inputStream.read(bArr, 0, bArr.length);
        if (i10 == -1) {
            C18221f.m88573a();
        } else {
            this.pos = 0;
            this.end = i10;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f15034in) {
            try {
                if (this.buf != null) {
                    this.buf = null;
                    this.f15034in.close();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: eN */
    public boolean m13887eN() {
        return this.end == -1;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    public String readLine() {
        int i10;
        byte[] bArr;
        int i11;
        synchronized (this.f15034in) {
            try {
                if (this.buf == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.pos >= this.end) {
                    m13886eO();
                }
                for (int i12 = this.pos; i12 != this.end; i12++) {
                    byte[] bArr2 = this.buf;
                    if (bArr2[i12] == 10) {
                        int i13 = this.pos;
                        if (i12 != i13) {
                            i11 = i12 - 1;
                            if (bArr2[i11] != 13) {
                                i11 = i12;
                            }
                        } else {
                            i11 = i12;
                        }
                        String str = new String(bArr2, i13, i11 - i13, this.f15035rS);
                        this.pos = i12 + 1;
                        return str;
                    }
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((this.end - this.pos) + 80) { // from class: com.baidu.ar.gn.1
                    @Override // java.io.ByteArrayOutputStream
                    public String toString() {
                        int i14 = ((ByteArrayOutputStream) this).count;
                        if (i14 > 0) {
                            int i15 = i14 - 1;
                            if (((ByteArrayOutputStream) this).buf[i15] == 13) {
                                i14 = i15;
                            }
                        }
                        return new String(((ByteArrayOutputStream) this).buf, 0, i14, C3162gn.this.f15035rS);
                    }
                };
                loop1: while (true) {
                    byte[] bArr3 = this.buf;
                    int i14 = this.pos;
                    byteArrayOutputStream.write(bArr3, i14, this.end - i14);
                    this.end = -1;
                    m13886eO();
                    i10 = this.pos;
                    while (i10 != this.end) {
                        bArr = this.buf;
                        if (bArr[i10] == 10) {
                            break loop1;
                        }
                        i10++;
                    }
                }
                int i15 = this.pos;
                if (i10 != i15) {
                    byteArrayOutputStream.write(bArr, i15, i10 - i15);
                }
                this.pos = i10 + 1;
                return byteArrayOutputStream.toString();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C3162gn(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }
}
