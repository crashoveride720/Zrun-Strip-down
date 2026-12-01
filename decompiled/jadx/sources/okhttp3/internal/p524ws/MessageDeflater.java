package okhttp3.internal.p524ws;

import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.zip.Deflater;
import jo.C15099c;
import p490n6.C16412h0;
import p614rp.C18231j;
import p614rp.C18241o;
import p614rp.C18243p;
import p614rp.InterfaceC18258w0;

/* JADX INFO: loaded from: classes5.dex */
public final class MessageDeflater implements Closeable {
    private final C18231j deflatedBytes;
    private final Deflater deflater;
    private final C18243p deflaterSink;
    private final boolean noContextTakeover;

    public MessageDeflater(boolean z10) {
        this.noContextTakeover = z10;
        C18231j c18231j = new C18231j();
        this.deflatedBytes = c18231j;
        Deflater deflater = new Deflater(-1, true);
        this.deflater = deflater;
        this.deflaterSink = new C18243p((InterfaceC18258w0) c18231j, deflater);
    }

    private final boolean endsWith(C18231j c18231j, C18241o c18241o) {
        return c18231j.mo88619N0(c18231j.size() - ((long) c18241o.m88719F()), c18241o);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        this.deflaterSink.close();
    }

    public final void deflate(C18231j c18231j) throws IllegalAccessException, IOException, InvocationTargetException {
        c18231j.getClass();
        if (this.deflatedBytes.size() != 0) {
            C16412h0.m82600a("Failed requirement.");
            return;
        }
        if (this.noContextTakeover) {
            this.deflater.reset();
        }
        this.deflaterSink.write(c18231j, c18231j.size());
        this.deflaterSink.flush();
        boolean zEndsWith = endsWith(this.deflatedBytes, MessageDeflaterKt.EMPTY_DEFLATE_BLOCK);
        C18231j c18231j2 = this.deflatedBytes;
        if (zEndsWith) {
            long size = c18231j2.size() - ((long) 4);
            C18231j.a aVarM88599i0 = C18231j.m88599i0(this.deflatedBytes, null, 1, null);
            try {
                aVarM88599i0.m88673k(size);
                C15099c.m78093a(aVarM88599i0, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(aVarM88599i0, th2);
                    throw th3;
                }
            }
        } else {
            c18231j2.writeByte(0);
        }
        C18231j c18231j3 = this.deflatedBytes;
        c18231j.write(c18231j3, c18231j3.size());
    }
}
