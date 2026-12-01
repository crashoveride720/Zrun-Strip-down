package p614rp;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: renamed from: rp.y0 */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC18262y0 extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    long read(C18231j c18231j, long j10) throws IOException;

    C18264z0 timeout();
}
