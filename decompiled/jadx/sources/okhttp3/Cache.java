package okhttp3;

import com.baidu.p055ar.C2923a0;
import com.baidu.tts.client.SpeechSynthesizer;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import jo.C15099c;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15526s;
import okhttp3.internal.Util;
import okhttp3.internal.cache.CacheRequest;
import okhttp3.internal.cache.CacheStrategy;
import okhttp3.internal.cache.DiskLruCache;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http.HttpMethod;
import okhttp3.internal.http.StatusLine;
import okhttp3.internal.p523io.FileSystem;
import okhttp3.internal.platform.Platform;
import p527oo.InterfaceC16999a;
import p614rp.AbstractC18253u;
import p614rp.AbstractC18255v;
import p614rp.C18219e0;
import p614rp.C18231j;
import p614rp.C18241o;
import p614rp.C18248r0;
import p614rp.InterfaceC18233k;
import p614rp.InterfaceC18235l;
import p614rp.InterfaceC18258w0;
import p614rp.InterfaceC18262y0;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p765yn.C20799o0;
import p765yn.C20803r;
import retrofit2.C18109a0;

/* JADX INFO: loaded from: classes5.dex */
public final class Cache implements Closeable, Flushable {
    public static final Companion Companion = new Companion(null);
    private static final int ENTRY_BODY = 1;
    private static final int ENTRY_COUNT = 2;
    private static final int ENTRY_METADATA = 0;
    private static final int VERSION = 201105;
    private final DiskLruCache cache;
    private int hitCount;
    private int networkCount;
    private int requestCount;
    private int writeAbortCount;
    private int writeSuccessCount;

    public static final class CacheResponseBody extends ResponseBody {
        private final InterfaceC18235l bodySource;
        private final String contentLength;
        private final String contentType;
        private final DiskLruCache.Snapshot snapshot;

        public CacheResponseBody(DiskLruCache.Snapshot snapshot, String str, String str2) {
            snapshot.getClass();
            this.snapshot = snapshot;
            this.contentType = str;
            this.contentLength = str2;
            this.bodySource = C18219e0.m88561d(new AbstractC18255v(snapshot.getSource(1)) { // from class: okhttp3.Cache.CacheResponseBody.1
                @Override // p614rp.AbstractC18255v, p614rp.InterfaceC18262y0, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    this.getSnapshot().close();
                    super.close();
                }
            });
        }

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            String str = this.contentLength;
            if (str != null) {
                return Util.toLongOrDefault(str, -1L);
            }
            return -1L;
        }

        @Override // okhttp3.ResponseBody
        public MediaType contentType() {
            String str = this.contentType;
            if (str != null) {
                return MediaType.Companion.parse(str);
            }
            return null;
        }

        public final DiskLruCache.Snapshot getSnapshot() {
            return this.snapshot;
        }

        @Override // okhttp3.ResponseBody
        public InterfaceC18235l source() {
            return this.bodySource;
        }
    }

    public final class RealCacheRequest implements CacheRequest {
        private final InterfaceC18258w0 body;
        private final InterfaceC18258w0 cacheOut;
        private boolean done;
        private final DiskLruCache.Editor editor;
        final /* synthetic */ Cache this$0;

        public RealCacheRequest(final Cache cache, DiskLruCache.Editor editor) {
            editor.getClass();
            this.this$0 = cache;
            this.editor = editor;
            InterfaceC18258w0 interfaceC18258w0NewSink = editor.newSink(1);
            this.cacheOut = interfaceC18258w0NewSink;
            this.body = new AbstractC18253u(interfaceC18258w0NewSink) { // from class: okhttp3.Cache.RealCacheRequest.1
                @Override // p614rp.AbstractC18253u, p614rp.InterfaceC18258w0, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    Cache cache2 = cache;
                    RealCacheRequest realCacheRequest = this;
                    synchronized (cache2) {
                        if (realCacheRequest.getDone()) {
                            return;
                        }
                        realCacheRequest.setDone(true);
                        cache2.setWriteSuccessCount$okhttp(cache2.getWriteSuccessCount$okhttp() + 1);
                        super.close();
                        this.editor.commit();
                    }
                }
            };
        }

        @Override // okhttp3.internal.cache.CacheRequest
        public void abort() {
            Cache cache = this.this$0;
            synchronized (cache) {
                if (this.done) {
                    return;
                }
                this.done = true;
                cache.setWriteAbortCount$okhttp(cache.getWriteAbortCount$okhttp() + 1);
                Util.closeQuietly(this.cacheOut);
                try {
                    this.editor.abort();
                } catch (IOException unused) {
                }
            }
        }

        @Override // okhttp3.internal.cache.CacheRequest
        public InterfaceC18258w0 body() {
            return this.body;
        }

        public final boolean getDone() {
            return this.done;
        }

        public final void setDone(boolean z10) {
            this.done = z10;
        }
    }

    /* JADX INFO: renamed from: okhttp3.Cache$urls$1 */
    public static final class C168741 implements Iterator<String>, InterfaceC16999a {
        private boolean canRemove;
        private final Iterator<DiskLruCache.Snapshot> delegate;
        private String nextUrl;

        public C168741(Cache cache) {
            this.delegate = cache.getCache$okhttp().snapshots();
        }

        @Override // java.util.Iterator
        public boolean hasNext() throws IllegalAccessException, InvocationTargetException {
            if (this.nextUrl != null) {
                return true;
            }
            this.canRemove = false;
            while (this.delegate.hasNext()) {
                try {
                    DiskLruCache.Snapshot next = this.delegate.next();
                    try {
                        continue;
                        this.nextUrl = C18219e0.m88561d(next.getSource(0)).mo88634d0();
                        C15099c.m78093a(next, null);
                        return true;
                    } catch (Throwable th2) {
                        try {
                            continue;
                            throw th2;
                        } catch (Throwable th3) {
                            C15099c.m78093a(next, th2);
                            throw th3;
                        }
                    }
                } catch (IOException unused) {
                }
            }
            return false;
        }

        @Override // java.util.Iterator
        public String next() {
            if (!hasNext()) {
                C18109a0.m88300a();
                return null;
            }
            String str = this.nextUrl;
            str.getClass();
            this.nextUrl = null;
            this.canRemove = true;
            return str;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.canRemove) {
                this.delegate.remove();
            } else {
                C18248r0.m88772a("remove() before next()");
            }
        }
    }

    public Cache(File file, long j10, FileSystem fileSystem) {
        file.getClass();
        fileSystem.getClass();
        this.cache = new DiskLruCache(fileSystem, file, VERSION, 2, j10, TaskRunner.INSTANCE);
    }

    private final void abortQuietly(DiskLruCache.Editor editor) {
        if (editor != null) {
            try {
                editor.abort();
            } catch (IOException unused) {
            }
        }
    }

    public static final String key(HttpUrl httpUrl) {
        return Companion.key(httpUrl);
    }

    /* JADX INFO: renamed from: -deprecated_directory, reason: not valid java name */
    public final File m99684deprecated_directory() {
        return this.cache.getDirectory();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.cache.close();
    }

    public final void delete() throws IOException {
        this.cache.delete();
    }

    public final File directory() {
        return this.cache.getDirectory();
    }

    public final void evictAll() throws IOException {
        this.cache.evictAll();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.cache.flush();
    }

    public final Response get$okhttp(Request request) {
        request.getClass();
        try {
            DiskLruCache.Snapshot snapshot = this.cache.get(Companion.key(request.url()));
            if (snapshot == null) {
                return null;
            }
            try {
                Entry entry = new Entry(snapshot.getSource(0));
                Response response = entry.response(snapshot);
                if (entry.matches(request, response)) {
                    return response;
                }
                ResponseBody responseBodyBody = response.body();
                if (responseBodyBody != null) {
                    Util.closeQuietly(responseBodyBody);
                }
                return null;
            } catch (IOException unused) {
                Util.closeQuietly(snapshot);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    public final DiskLruCache getCache$okhttp() {
        return this.cache;
    }

    public final int getWriteAbortCount$okhttp() {
        return this.writeAbortCount;
    }

    public final int getWriteSuccessCount$okhttp() {
        return this.writeSuccessCount;
    }

    public final synchronized int hitCount() {
        return this.hitCount;
    }

    public final void initialize() throws IOException {
        this.cache.initialize();
    }

    public final boolean isClosed() {
        return this.cache.isClosed();
    }

    public final long maxSize() {
        return this.cache.getMaxSize();
    }

    public final synchronized int networkCount() {
        return this.networkCount;
    }

    public final CacheRequest put$okhttp(Response response) throws IllegalAccessException, InvocationTargetException {
        DiskLruCache.Editor editorEdit$default;
        response.getClass();
        String strMethod = response.request().method();
        if (HttpMethod.INSTANCE.invalidatesCache(response.request().method())) {
            try {
                remove$okhttp(response.request());
            } catch (IOException unused) {
            }
            return null;
        }
        if (!C15526s.m79938b(strMethod, "GET")) {
            return null;
        }
        Companion companion = Companion;
        if (companion.hasVaryAll(response)) {
            return null;
        }
        Entry entry = new Entry(response);
        try {
            editorEdit$default = DiskLruCache.edit$default(this.cache, companion.key(response.request().url()), 0L, 2, null);
            if (editorEdit$default == null) {
                return null;
            }
            try {
                entry.writeTo(editorEdit$default);
                return new RealCacheRequest(this, editorEdit$default);
            } catch (IOException unused2) {
                abortQuietly(editorEdit$default);
                return null;
            }
        } catch (IOException unused3) {
            editorEdit$default = null;
        }
    }

    public final void remove$okhttp(Request request) throws IOException {
        request.getClass();
        this.cache.remove(Companion.key(request.url()));
    }

    public final synchronized int requestCount() {
        return this.requestCount;
    }

    public final void setWriteAbortCount$okhttp(int i10) {
        this.writeAbortCount = i10;
    }

    public final void setWriteSuccessCount$okhttp(int i10) {
        this.writeSuccessCount = i10;
    }

    public final long size() throws IOException {
        return this.cache.size();
    }

    public final synchronized void trackConditionalCacheHit$okhttp() {
        this.hitCount++;
    }

    public final synchronized void trackResponse$okhttp(CacheStrategy cacheStrategy) {
        try {
            cacheStrategy.getClass();
            this.requestCount++;
            if (cacheStrategy.getNetworkRequest() != null) {
                this.networkCount++;
            } else if (cacheStrategy.getCacheResponse() != null) {
                this.hitCount++;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void update$okhttp(Response response, Response response2) throws IllegalAccessException, InvocationTargetException {
        DiskLruCache.Editor editorEdit;
        response.getClass();
        response2.getClass();
        Entry entry = new Entry(response2);
        ResponseBody responseBodyBody = response.body();
        responseBodyBody.getClass();
        try {
            editorEdit = ((CacheResponseBody) responseBodyBody).getSnapshot().edit();
            if (editorEdit == null) {
                return;
            }
            try {
                entry.writeTo(editorEdit);
                editorEdit.commit();
            } catch (IOException unused) {
                abortQuietly(editorEdit);
            }
        } catch (IOException unused2) {
            editorEdit = null;
        }
    }

    public final Iterator<String> urls() throws IOException {
        return new C168741(this);
    }

    public final synchronized int writeAbortCount() {
        return this.writeAbortCount;
    }

    public final synchronized int writeSuccessCount() {
        return this.writeSuccessCount;
    }

    public static final class Entry {
        public static final Companion Companion = new Companion(null);
        private static final String RECEIVED_MILLIS;
        private static final String SENT_MILLIS;
        private final int code;
        private final Handshake handshake;
        private final String message;
        private final Protocol protocol;
        private final long receivedResponseMillis;
        private final String requestMethod;
        private final Headers responseHeaders;
        private final long sentRequestMillis;
        private final HttpUrl url;
        private final Headers varyHeaders;

        static {
            StringBuilder sb2 = new StringBuilder();
            Platform.Companion companion = Platform.Companion;
            sb2.append(companion.get().getPrefix());
            sb2.append("-Sent-Millis");
            SENT_MILLIS = sb2.toString();
            RECEIVED_MILLIS = companion.get().getPrefix() + "-Received-Millis";
        }

        public Entry(InterfaceC18262y0 interfaceC18262y0) throws IllegalAccessException, IOException, InvocationTargetException {
            interfaceC18262y0.getClass();
            try {
                InterfaceC18235l interfaceC18235lM88561d = C18219e0.m88561d(interfaceC18262y0);
                String strMo88634d0 = interfaceC18235lM88561d.mo88634d0();
                HttpUrl httpUrl = HttpUrl.Companion.parse(strMo88634d0);
                if (httpUrl == null) {
                    IOException iOException = new IOException("Cache corruption for " + strMo88634d0);
                    Platform.Companion.get().log("cache corruption", 5, iOException);
                    throw iOException;
                }
                this.url = httpUrl;
                this.requestMethod = interfaceC18235lM88561d.mo88634d0();
                Headers.Builder builder = new Headers.Builder();
                int int$okhttp = Cache.Companion.readInt$okhttp(interfaceC18235lM88561d);
                for (int i10 = 0; i10 < int$okhttp; i10++) {
                    builder.addLenient$okhttp(interfaceC18235lM88561d.mo88634d0());
                }
                this.varyHeaders = builder.build();
                StatusLine statusLine = StatusLine.Companion.parse(interfaceC18235lM88561d.mo88634d0());
                this.protocol = statusLine.protocol;
                this.code = statusLine.code;
                this.message = statusLine.message;
                Headers.Builder builder2 = new Headers.Builder();
                int int$okhttp2 = Cache.Companion.readInt$okhttp(interfaceC18235lM88561d);
                for (int i11 = 0; i11 < int$okhttp2; i11++) {
                    builder2.addLenient$okhttp(interfaceC18235lM88561d.mo88634d0());
                }
                String str = SENT_MILLIS;
                String str2 = builder2.get(str);
                String str3 = RECEIVED_MILLIS;
                String str4 = builder2.get(str3);
                builder2.removeAll(str);
                builder2.removeAll(str3);
                this.sentRequestMillis = str2 != null ? Long.parseLong(str2) : 0L;
                this.receivedResponseMillis = str4 != null ? Long.parseLong(str4) : 0L;
                this.responseHeaders = builder2.build();
                if (isHttps()) {
                    String strMo88634d1 = interfaceC18235lM88561d.mo88634d0();
                    if (strMo88634d1.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + strMo88634d1 + '\"');
                    }
                    this.handshake = Handshake.Companion.get(!interfaceC18235lM88561d.mo88618M0() ? TlsVersion.Companion.forJavaName(interfaceC18235lM88561d.mo88634d0()) : TlsVersion.SSL_3_0, CipherSuite.Companion.forJavaName(interfaceC18235lM88561d.mo88634d0()), readCertificateList(interfaceC18235lM88561d), readCertificateList(interfaceC18235lM88561d));
                } else {
                    this.handshake = null;
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
                C15099c.m78093a(interfaceC18262y0, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(interfaceC18262y0, th2);
                    throw th3;
                }
            }
        }

        private final boolean isHttps() {
            return C15526s.m79938b(this.url.scheme(), SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS);
        }

        private final List<Certificate> readCertificateList(InterfaceC18235l interfaceC18235l) throws IOException {
            int int$okhttp = Cache.Companion.readInt$okhttp(interfaceC18235l);
            if (int$okhttp == -1) {
                return C20803r.m97725l();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(int$okhttp);
                for (int i10 = 0; i10 < int$okhttp; i10++) {
                    String strMo88634d0 = interfaceC18235l.mo88634d0();
                    C18231j c18231j = new C18231j();
                    C18241o c18241oM88745a = C18241o.f93358d.m88745a(strMo88634d0);
                    if (c18241oM88745a == null) {
                        throw new IOException("Corrupt certificate in cache entry");
                    }
                    c18231j.mo88627Y(c18241oM88745a);
                    arrayList.add(certificateFactory.generateCertificate(c18231j.mo88662u1()));
                }
                return arrayList;
            } catch (CertificateException e10) {
                C2923a0.m12816a(e10.getMessage());
                return null;
            }
        }

        private final void writeCertList(InterfaceC18233k interfaceC18233k, List<? extends Certificate> list) throws IOException {
            try {
                interfaceC18233k.mo88661u0(list.size()).writeByte(10);
                Iterator<? extends Certificate> it = list.iterator();
                while (it.hasNext()) {
                    byte[] encoded = it.next().getEncoded();
                    C18241o.a aVar = C18241o.f93358d;
                    encoded.getClass();
                    interfaceC18233k.mo88620O(C18241o.a.m88744f(aVar, encoded, 0, 0, 3, null).mo88726a()).writeByte(10);
                }
            } catch (CertificateEncodingException e10) {
                C2923a0.m12816a(e10.getMessage());
            }
        }

        public final boolean matches(Request request, Response response) {
            request.getClass();
            response.getClass();
            return C15526s.m79938b(this.url, request.url()) && C15526s.m79938b(this.requestMethod, request.method()) && Cache.Companion.varyMatches(response, this.varyHeaders, request);
        }

        public final Response response(DiskLruCache.Snapshot snapshot) {
            snapshot.getClass();
            String str = this.responseHeaders.get("Content-Type");
            String str2 = this.responseHeaders.get("Content-Length");
            return new Response.Builder().request(new Request.Builder().url(this.url).method(this.requestMethod, null).headers(this.varyHeaders).build()).protocol(this.protocol).code(this.code).message(this.message).headers(this.responseHeaders).body(new CacheResponseBody(snapshot, str, str2)).handshake(this.handshake).sentRequestAtMillis(this.sentRequestMillis).receivedResponseAtMillis(this.receivedResponseMillis).build();
        }

        public final void writeTo(DiskLruCache.Editor editor) throws IllegalAccessException, IOException, InvocationTargetException {
            editor.getClass();
            InterfaceC18233k interfaceC18233kM88560c = C18219e0.m88560c(editor.newSink(0));
            try {
                interfaceC18233kM88560c.mo88620O(this.url.toString()).writeByte(10);
                interfaceC18233kM88560c.mo88620O(this.requestMethod).writeByte(10);
                interfaceC18233kM88560c.mo88661u0(this.varyHeaders.size()).writeByte(10);
                int size = this.varyHeaders.size();
                for (int i10 = 0; i10 < size; i10++) {
                    interfaceC18233kM88560c.mo88620O(this.varyHeaders.name(i10)).mo88620O(": ").mo88620O(this.varyHeaders.value(i10)).writeByte(10);
                }
                interfaceC18233kM88560c.mo88620O(new StatusLine(this.protocol, this.code, this.message).toString()).writeByte(10);
                interfaceC18233kM88560c.mo88661u0(this.responseHeaders.size() + 2).writeByte(10);
                int size2 = this.responseHeaders.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    interfaceC18233kM88560c.mo88620O(this.responseHeaders.name(i11)).mo88620O(": ").mo88620O(this.responseHeaders.value(i11)).writeByte(10);
                }
                interfaceC18233kM88560c.mo88620O(SENT_MILLIS).mo88620O(": ").mo88661u0(this.sentRequestMillis).writeByte(10);
                interfaceC18233kM88560c.mo88620O(RECEIVED_MILLIS).mo88620O(": ").mo88661u0(this.receivedResponseMillis).writeByte(10);
                if (isHttps()) {
                    interfaceC18233kM88560c.writeByte(10);
                    Handshake handshake = this.handshake;
                    handshake.getClass();
                    interfaceC18233kM88560c.mo88620O(handshake.cipherSuite().javaName()).writeByte(10);
                    writeCertList(interfaceC18233kM88560c, this.handshake.peerCertificates());
                    writeCertList(interfaceC18233kM88560c, this.handshake.localCertificates());
                    interfaceC18233kM88560c.mo88620O(this.handshake.tlsVersion().javaName()).writeByte(10);
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
                C15099c.m78093a(interfaceC18233kM88560c, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(interfaceC18233kM88560c, th2);
                    throw th3;
                }
            }
        }

        public static final class Companion {
            public /* synthetic */ Companion(C15509j c15509j) {
                this();
            }

            private Companion() {
            }
        }

        public Entry(Response response) {
            response.getClass();
            this.url = response.request().url();
            this.varyHeaders = Cache.Companion.varyHeaders(response);
            this.requestMethod = response.request().method();
            this.protocol = response.protocol();
            this.code = response.code();
            this.message = response.message();
            this.responseHeaders = response.headers();
            this.handshake = response.handshake();
            this.sentRequestMillis = response.sentRequestAtMillis();
            this.receivedResponseMillis = response.receivedResponseAtMillis();
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        private final Set<String> varyFields(Headers headers) {
            int size = headers.size();
            TreeSet treeSet = null;
            for (int i10 = 0; i10 < size; i10++) {
                if (C19606c0.m93815H("Vary", headers.name(i10), true)) {
                    String strValue = headers.value(i10);
                    if (treeSet == null) {
                        treeSet = new TreeSet(C19606c0.m93817J(C15518n0.f83341a));
                    }
                    Iterator it = C19614g0.m93878O0(strValue, new char[]{','}, false, 0, 6, null).iterator();
                    while (it.hasNext()) {
                        treeSet.add(C19614g0.m93920m1((String) it.next()).toString());
                    }
                }
            }
            return treeSet == null ? C20799o0.m97709d() : treeSet;
        }

        private final Headers varyHeaders(Headers headers, Headers headers2) {
            Set<String> setVaryFields = varyFields(headers2);
            if (setVaryFields.isEmpty()) {
                return Util.EMPTY_HEADERS;
            }
            Headers.Builder builder = new Headers.Builder();
            int size = headers.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strName = headers.name(i10);
                if (setVaryFields.contains(strName)) {
                    builder.add(strName, headers.value(i10));
                }
            }
            return builder.build();
        }

        public final boolean hasVaryAll(Response response) {
            response.getClass();
            return varyFields(response.headers()).contains("*");
        }

        public final String key(HttpUrl httpUrl) {
            httpUrl.getClass();
            return C18241o.f93358d.m88748d(httpUrl.toString()).m88742x().mo88735n();
        }

        public final int readInt$okhttp(InterfaceC18235l interfaceC18235l) throws IOException {
            interfaceC18235l.getClass();
            try {
                long jMo88623Q0 = interfaceC18235l.mo88623Q0();
                String strMo88634d0 = interfaceC18235l.mo88634d0();
                if (jMo88623Q0 >= 0 && jMo88623Q0 <= 2147483647L && strMo88634d0.length() <= 0) {
                    return (int) jMo88623Q0;
                }
                throw new IOException("expected an int but was \"" + jMo88623Q0 + strMo88634d0 + '\"');
            } catch (NumberFormatException e10) {
                C2923a0.m12816a(e10.getMessage());
                return 0;
            }
        }

        public final boolean varyMatches(Response response, Headers headers, Request request) {
            response.getClass();
            headers.getClass();
            request.getClass();
            Set<String> setVaryFields = varyFields(response.headers());
            if (setVaryFields != null && setVaryFields.isEmpty()) {
                return true;
            }
            for (String str : setVaryFields) {
                if (!C15526s.m79938b(headers.values(str), request.headers(str))) {
                    return false;
                }
            }
            return true;
        }

        private Companion() {
        }

        public final Headers varyHeaders(Response response) {
            response.getClass();
            Response responseNetworkResponse = response.networkResponse();
            responseNetworkResponse.getClass();
            return varyHeaders(responseNetworkResponse.request().headers(), response.headers());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Cache(File file, long j10) {
        this(file, j10, FileSystem.SYSTEM);
        file.getClass();
    }
}
