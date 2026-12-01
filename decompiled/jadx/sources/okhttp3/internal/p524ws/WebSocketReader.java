package okhttp3.internal.p524ws;

import com.baidu.p055ar.C2923a0;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import okhttp3.internal.Util;
import p614rp.C18231j;
import p614rp.C18241o;
import p614rp.InterfaceC18235l;

/* JADX INFO: loaded from: classes5.dex */
public final class WebSocketReader implements Closeable {
    private boolean closed;
    private final C18231j controlFrameBuffer;
    private final FrameCallback frameCallback;
    private long frameLength;
    private final boolean isClient;
    private boolean isControlFrame;
    private boolean isFinalFrame;
    private final C18231j.a maskCursor;
    private final byte[] maskKey;
    private final C18231j messageFrameBuffer;
    private MessageInflater messageInflater;
    private final boolean noContextTakeover;
    private int opcode;
    private final boolean perMessageDeflate;
    private boolean readingCompressedMessage;
    private final InterfaceC18235l source;

    public interface FrameCallback {
        void onReadClose(int i10, String str);

        void onReadMessage(String str) throws IOException;

        void onReadMessage(C18241o c18241o) throws IOException;

        void onReadPing(C18241o c18241o);

        void onReadPong(C18241o c18241o);
    }

    public WebSocketReader(boolean z10, InterfaceC18235l interfaceC18235l, FrameCallback frameCallback, boolean z11, boolean z12) {
        interfaceC18235l.getClass();
        frameCallback.getClass();
        this.isClient = z10;
        this.source = interfaceC18235l;
        this.frameCallback = frameCallback;
        this.perMessageDeflate = z11;
        this.noContextTakeover = z12;
        this.controlFrameBuffer = new C18231j();
        this.messageFrameBuffer = new C18231j();
        this.maskKey = z10 ? null : new byte[4];
        this.maskCursor = z10 ? null : new C18231j.a();
    }

    private final void readControlFrame() throws IOException {
        short s10;
        String strM88654p0;
        long j10 = this.frameLength;
        if (j10 > 0) {
            this.source.mo88663v1(this.controlFrameBuffer, j10);
            if (!this.isClient) {
                C18231j c18231j = this.controlFrameBuffer;
                C18231j.a aVar = this.maskCursor;
                aVar.getClass();
                c18231j.m88642h0(aVar);
                this.maskCursor.m88674l(0L);
                WebSocketProtocol webSocketProtocol = WebSocketProtocol.INSTANCE;
                C18231j.a aVar2 = this.maskCursor;
                byte[] bArr = this.maskKey;
                bArr.getClass();
                webSocketProtocol.toggleMask(aVar2, bArr);
                this.maskCursor.close();
            }
        }
        switch (this.opcode) {
            case 8:
                long size = this.controlFrameBuffer.size();
                if (size == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (size != 0) {
                    s10 = this.controlFrameBuffer.readShort();
                    strM88654p0 = this.controlFrameBuffer.m88654p0();
                    String strCloseCodeExceptionMessage = WebSocketProtocol.INSTANCE.closeCodeExceptionMessage(s10);
                    if (strCloseCodeExceptionMessage != null) {
                        throw new ProtocolException(strCloseCodeExceptionMessage);
                    }
                } else {
                    s10 = 1005;
                    strM88654p0 = "";
                }
                this.frameCallback.onReadClose(s10, strM88654p0);
                this.closed = true;
                return;
            case 9:
                this.frameCallback.onReadPing(this.controlFrameBuffer.mo88633c1());
                return;
            case 10:
                this.frameCallback.onReadPong(this.controlFrameBuffer.mo88633c1());
                return;
            default:
                throw new ProtocolException("Unknown control opcode: " + Util.toHexString(this.opcode));
        }
    }

    private final void readHeader() throws IOException {
        boolean z10;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (this.closed) {
            C2923a0.m12816a("closed");
            return;
        }
        long jTimeoutNanos = this.source.timeout().timeoutNanos();
        this.source.timeout().clearTimeout();
        try {
            int iAnd = Util.and(this.source.readByte(), 255);
            this.source.timeout().timeout(jTimeoutNanos, timeUnit);
            int i10 = iAnd & 15;
            this.opcode = i10;
            boolean z11 = (iAnd & 128) != 0;
            this.isFinalFrame = z11;
            boolean z12 = (iAnd & 8) != 0;
            this.isControlFrame = z12;
            if (z12 && !z11) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z13 = (iAnd & 64) != 0;
            if (i10 == 1 || i10 == 2) {
                if (!z13) {
                    z10 = false;
                } else {
                    if (!this.perMessageDeflate) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    z10 = true;
                }
                this.readingCompressedMessage = z10;
            } else if (z13) {
                throw new ProtocolException("Unexpected rsv1 flag");
            }
            if ((iAnd & 32) != 0) {
                throw new ProtocolException("Unexpected rsv2 flag");
            }
            if ((iAnd & 16) != 0) {
                throw new ProtocolException("Unexpected rsv3 flag");
            }
            int iAnd2 = Util.and(this.source.readByte(), 255);
            boolean z14 = (iAnd2 & 128) != 0;
            if (z14 == this.isClient) {
                throw new ProtocolException(this.isClient ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
            }
            long j10 = iAnd2 & 127;
            this.frameLength = j10;
            if (j10 == 126) {
                this.frameLength = Util.and(this.source.readShort(), 65535);
            } else if (j10 == 127) {
                long j11 = this.source.readLong();
                this.frameLength = j11;
                if (j11 < 0) {
                    throw new ProtocolException("Frame length 0x" + Util.toHexString(this.frameLength) + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            if (this.isControlFrame && this.frameLength > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z14) {
                InterfaceC18235l interfaceC18235l = this.source;
                byte[] bArr = this.maskKey;
                bArr.getClass();
                interfaceC18235l.readFully(bArr);
            }
        } catch (Throwable th2) {
            this.source.timeout().timeout(jTimeoutNanos, timeUnit);
            throw th2;
        }
    }

    private final void readMessage() throws IOException {
        while (!this.closed) {
            long j10 = this.frameLength;
            if (j10 > 0) {
                this.source.mo88663v1(this.messageFrameBuffer, j10);
                if (!this.isClient) {
                    C18231j c18231j = this.messageFrameBuffer;
                    C18231j.a aVar = this.maskCursor;
                    aVar.getClass();
                    c18231j.m88642h0(aVar);
                    this.maskCursor.m88674l(this.messageFrameBuffer.size() - this.frameLength);
                    WebSocketProtocol webSocketProtocol = WebSocketProtocol.INSTANCE;
                    C18231j.a aVar2 = this.maskCursor;
                    byte[] bArr = this.maskKey;
                    bArr.getClass();
                    webSocketProtocol.toggleMask(aVar2, bArr);
                    this.maskCursor.close();
                }
            }
            if (this.isFinalFrame) {
                return;
            }
            readUntilNonControlFrame();
            if (this.opcode != 0) {
                throw new ProtocolException("Expected continuation opcode. Got: " + Util.toHexString(this.opcode));
            }
        }
        C2923a0.m12816a("closed");
    }

    private final void readMessageFrame() throws IOException {
        int i10 = this.opcode;
        if (i10 != 1 && i10 != 2) {
            throw new ProtocolException("Unknown opcode: " + Util.toHexString(i10));
        }
        readMessage();
        if (this.readingCompressedMessage) {
            MessageInflater messageInflater = this.messageInflater;
            if (messageInflater == null) {
                messageInflater = new MessageInflater(this.noContextTakeover);
                this.messageInflater = messageInflater;
            }
            messageInflater.inflate(this.messageFrameBuffer);
        }
        FrameCallback frameCallback = this.frameCallback;
        if (i10 == 1) {
            frameCallback.onReadMessage(this.messageFrameBuffer.m88654p0());
        } else {
            frameCallback.onReadMessage(this.messageFrameBuffer.mo88633c1());
        }
    }

    private final void readUntilNonControlFrame() throws IOException {
        while (!this.closed) {
            readHeader();
            if (!this.isControlFrame) {
                return;
            } else {
                readControlFrame();
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        MessageInflater messageInflater = this.messageInflater;
        if (messageInflater != null) {
            messageInflater.close();
        }
    }

    public final InterfaceC18235l getSource() {
        return this.source;
    }

    public final void processNextFrame() throws IOException {
        readHeader();
        if (this.isControlFrame) {
            readControlFrame();
        } else {
            readMessageFrame();
        }
    }
}
