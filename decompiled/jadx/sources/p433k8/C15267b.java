package p433k8;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import p490n6.C16412h0;
import p614rp.C18221f;
import p614rp.C18227h;

/* JADX INFO: renamed from: k8.b */
/* JADX INFO: loaded from: classes3.dex */
public class C15267b implements Closeable {

    /* JADX INFO: renamed from: a */
    public final InputStream f82570a;

    /* JADX INFO: renamed from: b */
    public final Charset f82571b;

    /* JADX INFO: renamed from: c */
    public byte[] f82572c;

    /* JADX INFO: renamed from: d */
    public int f82573d;

    /* JADX INFO: renamed from: e */
    public int f82574e;

    /* JADX INFO: renamed from: k8.b$a */
    public class a extends ByteArrayOutputStream {
        public a(int i10) {
            super(i10);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i10 = ((ByteArrayOutputStream) this).count;
            if (i10 > 0 && ((ByteArrayOutputStream) this).buf[i10 - 1] == 13) {
                i10--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i10, C15267b.this.f82571b.name());
            } catch (UnsupportedEncodingException e10) {
                C18227h.m88594a(e10);
                return null;
            }
        }
    }

    public C15267b(InputStream inputStream, int i10, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i10 < 0) {
            C16412h0.m82600a("capacity <= 0");
            throw null;
        }
        if (!charset.equals(C15268c.f82576a)) {
            C16412h0.m82600a("Unsupported encoding");
            throw null;
        }
        this.f82570a = inputStream;
        this.f82571b = charset;
        this.f82572c = new byte[i10];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.f82570a) {
            try {
                if (this.f82572c != null) {
                    this.f82572c = null;
                    this.f82570a.close();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m78989g() throws IOException {
        InputStream inputStream = this.f82570a;
        byte[] bArr = this.f82572c;
        int i10 = inputStream.read(bArr, 0, bArr.length);
        if (i10 == -1) {
            C18221f.m88573a();
        } else {
            this.f82573d = 0;
            this.f82574e = i10;
        }
    }

    /* JADX INFO: renamed from: j */
    public boolean m78990j() {
        return this.f82574e == -1;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    /* JADX INFO: renamed from: k */
    public String m78991k() throws IOException {
        int i10;
        byte[] bArr;
        int i11;
        synchronized (this.f82570a) {
            try {
                if (this.f82572c == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f82573d >= this.f82574e) {
                    m78989g();
                }
                for (int i12 = this.f82573d; i12 != this.f82574e; i12++) {
                    byte[] bArr2 = this.f82572c;
                    if (bArr2[i12] == 10) {
                        int i13 = this.f82573d;
                        if (i12 != i13) {
                            i11 = i12 - 1;
                            if (bArr2[i11] != 13) {
                                i11 = i12;
                            }
                        } else {
                            i11 = i12;
                        }
                        String str = new String(bArr2, i13, i11 - i13, this.f82571b.name());
                        this.f82573d = i12 + 1;
                        return str;
                    }
                }
                a aVar = new a((this.f82574e - this.f82573d) + 80);
                loop1: while (true) {
                    byte[] bArr3 = this.f82572c;
                    int i14 = this.f82573d;
                    aVar.write(bArr3, i14, this.f82574e - i14);
                    this.f82574e = -1;
                    m78989g();
                    i10 = this.f82573d;
                    while (i10 != this.f82574e) {
                        bArr = this.f82572c;
                        if (bArr[i10] == 10) {
                            break loop1;
                        }
                        i10++;
                    }
                }
                int i15 = this.f82573d;
                if (i10 != i15) {
                    aVar.write(bArr, i15, i10 - i15);
                }
                this.f82573d = i10 + 1;
                return aVar.toString();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C15267b(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }
}
