package okhttp3.internal.http1;

import com.efs.sdk.memleaksdk.monitor.internal.C8375b0;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C15509j;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.RequestLine;
import okhttp3.internal.http.StatusLine;
import p348g7.C13877d;
import p614rp.C18224g;
import p614rp.C18231j;
import p614rp.C18248r0;
import p614rp.C18257w;
import p614rp.C18264z0;
import p614rp.InterfaceC18233k;
import p614rp.InterfaceC18235l;
import p614rp.InterfaceC18258w0;
import p614rp.InterfaceC18262y0;
import p687vo.C19606c0;
import p687vo.C19614g0;

/* JADX INFO: loaded from: classes5.dex */
public final class Http1ExchangeCodec implements ExchangeCodec {
    public static final Companion Companion = new Companion(null);
    private static final long NO_CHUNK_YET = -1;
    private static final int STATE_CLOSED = 6;
    private static final int STATE_IDLE = 0;
    private static final int STATE_OPEN_REQUEST_BODY = 1;
    private static final int STATE_OPEN_RESPONSE_BODY = 4;
    private static final int STATE_READING_RESPONSE_BODY = 5;
    private static final int STATE_READ_RESPONSE_HEADERS = 3;
    private static final int STATE_WRITING_REQUEST_BODY = 2;
    private final OkHttpClient client;
    private final RealConnection connection;
    private final HeadersReader headersReader;
    private final InterfaceC18233k sink;
    private final InterfaceC18235l source;
    private int state;
    private Headers trailers;

    public abstract class AbstractSource implements InterfaceC18262y0 {
        private boolean closed;
        private final C18257w timeout;

        public AbstractSource() {
            this.timeout = new C18257w(Http1ExchangeCodec.this.source.timeout());
        }

        @Override // p614rp.InterfaceC18262y0, java.io.Closeable, java.lang.AutoCloseable
        public abstract /* synthetic */ void close() throws IOException;

        public final boolean getClosed() {
            return this.closed;
        }

        public final C18257w getTimeout() {
            return this.timeout;
        }

        @Override // p614rp.InterfaceC18262y0
        public long read(C18231j c18231j, long j10) throws IOException {
            c18231j.getClass();
            try {
                return Http1ExchangeCodec.this.source.read(c18231j, j10);
            } catch (IOException e10) {
                Http1ExchangeCodec.this.getConnection().noNewExchanges$okhttp();
                responseBodyComplete();
                throw e10;
            }
        }

        public final void responseBodyComplete() {
            if (Http1ExchangeCodec.this.state == 6) {
                return;
            }
            int i10 = Http1ExchangeCodec.this.state;
            Http1ExchangeCodec http1ExchangeCodec = Http1ExchangeCodec.this;
            if (i10 != 5) {
                C8375b0.m44340a("state: ", http1ExchangeCodec.state);
            } else {
                http1ExchangeCodec.detachTimeout(this.timeout);
                Http1ExchangeCodec.this.state = 6;
            }
        }

        public final void setClosed(boolean z10) {
            this.closed = z10;
        }

        @Override // p614rp.InterfaceC18262y0
        public C18264z0 timeout() {
            return this.timeout;
        }
    }

    public final class ChunkedSink implements InterfaceC18258w0 {
        private boolean closed;
        private final C18257w timeout;

        public ChunkedSink() {
            this.timeout = new C18257w(Http1ExchangeCodec.this.sink.timeout());
        }

        @Override // p614rp.InterfaceC18258w0, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            Http1ExchangeCodec.this.sink.mo88620O("0\r\n\r\n");
            Http1ExchangeCodec.this.detachTimeout(this.timeout);
            Http1ExchangeCodec.this.state = 3;
        }

        @Override // p614rp.InterfaceC18258w0, java.io.Flushable
        public synchronized void flush() {
            if (this.closed) {
                return;
            }
            Http1ExchangeCodec.this.sink.flush();
        }

        @Override // p614rp.InterfaceC18258w0
        public C18264z0 timeout() {
            return this.timeout;
        }

        @Override // p614rp.InterfaceC18258w0
        public void write(C18231j c18231j, long j10) throws IOException {
            c18231j.getClass();
            if (this.closed) {
                C18248r0.m88772a("closed");
            } else {
                if (j10 == 0) {
                    return;
                }
                Http1ExchangeCodec.this.sink.mo88629Z0(j10);
                Http1ExchangeCodec.this.sink.mo88620O("\r\n");
                Http1ExchangeCodec.this.sink.write(c18231j, j10);
                Http1ExchangeCodec.this.sink.mo88620O("\r\n");
            }
        }
    }

    public final class ChunkedSource extends AbstractSource {
        private long bytesRemainingInChunk;
        private boolean hasMoreChunks;
        final /* synthetic */ Http1ExchangeCodec this$0;
        private final HttpUrl url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChunkedSource(Http1ExchangeCodec http1ExchangeCodec, HttpUrl httpUrl) {
            super();
            httpUrl.getClass();
            this.this$0 = http1ExchangeCodec;
            this.url = httpUrl;
            this.bytesRemainingInChunk = -1L;
            this.hasMoreChunks = true;
        }

        private final void readChunkSize() throws IOException {
            if (this.bytesRemainingInChunk != -1) {
                this.this$0.source.mo88634d0();
            }
            try {
                this.bytesRemainingInChunk = this.this$0.source.mo88660s1();
                String string = C19614g0.m93920m1(this.this$0.source.mo88634d0()).toString();
                if (this.bytesRemainingInChunk < 0 || (string.length() > 0 && !C19606c0.m93828U(string, ";", false, 2, null))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.bytesRemainingInChunk + string + '\"');
                }
                if (this.bytesRemainingInChunk == 0) {
                    this.hasMoreChunks = false;
                    Http1ExchangeCodec http1ExchangeCodec = this.this$0;
                    http1ExchangeCodec.trailers = http1ExchangeCodec.headersReader.readHeaders();
                    OkHttpClient okHttpClient = this.this$0.client;
                    okHttpClient.getClass();
                    CookieJar cookieJar = okHttpClient.cookieJar();
                    HttpUrl httpUrl = this.url;
                    Headers headers = this.this$0.trailers;
                    headers.getClass();
                    HttpHeaders.receiveHeaders(cookieJar, httpUrl, headers);
                    responseBodyComplete();
                }
            } catch (NumberFormatException e10) {
                throw new ProtocolException(e10.getMessage());
            }
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, p614rp.InterfaceC18262y0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (getClosed()) {
                return;
            }
            if (this.hasMoreChunks && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                this.this$0.getConnection().noNewExchanges$okhttp();
                responseBodyComplete();
            }
            setClosed(true);
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, p614rp.InterfaceC18262y0
        public long read(C18231j c18231j, long j10) throws IOException {
            c18231j.getClass();
            if (j10 < 0) {
                C18224g.m88587a("byteCount < 0: ", j10);
                return 0L;
            }
            if (getClosed()) {
                C18248r0.m88772a("closed");
                return 0L;
            }
            if (!this.hasMoreChunks) {
                return -1L;
            }
            long j11 = this.bytesRemainingInChunk;
            if (j11 == 0 || j11 == -1) {
                readChunkSize();
                if (!this.hasMoreChunks) {
                    return -1L;
                }
            }
            long j12 = super.read(c18231j, Math.min(j10, this.bytesRemainingInChunk));
            if (j12 != -1) {
                this.bytesRemainingInChunk -= j12;
                return j12;
            }
            this.this$0.getConnection().noNewExchanges$okhttp();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            responseBodyComplete();
            throw protocolException;
        }
    }

    public final class FixedLengthSource extends AbstractSource {
        private long bytesRemaining;

        public FixedLengthSource(long j10) {
            super();
            this.bytesRemaining = j10;
            if (j10 == 0) {
                responseBodyComplete();
            }
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, p614rp.InterfaceC18262y0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (getClosed()) {
                return;
            }
            if (this.bytesRemaining != 0 && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                Http1ExchangeCodec.this.getConnection().noNewExchanges$okhttp();
                responseBodyComplete();
            }
            setClosed(true);
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, p614rp.InterfaceC18262y0
        public long read(C18231j c18231j, long j10) throws IOException {
            c18231j.getClass();
            if (j10 < 0) {
                C18224g.m88587a("byteCount < 0: ", j10);
                return 0L;
            }
            if (getClosed()) {
                C18248r0.m88772a("closed");
                return 0L;
            }
            long j11 = this.bytesRemaining;
            if (j11 == 0) {
                return -1L;
            }
            long j12 = super.read(c18231j, Math.min(j11, j10));
            if (j12 == -1) {
                Http1ExchangeCodec.this.getConnection().noNewExchanges$okhttp();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                responseBodyComplete();
                throw protocolException;
            }
            long j13 = this.bytesRemaining - j12;
            this.bytesRemaining = j13;
            if (j13 == 0) {
                responseBodyComplete();
            }
            return j12;
        }
    }

    public final class KnownLengthSink implements InterfaceC18258w0 {
        private boolean closed;
        private final C18257w timeout;

        public KnownLengthSink() {
            this.timeout = new C18257w(Http1ExchangeCodec.this.sink.timeout());
        }

        @Override // p614rp.InterfaceC18258w0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            Http1ExchangeCodec.this.detachTimeout(this.timeout);
            Http1ExchangeCodec.this.state = 3;
        }

        @Override // p614rp.InterfaceC18258w0, java.io.Flushable
        public void flush() throws IOException {
            if (this.closed) {
                return;
            }
            Http1ExchangeCodec.this.sink.flush();
        }

        @Override // p614rp.InterfaceC18258w0
        public C18264z0 timeout() {
            return this.timeout;
        }

        @Override // p614rp.InterfaceC18258w0
        public void write(C18231j c18231j, long j10) throws IOException {
            c18231j.getClass();
            if (this.closed) {
                C18248r0.m88772a("closed");
            } else {
                Util.checkOffsetAndCount(c18231j.size(), 0L, j10);
                Http1ExchangeCodec.this.sink.write(c18231j, j10);
            }
        }
    }

    public final class UnknownLengthSource extends AbstractSource {
        private boolean inputExhausted;

        public UnknownLengthSource() {
            super();
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, p614rp.InterfaceC18262y0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (getClosed()) {
                return;
            }
            if (!this.inputExhausted) {
                responseBodyComplete();
            }
            setClosed(true);
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, p614rp.InterfaceC18262y0
        public long read(C18231j c18231j, long j10) throws IOException {
            c18231j.getClass();
            if (j10 < 0) {
                C18224g.m88587a("byteCount < 0: ", j10);
                return 0L;
            }
            if (getClosed()) {
                C18248r0.m88772a("closed");
                return 0L;
            }
            if (this.inputExhausted) {
                return -1L;
            }
            long j11 = super.read(c18231j, j10);
            if (j11 != -1) {
                return j11;
            }
            this.inputExhausted = true;
            responseBodyComplete();
            return -1L;
        }
    }

    public Http1ExchangeCodec(OkHttpClient okHttpClient, RealConnection realConnection, InterfaceC18235l interfaceC18235l, InterfaceC18233k interfaceC18233k) {
        realConnection.getClass();
        interfaceC18235l.getClass();
        interfaceC18233k.getClass();
        this.client = okHttpClient;
        this.connection = realConnection;
        this.source = interfaceC18235l;
        this.sink = interfaceC18233k;
        this.headersReader = new HeadersReader(interfaceC18235l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void detachTimeout(C18257w c18257w) {
        C18264z0 c18264z0M88797a = c18257w.m88797a();
        c18257w.m88798b(C18264z0.NONE);
        c18264z0M88797a.clearDeadline();
        c18264z0M88797a.clearTimeout();
    }

    private final boolean isChunked(Response response) {
        return C19606c0.m93815H("chunked", Response.header$default(response, "Transfer-Encoding", null, 2, null), true);
    }

    private final InterfaceC18258w0 newChunkedSink() {
        if (this.state == 1) {
            this.state = 2;
            return new ChunkedSink();
        }
        C13877d.m73623a("state: ", this.state);
        return null;
    }

    private final InterfaceC18262y0 newChunkedSource(HttpUrl httpUrl) {
        if (this.state == 4) {
            this.state = 5;
            return new ChunkedSource(this, httpUrl);
        }
        C13877d.m73623a("state: ", this.state);
        return null;
    }

    private final InterfaceC18262y0 newFixedLengthSource(long j10) {
        if (this.state == 4) {
            this.state = 5;
            return new FixedLengthSource(j10);
        }
        C13877d.m73623a("state: ", this.state);
        return null;
    }

    private final InterfaceC18258w0 newKnownLengthSink() {
        if (this.state == 1) {
            this.state = 2;
            return new KnownLengthSink();
        }
        C13877d.m73623a("state: ", this.state);
        return null;
    }

    private final InterfaceC18262y0 newUnknownLengthSource() {
        if (this.state != 4) {
            C13877d.m73623a("state: ", this.state);
            return null;
        }
        this.state = 5;
        getConnection().noNewExchanges$okhttp();
        return new UnknownLengthSource();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void cancel() {
        getConnection().cancel();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public InterfaceC18258w0 createRequestBody(Request request, long j10) throws ProtocolException {
        request.getClass();
        if (request.body() != null && request.body().isDuplex()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if (isChunked(request)) {
            return newChunkedSink();
        }
        if (j10 != -1) {
            return newKnownLengthSink();
        }
        C18248r0.m88772a("Cannot stream a request body without chunked encoding or a known content length!");
        return null;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void finishRequest() {
        this.sink.flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void flushRequest() throws IOException {
        this.sink.flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public RealConnection getConnection() {
        return this.connection;
    }

    public final boolean isClosed() {
        return this.state == 6;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public InterfaceC18262y0 openResponseBodySource(Response response) {
        response.getClass();
        if (!HttpHeaders.promisesBody(response)) {
            return newFixedLengthSource(0L);
        }
        if (isChunked(response)) {
            return newChunkedSource(response.request().url());
        }
        long jHeadersContentLength = Util.headersContentLength(response);
        return jHeadersContentLength != -1 ? newFixedLengthSource(jHeadersContentLength) : newUnknownLengthSource();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public Response.Builder readResponseHeaders(boolean z10) {
        int i10 = this.state;
        if (i10 != 1 && i10 != 2 && i10 != 3) {
            C13877d.m73623a("state: ", this.state);
            return null;
        }
        try {
            StatusLine statusLine = StatusLine.Companion.parse(this.headersReader.readLine());
            Response.Builder builderHeaders = new Response.Builder().protocol(statusLine.protocol).code(statusLine.code).message(statusLine.message).headers(this.headersReader.readHeaders());
            if (z10 && statusLine.code == 100) {
                return null;
            }
            int i11 = statusLine.code;
            if (i11 == 100) {
                this.state = 3;
                return builderHeaders;
            }
            if (102 > i11 || i11 >= 200) {
                this.state = 4;
                return builderHeaders;
            }
            this.state = 3;
            return builderHeaders;
        } catch (EOFException e10) {
            throw new IOException("unexpected end of stream on " + getConnection().route().address().url().redact(), e10);
        }
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public long reportedContentLength(Response response) {
        response.getClass();
        if (!HttpHeaders.promisesBody(response)) {
            return 0L;
        }
        if (isChunked(response)) {
            return -1L;
        }
        return Util.headersContentLength(response);
    }

    public final void skipConnectBody(Response response) {
        response.getClass();
        long jHeadersContentLength = Util.headersContentLength(response);
        if (jHeadersContentLength == -1) {
            return;
        }
        InterfaceC18262y0 interfaceC18262y0NewFixedLengthSource = newFixedLengthSource(jHeadersContentLength);
        Util.skipAll(interfaceC18262y0NewFixedLengthSource, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
        interfaceC18262y0NewFixedLengthSource.close();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public Headers trailers() {
        if (this.state == 6) {
            Headers headers = this.trailers;
            return headers == null ? Util.EMPTY_HEADERS : headers;
        }
        C18248r0.m88772a("too early; can't read the trailers yet");
        return null;
    }

    public final void writeRequest(Headers headers, String str) {
        headers.getClass();
        str.getClass();
        if (this.state != 0) {
            C13877d.m73623a("state: ", this.state);
            return;
        }
        this.sink.mo88620O(str).mo88620O("\r\n");
        int size = headers.size();
        int i10 = 0;
        while (true) {
            InterfaceC18233k interfaceC18233k = this.sink;
            if (i10 >= size) {
                interfaceC18233k.mo88620O("\r\n");
                this.state = 1;
                return;
            } else {
                interfaceC18233k.mo88620O(headers.name(i10)).mo88620O(": ").mo88620O(headers.value(i10)).mo88620O("\r\n");
                i10++;
            }
        }
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public void writeRequestHeaders(Request request) {
        request.getClass();
        RequestLine requestLine = RequestLine.INSTANCE;
        Proxy.Type type = getConnection().route().proxy().type();
        type.getClass();
        writeRequest(request.headers(), requestLine.get(request, type));
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        private Companion() {
        }
    }

    private final boolean isChunked(Request request) {
        return C19606c0.m93815H("chunked", request.header("Transfer-Encoding"), true);
    }
}
