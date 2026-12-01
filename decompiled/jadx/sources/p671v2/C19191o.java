package p671v2;

import android.net.Uri;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.tts.client.SpeechSynthesizer;
import com.efs.sdk.base.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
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
import p459lg.C15726a;
import p490n6.C16412h0;
import p631t2.C18642w;
import p631t2.C18643w0;

/* JADX INFO: renamed from: v2.o */
/* JADX INFO: loaded from: classes.dex */
public class C19191o extends AbstractC19177b implements InterfaceC19182f {

    /* JADX INFO: renamed from: e */
    public final boolean f97057e;

    /* JADX INFO: renamed from: f */
    public final boolean f97058f;

    /* JADX INFO: renamed from: g */
    public final int f97059g;

    /* JADX INFO: renamed from: h */
    public final int f97060h;

    /* JADX INFO: renamed from: i */
    public final String f97061i;

    /* JADX INFO: renamed from: j */
    public final C19199w f97062j;

    /* JADX INFO: renamed from: k */
    public final C19199w f97063k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC14893p<String> f97064l;

    /* JADX INFO: renamed from: m */
    public final boolean f97065m;

    /* JADX INFO: renamed from: n */
    public C19189m f97066n;

    /* JADX INFO: renamed from: o */
    public HttpURLConnection f97067o;

    /* JADX INFO: renamed from: p */
    public InputStream f97068p;

    /* JADX INFO: renamed from: q */
    public boolean f97069q;

    /* JADX INFO: renamed from: r */
    public int f97070r;

    /* JADX INFO: renamed from: s */
    public long f97071s;

    /* JADX INFO: renamed from: t */
    public long f97072t;

    /* JADX INFO: renamed from: v2.o$b */
    public static final class b implements InterfaceC19182f.a {

        /* JADX INFO: renamed from: b */
        public InterfaceC19176a0 f97074b;

        /* JADX INFO: renamed from: c */
        public InterfaceC14893p<String> f97075c;

        /* JADX INFO: renamed from: d */
        public String f97076d;

        /* JADX INFO: renamed from: g */
        public boolean f97079g;

        /* JADX INFO: renamed from: h */
        public boolean f97080h;

        /* JADX INFO: renamed from: i */
        public boolean f97081i;

        /* JADX INFO: renamed from: a */
        public final C19199w f97073a = new C19199w();

        /* JADX INFO: renamed from: e */
        public int f97077e = 8000;

        /* JADX INFO: renamed from: f */
        public int f97078f = 8000;

        @Override // p671v2.InterfaceC19182f.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C19191o mo92679a() {
            C19191o c19191o = new C19191o(this.f97076d, this.f97077e, this.f97078f, this.f97079g, this.f97080h, this.f97073a, this.f97075c, this.f97081i);
            InterfaceC19176a0 interfaceC19176a0 = this.f97074b;
            if (interfaceC19176a0 != null) {
                c19191o.mo72532n(interfaceC19176a0);
            }
            return c19191o;
        }

        /* JADX INFO: renamed from: c */
        public b m92719c(boolean z10) {
            this.f97079g = z10;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m92720d(int i10) {
            this.f97077e = i10;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m92721e(int i10) {
            this.f97078f = i10;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m92722f(String str) {
            this.f97076d = str;
            return this;
        }
    }

    /* JADX INFO: renamed from: v2.o$c */
    public static class c extends AbstractC15395t<String, List<String>> {

        /* JADX INFO: renamed from: a */
        public final Map<String, List<String>> f97082a;

        public c(Map<String, List<String>> map) {
            this.f97082a = map;
        }

        /* JADX INFO: renamed from: l */
        public static /* synthetic */ boolean m92723l(Map.Entry entry) {
            return entry.getKey() != null;
        }

        /* JADX INFO: renamed from: n */
        public static /* synthetic */ boolean m92724n(String str) {
            return str != null;
        }

        @Override // kg.AbstractC15397u
        /* JADX INFO: renamed from: b */
        public Map<String, List<String>> mo84190b() {
            return this.f97082a;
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
            return C15361f1.m79464b(super.entrySet(), new InterfaceC14893p() { // from class: v2.p
                @Override // p416jg.InterfaceC14893p
                public final boolean apply(Object obj) {
                    return C19191o.c.m92723l((Map.Entry) obj);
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
            return C15361f1.m79464b(super.keySet(), new InterfaceC14893p() { // from class: v2.q
                @Override // p416jg.InterfaceC14893p
                public final boolean apply(Object obj) {
                    return C19191o.c.m92724n((String) obj);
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

    public C19191o(String str, int i10, int i11, boolean z10, boolean z11, C19199w c19199w, InterfaceC14893p<String> interfaceC14893p, boolean z12) {
        super(true);
        this.f97061i = str;
        this.f97059g = i10;
        this.f97060h = i11;
        this.f97057e = z10;
        this.f97058f = z11;
        if (z10 && z11) {
            C16412h0.m82600a("crossProtocolRedirectsForceOriginal should not be set if allowCrossProtocolRedirects is true");
            throw null;
        }
        this.f97062j = c19199w;
        this.f97064l = interfaceC14893p;
        this.f97063k = new C19199w();
        this.f97065m = z12;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m92710u(HttpURLConnection httpURLConnection) {
        return Constants.CP_GZIP.equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    @Override // p671v2.InterfaceC19182f
    /* JADX INFO: renamed from: c */
    public Map<String, List<String>> mo72530c() {
        HttpURLConnection httpURLConnection = this.f97067o;
        return httpURLConnection == null ? AbstractC15348b0.m79337p() : new c(httpURLConnection.getHeaderFields());
    }

    @Override // p671v2.InterfaceC19182f
    public void close() throws C19196t {
        try {
            InputStream inputStream = this.f97068p;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    throw new C19196t(e10, (C19189m) C18643w0.m90423h(this.f97066n), 2000, 3);
                }
            }
            this.f97068p = null;
            m92711s();
            if (this.f97069q) {
                this.f97069q = false;
                m92675p();
            }
            this.f97067o = null;
            this.f97066n = null;
        } catch (Throwable th2) {
            this.f97068p = null;
            m92711s();
            if (this.f97069q) {
                this.f97069q = false;
                m92675p();
            }
            this.f97067o = null;
            this.f97066n = null;
            throw th2;
        }
    }

    @Override // p671v2.InterfaceC19182f
    public Uri getUri() {
        HttpURLConnection httpURLConnection = this.f97067o;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        C19189m c19189m = this.f97066n;
        if (c19189m != null) {
            return c19189m.f97022a;
        }
        return null;
    }

    @Override // p671v2.InterfaceC19182f
    /* JADX INFO: renamed from: l */
    public long mo72531l(C19189m c19189m) throws C19196t {
        byte[] bArrM80781d;
        this.f97066n = c19189m;
        long j10 = 0;
        this.f97072t = 0L;
        this.f97071s = 0L;
        m92676q(c19189m);
        try {
            HttpURLConnection httpURLConnectionM92714w = m92714w(c19189m);
            this.f97067o = httpURLConnectionM92714w;
            this.f97070r = httpURLConnectionM92714w.getResponseCode();
            String responseMessage = httpURLConnectionM92714w.getResponseMessage();
            int i10 = this.f97070r;
            if (i10 < 200 || i10 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionM92714w.getHeaderFields();
                if (this.f97070r == 416) {
                    if (c19189m.f97028g == C19200x.m92732c(httpURLConnectionM92714w.getHeaderField("Content-Range"))) {
                        this.f97069q = true;
                        m92677r(c19189m);
                        long j11 = c19189m.f97029h;
                        if (j11 != -1) {
                            return j11;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionM92714w.getErrorStream();
                try {
                    bArrM80781d = errorStream != null ? C15726a.m80781d(errorStream) : C18643w0.f94552f;
                } catch (IOException unused) {
                    bArrM80781d = C18643w0.f94552f;
                }
                byte[] bArr = bArrM80781d;
                m92711s();
                throw new C19198v(this.f97070r, responseMessage, this.f97070r == 416 ? new C19186j(2008) : null, headerFields, c19189m, bArr);
            }
            String contentType = httpURLConnectionM92714w.getContentType();
            InterfaceC14893p<String> interfaceC14893p = this.f97064l;
            if (interfaceC14893p != null && !interfaceC14893p.apply(contentType)) {
                m92711s();
                throw new C19197u(contentType, c19189m);
            }
            if (this.f97070r == 200) {
                long j12 = c19189m.f97028g;
                if (j12 != 0) {
                    j10 = j12;
                }
            }
            boolean zM92710u = m92710u(httpURLConnectionM92714w);
            if (zM92710u) {
                this.f97071s = c19189m.f97029h;
            } else {
                long j13 = c19189m.f97029h;
                if (j13 != -1) {
                    this.f97071s = j13;
                } else {
                    long jM92731b = C19200x.m92731b(httpURLConnectionM92714w.getHeaderField("Content-Length"), httpURLConnectionM92714w.getHeaderField("Content-Range"));
                    this.f97071s = jM92731b != -1 ? jM92731b - j10 : -1L;
                }
            }
            try {
                this.f97068p = httpURLConnectionM92714w.getInputStream();
                if (zM92710u) {
                    this.f97068p = new GZIPInputStream(this.f97068p);
                }
                this.f97069q = true;
                m92677r(c19189m);
                try {
                    m92717z(j10, c19189m);
                    return this.f97071s;
                } catch (IOException e10) {
                    m92711s();
                    if (e10 instanceof C19196t) {
                        throw ((C19196t) e10);
                    }
                    throw new C19196t(e10, c19189m, 2000, 1);
                }
            } catch (IOException e11) {
                m92711s();
                throw new C19196t(e11, c19189m, 2000, 1);
            }
        } catch (IOException e12) {
            m92711s();
            throw C19196t.m92728c(e12, c19189m, 1);
        }
    }

    @Override // p567q2.InterfaceC17566j
    public int read(byte[] bArr, int i10, int i11) throws C19196t {
        try {
            return m92716y(bArr, i10, i11);
        } catch (IOException e10) {
            throw C19196t.m92728c(e10, (C19189m) C18643w0.m90423h(this.f97066n), 2);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m92711s() {
        HttpURLConnection httpURLConnection = this.f97067o;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e10) {
                C18642w.m90340e("DefaultHttpDataSource", "Unexpected error while disconnecting", e10);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final URL m92712t(URL url, String str, C19189m c19189m) throws C19196t {
        if (str == null) {
            throw new C19196t("Null location redirect", c19189m, 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS.equals(protocol) && !SpeechSynthesizer.REQUEST_PROTOCOL_HTTP.equals(protocol)) {
                throw new C19196t("Unsupported protocol redirect: " + protocol, c19189m, 2001, 1);
            }
            if (this.f97057e || protocol.equals(url.getProtocol())) {
                return url2;
            }
            if (this.f97058f) {
                try {
                    return new URL(url2.toString().replaceFirst(protocol, url.getProtocol()));
                } catch (MalformedURLException e10) {
                    throw new C19196t(e10, c19189m, 2001, 1);
                }
            }
            throw new C19196t("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", c19189m, 2001, 1);
        } catch (MalformedURLException e11) {
            throw new C19196t(e11, c19189m, 2001, 1);
        }
    }

    /* JADX INFO: renamed from: v */
    public final HttpURLConnection m92713v(URL url, int i10, byte[] bArr, long j10, long j11, boolean z10, boolean z11, Map<String, String> map) throws IOException {
        HttpURLConnection httpURLConnectionM92715x = m92715x(url);
        httpURLConnectionM92715x.setConnectTimeout(this.f97059g);
        httpURLConnectionM92715x.setReadTimeout(this.f97060h);
        HashMap map2 = new HashMap();
        C19199w c19199w = this.f97062j;
        if (c19199w != null) {
            map2.putAll(c19199w.m92729a());
        }
        map2.putAll(this.f97063k.m92729a());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnectionM92715x.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strM92730a = C19200x.m92730a(j10, j11);
        if (strM92730a != null) {
            httpURLConnectionM92715x.setRequestProperty(JNISearchConst.JNI_RANGE, strM92730a);
        }
        String str = this.f97061i;
        if (str != null) {
            httpURLConnectionM92715x.setRequestProperty("User-Agent", str);
        }
        httpURLConnectionM92715x.setRequestProperty("Accept-Encoding", z10 ? Constants.CP_GZIP : "identity");
        httpURLConnectionM92715x.setInstanceFollowRedirects(z11);
        httpURLConnectionM92715x.setDoOutput(bArr != null);
        httpURLConnectionM92715x.setRequestMethod(C19189m.m92687c(i10));
        if (bArr == null) {
            httpURLConnectionM92715x.connect();
            return httpURLConnectionM92715x;
        }
        httpURLConnectionM92715x.setFixedLengthStreamingMode(bArr.length);
        httpURLConnectionM92715x.connect();
        OutputStream outputStream = httpURLConnectionM92715x.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnectionM92715x;
    }

    /* JADX INFO: renamed from: w */
    public final HttpURLConnection m92714w(C19189m c19189m) throws IOException {
        URL url = new URL(c19189m.f97022a.toString());
        int i10 = c19189m.f97024c;
        byte[] bArr = c19189m.f97025d;
        long j10 = c19189m.f97028g;
        long j11 = c19189m.f97029h;
        int i11 = 1;
        boolean zM92690d = c19189m.m92690d(1);
        if (!this.f97057e && !this.f97058f && !this.f97065m) {
            return m92713v(url, i10, bArr, j10, j11, zM92690d, true, c19189m.f97026e);
        }
        int i12 = 0;
        while (true) {
            int i13 = i12 + 1;
            if (i12 > 20) {
                throw new C19196t(new NoRouteToHostException("Too many redirects: " + i13), c19189m, 2001, 1);
            }
            HttpURLConnection httpURLConnectionM92713v = m92713v(url, i10, bArr, j10, j11, zM92690d, false, c19189m.f97026e);
            int responseCode = httpURLConnectionM92713v.getResponseCode();
            String headerField = httpURLConnectionM92713v.getHeaderField("Location");
            if ((i10 == i11 || i10 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionM92713v.disconnect();
                url = m92712t(url, headerField, c19189m);
            } else {
                if (i10 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    return httpURLConnectionM92713v;
                }
                httpURLConnectionM92713v.disconnect();
                if (!this.f97065m || responseCode != 302) {
                    bArr = null;
                    i10 = 1;
                }
                url = m92712t(url, headerField, c19189m);
            }
            i12 = i13;
            i11 = 1;
        }
    }

    /* JADX INFO: renamed from: x */
    public HttpURLConnection m92715x(URL url) throws IOException {
        return (HttpURLConnection) url.openConnection();
    }

    /* JADX INFO: renamed from: y */
    public final int m92716y(byte[] bArr, int i10, int i11) throws IOException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f97071s;
        if (j10 != -1) {
            long j11 = j10 - this.f97072t;
            if (j11 == 0) {
                return -1;
            }
            i11 = (int) Math.min(i11, j11);
        }
        int i12 = ((InputStream) C18643w0.m90423h(this.f97068p)).read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        this.f97072t += (long) i12;
        m92674o(i12);
        return i12;
    }

    /* JADX INFO: renamed from: z */
    public final void m92717z(long j10, C19189m c19189m) throws IOException {
        if (j10 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j10 > 0) {
            int i10 = ((InputStream) C18643w0.m90423h(this.f97068p)).read(bArr, 0, (int) Math.min(j10, 4096));
            if (Thread.currentThread().isInterrupted()) {
                throw new C19196t(new InterruptedIOException(), c19189m, 2000, 1);
            }
            if (i10 == -1) {
                throw new C19196t(c19189m, 2008, 1);
            }
            j10 -= (long) i10;
            m92674o(i10);
        }
    }
}
