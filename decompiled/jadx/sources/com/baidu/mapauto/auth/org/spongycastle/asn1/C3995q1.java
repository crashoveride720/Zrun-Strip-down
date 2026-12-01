package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;
import java.io.InputStream;
import p614rp.C18221f;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.q1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3995q1 extends AbstractC4004t1 {

    /* JADX INFO: renamed from: c */
    public int f20028c;

    /* JADX INFO: renamed from: d */
    public int f20029d;

    /* JADX INFO: renamed from: e */
    public boolean f20030e;

    /* JADX INFO: renamed from: f */
    public boolean f20031f;

    public C3995q1(int i10, InputStream inputStream) throws IOException {
        super(i10, inputStream);
        this.f20030e = false;
        this.f20031f = true;
        this.f20028c = inputStream.read();
        int i11 = inputStream.read();
        this.f20029d = i11;
        if (i11 >= 0) {
            m17348c();
        } else {
            C18221f.m88573a();
            throw null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m17348c() {
        if (!this.f20030e && this.f20031f && this.f20028c == 0 && this.f20029d == 0) {
            this.f20030e = true;
            m17354b();
        }
        return this.f20030e;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f20031f || i11 < 3) {
            return super.read(bArr, i10, i11);
        }
        if (this.f20030e) {
            return -1;
        }
        int i12 = this.f20040a.read(bArr, i10 + 2, i11 - 2);
        if (i12 >= 0) {
            bArr[i10] = (byte) this.f20028c;
            bArr[i10 + 1] = (byte) this.f20029d;
            this.f20028c = this.f20040a.read();
            int i13 = this.f20040a.read();
            this.f20029d = i13;
            if (i13 >= 0) {
                return i12 + 2;
            }
        }
        C18221f.m88573a();
        return 0;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (m17348c()) {
            return -1;
        }
        int i10 = this.f20040a.read();
        if (i10 < 0) {
            C18221f.m88573a();
            return 0;
        }
        int i11 = this.f20028c;
        this.f20028c = this.f20029d;
        this.f20029d = i10;
        return i11;
    }
}
