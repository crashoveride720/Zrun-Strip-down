package com.google.android.gms.internal.ads;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.cy */
/* JADX INFO: loaded from: classes4.dex */
public final class C8873cy extends AbstractC9468sx {

    /* JADX INFO: renamed from: c */
    public MessageDigest f45588c;

    /* JADX INFO: renamed from: d */
    public final int f45589d;

    /* JADX INFO: renamed from: e */
    public final int f45590e;

    public C8873cy(int i10) {
        int i11 = i10 >> 3;
        this.f45589d = (i10 & 7) > 0 ? i11 + 1 : i11;
        this.f45590e = i10;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9468sx
    /* JADX INFO: renamed from: a */
    public final byte[] mo47980a(String str) {
        synchronized (this.f56680b) {
            try {
                MessageDigest messageDigestM55908b = m55908b();
                this.f45588c = messageDigestM55908b;
                if (messageDigestM55908b == null) {
                    return new byte[0];
                }
                messageDigestM55908b.reset();
                this.f45588c.update(str.getBytes(StandardCharsets.UTF_8));
                byte[] bArrDigest = this.f45588c.digest();
                int length = bArrDigest.length;
                int i10 = this.f45589d;
                if (length > i10) {
                    length = i10;
                }
                byte[] bArr = new byte[length];
                System.arraycopy(bArrDigest, 0, bArr, 0, length);
                int i11 = this.f45590e & 7;
                if (i11 > 0) {
                    long j10 = 0;
                    for (int i12 = 0; i12 < length; i12++) {
                        if (i12 > 0) {
                            j10 <<= 8;
                        }
                        j10 += (long) (bArr[i12] & 255);
                    }
                    long j11 = j10 >>> (8 - i11);
                    while (true) {
                        i10--;
                        if (i10 < 0) {
                            break;
                        }
                        bArr[i10] = (byte) (255 & j11);
                        j11 >>>= 8;
                    }
                }
                return bArr;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
