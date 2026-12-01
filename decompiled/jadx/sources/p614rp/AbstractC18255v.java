package p614rp;

import java.io.IOException;

/* JADX INFO: renamed from: rp.v */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC18255v implements InterfaceC18262y0 {
    private final InterfaceC18262y0 delegate;

    public AbstractC18255v(InterfaceC18262y0 interfaceC18262y0) {
        interfaceC18262y0.getClass();
        this.delegate = interfaceC18262y0;
    }

    /* JADX INFO: renamed from: -deprecated_delegate, reason: not valid java name */
    public final InterfaceC18262y0 m99811deprecated_delegate() {
        return this.delegate;
    }

    @Override // p614rp.InterfaceC18262y0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.delegate.close();
    }

    public final InterfaceC18262y0 delegate() {
        return this.delegate;
    }

    @Override // p614rp.InterfaceC18262y0
    public long read(C18231j c18231j, long j10) throws IOException {
        c18231j.getClass();
        return this.delegate.read(c18231j, j10);
    }

    @Override // p614rp.InterfaceC18262y0
    public C18264z0 timeout() {
        return this.delegate.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }
}
