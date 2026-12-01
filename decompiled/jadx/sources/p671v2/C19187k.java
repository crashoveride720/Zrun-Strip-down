package p671v2;

import java.io.IOException;
import java.io.InputStream;
import p631t2.C18598a;

/* JADX INFO: renamed from: v2.k */
/* JADX INFO: loaded from: classes.dex */
public final class C19187k extends InputStream {

    /* JADX INFO: renamed from: a */
    public final InterfaceC19182f f97016a;

    /* JADX INFO: renamed from: b */
    public final C19189m f97017b;

    /* JADX INFO: renamed from: f */
    public long f97021f;

    /* JADX INFO: renamed from: d */
    public boolean f97019d = false;

    /* JADX INFO: renamed from: e */
    public boolean f97020e = false;

    /* JADX INFO: renamed from: c */
    public final byte[] f97018c = new byte[1];

    public C19187k(InterfaceC19182f interfaceC19182f, C19189m c19189m) {
        this.f97016a = interfaceC19182f;
        this.f97017b = c19189m;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f97020e) {
            return;
        }
        this.f97016a.close();
        this.f97020e = true;
    }

    /* JADX INFO: renamed from: g */
    public final void m92684g() throws IOException {
        if (this.f97019d) {
            return;
        }
        this.f97016a.mo72531l(this.f97017b);
        this.f97019d = true;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        C18598a.m90018g(!this.f97020e);
        m92684g();
        int i12 = this.f97016a.read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        this.f97021f += (long) i12;
        return i12;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.f97018c) == -1) {
            return -1;
        }
        return this.f97018c[0] & 255;
    }
}
