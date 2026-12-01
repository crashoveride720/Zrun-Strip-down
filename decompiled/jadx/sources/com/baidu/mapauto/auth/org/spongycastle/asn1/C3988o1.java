package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.C3930a;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.o1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3988o1 extends AbstractC4004t1 {

    /* JADX INFO: renamed from: e */
    public static final byte[] f20017e = new byte[0];

    /* JADX INFO: renamed from: c */
    public final int f20018c;

    /* JADX INFO: renamed from: d */
    public int f20019d;

    public C3988o1(int i10, InputStream inputStream) {
        super(i10, inputStream);
        if (i10 < 0) {
            C16412h0.m82600a("negative lengths not allowed");
            throw null;
        }
        this.f20018c = i10;
        this.f20019d = i10;
        if (i10 == 0) {
            m17354b();
        }
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC4004t1
    /* JADX INFO: renamed from: a */
    public final int mo17339a() {
        return this.f20019d;
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m17340c() throws IOException {
        int i10 = this.f20019d;
        if (i10 == 0) {
            return f20017e;
        }
        byte[] bArr = new byte[i10];
        InputStream inputStream = this.f20040a;
        int i11 = 0;
        while (i11 < i10) {
            int i12 = inputStream.read(bArr, i11, i10 - i11);
            if (i12 < 0) {
                break;
            }
            i11 += i12;
        }
        int i13 = i10 - i11;
        this.f20019d = i13;
        if (i13 == 0) {
            m17354b();
            return bArr;
        }
        StringBuilder sbM17285a = C3930a.m17285a("DEF length ");
        sbM17285a.append(this.f20018c);
        sbM17285a.append(" object truncated by ");
        sbM17285a.append(this.f20019d);
        throw new EOFException(sbM17285a.toString());
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f20019d;
        if (i12 == 0) {
            return -1;
        }
        int i13 = this.f20040a.read(bArr, i10, Math.min(i11, i12));
        if (i13 >= 0) {
            int i14 = this.f20019d - i13;
            this.f20019d = i14;
            if (i14 == 0) {
                m17354b();
            }
            return i13;
        }
        StringBuilder sbM17285a = C3930a.m17285a("DEF length ");
        sbM17285a.append(this.f20018c);
        sbM17285a.append(" object truncated by ");
        sbM17285a.append(this.f20019d);
        throw new EOFException(sbM17285a.toString());
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (this.f20019d == 0) {
            return -1;
        }
        int i10 = this.f20040a.read();
        if (i10 >= 0) {
            int i11 = this.f20019d - 1;
            this.f20019d = i11;
            if (i11 == 0) {
                m17354b();
            }
            return i10;
        }
        StringBuilder sbM17285a = C3930a.m17285a("DEF length ");
        sbM17285a.append(this.f20018c);
        sbM17285a.append(" object truncated by ");
        sbM17285a.append(this.f20019d);
        throw new EOFException(sbM17285a.toString());
    }
}
