package okhttp3.internal.p524ws;

import com.baidu.p055ar.C2923a0;
import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Random;
import p490n6.C16412h0;
import p614rp.C18231j;
import p614rp.C18241o;
import p614rp.InterfaceC18233k;

/* JADX INFO: loaded from: classes5.dex */
public final class WebSocketWriter implements Closeable {
    private final boolean isClient;
    private final C18231j.a maskCursor;
    private final byte[] maskKey;
    private final C18231j messageBuffer;
    private MessageDeflater messageDeflater;
    private final long minimumDeflateSize;
    private final boolean noContextTakeover;
    private final boolean perMessageDeflate;
    private final Random random;
    private final InterfaceC18233k sink;
    private final C18231j sinkBuffer;
    private boolean writerClosed;

    public WebSocketWriter(boolean z10, InterfaceC18233k interfaceC18233k, Random random, boolean z11, boolean z12, long j10) {
        interfaceC18233k.getClass();
        random.getClass();
        this.isClient = z10;
        this.sink = interfaceC18233k;
        this.random = random;
        this.perMessageDeflate = z11;
        this.noContextTakeover = z12;
        this.minimumDeflateSize = j10;
        this.messageBuffer = new C18231j();
        this.sinkBuffer = interfaceC18233k.mo88656q();
        this.maskKey = z10 ? new byte[4] : null;
        this.maskCursor = z10 ? new C18231j.a() : null;
    }

    private final void writeControlFrame(int i10, C18241o c18241o) throws IOException {
        if (this.writerClosed) {
            C2923a0.m12816a("closed");
            return;
        }
        int iM88719F = c18241o.m88719F();
        if (iM88719F > 125) {
            C16412h0.m82600a("Payload size must be less than or equal to 125");
            return;
        }
        this.sinkBuffer.writeByte(i10 | 128);
        boolean z10 = this.isClient;
        C18231j c18231j = this.sinkBuffer;
        if (z10) {
            c18231j.writeByte(iM88719F | 128);
            Random random = this.random;
            byte[] bArr = this.maskKey;
            bArr.getClass();
            random.nextBytes(bArr);
            this.sinkBuffer.write(this.maskKey);
            if (iM88719F > 0) {
                long size = this.sinkBuffer.size();
                this.sinkBuffer.mo88627Y(c18241o);
                C18231j c18231j2 = this.sinkBuffer;
                C18231j.a aVar = this.maskCursor;
                aVar.getClass();
                c18231j2.m88642h0(aVar);
                this.maskCursor.m88674l(size);
                WebSocketProtocol.INSTANCE.toggleMask(this.maskCursor, this.maskKey);
                this.maskCursor.close();
            }
        } else {
            c18231j.writeByte(iM88719F);
            this.sinkBuffer.mo88627Y(c18241o);
        }
        this.sink.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        MessageDeflater messageDeflater = this.messageDeflater;
        if (messageDeflater != null) {
            messageDeflater.close();
        }
    }

    public final Random getRandom() {
        return this.random;
    }

    public final InterfaceC18233k getSink() {
        return this.sink;
    }

    public final void writeClose(int i10, C18241o c18241o) throws IOException {
        C18241o c18241oMo88633c1 = C18241o.f93359e;
        if (i10 != 0 || c18241o != null) {
            if (i10 != 0) {
                WebSocketProtocol.INSTANCE.validateCloseCode(i10);
            }
            C18231j c18231j = new C18231j();
            c18231j.writeShort(i10);
            if (c18241o != null) {
                c18231j.mo88627Y(c18241o);
            }
            c18241oMo88633c1 = c18231j.mo88633c1();
        }
        try {
            writeControlFrame(8, c18241oMo88633c1);
        } finally {
            this.writerClosed = true;
        }
    }

    public final void writeMessageFrame(int i10, C18241o c18241o) throws IllegalAccessException, IOException, InvocationTargetException {
        c18241o.getClass();
        if (this.writerClosed) {
            C2923a0.m12816a("closed");
            return;
        }
        this.messageBuffer.mo88627Y(c18241o);
        int i11 = i10 | 128;
        if (this.perMessageDeflate && c18241o.m88719F() >= this.minimumDeflateSize) {
            MessageDeflater messageDeflater = this.messageDeflater;
            if (messageDeflater == null) {
                messageDeflater = new MessageDeflater(this.noContextTakeover);
                this.messageDeflater = messageDeflater;
            }
            messageDeflater.deflate(this.messageBuffer);
            i11 = i10 | 192;
        }
        long size = this.messageBuffer.size();
        this.sinkBuffer.writeByte(i11);
        int i12 = this.isClient ? 128 : 0;
        if (size <= 125) {
            this.sinkBuffer.writeByte(i12 | ((int) size));
        } else {
            C18231j c18231j = this.sinkBuffer;
            if (size <= WebSocketProtocol.PAYLOAD_SHORT_MAX) {
                c18231j.writeByte(i12 | WebSocketProtocol.PAYLOAD_SHORT);
                this.sinkBuffer.writeShort((int) size);
            } else {
                c18231j.writeByte(i12 | 127);
                this.sinkBuffer.m88670z1(size);
            }
        }
        if (this.isClient) {
            Random random = this.random;
            byte[] bArr = this.maskKey;
            bArr.getClass();
            random.nextBytes(bArr);
            this.sinkBuffer.write(this.maskKey);
            if (size > 0) {
                C18231j c18231j2 = this.messageBuffer;
                C18231j.a aVar = this.maskCursor;
                aVar.getClass();
                c18231j2.m88642h0(aVar);
                this.maskCursor.m88674l(0L);
                WebSocketProtocol.INSTANCE.toggleMask(this.maskCursor, this.maskKey);
                this.maskCursor.close();
            }
        }
        this.sinkBuffer.write(this.messageBuffer, size);
        this.sink.mo88600A();
    }

    public final void writePing(C18241o c18241o) throws IOException {
        c18241o.getClass();
        writeControlFrame(9, c18241o);
    }

    public final void writePong(C18241o c18241o) throws IOException {
        c18241o.getClass();
        writeControlFrame(10, c18241o);
    }
}
