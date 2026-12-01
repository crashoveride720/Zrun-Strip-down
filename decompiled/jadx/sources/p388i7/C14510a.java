package p388i7;

import android.media.MediaDataSource;
import java.io.IOException;
import p614rp.AbstractC18245q;

/* JADX INFO: renamed from: i7.a */
/* JADX INFO: loaded from: classes.dex */
public final class C14510a extends MediaDataSource {

    /* JADX INFO: renamed from: a */
    public final AbstractC18245q f79706a;

    public C14510a(AbstractC18245q abstractC18245q) {
        this.f79706a = abstractC18245q;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f79706a.close();
    }

    @Override // android.media.MediaDataSource
    public long getSize() {
        return this.f79706a.size();
    }

    @Override // android.media.MediaDataSource
    public int readAt(long j10, byte[] bArr, int i10, int i11) {
        return this.f79706a.m88764n(j10, bArr, i10, i11);
    }
}
