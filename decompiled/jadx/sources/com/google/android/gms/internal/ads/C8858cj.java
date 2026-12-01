package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.cj */
/* JADX INFO: loaded from: classes4.dex */
public final class C8858cj implements InterfaceC8932ej {

    /* JADX INFO: renamed from: a */
    public final ByteBuffer f45363a;

    public C8858cj(ByteBuffer byteBuffer) {
        this.f45363a = byteBuffer.slice();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8932ej
    /* JADX INFO: renamed from: a */
    public final void mo47810a(MessageDigest[] messageDigestArr, long j10, int i10) throws IOException {
        ByteBuffer byteBufferSlice;
        ByteBuffer byteBuffer = this.f45363a;
        synchronized (byteBuffer) {
            int i11 = (int) j10;
            byteBuffer.position(i11);
            byteBuffer.limit(i11 + i10);
            byteBufferSlice = byteBuffer.slice();
        }
        for (MessageDigest messageDigest : messageDigestArr) {
            byteBufferSlice.position(0);
            messageDigest.update(byteBufferSlice);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8932ej
    /* JADX INFO: renamed from: k */
    public final long mo47811k() {
        return this.f45363a.capacity();
    }
}
