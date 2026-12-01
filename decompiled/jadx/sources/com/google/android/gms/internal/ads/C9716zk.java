package com.google.android.gms.internal.ads;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.zk */
/* JADX INFO: loaded from: classes4.dex */
public final class C9716zk extends FilterInputStream {

    /* JADX INFO: renamed from: a */
    public final long f61120a;

    /* JADX INFO: renamed from: b */
    public long f61121b;

    public C9716zk(InputStream inputStream, long j10) {
        super(inputStream);
        this.f61120a = j10;
    }

    /* JADX INFO: renamed from: g */
    public final long m58719g() {
        return this.f61120a - this.f61121b;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i10 = super.read();
        if (i10 != -1) {
            this.f61121b++;
        }
        return i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = super.read(bArr, i10, i11);
        if (i12 != -1) {
            this.f61121b += (long) i12;
        }
        return i12;
    }
}
