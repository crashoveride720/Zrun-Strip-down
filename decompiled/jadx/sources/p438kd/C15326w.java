package p438kd;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.tts.client.SpeechSynthesizer;
import com.efs.sdk.base.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import kg.AbstractC15348b0;
import kg.AbstractC15395t;
import kg.C15361f1;
import p416jg.InterfaceC14893p;
import p456ld.C15678a;
import p456ld.C15703m0;
import p456ld.C15710s;

/* JADX INFO: renamed from: kd.w */
/* JADX INFO: loaded from: classes3.dex */
public class C15326w extends AbstractC15302f implements InterfaceC15295b0 {

    /* JADX INFO: renamed from: e */
    public final boolean f82865e;

    /* JADX INFO: renamed from: f */
    public final int f82866f;

    /* JADX INFO: renamed from: g */
    public final int f82867g;

    /* JADX INFO: renamed from: h */
    public final String f82868h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC15295b0.f f82869i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC15295b0.f f82870j;

    /* JADX INFO: renamed from: k */
    public final boolean f82871k;

    /* JADX INFO: renamed from: l */
    public InterfaceC14893p<String> f82872l;

    /* JADX INFO: renamed from: m */
    public C15321r f82873m;

    /* JADX INFO: renamed from: n */
    public HttpURLConnection f82874n;

    /* JADX INFO: renamed from: o */
    public InputStream f82875o;

    /* JADX INFO: renamed from: p */
    public boolean f82876p;

    /* JADX INFO: renamed from: q */
    public int f82877q;

    /* JADX INFO: renamed from: r */
    public long f82878r;

    /* JADX INFO: renamed from: s */
    public long f82879s;

    /* JADX INFO: renamed from: kd.w$b */
    public static final class b implements InterfaceC15295b0.b {

        /* JADX INFO: renamed from: b */
        public InterfaceC15313k0 f82881b;

        /* JADX INFO: renamed from: c */
        public InterfaceC14893p<String> f82882c;

        /* JADX INFO: renamed from: d */
        public String f82883d;

        /* JADX INFO: renamed from: g */
        public boolean f82886g;

        /* JADX INFO: renamed from: h */
        public boolean f82887h;

        /* JADX INFO: renamed from: a */
        public final InterfaceC15295b0.f f82880a = new InterfaceC15295b0.f();

        /* JADX INFO: renamed from: e */
        public int f82884e = 8000;

        /* JADX INFO: renamed from: f */
        public int f82885f = 8000;

        @Override // p438kd.InterfaceC15317n.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C15326w mo79147a() {
            C15326w c15326w = new C15326w(this.f82883d, this.f82884e, this.f82885f, this.f82886g, this.f82880a, this.f82882c, this.f82887h);
            InterfaceC15313k0 interfaceC15313k0 = this.f82881b;
            if (interfaceC15313k0 != null) {
                c15326w.mo79196m(interfaceC15313k0);
            }
            return c15326w;
        }

        /* JADX INFO: renamed from: c */
        public b m79271c(String str) {
            this.f82883d = str;
            return this;
        }
    }

    /* JADX INFO: renamed from: kd.w$c */
    public static class c extends AbstractC15395t<String, List<String>> {

        /* JADX INFO: renamed from: a */
        public final Map<String, List<String>> f82888a;

        public c(Map<String, List<String>> map) {
            this.f82888a = map;
        }

        /* JADX INFO: renamed from: l */
        public static /* synthetic */ boolean m79272l(String str) {
            return str != null;
        }

        /* JADX INFO: renamed from: n */
        public static /* synthetic */ boolean m79273n(Map.Entry entry) {
            return entry.getKey() != null;
        }

        @Override // kg.AbstractC15397u
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map<String, List<String>> mo84190b() {
            return this.f82888a;
        }

        @Override // kg.AbstractC15395t, java.util.Map
        public boolean containsKey(Object obj) {
            return obj != null && super.containsKey(obj);
        }

        @Override // java.util.Map
        public boolean containsValue(Object obj) {
            return super.m79681c(obj);
        }

        @Override // kg.AbstractC15395t, java.util.Map
        public Set<Map.Entry<String, List<String>>> entrySet() {
            return C15361f1.m79464b(super.entrySet(), new InterfaceC14893p() { // from class: kd.y
                @Override // p416jg.InterfaceC14893p
                public final boolean apply(Object obj) {
                    return C15326w.c.m79273n((Map.Entry) obj);
                }
            });
        }

        @Override // java.util.Map
        public boolean equals(Object obj) {
            return obj != null && super.m79682d(obj);
        }

        @Override // java.util.Map
        public int hashCode() {
            return super.m79683f();
        }

        @Override // kg.AbstractC15395t, java.util.Map
        public boolean isEmpty() {
            return super.isEmpty() || (super.size() == 1 && super.containsKey(null));
        }

        @Override // kg.AbstractC15395t, java.util.Map
        public Set<String> keySet() {
            return C15361f1.m79464b(super.keySet(), new InterfaceC14893p() { // from class: kd.x
                @Override // p416jg.InterfaceC14893p
                public final boolean apply(Object obj) {
                    return C15326w.c.m79272l((String) obj);
                }
            });
        }

        @Override // kg.AbstractC15395t, java.util.Map
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public List<String> get(Object obj) {
            if (obj == null) {
                return null;
            }
            return (List) super.get(obj);
        }

        @Override // kg.AbstractC15395t, java.util.Map
        public int size() {
            return super.size() - (super.containsKey(null) ? 1 : 0);
        }
    }

    public C15326w(String str, int i10, int i11, boolean z10, InterfaceC15295b0.f fVar, InterfaceC14893p<String> interfaceC14893p, boolean z11) {
        super(true);
        this.f82868h = str;
        this.f82866f = i10;
        this.f82867g = i11;
        this.f82865e = z10;
        this.f82869i = fVar;
        this.f82872l = interfaceC14893p;
        this.f82870j = new InterfaceC15295b0.f();
        this.f82871k = z11;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m79261t(HttpURLConnection httpURLConnection) {
        return Constants.CP_GZIP.equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    /* JADX INFO: renamed from: w */
    public static void m79262w(HttpURLConnection httpURLConnection, long j10) {
        int i10;
        if (httpURLConnection == null || (i10 = C15703m0.f83822a) < 19 || i10 > 20) {
            return;
        }
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (j10 == -1) {
                if (inputStream.read() == -1) {
                    return;
                }
            } else if (j10 <= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH) {
                return;
            }
            String name = inputStream.getClass().getName();
            if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                Method declaredMethod = ((Class) C15678a.m80393e(inputStream.getClass().getSuperclass())).getDeclaredMethod("unexpectedEndOfInput", null);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, null);
            }
        } catch (Exception unused) {
        }
    }

    @Override // p438kd.InterfaceC15317n
    /* JADX INFO: renamed from: c */
    public Map<String, List<String>> mo79212c() {
        HttpURLConnection httpURLConnection = this.f82874n;
        return httpURLConnection == null ? AbstractC15348b0.m79337p() : new c(httpURLConnection.getHeaderFields());
    }

    @Override // p438kd.InterfaceC15317n
    public void close() throws InterfaceC15295b0.c {
        try {
            InputStream inputStream = this.f82875o;
            if (inputStream != null) {
                long j10 = this.f82878r;
                long j11 = -1;
                if (j10 != -1) {
                    j11 = j10 - this.f82879s;
                }
                m79262w(this.f82874n, j11);
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    throw new InterfaceC15295b0.c(e10, (C15321r) C15703m0.m80634j(this.f82873m), 2000, 3);
                }
            }
            this.f82875o = null;
            m79263r();
            if (this.f82876p) {
                this.f82876p = false;
                m79198o();
            }
        } catch (Throwable th2) {
            this.f82875o = null;
            m79263r();
            if (this.f82876p) {
                this.f82876p = false;
                m79198o();
            }
            throw th2;
        }
    }

    @Override // p438kd.InterfaceC15317n
    public Uri getUri() {
        HttpURLConnection httpURLConnection = this.f82874n;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // p438kd.InterfaceC15317n
    /* JADX INFO: renamed from: l */
    public long mo79138l(C15321r c15321r) throws InterfaceC15295b0.c {
        byte[] bArrM80594J0;
        this.f82873m = c15321r;
        long j10 = 0;
        this.f82879s = 0L;
        this.f82878r = 0L;
        m79199p(c15321r);
        try {
            HttpURLConnection httpURLConnectionM79266v = m79266v(c15321r);
            this.f82874n = httpURLConnectionM79266v;
            this.f82877q = httpURLConnectionM79266v.getResponseCode();
            String responseMessage = httpURLConnectionM79266v.getResponseMessage();
            int i10 = this.f82877q;
            if (i10 < 200 || i10 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionM79266v.getHeaderFields();
                if (this.f82877q == 416) {
                    if (c15321r.f82801g == C15297c0.m79153c(httpURLConnectionM79266v.getHeaderField("Content-Range"))) {
                        this.f82876p = true;
                        m79200q(c15321r);
                        long j11 = c15321r.f82802h;
                        if (j11 != -1) {
                            return j11;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionM79266v.getErrorStream();
                try {
                    bArrM80594J0 = errorStream != null ? C15703m0.m80594J0(errorStream) : C15703m0.f83827f;
                } catch (IOException unused) {
                    bArrM80594J0 = C15703m0.f83827f;
                }
                byte[] bArr = bArrM80594J0;
                m79263r();
                throw new InterfaceC15295b0.e(this.f82877q, responseMessage, this.f82877q == 416 ? new C15318o(2008) : null, headerFields, c15321r, bArr);
            }
            String contentType = httpURLConnectionM79266v.getContentType();
            InterfaceC14893p<String> interfaceC14893p = this.f82872l;
            if (interfaceC14893p != null && !interfaceC14893p.apply(contentType)) {
                m79263r();
                throw new InterfaceC15295b0.d(contentType, c15321r);
            }
            if (this.f82877q == 200) {
                long j12 = c15321r.f82801g;
                if (j12 != 0) {
                    j10 = j12;
                }
            }
            boolean zM79261t = m79261t(httpURLConnectionM79266v);
            if (zM79261t) {
                this.f82878r = c15321r.f82802h;
            } else {
                long j13 = c15321r.f82802h;
                if (j13 != -1) {
                    this.f82878r = j13;
                } else {
                    long jM79152b = C15297c0.m79152b(httpURLConnectionM79266v.getHeaderField("Content-Length"), httpURLConnectionM79266v.getHeaderField("Content-Range"));
                    this.f82878r = jM79152b != -1 ? jM79152b - j10 : -1L;
                }
            }
            try {
                this.f82875o = httpURLConnectionM79266v.getInputStream();
                if (zM79261t) {
                    this.f82875o = new GZIPInputStream(this.f82875o);
                }
                this.f82876p = true;
                m79200q(c15321r);
                try {
                    m79269z(j10, c15321r);
                    return this.f82878r;
                } catch (IOException e10) {
                    m79263r();
                    if (e10 instanceof InterfaceC15295b0.c) {
                        throw ((InterfaceC15295b0.c) e10);
                    }
                    throw new InterfaceC15295b0.c(e10, c15321r, 2000, 1);
                }
            } catch (IOException e11) {
                m79263r();
                throw new InterfaceC15295b0.c(e11, c15321r, 2000, 1);
            }
        } catch (IOException e12) {
            m79263r();
            throw InterfaceC15295b0.c.m79149c(e12, c15321r, 1);
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m79263r() {
        HttpURLConnection httpURLConnection = this.f82874n;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e10) {
                C15710s.m80712d("DefaultHttpDataSource", "Unexpected error while disconnecting", e10);
            }
            this.f82874n = null;
        }
    }

    @Override // p438kd.InterfaceC15314l
    public int read(byte[] bArr, int i10, int i11) throws InterfaceC15295b0.c {
        try {
            return m79268y(bArr, i10, i11);
        } catch (IOException e10) {
            throw InterfaceC15295b0.c.m79149c(e10, (C15321r) C15703m0.m80634j(this.f82873m), 2);
        }
    }

    /* JADX INFO: renamed from: s */
    public final URL m79264s(URL url, String str, C15321r c15321r) throws InterfaceC15295b0.c {
        if (str == null) {
            throw new InterfaceC15295b0.c("Null location redirect", c15321r, 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS.equals(protocol) && !SpeechSynthesizer.REQUEST_PROTOCOL_HTTP.equals(protocol)) {
                String strValueOf = String.valueOf(protocol);
                throw new InterfaceC15295b0.c(strValueOf.length() != 0 ? "Unsupported protocol redirect: ".concat(strValueOf) : new String("Unsupported protocol redirect: "), c15321r, 2001, 1);
            }
            if (this.f82865e || protocol.equals(url.getProtocol())) {
                return url2;
            }
            String protocol2 = url.getProtocol();
            StringBuilder sb2 = new StringBuilder(String.valueOf(protocol2).length() + 41 + protocol.length());
            sb2.append("Disallowed cross-protocol redirect (");
            sb2.append(protocol2);
            sb2.append(" to ");
            sb2.append(protocol);
            sb2.append(")");
            throw new InterfaceC15295b0.c(sb2.toString(), c15321r, 2001, 1);
        } catch (MalformedURLException e10) {
            throw new InterfaceC15295b0.c(e10, c15321r, 2001, 1);
        }
    }

    /* JADX INFO: renamed from: u */
    public final HttpURLConnection m79265u(URL url, int i10, byte[] bArr, long j10, long j11, boolean z10, boolean z11, Map<String, String> map) throws IOException {
        HttpURLConnection httpURLConnectionM79267x = m79267x(url);
        httpURLConnectionM79267x.setConnectTimeout(this.f82866f);
        httpURLConnectionM79267x.setReadTimeout(this.f82867g);
        HashMap map2 = new HashMap();
        InterfaceC15295b0.f fVar = this.f82869i;
        if (fVar != null) {
            map2.putAll(fVar.m79150a());
        }
        map2.putAll(this.f82870j.m79150a());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnectionM79267x.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strM79151a = C15297c0.m79151a(j10, j11);
        if (strM79151a != null) {
            httpURLConnectionM79267x.setRequestProperty(JNISearchConst.JNI_RANGE, strM79151a);
        }
        String str = this.f82868h;
        if (str != null) {
            httpURLConnectionM79267x.setRequestProperty("User-Agent", str);
        }
        httpURLConnectionM79267x.setRequestProperty("Accept-Encoding", z10 ? Constants.CP_GZIP : "identity");
        httpURLConnectionM79267x.setInstanceFollowRedirects(z11);
        httpURLConnectionM79267x.setDoOutput(bArr != null);
        httpURLConnectionM79267x.setRequestMethod(C15321r.m79224c(i10));
        if (bArr == null) {
            httpURLConnectionM79267x.connect();
            return httpURLConnectionM79267x;
        }
        httpURLConnectionM79267x.setFixedLengthStreamingMode(bArr.length);
        httpURLConnectionM79267x.connect();
        OutputStream outputStream = httpURLConnectionM79267x.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnectionM79267x;
    }

    /* JADX INFO: renamed from: v */
    public final HttpURLConnection m79266v(C15321r c15321r) throws IOException {
        URL url = new URL(c15321r.f82795a.toString());
        int i10 = c15321r.f82797c;
        byte[] bArr = c15321r.f82798d;
        long j10 = c15321r.f82801g;
        long j11 = c15321r.f82802h;
        int i11 = 1;
        boolean zM79227d = c15321r.m79227d(1);
        if (!this.f82865e && !this.f82871k) {
            return m79265u(url, i10, bArr, j10, j11, zM79227d, true, c15321r.f82799e);
        }
        int i12 = 0;
        while (true) {
            int i13 = i12 + 1;
            if (i12 > 20) {
                StringBuilder sb2 = new StringBuilder(31);
                sb2.append("Too many redirects: ");
                sb2.append(i13);
                throw new InterfaceC15295b0.c(new NoRouteToHostException(sb2.toString()), c15321r, 2001, 1);
            }
            HttpURLConnection httpURLConnectionM79265u = m79265u(url, i10, bArr, j10, j11, zM79227d, false, c15321r.f82799e);
            int responseCode = httpURLConnectionM79265u.getResponseCode();
            String headerField = httpURLConnectionM79265u.getHeaderField("Location");
            if ((i10 == i11 || i10 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionM79265u.disconnect();
                url = m79264s(url, headerField, c15321r);
            } else {
                if (i10 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    return httpURLConnectionM79265u;
                }
                httpURLConnectionM79265u.disconnect();
                if (!this.f82871k || responseCode != 302) {
                    bArr = null;
                    i10 = 1;
                }
                url = m79264s(url, headerField, c15321r);
            }
            i12 = i13;
            i11 = 1;
        }
    }

    /* JADX INFO: renamed from: x */
    public HttpURLConnection m79267x(URL url) throws IOException {
        return (HttpURLConnection) url.openConnection();
    }

    /* JADX INFO: renamed from: y */
    public final int m79268y(byte[] bArr, int i10, int i11) throws IOException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f82878r;
        if (j10 != -1) {
            long j11 = j10 - this.f82879s;
            if (j11 == 0) {
                return -1;
            }
            i11 = (int) Math.min(i11, j11);
        }
        int i12 = ((InputStream) C15703m0.m80634j(this.f82875o)).read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        this.f82879s += (long) i12;
        m79197n(i12);
        return i12;
    }

    /* JADX INFO: renamed from: z */
    public final void m79269z(long j10, C15321r c15321r) throws IOException {
        if (j10 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j10 > 0) {
            int i10 = ((InputStream) C15703m0.m80634j(this.f82875o)).read(bArr, 0, (int) Math.min(j10, 4096));
            if (Thread.currentThread().isInterrupted()) {
                throw new InterfaceC15295b0.c(new InterruptedIOException(), c15321r, 2000, 1);
            }
            if (i10 == -1) {
                throw new InterfaceC15295b0.c(c15321r, 2008, 1);
            }
            j10 -= (long) i10;
            m79197n(i10);
        }
    }
}
