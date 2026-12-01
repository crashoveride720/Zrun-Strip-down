package p438kd;

import java.io.IOException;
import java.io.InputStream;
import p456ld.C15678a;

/* JADX INFO: renamed from: kd.p */
/* JADX INFO: loaded from: classes3.dex */
public final class C15319p extends InputStream {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15317n f82789a;

    /* JADX INFO: renamed from: b */
    public final C15321r f82790b;

    /* JADX INFO: renamed from: f */
    public long f82794f;

    /* JADX INFO: renamed from: d */
    public boolean f82792d = false;

    /* JADX INFO: renamed from: e */
    public boolean f82793e = false;

    /* JADX INFO: renamed from: c */
    public final byte[] f82791c = new byte[1];

    public C15319p(InterfaceC15317n interfaceC15317n, C15321r c15321r) {
        this.f82789a = interfaceC15317n;
        this.f82790b = c15321r;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f82793e) {
            return;
        }
        this.f82789a.close();
        this.f82793e = true;
    }

    /* JADX INFO: renamed from: g */
    public final void m79222g() throws IOException {
        if (this.f82792d) {
            return;
        }
        this.f82789a.mo79138l(this.f82790b);
        this.f82792d = true;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        C15678a.m80394f(!this.f82793e);
        m79222g();
        int i12 = this.f82789a.read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        this.f82794f += (long) i12;
        return i12;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.f82791c) == -1) {
            return -1;
        }
        return this.f82791c[0] & 255;
    }
}
