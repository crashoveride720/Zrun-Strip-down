package okhttp3;

import android.support.v4.media.session.PlaybackStateCompat;
import com.baidu.mapapi.http.HttpClient;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import okhttp3.internal.http1.HeadersReader;
import p614rp.C18219e0;
import p614rp.C18224g;
import p614rp.C18231j;
import p614rp.C18232j0;
import p614rp.C18241o;
import p614rp.C18248r0;
import p614rp.C18264z0;
import p614rp.InterfaceC18235l;
import p614rp.InterfaceC18262y0;

/* JADX INFO: loaded from: classes5.dex */
public final class MultipartReader implements Closeable {
    public static final Companion Companion = new Companion(null);
    private static final C18232j0 afterBoundaryOptions;
    private final String boundary;
    private boolean closed;
    private final C18241o crlfDashDashBoundary;
    private PartSource currentPart;
    private final C18241o dashDashBoundary;
    private boolean noMoreParts;
    private int partCount;
    private final InterfaceC18235l source;

    public static final class Part implements Closeable {
        private final InterfaceC18235l body;
        private final Headers headers;

        public Part(Headers headers, InterfaceC18235l interfaceC18235l) {
            headers.getClass();
            interfaceC18235l.getClass();
            this.headers = headers;
            this.body = interfaceC18235l;
        }

        public final InterfaceC18235l body() {
            return this.body;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.body.close();
        }

        public final Headers headers() {
            return this.headers;
        }
    }

    public final class PartSource implements InterfaceC18262y0 {
        private final C18264z0 timeout = new C18264z0();

        public PartSource() {
        }

        @Override // p614rp.InterfaceC18262y0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (C15526s.m79938b(MultipartReader.this.currentPart, this)) {
                MultipartReader.this.currentPart = null;
            }
        }

        @Override // p614rp.InterfaceC18262y0
        public long read(C18231j c18231j, long j10) {
            c18231j.getClass();
            if (j10 < 0) {
                C18224g.m88587a("byteCount < 0: ", j10);
                return 0L;
            }
            if (!C15526s.m79938b(MultipartReader.this.currentPart, this)) {
                C18248r0.m88772a("closed");
                return 0L;
            }
            C18264z0 c18264z0Timeout = MultipartReader.this.source.timeout();
            C18264z0 c18264z0 = this.timeout;
            MultipartReader multipartReader = MultipartReader.this;
            long jTimeoutNanos = c18264z0Timeout.timeoutNanos();
            long jM88806a = C18264z0.Companion.m88806a(c18264z0.timeoutNanos(), c18264z0Timeout.timeoutNanos());
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            c18264z0Timeout.timeout(jM88806a, timeUnit);
            if (!c18264z0Timeout.hasDeadline()) {
                if (c18264z0.hasDeadline()) {
                    c18264z0Timeout.deadlineNanoTime(c18264z0.deadlineNanoTime());
                }
                try {
                    long jCurrentPartBytesRemaining = multipartReader.currentPartBytesRemaining(j10);
                    return jCurrentPartBytesRemaining == 0 ? -1L : multipartReader.source.read(c18231j, jCurrentPartBytesRemaining);
                } finally {
                    c18264z0Timeout.timeout(jTimeoutNanos, timeUnit);
                    if (c18264z0.hasDeadline()) {
                        c18264z0Timeout.clearDeadline();
                    }
                }
            }
            long jDeadlineNanoTime = c18264z0Timeout.deadlineNanoTime();
            if (c18264z0.hasDeadline()) {
                c18264z0Timeout.deadlineNanoTime(Math.min(c18264z0Timeout.deadlineNanoTime(), c18264z0.deadlineNanoTime()));
            }
            try {
                long jCurrentPartBytesRemaining2 = multipartReader.currentPartBytesRemaining(j10);
                return jCurrentPartBytesRemaining2 == 0 ? -1L : multipartReader.source.read(c18231j, jCurrentPartBytesRemaining2);
            } finally {
                c18264z0Timeout.timeout(jTimeoutNanos, timeUnit);
                if (c18264z0.hasDeadline()) {
                    c18264z0Timeout.deadlineNanoTime(jDeadlineNanoTime);
                }
            }
        }

        @Override // p614rp.InterfaceC18262y0
        public C18264z0 timeout() {
            return this.timeout;
        }
    }

    static {
        C18232j0.a aVar = C18232j0.f93344d;
        C18241o.a aVar2 = C18241o.f93358d;
        afterBoundaryOptions = aVar.m88686d(aVar2.m88748d("\r\n"), aVar2.m88748d(HttpClient.ENDFLAG), aVar2.m88748d(" "), aVar2.m88748d("\t"));
    }

    public MultipartReader(InterfaceC18235l interfaceC18235l, String str) throws IOException {
        interfaceC18235l.getClass();
        str.getClass();
        this.source = interfaceC18235l;
        this.boundary = str;
        this.dashDashBoundary = new C18231j().mo88620O(HttpClient.ENDFLAG).mo88620O(str).mo88633c1();
        this.crlfDashDashBoundary = new C18231j().mo88620O("\r\n--").mo88620O(str).mo88633c1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long currentPartBytesRemaining(long j10) throws IOException {
        this.source.mo88659s0(this.crlfDashDashBoundary.m88719F());
        long jMo88648k0 = this.source.mo88656q().mo88648k0(this.crlfDashDashBoundary);
        return jMo88648k0 == -1 ? Math.min(j10, (this.source.mo88656q().size() - ((long) this.crlfDashDashBoundary.m88719F())) + 1) : Math.min(j10, jMo88648k0);
    }

    public final String boundary() {
        return this.boundary;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.currentPart = null;
        this.source.close();
    }

    public final Part nextPart() throws IOException {
        InterfaceC18235l interfaceC18235l;
        if (this.closed) {
            C18248r0.m88772a("closed");
            return null;
        }
        if (this.noMoreParts) {
            return null;
        }
        if (this.partCount == 0 && this.source.mo88619N0(0L, this.dashDashBoundary)) {
            this.source.skip(this.dashDashBoundary.m88719F());
        } else {
            while (true) {
                long jCurrentPartBytesRemaining = currentPartBytesRemaining(PlaybackStateCompat.ACTION_PLAY_FROM_URI);
                interfaceC18235l = this.source;
                if (jCurrentPartBytesRemaining == 0) {
                    break;
                }
                interfaceC18235l.skip(jCurrentPartBytesRemaining);
            }
            interfaceC18235l.skip(this.crlfDashDashBoundary.m88719F());
        }
        boolean z10 = false;
        while (true) {
            int iMo88635d1 = this.source.mo88635d1(afterBoundaryOptions);
            if (iMo88635d1 == -1) {
                throw new ProtocolException("unexpected characters after boundary");
            }
            if (iMo88635d1 == 0) {
                this.partCount++;
                Headers headers = new HeadersReader(this.source).readHeaders();
                PartSource partSource = new PartSource();
                this.currentPart = partSource;
                return new Part(headers, C18219e0.m88561d(partSource));
            }
            if (iMo88635d1 == 1) {
                if (z10) {
                    throw new ProtocolException("unexpected characters after boundary");
                }
                if (this.partCount == 0) {
                    throw new ProtocolException("expected at least 1 part");
                }
                this.noMoreParts = true;
                return null;
            }
            if (iMo88635d1 == 2 || iMo88635d1 == 3) {
                z10 = true;
            }
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        public final C18232j0 getAfterBoundaryOptions() {
            return MultipartReader.afterBoundaryOptions;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MultipartReader(ResponseBody responseBody) throws IOException {
        String strParameter;
        responseBody.getClass();
        InterfaceC18235l interfaceC18235lSource = responseBody.source();
        MediaType mediaTypeContentType = responseBody.contentType();
        if (mediaTypeContentType != null && (strParameter = mediaTypeContentType.parameter("boundary")) != null) {
            this(interfaceC18235lSource, strParameter);
            return;
        }
        throw new ProtocolException("expected the Content-Type to have a boundary parameter");
    }
}
