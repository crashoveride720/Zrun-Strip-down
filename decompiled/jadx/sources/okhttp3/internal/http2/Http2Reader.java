package okhttp3.internal.http2;

import com.baidu.p055ar.C2923a0;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import okhttp3.internal.Util;
import p614rp.C18231j;
import p614rp.C18241o;
import p614rp.C18264z0;
import p614rp.InterfaceC18235l;
import p614rp.InterfaceC18262y0;
import p627sp.C18539m;
import p627sp.C18540n;
import to.C18908d;
import to.C18912h;

/* JADX INFO: loaded from: classes5.dex */
public final class Http2Reader implements Closeable {
    public static final Companion Companion = new Companion(null);
    private static final Logger logger;
    private final boolean client;
    private final ContinuationSource continuation;
    private final Hpack.Reader hpackReader;
    private final InterfaceC18235l source;

    public static final class ContinuationSource implements InterfaceC18262y0 {
        private int flags;
        private int left;
        private int length;
        private int padding;
        private final InterfaceC18235l source;
        private int streamId;

        public ContinuationSource(InterfaceC18235l interfaceC18235l) {
            interfaceC18235l.getClass();
            this.source = interfaceC18235l;
        }

        private final void readContinuationHeader() throws IOException {
            int i10 = this.streamId;
            int medium = Util.readMedium(this.source);
            this.left = medium;
            this.length = medium;
            int iAnd = Util.and(this.source.readByte(), 255);
            this.flags = Util.and(this.source.readByte(), 255);
            Companion companion = Http2Reader.Companion;
            if (companion.getLogger().isLoggable(Level.FINE)) {
                companion.getLogger().fine(Http2.INSTANCE.frameLog(true, this.streamId, this.length, iAnd, this.flags));
            }
            int i11 = this.source.readInt() & Integer.MAX_VALUE;
            this.streamId = i11;
            if (iAnd == 9) {
                if (i11 == i10) {
                    return;
                }
                C2923a0.m12816a("TYPE_CONTINUATION streamId changed");
            } else {
                throw new IOException(iAnd + " != TYPE_CONTINUATION");
            }
        }

        @Override // p614rp.InterfaceC18262y0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        public final int getFlags() {
            return this.flags;
        }

        public final int getLeft() {
            return this.left;
        }

        public final int getLength() {
            return this.length;
        }

        public final int getPadding() {
            return this.padding;
        }

        public final int getStreamId() {
            return this.streamId;
        }

        @Override // p614rp.InterfaceC18262y0
        public long read(C18231j c18231j, long j10) throws IOException {
            c18231j.getClass();
            while (true) {
                int i10 = this.left;
                InterfaceC18235l interfaceC18235l = this.source;
                if (i10 != 0) {
                    long j11 = interfaceC18235l.read(c18231j, Math.min(j10, i10));
                    if (j11 == -1) {
                        return -1L;
                    }
                    this.left -= (int) j11;
                    return j11;
                }
                interfaceC18235l.skip(this.padding);
                this.padding = 0;
                if ((this.flags & 4) != 0) {
                    return -1L;
                }
                readContinuationHeader();
            }
        }

        public final void setFlags(int i10) {
            this.flags = i10;
        }

        public final void setLeft(int i10) {
            this.left = i10;
        }

        public final void setLength(int i10) {
            this.length = i10;
        }

        public final void setPadding(int i10) {
            this.padding = i10;
        }

        public final void setStreamId(int i10) {
            this.streamId = i10;
        }

        @Override // p614rp.InterfaceC18262y0
        public C18264z0 timeout() {
            return this.source.timeout();
        }
    }

    public interface Handler {
        void ackSettings();

        void alternateService(int i10, String str, C18241o c18241o, String str2, int i11, long j10);

        void data(boolean z10, int i10, InterfaceC18235l interfaceC18235l, int i11) throws IOException;

        void goAway(int i10, ErrorCode errorCode, C18241o c18241o);

        void headers(boolean z10, int i10, int i11, List<Header> list);

        void ping(boolean z10, int i10, int i11);

        void priority(int i10, int i11, int i12, boolean z10);

        void pushPromise(int i10, int i11, List<Header> list) throws IOException;

        void rstStream(int i10, ErrorCode errorCode);

        void settings(boolean z10, Settings settings);

        void windowUpdate(int i10, long j10);
    }

    static {
        Logger logger2 = Logger.getLogger(Http2.class.getName());
        logger2.getClass();
        logger = logger2;
    }

    public Http2Reader(InterfaceC18235l interfaceC18235l, boolean z10) {
        interfaceC18235l.getClass();
        this.source = interfaceC18235l;
        this.client = z10;
        ContinuationSource continuationSource = new ContinuationSource(interfaceC18235l);
        this.continuation = continuationSource;
        this.hpackReader = new Hpack.Reader(continuationSource, 4096, 0, 4, null);
    }

    private final void readData(Handler handler, int i10, int i11, int i12) throws IOException {
        if (i12 == 0) {
            C2923a0.m12816a("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
            return;
        }
        boolean z10 = (i11 & 1) != 0;
        if ((i11 & 32) != 0) {
            C2923a0.m12816a("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
            return;
        }
        int iAnd = (i11 & 8) != 0 ? Util.and(this.source.readByte(), 255) : 0;
        handler.data(z10, i12, this.source, Companion.lengthWithoutPadding(i10, i11, iAnd));
        this.source.skip(iAnd);
    }

    private final void readGoAway(Handler handler, int i10, int i11, int i12) throws IOException {
        if (i10 < 8) {
            C18539m.m89902a("TYPE_GOAWAY length < 8: ", i10);
            return;
        }
        if (i12 != 0) {
            C2923a0.m12816a("TYPE_GOAWAY streamId != 0");
            return;
        }
        int i13 = this.source.readInt();
        int i14 = this.source.readInt();
        int i15 = i10 - 8;
        ErrorCode errorCodeFromHttp2 = ErrorCode.Companion.fromHttp2(i14);
        if (errorCodeFromHttp2 == null) {
            C18539m.m89902a("TYPE_GOAWAY unexpected error code: ", i14);
            return;
        }
        C18241o c18241oMo88603B0 = C18241o.f93359e;
        if (i15 > 0) {
            c18241oMo88603B0 = this.source.mo88603B0(i15);
        }
        handler.goAway(i13, errorCodeFromHttp2, c18241oMo88603B0);
    }

    private final List<Header> readHeaderBlock(int i10, int i11, int i12, int i13) throws IOException {
        this.continuation.setLeft(i10);
        ContinuationSource continuationSource = this.continuation;
        continuationSource.setLength(continuationSource.getLeft());
        this.continuation.setPadding(i11);
        this.continuation.setFlags(i12);
        this.continuation.setStreamId(i13);
        this.hpackReader.readHeaders();
        return this.hpackReader.getAndResetHeaderList();
    }

    private final void readHeaders(Handler handler, int i10, int i11, int i12) throws IOException {
        if (i12 == 0) {
            C2923a0.m12816a("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
            return;
        }
        boolean z10 = (i11 & 1) != 0;
        int iAnd = (i11 & 8) != 0 ? Util.and(this.source.readByte(), 255) : 0;
        if ((i11 & 32) != 0) {
            readPriority(handler, i12);
            i10 -= 5;
        }
        handler.headers(z10, i12, -1, readHeaderBlock(Companion.lengthWithoutPadding(i10, i11, iAnd), iAnd, i11, i12));
    }

    private final void readPing(Handler handler, int i10, int i11, int i12) throws IOException {
        if (i10 != 8) {
            C18539m.m89902a("TYPE_PING length != 8: ", i10);
        } else {
            if (i12 != 0) {
                C2923a0.m12816a("TYPE_PING streamId != 0");
                return;
            }
            handler.ping((i11 & 1) != 0, this.source.readInt(), this.source.readInt());
        }
    }

    private final void readPriority(Handler handler, int i10) throws IOException {
        int i11 = this.source.readInt();
        handler.priority(i10, i11 & Integer.MAX_VALUE, Util.and(this.source.readByte(), 255) + 1, (Integer.MIN_VALUE & i11) != 0);
    }

    private final void readPushPromise(Handler handler, int i10, int i11, int i12) throws IOException {
        if (i12 == 0) {
            C2923a0.m12816a("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        } else {
            int iAnd = (i11 & 8) != 0 ? Util.and(this.source.readByte(), 255) : 0;
            handler.pushPromise(i12, this.source.readInt() & Integer.MAX_VALUE, readHeaderBlock(Companion.lengthWithoutPadding(i10 - 4, i11, iAnd), iAnd, i11, i12));
        }
    }

    private final void readRstStream(Handler handler, int i10, int i11, int i12) throws IOException {
        if (i10 != 4) {
            C16892b.m84294a("TYPE_RST_STREAM length: ", i10, " != 4");
            return;
        }
        if (i12 == 0) {
            C2923a0.m12816a("TYPE_RST_STREAM streamId == 0");
            return;
        }
        int i13 = this.source.readInt();
        ErrorCode errorCodeFromHttp2 = ErrorCode.Companion.fromHttp2(i13);
        if (errorCodeFromHttp2 != null) {
            handler.rstStream(i12, errorCodeFromHttp2);
        } else {
            C18539m.m89902a("TYPE_RST_STREAM unexpected error code: ", i13);
        }
    }

    private final void readSettings(Handler handler, int i10, int i11, int i12) throws IOException {
        if (i12 != 0) {
            C2923a0.m12816a("TYPE_SETTINGS streamId != 0");
            return;
        }
        if ((i11 & 1) != 0) {
            if (i10 == 0) {
                handler.ackSettings();
                return;
            } else {
                C2923a0.m12816a("FRAME_SIZE_ERROR ack frame should be empty!");
                return;
            }
        }
        if (i10 % 6 != 0) {
            C18539m.m89902a("TYPE_SETTINGS length % 6 != 0: ", i10);
            return;
        }
        Settings settings = new Settings();
        C18908d c18908dM91903o = C18912h.m91903o(C18912h.m91904p(0, i10), 6);
        int iM91879e = c18908dM91903o.m91879e();
        int iM91880g = c18908dM91903o.m91880g();
        int iM91881h = c18908dM91903o.m91881h();
        if ((iM91881h > 0 && iM91879e <= iM91880g) || (iM91881h < 0 && iM91880g <= iM91879e)) {
            while (true) {
                int iAnd = Util.and(this.source.readShort(), 65535);
                int i13 = this.source.readInt();
                if (iAnd != 2) {
                    if (iAnd == 3) {
                        iAnd = 4;
                    } else if (iAnd != 4) {
                        if (iAnd == 5 && (i13 < 16384 || i13 > 16777215)) {
                            C18539m.m89902a("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: ", i13);
                            return;
                        }
                    } else {
                        if (i13 < 0) {
                            C2923a0.m12816a("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                            return;
                        }
                        iAnd = 7;
                    }
                } else if (i13 != 0 && i13 != 1) {
                    C2923a0.m12816a("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                    return;
                }
                settings.set(iAnd, i13);
                if (iM91879e != iM91880g) {
                    iM91879e += iM91881h;
                }
            }
        }
        handler.settings(false, settings);
    }

    private final void readWindowUpdate(Handler handler, int i10, int i11, int i12) throws IOException {
        if (i10 != 4) {
            C18539m.m89902a("TYPE_WINDOW_UPDATE length !=4: ", i10);
            return;
        }
        long jAnd = Util.and(this.source.readInt(), 2147483647L);
        if (jAnd != 0) {
            handler.windowUpdate(i12, jAnd);
        } else {
            C2923a0.m12816a("windowSizeIncrement was 0");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.source.close();
    }

    public final boolean nextFrame(boolean z10, Handler handler) throws IOException {
        handler.getClass();
        try {
            this.source.mo88659s0(9L);
            int medium = Util.readMedium(this.source);
            if (medium > 16384) {
                C18539m.m89902a("FRAME_SIZE_ERROR: ", medium);
                return false;
            }
            int iAnd = Util.and(this.source.readByte(), 255);
            int iAnd2 = Util.and(this.source.readByte(), 255);
            int i10 = this.source.readInt() & Integer.MAX_VALUE;
            Logger logger2 = logger;
            if (logger2.isLoggable(Level.FINE)) {
                logger2.fine(Http2.INSTANCE.frameLog(true, i10, medium, iAnd, iAnd2));
            }
            if (z10 && iAnd != 4) {
                C18540n.m89903a("Expected a SETTINGS frame but was ", Http2.INSTANCE.formattedType$okhttp(iAnd));
                return false;
            }
            switch (iAnd) {
                case 0:
                    readData(handler, medium, iAnd2, i10);
                    return true;
                case 1:
                    readHeaders(handler, medium, iAnd2, i10);
                    return true;
                case 2:
                    readPriority(handler, medium, iAnd2, i10);
                    return true;
                case 3:
                    readRstStream(handler, medium, iAnd2, i10);
                    return true;
                case 4:
                    readSettings(handler, medium, iAnd2, i10);
                    return true;
                case 5:
                    readPushPromise(handler, medium, iAnd2, i10);
                    return true;
                case 6:
                    readPing(handler, medium, iAnd2, i10);
                    return true;
                case 7:
                    readGoAway(handler, medium, iAnd2, i10);
                    return true;
                case 8:
                    readWindowUpdate(handler, medium, iAnd2, i10);
                    return true;
                default:
                    this.source.skip(medium);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    public final void readConnectionPreface(Handler handler) throws IOException {
        handler.getClass();
        if (this.client) {
            if (nextFrame(true, handler)) {
                return;
            }
            C2923a0.m12816a("Required SETTINGS preface not received");
            return;
        }
        InterfaceC18235l interfaceC18235l = this.source;
        C18241o c18241o = Http2.CONNECTION_PREFACE;
        C18241o c18241oMo88603B0 = interfaceC18235l.mo88603B0(c18241o.m88719F());
        Logger logger2 = logger;
        if (logger2.isLoggable(Level.FINE)) {
            logger2.fine(Util.format("<< CONNECTION " + c18241oMo88603B0.mo88735n(), new Object[0]));
        }
        if (C15526s.m79938b(c18241o, c18241oMo88603B0)) {
            return;
        }
        C18540n.m89903a("Expected a connection header but was ", c18241oMo88603B0.m88724L());
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        public final Logger getLogger() {
            return Http2Reader.logger;
        }

        public final int lengthWithoutPadding(int i10, int i11, int i12) throws IOException {
            if ((i11 & 8) != 0) {
                i10--;
            }
            if (i12 <= i10) {
                return i10 - i12;
            }
            throw new IOException("PROTOCOL_ERROR padding " + i12 + " > remaining length " + i10);
        }

        private Companion() {
        }
    }

    private final void readPriority(Handler handler, int i10, int i11, int i12) throws IOException {
        if (i10 != 5) {
            C16892b.m84294a("TYPE_PRIORITY length: ", i10, " != 5");
        } else if (i12 != 0) {
            readPriority(handler, i12);
        } else {
            C2923a0.m12816a("TYPE_PRIORITY streamId == 0");
        }
    }
}
