package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.fj */
/* JADX INFO: loaded from: classes4.dex */
public final class C8970fj implements InterfaceC8932ej {

    /* JADX INFO: renamed from: a */
    public final FileChannel f47601a;

    /* JADX INFO: renamed from: b */
    public final long f47602b;

    /* JADX INFO: renamed from: c */
    public final long f47603c;

    public C8970fj(FileChannel fileChannel, long j10, long j11) {
        this.f47601a = fileChannel;
        this.f47602b = j10;
        this.f47603c = j11;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8932ej
    /* JADX INFO: renamed from: a */
    public final void mo47810a(MessageDigest[] messageDigestArr, long j10, int i10) throws IOException {
        MappedByteBuffer map = this.f47601a.map(FileChannel.MapMode.READ_ONLY, this.f47602b + j10, i10);
        map.load();
        for (MessageDigest messageDigest : messageDigestArr) {
            map.position(0);
            messageDigest.update(map);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8932ej
    /* JADX INFO: renamed from: k */
    public final long mo47811k() {
        return this.f47603c;
    }
}
