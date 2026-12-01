package p303ea;

import com.baidu.navisdk.p159ui.widget.BNWebViewClient;
import com.baidu.p055ar.C2923a0;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15518n0;
import okhttp3.CipherSuite;
import okhttp3.Handshake;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpUtils;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.TlsVersion;
import okhttp3.internal.Util;
import okhttp3.internal.cache.CacheRequest;
import okhttp3.internal.cache.DiskLruCache;
import okhttp3.internal.http.RealResponseBody;
import okhttp3.internal.http.StatusLine;
import okhttp3.internal.platform.Platform;
import p614rp.AbstractC18253u;
import p614rp.AbstractC18255v;
import p614rp.C18219e0;
import p614rp.C18231j;
import p614rp.C18241o;
import p614rp.C18264z0;
import p614rp.InterfaceC18233k;
import p614rp.InterfaceC18235l;
import p614rp.InterfaceC18258w0;
import p614rp.InterfaceC18262y0;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p739xn.C20220e;
import p739xn.C20221e0;
import p765yn.C20799o0;
import p765yn.C20803r;
import pa.C17432a;
import pa.C17433b;

/* JADX INFO: renamed from: ea.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C13323b implements Closeable, Flushable {

    /* JADX INFO: renamed from: d */
    public static final b f75066d = new b(null);

    /* JADX INFO: renamed from: a */
    public final DiskLruCache f75067a;

    /* JADX INFO: renamed from: b */
    public int f75068b;

    /* JADX INFO: renamed from: c */
    public int f75069c;

    /* JADX INFO: renamed from: ea.b$a */
    public static final class a extends ResponseBody {

        /* JADX INFO: renamed from: c */
        public final DiskLruCache.Snapshot f75070c;

        /* JADX INFO: renamed from: d */
        public final String f75071d;

        /* JADX INFO: renamed from: e */
        public final String f75072e;

        /* JADX INFO: renamed from: f */
        public final InterfaceC18235l f75073f;

        /* JADX INFO: renamed from: ea.b$a$a, reason: collision with other inner class name */
        public static final class C21704a extends AbstractC18255v {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ a f75074a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C21704a(InterfaceC18262y0 interfaceC18262y0, a aVar) {
                super(interfaceC18262y0);
                this.f75074a = aVar;
            }

            @Override // p614rp.AbstractC18255v, p614rp.InterfaceC18262y0, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                this.f75074a.getSnapshot().close();
                super.close();
            }
        }

        public a(DiskLruCache.Snapshot snapshot, String str, String str2) {
            snapshot.getClass();
            this.f75070c = snapshot;
            this.f75071d = str;
            this.f75072e = str2;
            this.f75073f = C18219e0.m88561d(new C21704a(snapshot.getSource(1), this));
        }

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            String str = this.f75072e;
            if (str != null) {
                return Util.toLongOrDefault(str, -1L);
            }
            return -1L;
        }

        @Override // okhttp3.ResponseBody
        public MediaType contentType() {
            String str = this.f75071d;
            if (str != null) {
                return MediaType.Companion.parse(str);
            }
            return null;
        }

        public final DiskLruCache.Snapshot getSnapshot() {
            return this.f75070c;
        }

        @Override // okhttp3.ResponseBody
        public InterfaceC18235l source() {
            return this.f75073f;
        }
    }

    /* JADX INFO: renamed from: ea.b$d */
    public final class d implements CacheRequest {

        /* JADX INFO: renamed from: a */
        public final DiskLruCache.Editor f75088a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC18258w0 f75089b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC18258w0 f75090c;

        /* JADX INFO: renamed from: d */
        public boolean f75091d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C13323b f75092e;

        /* JADX INFO: renamed from: ea.b$d$a */
        public static final class a extends AbstractC18253u {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C13323b f75093a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ d f75094b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C13323b c13323b, d dVar, InterfaceC18258w0 interfaceC18258w0) {
                super(interfaceC18258w0);
                this.f75093a = c13323b;
                this.f75094b = dVar;
            }

            @Override // p614rp.AbstractC18253u, p614rp.InterfaceC18258w0, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                C13323b c13323b = this.f75093a;
                d dVar = this.f75094b;
                synchronized (c13323b) {
                    if (dVar.m71715b()) {
                        return;
                    }
                    dVar.m71716c(true);
                    c13323b.m71703m(c13323b.m71700j() + 1);
                    super.close();
                    this.f75094b.f75088a.commit();
                }
            }
        }

        public d(C13323b c13323b, DiskLruCache.Editor editor) {
            editor.getClass();
            this.f75092e = c13323b;
            this.f75088a = editor;
            InterfaceC18258w0 interfaceC18258w0NewSink = editor.newSink(1);
            this.f75089b = interfaceC18258w0NewSink;
            this.f75090c = new a(c13323b, this, interfaceC18258w0NewSink);
        }

        @Override // okhttp3.internal.cache.CacheRequest
        public void abort() {
            C13323b c13323b = this.f75092e;
            synchronized (c13323b) {
                if (this.f75091d) {
                    return;
                }
                this.f75091d = true;
                c13323b.m71702l(c13323b.m71699g() + 1);
                Util.closeQuietly(this.f75089b);
                try {
                    this.f75088a.abort();
                } catch (IOException unused) {
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final boolean m71715b() {
            return this.f75091d;
        }

        @Override // okhttp3.internal.cache.CacheRequest
        public InterfaceC18258w0 body() {
            return this.f75090c;
        }

        /* JADX INFO: renamed from: c */
        public final void m71716c(boolean z10) {
            this.f75091d = z10;
        }
    }

    /* JADX INFO: renamed from: ea.b$e */
    public static final class e implements InterfaceC18262y0 {

        /* JADX INFO: renamed from: a */
        public boolean f75095a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC18235l f75096b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ CacheRequest f75097c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC18233k f75098d;

        public e(InterfaceC18235l interfaceC18235l, CacheRequest cacheRequest, InterfaceC18233k interfaceC18233k) {
            this.f75096b = interfaceC18235l;
            this.f75097c = cacheRequest;
            this.f75098d = interfaceC18233k;
        }

        @Override // p614rp.InterfaceC18262y0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f75095a && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                this.f75095a = true;
                this.f75097c.abort();
            }
            this.f75096b.close();
        }

        @Override // p614rp.InterfaceC18262y0
        public long read(C18231j c18231j, long j10) throws IOException {
            c18231j.getClass();
            try {
                long j11 = this.f75096b.read(c18231j, j10);
                if (j11 != -1) {
                    c18231j.m88651m(this.f75098d.mo88656q(), c18231j.size() - j11, j11);
                    this.f75098d.mo88608E();
                    return j11;
                }
                if (!this.f75095a) {
                    this.f75095a = true;
                    this.f75098d.close();
                }
                return -1L;
            } catch (IOException e10) {
                if (this.f75095a) {
                    throw e10;
                }
                this.f75095a = true;
                this.f75097c.abort();
                throw e10;
            }
        }

        @Override // p614rp.InterfaceC18262y0
        public C18264z0 timeout() {
            return this.f75096b.timeout();
        }
    }

    public C13323b(DiskLruCache diskLruCache) {
        diskLruCache.getClass();
        this.f75067a = diskLruCache;
    }

    /* JADX INFO: renamed from: c */
    public final void m71697c(DiskLruCache.Editor editor) {
        if (editor != null) {
            try {
                editor.abort();
            } catch (IOException unused) {
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f75067a.close();
    }

    /* JADX INFO: renamed from: d */
    public final Response m71698d(Request request) {
        request.getClass();
        try {
            DiskLruCache.Snapshot snapshot = this.f75067a.get(f75066d.m71704a(request));
            if (snapshot == null) {
                return null;
            }
            try {
                Response responseM71711c = new c(snapshot.getSource(0)).m71711c(snapshot, request.body());
                C17433b c17433b = (C17433b) request.tag(C17433b.class);
                Long lValueOf = c17433b != null ? Long.valueOf(c17433b.m85259f()) : null;
                if (lValueOf == null || System.currentTimeMillis() - responseM71711c.receivedResponseAtMillis() <= lValueOf.longValue()) {
                    return responseM71711c.newBuilder().request(request).build();
                }
                return null;
            } catch (IOException unused) {
                Util.closeQuietly(snapshot);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.f75067a.flush();
    }

    /* JADX INFO: renamed from: g */
    public final int m71699g() {
        return this.f75069c;
    }

    /* JADX INFO: renamed from: j */
    public final int m71700j() {
        return this.f75068b;
    }

    /* JADX INFO: renamed from: k */
    public final Response m71701k(Response response) throws Throwable {
        DiskLruCache.Editor editorEdit$default;
        d dVar;
        response.getClass();
        if (response.isSuccessful()) {
            c cVar = new c(response);
            try {
                editorEdit$default = DiskLruCache.edit$default(this.f75067a, f75066d.m71704a(response.request()), 0L, 2, null);
                if (editorEdit$default != null) {
                    try {
                        cVar.m71713e(editorEdit$default);
                        dVar = new d(this, editorEdit$default);
                    } catch (IOException unused) {
                        m71697c(editorEdit$default);
                        dVar = null;
                    }
                    if (dVar != null) {
                        InterfaceC18233k interfaceC18233kM88560c = C18219e0.m88560c(dVar.body());
                        ResponseBody responseBodyBody = response.body();
                        if (responseBodyBody != null) {
                            return response.newBuilder().body(new RealResponseBody(Response.header$default(response, "Content-Type", null, 2, null), responseBodyBody.contentLength(), C18219e0.m88561d(new e(responseBodyBody.source(), dVar, interfaceC18233kM88560c)))).build();
                        }
                    }
                }
            } catch (IOException unused2) {
                editorEdit$default = null;
            }
        }
        return response;
    }

    /* JADX INFO: renamed from: l */
    public final void m71702l(int i10) {
        this.f75069c = i10;
    }

    /* JADX INFO: renamed from: m */
    public final void m71703m(int i10) {
        this.f75068b = i10;
    }

    /* JADX INFO: renamed from: ea.b$c */
    public static final class c {

        /* JADX INFO: renamed from: k */
        public static final a f75075k = new a(null);

        /* JADX INFO: renamed from: l */
        public static final String f75076l;

        /* JADX INFO: renamed from: m */
        public static final String f75077m;

        /* JADX INFO: renamed from: a */
        public final String f75078a;

        /* JADX INFO: renamed from: b */
        public final Headers f75079b;

        /* JADX INFO: renamed from: c */
        public final String f75080c;

        /* JADX INFO: renamed from: d */
        public final Protocol f75081d;

        /* JADX INFO: renamed from: e */
        public final int f75082e;

        /* JADX INFO: renamed from: f */
        public final String f75083f;

        /* JADX INFO: renamed from: g */
        public final Headers f75084g;

        /* JADX INFO: renamed from: h */
        public final Handshake f75085h;

        /* JADX INFO: renamed from: i */
        public final long f75086i;

        /* JADX INFO: renamed from: j */
        public final long f75087j;

        static {
            StringBuilder sb2 = new StringBuilder();
            Platform.Companion companion = Platform.Companion;
            sb2.append(companion.get().getPrefix());
            sb2.append("-Sent-Millis");
            f75076l = sb2.toString();
            f75077m = companion.get().getPrefix() + "-Received-Millis";
        }

        public c(InterfaceC18262y0 interfaceC18262y0) throws IOException {
            interfaceC18262y0.getClass();
            try {
                InterfaceC18235l interfaceC18235lM88561d = C18219e0.m88561d(interfaceC18262y0);
                this.f75078a = interfaceC18235lM88561d.mo88634d0();
                this.f75080c = interfaceC18235lM88561d.mo88634d0();
                Headers.Builder builder = new Headers.Builder();
                int iM71705b = C13323b.f75066d.m71705b(interfaceC18235lM88561d);
                for (int i10 = 0; i10 < iM71705b; i10++) {
                    OkHttpUtils.addLenient(builder, interfaceC18235lM88561d.mo88634d0());
                }
                this.f75079b = builder.build();
                StatusLine statusLine = StatusLine.Companion.parse(interfaceC18235lM88561d.mo88634d0());
                this.f75081d = statusLine.protocol;
                this.f75082e = statusLine.code;
                this.f75083f = statusLine.message;
                Headers.Builder builder2 = new Headers.Builder();
                int iM71705b2 = C13323b.f75066d.m71705b(interfaceC18235lM88561d);
                for (int i11 = 0; i11 < iM71705b2; i11++) {
                    OkHttpUtils.addLenient(builder2, interfaceC18235lM88561d.mo88634d0());
                }
                String str = f75076l;
                String str2 = builder2.get(str);
                String str3 = f75077m;
                String str4 = builder2.get(str3);
                builder2.removeAll(str);
                builder2.removeAll(str3);
                this.f75086i = str2 != null ? Long.parseLong(str2) : 0L;
                this.f75087j = str4 != null ? Long.parseLong(str4) : 0L;
                this.f75084g = builder2.build();
                if (m71709a()) {
                    String strMo88634d0 = interfaceC18235lM88561d.mo88634d0();
                    if (strMo88634d0.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + strMo88634d0 + '\"');
                    }
                    this.f75085h = Handshake.Companion.get(!interfaceC18235lM88561d.mo88618M0() ? TlsVersion.Companion.forJavaName(interfaceC18235lM88561d.mo88634d0()) : TlsVersion.SSL_3_0, CipherSuite.Companion.forJavaName(interfaceC18235lM88561d.mo88634d0()), m71710b(interfaceC18235lM88561d), m71710b(interfaceC18235lM88561d));
                } else {
                    this.f75085h = null;
                }
                interfaceC18262y0.close();
            } catch (Throwable th2) {
                interfaceC18262y0.close();
                throw th2;
            }
        }

        /* JADX INFO: renamed from: a */
        public final boolean m71709a() {
            return C19606c0.m93828U(this.f75078a, BNWebViewClient.URL_HTTPS_PREFIX, false, 2, null);
        }

        /* JADX INFO: renamed from: b */
        public final List<Certificate> m71710b(InterfaceC18235l interfaceC18235l) throws IOException {
            int iM71705b = C13323b.f75066d.m71705b(interfaceC18235l);
            if (iM71705b == -1) {
                return C20803r.m97725l();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(iM71705b);
                for (int i10 = 0; i10 < iM71705b; i10++) {
                    String strMo88634d0 = interfaceC18235l.mo88634d0();
                    C18231j c18231j = new C18231j();
                    C18241o c18241oM88745a = C18241o.f93358d.m88745a(strMo88634d0);
                    c18241oM88745a.getClass();
                    c18231j.mo88627Y(c18241oM88745a);
                    arrayList.add(certificateFactory.generateCertificate(c18231j.mo88662u1()));
                }
                return arrayList;
            } catch (CertificateException e10) {
                C2923a0.m12816a(e10.getMessage());
                return null;
            }
        }

        /* JADX INFO: renamed from: c */
        public final Response m71711c(DiskLruCache.Snapshot snapshot, RequestBody requestBody) {
            snapshot.getClass();
            String str = this.f75084g.get("Content-Type");
            String str2 = this.f75084g.get("Content-Length");
            Response.Builder builderReceivedResponseAtMillis = new Response.Builder().request(new Request.Builder().url(this.f75078a).method(this.f75080c, requestBody).headers(this.f75079b).build()).protocol(this.f75081d).code(this.f75082e).message(this.f75083f).headers(this.f75084g).handshake(this.f75085h).sentRequestAtMillis(this.f75086i).receivedResponseAtMillis(this.f75087j);
            return builderReceivedResponseAtMillis.cacheResponse(builderReceivedResponseAtMillis.build()).body(new a(snapshot, str, str2)).build();
        }

        /* JADX INFO: renamed from: d */
        public final void m71712d(InterfaceC18233k interfaceC18233k, List<? extends Certificate> list) throws IOException {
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

        /* JADX INFO: renamed from: e */
        public final void m71713e(DiskLruCache.Editor editor) throws Throwable {
            C20221e0 c20221e0;
            editor.getClass();
            InterfaceC18233k interfaceC18233kM88560c = C18219e0.m88560c(editor.newSink(0));
            Throwable th2 = null;
            try {
                interfaceC18233kM88560c.mo88620O(this.f75078a).writeByte(10);
                interfaceC18233kM88560c.mo88620O(this.f75080c).writeByte(10);
                interfaceC18233kM88560c.mo88661u0(this.f75079b.size()).writeByte(10);
                int size = this.f75079b.size();
                for (int i10 = 0; i10 < size; i10++) {
                    interfaceC18233kM88560c.mo88620O(this.f75079b.name(i10)).mo88620O(": ").mo88620O(this.f75079b.value(i10)).writeByte(10);
                }
                interfaceC18233kM88560c.mo88620O(new StatusLine(this.f75081d, this.f75082e, this.f75083f).toString()).writeByte(10);
                interfaceC18233kM88560c.mo88661u0(this.f75084g.size() + 2).writeByte(10);
                int size2 = this.f75084g.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    interfaceC18233kM88560c.mo88620O(this.f75084g.name(i11)).mo88620O(": ").mo88620O(this.f75084g.value(i11)).writeByte(10);
                }
                interfaceC18233kM88560c.mo88620O(f75076l).mo88620O(": ").mo88661u0(this.f75086i).writeByte(10);
                interfaceC18233kM88560c.mo88620O(f75077m).mo88620O(": ").mo88661u0(this.f75087j).writeByte(10);
                if (m71709a()) {
                    interfaceC18233kM88560c.writeByte(10);
                    Handshake handshake = this.f75085h;
                    handshake.getClass();
                    interfaceC18233kM88560c.mo88620O(handshake.cipherSuite().javaName()).writeByte(10);
                    m71712d(interfaceC18233kM88560c, this.f75085h.peerCertificates());
                    m71712d(interfaceC18233kM88560c, this.f75085h.localCertificates());
                    interfaceC18233kM88560c.mo88620O(this.f75085h.tlsVersion().javaName()).writeByte(10);
                }
                c20221e0 = C20221e0.f100007a;
            } catch (Throwable th3) {
                th2 = th3;
                c20221e0 = null;
            }
            if (interfaceC18233kM88560c != null) {
                try {
                    interfaceC18233kM88560c.close();
                } catch (Throwable th4) {
                    if (th2 == null) {
                        th2 = th4;
                    } else {
                        C20220e.m95598a(th2, th4);
                    }
                }
            }
            if (th2 != null) {
                throw th2;
            }
            c20221e0.getClass();
        }

        /* JADX INFO: renamed from: ea.b$c$a */
        public static final class a {
            public /* synthetic */ a(C15509j c15509j) {
                this();
            }

            public a() {
            }
        }

        public c(Response response) {
            response.getClass();
            this.f75078a = response.request().url().toString();
            this.f75079b = C13323b.f75066d.m71708e(response);
            this.f75080c = response.request().method();
            this.f75081d = response.protocol();
            this.f75082e = response.code();
            this.f75083f = response.message();
            this.f75084g = response.headers();
            this.f75085h = response.handshake();
            this.f75086i = response.sentRequestAtMillis();
            this.f75087j = response.receivedResponseAtMillis();
        }
    }

    /* JADX INFO: renamed from: ea.b$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m71704a(Request request) {
            request.getClass();
            C17432a c17432a = (C17432a) request.tag(C17432a.class);
            String strM85253d = c17432a != null ? c17432a.m85253d() : null;
            if (strM85253d == null) {
                strM85253d = request.method() + request.url();
            }
            return C18241o.f93358d.m88748d(strM85253d).m88717D().mo88735n();
        }

        /* JADX INFO: renamed from: b */
        public final int m71705b(InterfaceC18235l interfaceC18235l) throws IOException {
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

        /* JADX INFO: renamed from: c */
        public final Set<String> m71706c(Headers headers) {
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

        /* JADX INFO: renamed from: d */
        public final Headers m71707d(Headers headers, Headers headers2) {
            Set<String> setM71706c = m71706c(headers2);
            if (setM71706c.isEmpty()) {
                return Util.EMPTY_HEADERS;
            }
            Headers.Builder builder = new Headers.Builder();
            int size = headers.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strName = headers.name(i10);
                if (setM71706c.contains(strName)) {
                    builder.add(strName, headers.value(i10));
                }
            }
            return builder.build();
        }

        /* JADX INFO: renamed from: e */
        public final Headers m71708e(Response response) {
            response.getClass();
            Response responseNetworkResponse = response.networkResponse();
            responseNetworkResponse.getClass();
            return m71707d(responseNetworkResponse.request().headers(), response.headers());
        }

        public b() {
        }
    }
}
