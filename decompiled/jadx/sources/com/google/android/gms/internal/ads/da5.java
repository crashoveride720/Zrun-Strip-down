package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class da5 extends InputStream {

    /* JADX INFO: renamed from: a */
    public Iterator f45793a;

    /* JADX INFO: renamed from: b */
    public ByteBuffer f45794b;

    /* JADX INFO: renamed from: c */
    public int f45795c = 0;

    /* JADX INFO: renamed from: d */
    public int f45796d;

    /* JADX INFO: renamed from: e */
    public int f45797e;

    /* JADX INFO: renamed from: f */
    public boolean f45798f;

    /* JADX INFO: renamed from: g */
    public byte[] f45799g;

    /* JADX INFO: renamed from: h */
    public int f45800h;

    public da5(Iterable iterable) {
        this.f45793a = iterable.iterator();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.f45795c++;
        }
        this.f45796d = -1;
        if (m48139g()) {
            return;
        }
        this.f45794b = x95.f59670b;
        this.f45797e = 0;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m48139g() {
        ByteBuffer byteBuffer;
        do {
            this.f45796d++;
            if (!this.f45793a.hasNext()) {
                return false;
            }
            byteBuffer = (ByteBuffer) this.f45793a.next();
            this.f45794b = byteBuffer;
        } while (!byteBuffer.hasRemaining());
        this.f45797e = this.f45794b.position();
        if (this.f45794b.hasArray()) {
            this.f45798f = true;
            this.f45799g = this.f45794b.array();
            this.f45800h = this.f45794b.arrayOffset();
        } else {
            this.f45798f = false;
            this.f45799g = null;
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final void m48140j(int i10) {
        int i11 = this.f45797e + i10;
        this.f45797e = i11;
        if (i11 == this.f45794b.limit()) {
            m48139g();
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f45796d == this.f45795c) {
            return -1;
        }
        int iLimit = this.f45794b.limit();
        int i12 = this.f45797e;
        int i13 = iLimit - i12;
        if (i11 > i13) {
            i11 = i13;
        }
        if (this.f45798f) {
            System.arraycopy(this.f45799g, i12 + this.f45800h, bArr, i10, i11);
            m48140j(i11);
            return i11;
        }
        int iPosition = this.f45794b.position();
        this.f45794b.position(this.f45797e);
        this.f45794b.get(bArr, i10, i11);
        this.f45794b.position(iPosition);
        m48140j(i11);
        return i11;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (this.f45796d == this.f45795c) {
            return -1;
        }
        if (this.f45798f) {
            int i10 = this.f45799g[this.f45797e + this.f45800h] & 255;
            m48140j(1);
            return i10;
        }
        int i11 = this.f45794b.get(this.f45797e) & 255;
        m48140j(1);
        return i11;
    }
}
