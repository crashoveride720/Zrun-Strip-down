package p614rp;

import java.io.EOFException;

/* JADX INFO: renamed from: rp.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C18215d implements InterfaceC18258w0 {
    @Override // p614rp.InterfaceC18258w0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // p614rp.InterfaceC18258w0, java.io.Flushable
    public void flush() {
    }

    @Override // p614rp.InterfaceC18258w0
    public C18264z0 timeout() {
        return C18264z0.NONE;
    }

    @Override // p614rp.InterfaceC18258w0
    public void write(C18231j c18231j, long j10) throws EOFException {
        c18231j.getClass();
        c18231j.skip(j10);
    }
}
