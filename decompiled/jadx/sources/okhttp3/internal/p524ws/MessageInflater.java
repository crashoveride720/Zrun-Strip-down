package okhttp3.internal.p524ws;

import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Inflater;
import p490n6.C16412h0;
import p614rp.C18231j;
import p614rp.C18261y;
import p614rp.InterfaceC18262y0;

/* JADX INFO: loaded from: classes5.dex */
public final class MessageInflater implements Closeable {
    private final C18231j deflatedBytes;
    private final Inflater inflater;
    private final C18261y inflaterSource;
    private final boolean noContextTakeover;

    public MessageInflater(boolean z10) {
        this.noContextTakeover = z10;
        C18231j c18231j = new C18231j();
        this.deflatedBytes = c18231j;
        Inflater inflater = new Inflater(true);
        this.inflater = inflater;
        this.inflaterSource = new C18261y((InterfaceC18262y0) c18231j, inflater);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.inflaterSource.close();
    }

    public final void inflate(C18231j c18231j) throws IOException {
        c18231j.getClass();
        if (this.deflatedBytes.size() != 0) {
            C16412h0.m82600a("Failed requirement.");
            return;
        }
        if (this.noContextTakeover) {
            this.inflater.reset();
        }
        this.deflatedBytes.mo88658r0(c18231j);
        this.deflatedBytes.writeInt(65535);
        long bytesRead = this.inflater.getBytesRead() + this.deflatedBytes.size();
        do {
            this.inflaterSource.m88803c(c18231j, Long.MAX_VALUE);
        } while (this.inflater.getBytesRead() < bytesRead);
    }
}
