package okhttp3.internal.cache;

import java.io.EOFException;
import java.io.IOException;
import no.InterfaceC16567l;
import p614rp.AbstractC18253u;
import p614rp.C18231j;
import p614rp.InterfaceC18258w0;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes5.dex */
public class FaultHidingSink extends AbstractC18253u {
    private boolean hasErrors;
    private final InterfaceC16567l<IOException, C20221e0> onException;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FaultHidingSink(InterfaceC18258w0 interfaceC18258w0, InterfaceC16567l<? super IOException, C20221e0> interfaceC16567l) {
        super(interfaceC18258w0);
        interfaceC18258w0.getClass();
        interfaceC16567l.getClass();
        this.onException = interfaceC16567l;
    }

    @Override // p614rp.AbstractC18253u, p614rp.InterfaceC18258w0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.hasErrors) {
            return;
        }
        try {
            super.close();
        } catch (IOException e10) {
            this.hasErrors = true;
            this.onException.invoke(e10);
        }
    }

    @Override // p614rp.AbstractC18253u, p614rp.InterfaceC18258w0, java.io.Flushable
    public void flush() {
        if (this.hasErrors) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e10) {
            this.hasErrors = true;
            this.onException.invoke(e10);
        }
    }

    public final InterfaceC16567l<IOException, C20221e0> getOnException() {
        return this.onException;
    }

    @Override // p614rp.AbstractC18253u, p614rp.InterfaceC18258w0
    public void write(C18231j c18231j, long j10) throws EOFException {
        c18231j.getClass();
        if (this.hasErrors) {
            c18231j.skip(j10);
            return;
        }
        try {
            super.write(c18231j, j10);
        } catch (IOException e10) {
            this.hasErrors = true;
            this.onException.invoke(e10);
        }
    }
}
