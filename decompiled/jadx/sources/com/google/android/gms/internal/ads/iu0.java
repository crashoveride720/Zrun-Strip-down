package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.net.Uri;
import android.text.TextUtils;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.tts.client.SpeechSynthesizer;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.Socket;
import java.net.SocketException;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class iu0 extends mp4 implements mh5 {

    /* JADX INFO: renamed from: u */
    public static final Pattern f50062u = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    /* JADX INFO: renamed from: v */
    public static final AtomicReference f50063v = new AtomicReference();

    /* JADX INFO: renamed from: e */
    public final SSLSocketFactory f50064e;

    /* JADX INFO: renamed from: f */
    public final int f50065f;

    /* JADX INFO: renamed from: g */
    public final int f50066g;

    /* JADX INFO: renamed from: h */
    public final String f50067h;

    /* JADX INFO: renamed from: i */
    public final lg5 f50068i;

    /* JADX INFO: renamed from: j */
    public z15 f50069j;

    /* JADX INFO: renamed from: k */
    public HttpURLConnection f50070k;

    /* JADX INFO: renamed from: l */
    public InputStream f50071l;

    /* JADX INFO: renamed from: m */
    public boolean f50072m;

    /* JADX INFO: renamed from: n */
    public int f50073n;

    /* JADX INFO: renamed from: o */
    public long f50074o;

    /* JADX INFO: renamed from: p */
    public long f50075p;

    /* JADX INFO: renamed from: q */
    public long f50076q;

    /* JADX INFO: renamed from: r */
    public long f50077r;

    /* JADX INFO: renamed from: s */
    public int f50078s;

    /* JADX INFO: renamed from: t */
    public final Set f50079t;

    public iu0(String str, ni5 ni5Var, int i10, int i11, int i12) {
        super(true);
        this.f50064e = new hu0(this);
        this.f50079t = ConcurrentHashMap.newKeySet();
        rh1.m55120a(str);
        this.f50067h = str;
        this.f50068i = new lg5();
        this.f50065f = i10;
        this.f50066g = i11;
        this.f50078s = i12;
        if (ni5Var != null) {
            mo46822a(ni5Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: I0 */
    public final Map mo46820I0() {
        HttpURLConnection httpURLConnection = this.f50070k;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getHeaderFields();
    }

    /* JADX INFO: renamed from: S0 */
    public final void m50898S0(int i10) {
        this.f50078s = i10;
        for (Socket socket : this.f50079t) {
            if (!socket.isClosed()) {
                try {
                    socket.setReceiveBufferSize(this.f50078s);
                } catch (SocketException e10) {
                    int i11 = C21183m1.f102850b;
                    C0195o.m908g("Failed to update receive buffer size.", e10);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ti5
    /* JADX INFO: renamed from: U0 */
    public final int mo46821U0(byte[] bArr, int i10, int i11) throws jd5 {
        try {
            if (this.f50076q != this.f50074o) {
                AtomicReference atomicReference = f50063v;
                byte[] bArr2 = (byte[]) atomicReference.getAndSet(null);
                if (bArr2 == null) {
                    bArr2 = new byte[4096];
                }
                while (true) {
                    long j10 = this.f50076q;
                    long j11 = this.f50074o;
                    if (j10 == j11) {
                        atomicReference.set(bArr2);
                        break;
                    }
                    int i12 = this.f50071l.read(bArr2, 0, (int) Math.min(j11 - j10, bArr2.length));
                    if (Thread.interrupted()) {
                        throw new InterruptedIOException();
                    }
                    if (i12 == -1) {
                        throw new EOFException();
                    }
                    this.f50076q += (long) i12;
                    m53063f(i12);
                }
            }
            if (i11 == 0) {
                return 0;
            }
            long j12 = this.f50075p;
            if (j12 != -1) {
                long j13 = j12 - this.f50077r;
                if (j13 == 0) {
                    return -1;
                }
                i11 = (int) Math.min(i11, j13);
            }
            int i13 = this.f50071l.read(bArr, i10, i11);
            if (i13 == -1) {
                if (this.f50075p == -1) {
                    return -1;
                }
                throw new EOFException();
            }
            this.f50077r += (long) i13;
            m53063f(i13);
            return i13;
        } catch (IOException e10) {
            throw new jd5(e10, this.f50069j, 2000, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x02ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x00df A[Catch: IOException -> 0x0044, TryCatch #2 {IOException -> 0x0044, blocks: (B:3:0x000e, B:4:0x0025, B:6:0x002d, B:8:0x003b, B:11:0x0047, B:12:0x005f, B:14:0x0065, B:21:0x0092, B:23:0x00b2, B:24:0x00d1, B:25:0x00d6, B:27:0x00df, B:28:0x00e6, B:41:0x010f, B:94:0x027c, B:96:0x0289, B:98:0x029a, B:101:0x02a3, B:102:0x02b0, B:104:0x02ba, B:105:0x02c1, B:106:0x02c2, B:107:0x02df), top: B:114:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0129  */
    /* JADX WARN: Code duplicated, block: B:96:0x0289 A[Catch: IOException -> 0x0044, TryCatch #2 {IOException -> 0x0044, blocks: (B:3:0x000e, B:4:0x0025, B:6:0x002d, B:8:0x003b, B:11:0x0047, B:12:0x005f, B:14:0x0065, B:21:0x0092, B:23:0x00b2, B:24:0x00d1, B:25:0x00d6, B:27:0x00df, B:28:0x00e6, B:41:0x010f, B:94:0x027c, B:96:0x0289, B:98:0x029a, B:101:0x02a3, B:102:0x02b0, B:104:0x02ba, B:105:0x02c1, B:106:0x02c2, B:107:0x02df), top: B:114:0x000e }] */
    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: b */
    public final long mo46823b(z15 z15Var) throws jd5 {
        long j10;
        int responseCode;
        String headerField;
        String protocol;
        long j11;
        long jMax;
        this.f50069j = z15Var;
        long j12 = 0;
        this.f50077r = 0L;
        this.f50076q = 0L;
        try {
            URL url = new URL(z15Var.f60662a.toString());
            long j13 = z15Var.f60666e;
            long j14 = z15Var.f60667f;
            boolean zM58463a = z15Var.m58463a(1);
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                long j15 = j12;
                if (i10 > 20) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 20);
                    sb2.append("Too many redirects: ");
                    sb2.append(i11);
                    throw new NoRouteToHostException(sb2.toString());
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                if (httpURLConnection instanceof HttpsURLConnection) {
                    ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(this.f50064e);
                }
                httpURLConnection.setConnectTimeout(this.f50065f);
                httpURLConnection.setReadTimeout(this.f50066g);
                for (Map.Entry entry : this.f50068i.m52284a().entrySet()) {
                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                    j13 = j13;
                }
                long j16 = j13;
                if (j16 == j15) {
                    if (j14 != -1) {
                        j10 = j15;
                    }
                    httpURLConnection.setRequestProperty("User-Agent", this.f50067h);
                    if (!zM58463a) {
                        httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
                    }
                    httpURLConnection.setInstanceFollowRedirects(false);
                    httpURLConnection.setDoOutput(false);
                    httpURLConnection.connect();
                    responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 300 && responseCode != 301 && responseCode != 302 && responseCode != 303 && responseCode != 307 && responseCode != 308) {
                        this.f50070k = httpURLConnection;
                        try {
                            int responseCode2 = httpURLConnection.getResponseCode();
                            this.f50073n = responseCode2;
                            if (responseCode2 < 200 || responseCode2 > 299) {
                                Map<String, List<String>> headerFields = this.f50070k.getHeaderFields();
                                m50901k();
                                kf5 kf5Var = new kf5(this.f50073n, null, null, headerFields, z15Var, m93.f52495b);
                                if (this.f50073n != 416) {
                                    throw kf5Var;
                                }
                                kf5Var.initCause(new vy4(2008));
                                throw kf5Var;
                            }
                            if (responseCode2 == 200) {
                                j11 = z15Var.f60666e;
                                if (j11 == j15) {
                                    j11 = j15;
                                }
                            } else {
                                j11 = j15;
                            }
                            this.f50074o = j11;
                            boolean zM58463a2 = z15Var.m58463a(1);
                            long j17 = z15Var.f60667f;
                            if (zM58463a2 || j17 != -1) {
                                this.f50075p = j17;
                            } else {
                                HttpURLConnection httpURLConnection2 = this.f50070k;
                                String headerField2 = httpURLConnection2.getHeaderField("Content-Length");
                                if (TextUtils.isEmpty(headerField2)) {
                                    jMax = -1;
                                } else {
                                    try {
                                        jMax = Long.parseLong(headerField2);
                                    } catch (NumberFormatException unused) {
                                        StringBuilder sb3 = new StringBuilder(String.valueOf(headerField2).length() + 28);
                                        sb3.append("Unexpected Content-Length [");
                                        sb3.append(headerField2);
                                        sb3.append("]");
                                        String string = sb3.toString();
                                        int i12 = C21183m1.f102850b;
                                        C0195o.m904c(string);
                                        jMax = -1;
                                    }
                                }
                                String headerField3 = httpURLConnection2.getHeaderField("Content-Range");
                                if (!TextUtils.isEmpty(headerField3)) {
                                    Matcher matcher = f50062u.matcher(headerField3);
                                    if (matcher.find()) {
                                        try {
                                            long j18 = (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
                                            if (jMax < j15) {
                                                jMax = j18;
                                            } else if (jMax != j18) {
                                                StringBuilder sb4 = new StringBuilder(String.valueOf(headerField2).length() + 25 + String.valueOf(headerField3).length() + 1);
                                                sb4.append("Inconsistent headers [");
                                                sb4.append(headerField2);
                                                sb4.append("] [");
                                                sb4.append(headerField3);
                                                sb4.append("]");
                                                String string2 = sb4.toString();
                                                int i13 = C21183m1.f102850b;
                                                C0195o.m907f(string2);
                                                jMax = Math.max(jMax, j18);
                                            }
                                        } catch (NumberFormatException unused2) {
                                            StringBuilder sb5 = new StringBuilder(String.valueOf(headerField3).length() + 27);
                                            sb5.append("Unexpected Content-Range [");
                                            sb5.append(headerField3);
                                            sb5.append("]");
                                            String string3 = sb5.toString();
                                            int i14 = C21183m1.f102850b;
                                            C0195o.m904c(string3);
                                        }
                                    }
                                }
                                this.f50075p = jMax != -1 ? jMax - this.f50074o : -1L;
                            }
                            try {
                                this.f50071l = this.f50070k.getInputStream();
                                this.f50072m = true;
                                m53062e(z15Var);
                                return this.f50075p;
                            } catch (IOException e10) {
                                m50901k();
                                throw new jd5(e10, z15Var, 2000, 1);
                            }
                        } catch (IOException e11) {
                            m50901k();
                            throw new jd5("Unable to connect to ".concat(z15Var.f60662a.toString()), e11, z15Var, 2000, 1);
                        }
                    }
                    headerField = httpURLConnection.getHeaderField("Location");
                    httpURLConnection.disconnect();
                    if (headerField != null) {
                        throw new ProtocolException("Null location redirect");
                    }
                    URL url2 = new URL(url, headerField);
                    protocol = url2.getProtocol();
                    if (!SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS.equals(protocol) && !SpeechSynthesizer.REQUEST_PROTOCOL_HTTP.equals(protocol)) {
                        throw new ProtocolException("Unsupported protocol redirect: ".concat(String.valueOf(protocol)));
                    }
                    url = url2;
                    i10 = i11;
                    j12 = j15;
                    j13 = j16;
                } else {
                    j10 = j16;
                }
                StringBuilder sb6 = new StringBuilder(String.valueOf(j10).length() + 7);
                sb6.append("bytes=");
                sb6.append(j10);
                sb6.append("-");
                String string4 = sb6.toString();
                if (j14 != -1) {
                    long j19 = (j10 + j14) - 1;
                    StringBuilder sb7 = new StringBuilder(string4.length() + String.valueOf(j19).length());
                    sb7.append(string4);
                    sb7.append(j19);
                    string4 = sb7.toString();
                }
                httpURLConnection.setRequestProperty(JNISearchConst.JNI_RANGE, string4);
                httpURLConnection.setRequestProperty("User-Agent", this.f50067h);
                if (!zM58463a) {
                    httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
                }
                httpURLConnection.setInstanceFollowRedirects(false);
                httpURLConnection.setDoOutput(false);
                httpURLConnection.connect();
                responseCode = httpURLConnection.getResponseCode();
                if (responseCode == 300) {
                }
                headerField = httpURLConnection.getHeaderField("Location");
                httpURLConnection.disconnect();
                if (headerField != null) {
                    throw new ProtocolException("Null location redirect");
                }
                URL url3 = new URL(url, headerField);
                protocol = url3.getProtocol();
                if (!SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS.equals(protocol)) {
                    throw new ProtocolException("Unsupported protocol redirect: ".concat(String.valueOf(protocol)));
                }
                url = url3;
                i10 = i11;
                j12 = j15;
                j13 = j16;
            }
        } catch (IOException e12) {
            throw new jd5("Unable to connect to ".concat(z15Var.f60662a.toString()), e12, z15Var, 2000, 1);
        }
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ void m50899h(Socket socket) {
        if (socket != null) {
            this.f50079t.add(socket);
        }
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int m50900i() {
        return this.f50078s;
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: j */
    public final void mo46826j() throws jd5 {
        try {
            InputStream inputStream = this.f50071l;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    throw new jd5(e10, this.f50069j, 2000, 3);
                }
            }
            this.f50071l = null;
            m50901k();
            if (this.f50072m) {
                this.f50072m = false;
                m53064g();
            }
            this.f50079t.clear();
        } catch (Throwable th2) {
            this.f50071l = null;
            m50901k();
            if (this.f50072m) {
                this.f50072m = false;
                m53064g();
            }
            this.f50079t.clear();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m50901k() {
        HttpURLConnection httpURLConnection = this.f50070k;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (RuntimeException e10) {
                int i10 = C21183m1.f102850b;
                C0195o.m905d("Unexpected error while disconnecting", e10);
            }
            this.f50070k = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.ux4
    public final Uri zzc() {
        HttpURLConnection httpURLConnection = this.f50070k;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }
}
