package com.google.android.gms.internal.ads;

import android.net.TrafficStats;
import android.net.Uri;
import android.os.Build;
import android.support.v4.media.session.PlaybackStateCompat;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.tts.client.SpeechSynthesizer;
import com.efs.sdk.base.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class i95 extends mp4 implements mh5 {

    /* JADX INFO: renamed from: e */
    public final boolean f49797e;

    /* JADX INFO: renamed from: f */
    public final int f49798f;

    /* JADX INFO: renamed from: g */
    public final int f49799g;

    /* JADX INFO: renamed from: h */
    public final String f49800h;

    /* JADX INFO: renamed from: i */
    public final lg5 f49801i;

    /* JADX INFO: renamed from: j */
    public final lg5 f49802j;

    /* JADX INFO: renamed from: k */
    public z15 f49803k;

    /* JADX INFO: renamed from: l */
    public HttpURLConnection f49804l;

    /* JADX INFO: renamed from: m */
    public InputStream f49805m;

    /* JADX INFO: renamed from: n */
    public boolean f49806n;

    /* JADX INFO: renamed from: o */
    public int f49807o;

    /* JADX INFO: renamed from: p */
    public long f49808p;

    /* JADX INFO: renamed from: q */
    public long f49809q;

    public /* synthetic */ i95(String str, int i10, int i11, boolean z10, boolean z11, lg5 lg5Var, i64 i64Var, boolean z12, byte[] bArr) {
        super(true);
        this.f49800h = str;
        this.f49798f = i10;
        this.f49799g = i11;
        this.f49797e = z10;
        this.f49801i = lg5Var;
        this.f49802j = new lg5();
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: I0 */
    public final Map mo46820I0() {
        HttpURLConnection httpURLConnection = this.f49804l;
        return httpURLConnection == null ? p94.m54186a() : new g85(httpURLConnection.getHeaderFields());
    }

    @Override // com.google.android.gms.internal.ads.ti5
    /* JADX INFO: renamed from: U0 */
    public final int mo46821U0(byte[] bArr, int i10, int i11) throws jd5 {
        if (i11 == 0) {
            return 0;
        }
        try {
            long j10 = this.f49808p;
            if (j10 != -1) {
                long j11 = j10 - this.f49809q;
                if (j11 == 0) {
                    return -1;
                }
                i11 = (int) Math.min(i11, j11);
            }
            InputStream inputStream = this.f49805m;
            String str = m93.f52494a;
            int i12 = inputStream.read(bArr, i10, i11);
            if (i12 == -1) {
                return -1;
            }
            this.f49809q += (long) i12;
            m53063f(i12);
            return i12;
        } catch (IOException e10) {
            z15 z15Var = this.f49803k;
            String str2 = m93.f52494a;
            throw jd5.m51271a(e10, z15Var, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00cb  */
    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: b */
    public final long mo46823b(z15 z15Var) throws jd5 {
        i95 i95Var;
        long j10;
        int i10;
        HttpURLConnection httpURLConnectionM50657h;
        byte[] bArrM53798a;
        long j11;
        i95 i95Var2 = this;
        i95Var2.f49803k = z15Var;
        long j12 = 0;
        i95Var2.f49809q = 0L;
        i95Var2.f49808p = 0L;
        m53061d(z15Var);
        try {
            Thread threadCurrentThread = Thread.currentThread();
            TrafficStats.setThreadStatsTag((int) (Build.VERSION.SDK_INT < 36 ? threadCurrentThread.getId() : threadCurrentThread.threadId()));
            URL url = new URL(z15Var.f60662a.toString());
            long j13 = z15Var.f60666e;
            long j14 = z15Var.f60667f;
            boolean zM58463a = z15Var.m58463a(1);
            int i11 = 0;
            try {
                if (i95Var2.f49797e) {
                    int i12 = 0;
                    while (true) {
                        int i13 = i11 + 1;
                        if (i11 > 20) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i13).length() + 20);
                            sb2.append("Too many redirects: ");
                            sb2.append(i13);
                            throw new jd5(new NoRouteToHostException(sb2.toString()), z15Var, 2001, 1);
                        }
                        j10 = j12;
                        i10 = i12;
                        i95Var2 = this;
                        HttpURLConnection httpURLConnectionM50657h2 = i95Var2.m50657h(url, 1, null, j13, j14, zM58463a, false, z15Var.f60665d);
                        URL url2 = url;
                        long j15 = j14;
                        i95Var = i95Var2;
                        try {
                            int responseCode = httpURLConnectionM50657h2.getResponseCode();
                            String headerField = httpURLConnectionM50657h2.getHeaderField("Location");
                            if (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303 && responseCode != 307 && responseCode != 308) {
                                httpURLConnectionM50657h = httpURLConnectionM50657h2;
                                break;
                            }
                            httpURLConnectionM50657h2.disconnect();
                            URL urlM50658i = i95Var.m50658i(url2, headerField, z15Var);
                            j14 = j15;
                            url = urlM50658i;
                            i12 = i10;
                            i11 = i13;
                            j12 = j10;
                        } catch (IOException e10) {
                            e = e10;
                        }
                        i95Var.m50659k();
                        throw jd5.m51271a(e, z15Var, 1);
                    }
                }
                httpURLConnectionM50657h = i95Var2.m50657h(url, 1, null, j13, j14, zM58463a, true, z15Var.f60665d);
                i95Var = this;
                j10 = 0;
                i10 = 0;
                i95Var.f49804l = httpURLConnectionM50657h;
                i95Var.f49807o = httpURLConnectionM50657h.getResponseCode();
                String responseMessage = httpURLConnectionM50657h.getResponseMessage();
                int i14 = i95Var.f49807o;
                if (i14 < 200 || i14 > 299) {
                    Map<String, List<String>> headerFields = httpURLConnectionM50657h.getHeaderFields();
                    if (i95Var.f49807o == 416) {
                        if (z15Var.f60666e == ji5.m51368a(httpURLConnectionM50657h.getHeaderField("Content-Range"))) {
                            i95Var.f49806n = true;
                            m53062e(z15Var);
                            long j16 = z15Var.f60667f;
                            return j16 != -1 ? j16 : j10;
                        }
                    }
                    InputStream errorStream = httpURLConnectionM50657h.getErrorStream();
                    try {
                        bArrM53798a = errorStream != null ? oc4.m53798a(errorStream) : m93.f52495b;
                    } catch (IOException unused) {
                        bArrM53798a = m93.f52495b;
                    }
                    i95Var.m50659k();
                    throw new kf5(i95Var.f49807o, responseMessage, i95Var.f49807o == 416 ? new vy4(2008) : null, headerFields, z15Var, bArrM53798a);
                }
                httpURLConnectionM50657h.getContentType();
                if (i95Var.f49807o == 200) {
                    j11 = z15Var.f60666e;
                    if (j11 == j10) {
                        j11 = j10;
                    }
                } else {
                    j11 = j10;
                }
                boolean zEqualsIgnoreCase = Constants.CP_GZIP.equalsIgnoreCase(httpURLConnectionM50657h.getHeaderField("Content-Encoding"));
                long j17 = z15Var.f60667f;
                if (zEqualsIgnoreCase || j17 != -1) {
                    i95Var.f49808p = j17;
                } else {
                    long jM51369b = ji5.m51369b(httpURLConnectionM50657h.getHeaderField("Content-Length"), httpURLConnectionM50657h.getHeaderField("Content-Range"));
                    i95Var.f49808p = jM51369b != -1 ? jM51369b - j11 : -1L;
                }
                try {
                    i95Var.f49805m = httpURLConnectionM50657h.getInputStream();
                    if (zEqualsIgnoreCase) {
                        i95Var.f49805m = new GZIPInputStream(i95Var.f49805m);
                    }
                    i95Var.f49806n = true;
                    m53062e(z15Var);
                    if (j11 != j10) {
                        try {
                            byte[] bArr = new byte[4096];
                            while (j11 > j10) {
                                int iMin = (int) Math.min(j11, PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM);
                                InputStream inputStream = i95Var.f49805m;
                                String str = m93.f52494a;
                                int i15 = inputStream.read(bArr, i10, iMin);
                                if (Thread.currentThread().isInterrupted()) {
                                    throw new jd5(new InterruptedIOException(), z15Var, 2000, 1);
                                }
                                if (i15 == -1) {
                                    throw new jd5(z15Var, 2008, 1);
                                }
                                j11 -= (long) i15;
                                i95Var.m53063f(i15);
                            }
                        } catch (IOException e11) {
                            i95Var.m50659k();
                            if (e11 instanceof jd5) {
                                throw ((jd5) e11);
                            }
                            throw new jd5(e11, z15Var, 2000, 1);
                        }
                    }
                    return i95Var.f49808p;
                } catch (IOException e12) {
                    i95Var.m50659k();
                    throw new jd5(e12, z15Var, 2000, 1);
                }
            } catch (IOException e13) {
                e = e13;
                i95Var = this;
            }
        } catch (IOException e14) {
            e = e14;
            i95Var = i95Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0070  */
    /* JADX INFO: renamed from: h */
    public final HttpURLConnection m50657h(URL url, int i10, byte[] bArr, long j10, long j11, boolean z10, boolean z11, Map map) throws IOException {
        StringBuilder sb2;
        String string;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.f49798f);
        httpURLConnection.setReadTimeout(this.f49799g);
        HashMap map2 = new HashMap();
        map2.putAll(this.f49801i.m52284a());
        map2.putAll(this.f49802j.m52284a());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        if (j10 != 0) {
            sb2 = new StringBuilder("bytes=");
            sb2.append(j10);
            sb2.append("-");
            if (j11 != -1) {
                sb2.append((j10 + j11) - 1);
            }
            string = sb2.toString();
        } else if (j11 == -1) {
            string = null;
        } else {
            j10 = 0;
            sb2 = new StringBuilder("bytes=");
            sb2.append(j10);
            sb2.append("-");
            if (j11 != -1) {
                sb2.append((j10 + j11) - 1);
            }
            string = sb2.toString();
        }
        if (string != null) {
            httpURLConnection.setRequestProperty(JNISearchConst.JNI_RANGE, string);
        }
        String str = this.f49800h;
        if (str != null) {
            httpURLConnection.setRequestProperty("User-Agent", str);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", true != z10 ? "identity" : Constants.CP_GZIP);
        httpURLConnection.setInstanceFollowRedirects(z11);
        httpURLConnection.setDoOutput(false);
        int i11 = z15.f60661h;
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return httpURLConnection;
    }

    /* JADX INFO: renamed from: i */
    public final URL m50658i(URL url, String str, z15 z15Var) throws jd5 {
        if (str == null) {
            throw new jd5("Null location redirect", z15Var, 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS.equals(protocol) && !SpeechSynthesizer.REQUEST_PROTOCOL_HTTP.equals(protocol)) {
                throw new jd5("Unsupported protocol redirect: ".concat(String.valueOf(protocol)), z15Var, 2001, 1);
            }
            if (this.f49797e || protocol.equals(url.getProtocol())) {
                return url2;
            }
            String protocol2 = url.getProtocol();
            StringBuilder sb2 = new StringBuilder(String.valueOf(protocol2).length() + 40 + protocol.length() + 1);
            sb2.append("Disallowed cross-protocol redirect (");
            sb2.append(protocol2);
            sb2.append(" to ");
            sb2.append(protocol);
            sb2.append(")");
            throw new jd5(sb2.toString(), z15Var, 2001, 1);
        } catch (MalformedURLException e10) {
            throw new jd5(e10, z15Var, 2001, 1);
        }
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: j */
    public final void mo46826j() throws jd5 {
        try {
            InputStream inputStream = this.f49805m;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    z15 z15Var = this.f49803k;
                    String str = m93.f52494a;
                    throw new jd5(e10, z15Var, 2000, 3);
                }
            }
            this.f49805m = null;
            m50659k();
            if (this.f49806n) {
                this.f49806n = false;
                m53064g();
            }
            this.f49804l = null;
            this.f49803k = null;
            TrafficStats.clearThreadStatsTag();
        } catch (Throwable th2) {
            this.f49805m = null;
            m50659k();
            if (this.f49806n) {
                this.f49806n = false;
                m53064g();
            }
            this.f49804l = null;
            this.f49803k = null;
            TrafficStats.clearThreadStatsTag();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m50659k() {
        HttpURLConnection httpURLConnection = this.f49804l;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e10) {
                t82.m56038f("DefaultHttpDataSource", "Unexpected error while disconnecting", e10);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ux4
    public final Uri zzc() {
        HttpURLConnection httpURLConnection = this.f49804l;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        z15 z15Var = this.f49803k;
        if (z15Var != null) {
            return z15Var.f60662a;
        }
        return null;
    }
}
