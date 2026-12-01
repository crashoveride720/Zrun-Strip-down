package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class et0 implements dh5 {

    /* JADX INFO: renamed from: a */
    public final ByteBuffer f47121a;

    public et0(ByteBuffer byteBuffer) {
        this.f47121a = byteBuffer.duplicate();
    }

    @Override // com.google.android.gms.internal.ads.dh5
    /* JADX INFO: renamed from: a */
    public final ByteBuffer mo48226a(long j10, long j11) throws IOException {
        ByteBuffer byteBuffer = this.f47121a;
        int iPosition = byteBuffer.position();
        byteBuffer.position((int) j10);
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        byteBufferSlice.limit((int) j11);
        byteBuffer.position(iPosition);
        return byteBufferSlice;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
    }

    @Override // com.google.android.gms.internal.ads.dh5
    /* JADX INFO: renamed from: f */
    public final void mo48227f(long j10) throws IOException {
        this.f47121a.position((int) j10);
    }

    @Override // com.google.android.gms.internal.ads.dh5
    /* JADX INFO: renamed from: p */
    public final long mo48228p() throws IOException {
        return this.f47121a.limit();
    }

    @Override // com.google.android.gms.internal.ads.dh5
    /* JADX INFO: renamed from: q1 */
    public final int mo48229q1(ByteBuffer byteBuffer) throws IOException {
        ByteBuffer byteBuffer2 = this.f47121a;
        if (byteBuffer2.remaining() == 0 && byteBuffer.remaining() > 0) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), byteBuffer2.remaining());
        byte[] bArr = new byte[iMin];
        byteBuffer2.get(bArr);
        byteBuffer.put(bArr);
        return iMin;
    }

    @Override // com.google.android.gms.internal.ads.dh5
    public final long zzc() throws IOException {
        return this.f47121a.position();
    }
}
