package com.google.android.gms.internal.ads;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.il */
/* JADX INFO: loaded from: classes4.dex */
public final class C9084il extends ByteArrayOutputStream {

    /* JADX INFO: renamed from: a */
    public final C9605wk f49960a;

    public C9084il(C9605wk c9605wk, int i10) {
        this.f49960a = c9605wk;
        ((ByteArrayOutputStream) this).buf = c9605wk.m57442a(Math.max(i10, 256));
    }

    /* JADX INFO: renamed from: c */
    public final void m50754c(int i10) {
        int i11 = ((ByteArrayOutputStream) this).count;
        if (i11 + i10 <= ((ByteArrayOutputStream) this).buf.length) {
            return;
        }
        C9605wk c9605wk = this.f49960a;
        int i12 = i11 + i10;
        byte[] bArrM57442a = c9605wk.m57442a(i12 + i12);
        System.arraycopy(((ByteArrayOutputStream) this).buf, 0, bArrM57442a, 0, ((ByteArrayOutputStream) this).count);
        c9605wk.m57443b(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = bArrM57442a;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f49960a.m57443b(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = null;
        super.close();
    }

    public final void finalize() {
        this.f49960a.m57443b(((ByteArrayOutputStream) this).buf);
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(int i10) {
        m50754c(1);
        super.write(i10);
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i10, int i11) {
        m50754c(i11);
        super.write(bArr, i10, i11);
    }
}
