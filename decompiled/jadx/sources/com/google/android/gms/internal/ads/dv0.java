package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.net.Uri;
import android.text.TextUtils;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.SequenceInputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class dv0 extends mp4 implements mh5 {

    /* JADX INFO: renamed from: v */
    public static final Pattern f46202v = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    /* JADX INFO: renamed from: e */
    public final int f46203e;

    /* JADX INFO: renamed from: f */
    public final int f46204f;

    /* JADX INFO: renamed from: g */
    public final String f46205g;

    /* JADX INFO: renamed from: h */
    public final lg5 f46206h;

    /* JADX INFO: renamed from: i */
    public z15 f46207i;

    /* JADX INFO: renamed from: j */
    public HttpURLConnection f46208j;

    /* JADX INFO: renamed from: k */
    public final Queue f46209k;

    /* JADX INFO: renamed from: l */
    public InputStream f46210l;

    /* JADX INFO: renamed from: m */
    public boolean f46211m;

    /* JADX INFO: renamed from: n */
    public int f46212n;

    /* JADX INFO: renamed from: o */
    public long f46213o;

    /* JADX INFO: renamed from: p */
    public long f46214p;

    /* JADX INFO: renamed from: q */
    public long f46215q;

    /* JADX INFO: renamed from: r */
    public long f46216r;

    /* JADX INFO: renamed from: s */
    public long f46217s;

    /* JADX INFO: renamed from: t */
    public final long f46218t;

    /* JADX INFO: renamed from: u */
    public final long f46219u;

    public dv0(String str, ni5 ni5Var, int i10, int i11, long j10, long j11) {
        super(true);
        rh1.m55120a(str);
        this.f46205g = str;
        this.f46206h = new lg5();
        this.f46203e = i10;
        this.f46204f = i11;
        this.f46209k = new ArrayDeque();
        this.f46218t = j10;
        this.f46219u = j11;
        if (ni5Var != null) {
            mo46822a(ni5Var);
        }
    }

    /* JADX INFO: renamed from: K0 */
    private final void m48383K0() {
        while (true) {
            Queue queue = this.f46209k;
            if (queue.isEmpty()) {
                this.f46208j = null;
                return;
            }
            try {
                ((HttpURLConnection) queue.remove()).disconnect();
            } catch (Exception e10) {
                int i10 = C21183m1.f102850b;
                C0195o.m905d("Unexpected error while disconnecting", e10);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: I0 */
    public final Map mo46820I0() {
        HttpURLConnection httpURLConnection = this.f46208j;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getHeaderFields();
    }

    @Override // com.google.android.gms.internal.ads.ti5
    /* JADX INFO: renamed from: U0 */
    public final int mo46821U0(byte[] bArr, int i10, int i11) throws jd5 {
        if (i11 == 0) {
            return 0;
        }
        try {
            long j10 = this.f46213o;
            long j11 = this.f46214p;
            if (j10 - j11 == 0) {
                return -1;
            }
            long j12 = this.f46215q + j11;
            long j13 = i11;
            long j14 = this.f46219u;
            long j15 = j12 + j13 + j14;
            long j16 = this.f46217s;
            long j17 = j16 + 1;
            if (j15 > j17) {
                long j18 = this.f46216r;
                if (j16 < j18) {
                    long jMin = Math.min(j18, Math.max(((this.f46218t + j17) - j14) - 1, (j17 + j13) - 1));
                    m48384h(j17, jMin, 2);
                    this.f46217s = jMin;
                    j16 = jMin;
                }
            }
            int i12 = this.f46210l.read(bArr, i10, (int) Math.min(j13, ((j16 + 1) - this.f46215q) - this.f46214p));
            if (i12 == -1) {
                throw new EOFException();
            }
            this.f46214p += (long) i12;
            m53063f(i12);
            return i12;
        } catch (IOException e10) {
            throw new jd5(e10, this.f46207i, 2000, 2);
        }
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: b */
    public final long mo46823b(z15 z15Var) throws jd5 {
        this.f46207i = z15Var;
        this.f46214p = 0L;
        long j10 = z15Var.f60666e;
        long j11 = z15Var.f60667f;
        long jMin = this.f46218t;
        if (j11 != -1) {
            jMin = Math.min(jMin, j11);
        }
        this.f46215q = j10;
        HttpURLConnection httpURLConnectionM48384h = m48384h(j10, (jMin + j10) - 1, 1);
        this.f46208j = httpURLConnectionM48384h;
        String headerField = httpURLConnectionM48384h.getHeaderField("Content-Range");
        if (!TextUtils.isEmpty(headerField)) {
            Matcher matcher = f46202v.matcher(headerField);
            if (matcher.find()) {
                try {
                    Long.parseLong(matcher.group(1));
                    long j12 = Long.parseLong(matcher.group(2));
                    long j13 = Long.parseLong(matcher.group(3));
                    long j14 = z15Var.f60667f;
                    if (j14 != -1) {
                        this.f46213o = j14;
                        this.f46216r = Math.max(j12, (this.f46215q + j14) - 1);
                    } else {
                        this.f46213o = j13 - this.f46215q;
                        this.f46216r = j13 - 1;
                    }
                    this.f46217s = j12;
                    this.f46211m = true;
                    m53062e(z15Var);
                    return this.f46213o;
                } catch (NumberFormatException unused) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(headerField).length() + 27);
                    sb2.append("Unexpected Content-Range [");
                    sb2.append(headerField);
                    sb2.append("]");
                    String string = sb2.toString();
                    int i10 = C21183m1.f102850b;
                    C0195o.m904c(string);
                }
            }
        }
        throw new bv0(headerField, z15Var);
    }

    /* JADX INFO: renamed from: h */
    public final HttpURLConnection m48384h(long j10, long j11, int i10) throws jd5 {
        IOException iOException;
        String string = this.f46207i.f60662a.toString();
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(string).openConnection();
            httpURLConnection.setConnectTimeout(this.f46203e);
            httpURLConnection.setReadTimeout(this.f46204f);
            for (Map.Entry entry : this.f46206h.m52284a().entrySet()) {
                try {
                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                } catch (IOException e10) {
                    iOException = e10;
                    String strValueOf = String.valueOf(string);
                    throw new jd5("Unable to connect to ".concat(strValueOf), iOException, this.f46207i, 2000, i10);
                }
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 7 + String.valueOf(j11).length());
            sb2.append("bytes=");
            sb2.append(j10);
            sb2.append("-");
            sb2.append(j11);
            httpURLConnection.setRequestProperty(JNISearchConst.JNI_RANGE, sb2.toString());
            httpURLConnection.setRequestProperty("User-Agent", this.f46205g);
            httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.connect();
            this.f46209k.add(httpURLConnection);
            String string2 = this.f46207i.f60662a.toString();
            try {
                int responseCode = httpURLConnection.getResponseCode();
                this.f46212n = responseCode;
                if (responseCode < 200 || responseCode > 299) {
                    Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                    m48383K0();
                    throw new cv0(this.f46212n, headerFields, this.f46207i, i10);
                }
                try {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    if (this.f46210l != null) {
                        inputStream = new SequenceInputStream(this.f46210l, inputStream);
                    }
                    this.f46210l = inputStream;
                    return httpURLConnection;
                } catch (IOException e11) {
                    m48383K0();
                    throw new jd5(e11, this.f46207i, 2000, i10);
                }
            } catch (IOException e12) {
                m48383K0();
                String strValueOf2 = String.valueOf(string2);
                throw new jd5("Unable to connect to ".concat(strValueOf2), e12, this.f46207i, 2000, i10);
            }
        } catch (IOException e13) {
            iOException = e13;
        }
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: j */
    public final void mo46826j() throws jd5 {
        try {
            InputStream inputStream = this.f46210l;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    throw new jd5(e10, this.f46207i, 2000, 3);
                }
            }
            this.f46210l = null;
            m48383K0();
            if (this.f46211m) {
                this.f46211m = false;
                m53064g();
            }
        } catch (Throwable th2) {
            this.f46210l = null;
            m48383K0();
            if (this.f46211m) {
                this.f46211m = false;
                m53064g();
            }
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.ux4
    public final Uri zzc() {
        HttpURLConnection httpURLConnection = this.f46208j;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }
}
