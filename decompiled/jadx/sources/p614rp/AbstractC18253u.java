package p614rp;

import java.io.IOException;

/* JADX INFO: renamed from: rp.u */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC18253u implements InterfaceC18258w0 {
    private final InterfaceC18258w0 delegate;

    public AbstractC18253u(InterfaceC18258w0 interfaceC18258w0) {
        interfaceC18258w0.getClass();
        this.delegate = interfaceC18258w0;
    }

    /* JADX INFO: renamed from: -deprecated_delegate, reason: not valid java name */
    public final InterfaceC18258w0 m99810deprecated_delegate() {
        return this.delegate;
    }

    @Override // p614rp.InterfaceC18258w0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.delegate.close();
    }

    public final InterfaceC18258w0 delegate() {
        return this.delegate;
    }

    @Override // p614rp.InterfaceC18258w0, java.io.Flushable
    public void flush() throws IOException {
        this.delegate.flush();
    }

    @Override // p614rp.InterfaceC18258w0
    public C18264z0 timeout() {
        return this.delegate.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }

    @Override // p614rp.InterfaceC18258w0
    public void write(C18231j c18231j, long j10) throws IOException {
        c18231j.getClass();
        this.delegate.write(c18231j, j10);
    }
}
