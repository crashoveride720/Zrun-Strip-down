package p553p6;

import java.io.EOFException;
import java.io.IOException;
import no.InterfaceC16567l;
import p614rp.C18231j;
import p614rp.C18264z0;
import p614rp.InterfaceC18258w0;
import p739xn.C20221e0;

/* JADX INFO: renamed from: p6.e */
/* JADX INFO: loaded from: classes.dex */
public final class C17396e implements InterfaceC18258w0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18258w0 f88911a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16567l<IOException, C20221e0> f88912b;

    /* JADX INFO: renamed from: c */
    public boolean f88913c;

    /* JADX WARN: Multi-variable type inference failed */
    public C17396e(InterfaceC18258w0 interfaceC18258w0, InterfaceC16567l<? super IOException, C20221e0> interfaceC16567l) {
        this.f88911a = interfaceC18258w0;
        this.f88912b = interfaceC16567l;
    }

    @Override // p614rp.InterfaceC18258w0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.f88911a.close();
        } catch (IOException e10) {
            this.f88913c = true;
            this.f88912b.invoke(e10);
        }
    }

    @Override // p614rp.InterfaceC18258w0, java.io.Flushable
    public void flush() {
        try {
            this.f88911a.flush();
        } catch (IOException e10) {
            this.f88913c = true;
            this.f88912b.invoke(e10);
        }
    }

    @Override // p614rp.InterfaceC18258w0
    public C18264z0 timeout() {
        return this.f88911a.timeout();
    }

    @Override // p614rp.InterfaceC18258w0
    public void write(C18231j c18231j, long j10) throws EOFException {
        if (this.f88913c) {
            c18231j.skip(j10);
            return;
        }
        try {
            this.f88911a.write(c18231j, j10);
        } catch (IOException e10) {
            this.f88913c = true;
            this.f88912b.invoke(e10);
        }
    }
}
