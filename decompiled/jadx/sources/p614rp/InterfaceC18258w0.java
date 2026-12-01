package p614rp;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;

/* JADX INFO: renamed from: rp.w0 */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC18258w0 extends Closeable, Flushable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    void flush() throws IOException;

    C18264z0 timeout();

    void write(C18231j c18231j, long j10) throws IOException;
}
