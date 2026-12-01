package com.baidu.location.p075e;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.location.p070b.C3650c;
import com.baidu.location.p070b.C3659l;
import com.baidu.location.p070b.C3665r;
import com.efs.sdk.base.Constants;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Authenticator;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* JADX INFO: renamed from: com.baidu.location.e.f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3744f {

    /* JADX INFO: renamed from: eh */
    public String f17763eh = null;

    /* JADX INFO: renamed from: ei */
    public int f17764ei = 1;

    /* JADX INFO: renamed from: ej */
    public String f17765ej = null;

    /* JADX INFO: renamed from: ek */
    public byte[] f17766ek = null;

    /* JADX INFO: renamed from: el */
    public Map<String, Object> f17767el = null;

    /* JADX INFO: renamed from: em */
    public String f17768em = null;

    /* JADX INFO: renamed from: en */
    public byte[] f17769en = null;

    /* JADX INFO: renamed from: eo */
    public byte[] f17770eo = null;

    /* JADX INFO: renamed from: ep */
    public String f17771ep = null;

    /* JADX INFO: renamed from: eq */
    public boolean f17772eq = false;

    /* JADX INFO: renamed from: er */
    public String f17773er = null;

    /* JADX INFO: renamed from: es */
    public long f17774es = 0;

    /* JADX INFO: renamed from: eg */
    public static int f17761eg = C3736a.f17669f;

    /* JADX INFO: renamed from: a */
    private static String f17759a = "10.0.0.172";

    /* JADX INFO: renamed from: b */
    private static int f17760b = 80;

    /* JADX INFO: renamed from: et */
    protected static int f17762et = 0;

    /* JADX INFO: renamed from: com.baidu.location.e.f$a */
    public static class a implements HostnameVerifier {

        /* JADX INFO: renamed from: a */
        private HttpsURLConnection f17791a;

        public a(HttpsURLConnection httpsURLConnection) {
            this.f17791a = httpsURLConnection;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            String requestProperty = this.f17791a.getRequestProperty("Host");
            if (requestProperty == null) {
                requestProperty = this.f17791a.getURL().getHost();
            }
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(requestProperty, sSLSession);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16457a(String str) {
        C3665r c3665rM16024a;
        String str2;
        mo15754a();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f17773er != null) {
            c3665rM16024a = C3665r.m16024a();
            str2 = this.f17773er;
        } else {
            c3665rM16024a = C3665r.m16024a();
            str2 = null;
        }
        c3665rM16024a.m16028a(str2);
        C3665r.m16024a().m16029a(this.f17767el, str, new C3665r.a() { // from class: com.baidu.location.e.f.1
            @Override // com.baidu.location.p070b.C3665r.a
            /* JADX INFO: renamed from: a */
            public void mo16031a(int i10, String str3, byte[] bArr) {
                AbstractC3744f abstractC3744f = AbstractC3744f.this;
                if (i10 != 200) {
                    abstractC3744f.f17765ej = null;
                    abstractC3744f.mo15756a(false);
                    return;
                }
                abstractC3744f.f17774es = System.currentTimeMillis() - jCurrentTimeMillis;
                AbstractC3744f abstractC3744f2 = AbstractC3744f.this;
                abstractC3744f2.f17765ej = str3;
                abstractC3744f2.f17766ek = bArr;
                abstractC3744f2.mo15756a(true);
            }

            @Override // com.baidu.location.p070b.C3665r.a
            /* JADX INFO: renamed from: a */
            public void mo16030a(int i10, String str3) {
                AbstractC3744f abstractC3744f = AbstractC3744f.this;
                abstractC3744f.f17765ej = null;
                abstractC3744f.mo15756a(false);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo15754a();

    /* JADX INFO: renamed from: a */
    public abstract void mo15756a(boolean z10);

    /* JADX INFO: renamed from: b */
    public void m16460b(final String str) {
        if (C3650c.m15807b().f17014ds != 1) {
            try {
                new Thread() { // from class: com.baidu.location.e.f.5
                    /* JADX WARN: Code duplicated, block: B:100:0x020b  */
                    /* JADX WARN: Code duplicated, block: B:114:0x0239  */
                    /* JADX WARN: Code duplicated, block: B:127:0x0254  */
                    /* JADX WARN: Code duplicated, block: B:141:0x026b A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:148:0x0219 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:150:0x0259 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:152:0x0262 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:156:0x0247 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:158:0x0210 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:161:0x023e A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:175:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:176:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:177:? A[SYNTHETIC] */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Not initialized variable reg: 11, insn: 0x019e: MOVE (r16 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:71:0x019d */
                    /* JADX WARN: Type inference failed for: r6v15 */
                    /* JADX WARN: Type inference failed for: r6v19 */
                    /* JADX WARN: Type inference failed for: r6v2, types: [java.io.ByteArrayOutputStream] */
                    /* JADX WARN: Type inference failed for: r6v25 */
                    /* JADX WARN: Type inference failed for: r6v26 */
                    /* JADX WARN: Type inference failed for: r9v1 */
                    /* JADX WARN: Type inference failed for: r9v12 */
                    /* JADX WARN: Type inference failed for: r9v16 */
                    /* JADX WARN: Type inference failed for: r9v2, types: [java.net.HttpURLConnection] */
                    /* JADX WARN: Type inference failed for: r9v20 */
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() throws Throwable {
                        ?? r10;
                        OutputStream outputStream;
                        OutputStream outputStream2;
                        InputStream inputStream;
                        ?? r11;
                        boolean z10;
                        HttpsURLConnection httpsURLConnection;
                        ByteArrayOutputStream byteArrayOutputStream;
                        HttpsURLConnection httpsURLConnection2;
                        OutputStream outputStream3;
                        URLConnection uRLConnectionOpenConnection;
                        InputStream inputStream2;
                        ByteArrayOutputStream byteArrayOutputStream2;
                        AbstractC3744f.this.mo15754a();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        AbstractC3744f abstractC3744f = AbstractC3744f.this;
                        abstractC3744f.f17763eh = str;
                        try {
                            try {
                                try {
                                    HttpsURLConnection.setDefaultSSLSocketFactory(C3746h.m16500k());
                                    StringBuffer stringBuffer = new StringBuffer();
                                    boolean zM15935a = C3659l.m15931a().m15935a(AbstractC3744f.this.f17763eh);
                                    URL url = !zM15935a ? new URL(AbstractC3744f.this.f17763eh) : new URL(C3659l.m15931a().m15937b(AbstractC3744f.this.f17763eh));
                                    String str2 = C3746h.f17846aZ;
                                    int i10 = C3746h.f17874ba;
                                    if (TextUtils.isEmpty(str2) || i10 == -1) {
                                        uRLConnectionOpenConnection = url.openConnection();
                                    } else {
                                        Proxy proxy = new Proxy(Proxy.Type.SOCKS, new InetSocketAddress(str2, i10));
                                        final String str3 = C3746h.f17875bb;
                                        final String str4 = C3746h.f17876bc;
                                        if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                                            Authenticator.setDefault(new Authenticator() { // from class: com.baidu.location.e.f.5.1
                                                @Override // java.net.Authenticator
                                                public PasswordAuthentication getPasswordAuthentication() {
                                                    return new PasswordAuthentication(str3, str4.toCharArray());
                                                }
                                            });
                                        }
                                        uRLConnectionOpenConnection = url.openConnection(proxy);
                                    }
                                    httpsURLConnection2 = (HttpsURLConnection) uRLConnectionOpenConnection;
                                    if (zM15935a) {
                                        try {
                                            httpsURLConnection2.setRequestProperty("Host", C3742d.f17729a);
                                        } catch (Error e10) {
                                            e = e10;
                                            byteArrayOutputStream = null;
                                            inputStream = null;
                                            outputStream3 = null;
                                            e.printStackTrace();
                                            Log.i("baidu_location_service", "https NetworkCommunicationError!");
                                            AbstractC3744f abstractC3744f2 = AbstractC3744f.this;
                                            abstractC3744f2.f17765ej = null;
                                            abstractC3744f2.mo15756a(false);
                                            if (httpsURLConnection2 != null) {
                                                httpsURLConnection2.disconnect();
                                            }
                                            if (outputStream3 != null) {
                                                try {
                                                    outputStream3.close();
                                                } catch (Exception unused) {
                                                    Log.d("baidu_location_service", "close os IOException!");
                                                }
                                            }
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (Exception unused2) {
                                                    Log.d("baidu_location_service", "close is IOException!");
                                                }
                                            }
                                            if (byteArrayOutputStream == null) {
                                                return;
                                            }
                                            byteArrayOutputStream.close();
                                        } catch (Exception e11) {
                                            e = e11;
                                            byteArrayOutputStream = null;
                                            inputStream = null;
                                            outputStream3 = null;
                                            e.printStackTrace();
                                            Log.i("baidu_location_service", "https NetworkCommunicationException!");
                                            AbstractC3744f abstractC3744f3 = AbstractC3744f.this;
                                            abstractC3744f3.f17765ej = null;
                                            abstractC3744f3.mo15756a(false);
                                            if (httpsURLConnection2 != null) {
                                                httpsURLConnection2.disconnect();
                                            }
                                            if (outputStream3 != null) {
                                                try {
                                                    outputStream3.close();
                                                } catch (Exception unused3) {
                                                    Log.d("baidu_location_service", "close os IOException!");
                                                }
                                            }
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (Exception unused4) {
                                                    Log.d("baidu_location_service", "close is IOException!");
                                                }
                                            }
                                            if (byteArrayOutputStream == null) {
                                                return;
                                            }
                                            byteArrayOutputStream.close();
                                        } catch (Throwable th2) {
                                            th = th2;
                                            httpsURLConnection = httpsURLConnection2;
                                            z10 = false;
                                            inputStream = null;
                                            outputStream2 = null;
                                            r11 = z10;
                                            r10 = httpsURLConnection;
                                            if (r10 != 0) {
                                                r10.disconnect();
                                            }
                                            if (outputStream2 != null) {
                                                try {
                                                    outputStream2.close();
                                                } catch (Exception unused5) {
                                                    Log.d("baidu_location_service", "close os IOException!");
                                                }
                                            }
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (Exception unused6) {
                                                    Log.d("baidu_location_service", "close is IOException!");
                                                }
                                            }
                                            if (r11 != 0) {
                                                throw th;
                                            }
                                            try {
                                                r11.close();
                                                throw th;
                                            } catch (Exception unused7) {
                                                Log.d("baidu_location_service", "close baos IOException!");
                                                throw th;
                                            }
                                        }
                                    }
                                    httpsURLConnection2.setInstanceFollowRedirects(false);
                                    httpsURLConnection2.setDoOutput(true);
                                    httpsURLConnection2.setDoInput(true);
                                    httpsURLConnection2.setConnectTimeout(C3736a.f17664a);
                                    httpsURLConnection2.setReadTimeout(C3736a.f17665b);
                                    httpsURLConnection2.setRequestMethod("POST");
                                    httpsURLConnection2.setHostnameVerifier(new a(httpsURLConnection2));
                                    httpsURLConnection2.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                                    String str5 = AbstractC3744f.this.f17773er;
                                    if (str5 != null) {
                                        httpsURLConnection2.setRequestProperty("alwd", str5);
                                    }
                                    httpsURLConnection2.setRequestProperty("Accept-Encoding", Constants.CP_GZIP);
                                    String str6 = C3746h.f17869aw;
                                    if (str6 != null) {
                                        httpsURLConnection2.setRequestProperty("bd-loc-android", str6);
                                    }
                                    for (Map.Entry<String, Object> entry : AbstractC3744f.this.f17767el.entrySet()) {
                                        stringBuffer.append(entry.getKey());
                                        stringBuffer.append("=");
                                        stringBuffer.append(entry.getValue());
                                        stringBuffer.append("&");
                                    }
                                    if (stringBuffer.length() > 0) {
                                        stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                                    }
                                    outputStream3 = httpsURLConnection2.getOutputStream();
                                    try {
                                        outputStream3.write(stringBuffer.toString().getBytes());
                                        outputStream3.flush();
                                        if (httpsURLConnection2.getResponseCode() == 200) {
                                            inputStream = httpsURLConnection2.getInputStream();
                                            try {
                                                AbstractC3744f.this.f17774es = System.currentTimeMillis() - jCurrentTimeMillis;
                                                String contentEncoding = httpsURLConnection2.getContentEncoding();
                                                if (contentEncoding != null && contentEncoding.contains(Constants.CP_GZIP)) {
                                                    inputStream = new GZIPInputStream(new BufferedInputStream(inputStream));
                                                }
                                                byteArrayOutputStream = new ByteArrayOutputStream();
                                                try {
                                                    byte[] bArr = new byte[1024];
                                                    while (true) {
                                                        int i11 = inputStream.read(bArr);
                                                        if (i11 == -1) {
                                                            break;
                                                        } else {
                                                            byteArrayOutputStream.write(bArr, 0, i11);
                                                        }
                                                    }
                                                    AbstractC3744f.this.f17765ej = new String(byteArrayOutputStream.toByteArray(), DataUtil.UTF8);
                                                    AbstractC3744f.this.mo15756a(true);
                                                    byteArrayOutputStream2 = byteArrayOutputStream;
                                                    inputStream2 = inputStream;
                                                } catch (Error e12) {
                                                    e = e12;
                                                    e.printStackTrace();
                                                    Log.i("baidu_location_service", "https NetworkCommunicationError!");
                                                    AbstractC3744f abstractC3744f4 = AbstractC3744f.this;
                                                    abstractC3744f4.f17765ej = null;
                                                    abstractC3744f4.mo15756a(false);
                                                    if (httpsURLConnection2 != null) {
                                                        httpsURLConnection2.disconnect();
                                                    }
                                                    if (outputStream3 != null) {
                                                        outputStream3.close();
                                                    }
                                                    if (inputStream != null) {
                                                        inputStream.close();
                                                    }
                                                    if (byteArrayOutputStream == null) {
                                                        return;
                                                    }
                                                    byteArrayOutputStream.close();
                                                } catch (Exception e13) {
                                                    e = e13;
                                                    e.printStackTrace();
                                                    Log.i("baidu_location_service", "https NetworkCommunicationException!");
                                                    AbstractC3744f abstractC3744f5 = AbstractC3744f.this;
                                                    abstractC3744f5.f17765ej = null;
                                                    abstractC3744f5.mo15756a(false);
                                                    if (httpsURLConnection2 != null) {
                                                        httpsURLConnection2.disconnect();
                                                    }
                                                    if (outputStream3 != null) {
                                                        outputStream3.close();
                                                    }
                                                    if (inputStream != null) {
                                                        inputStream.close();
                                                    }
                                                    if (byteArrayOutputStream == null) {
                                                        return;
                                                    }
                                                    byteArrayOutputStream.close();
                                                }
                                            } catch (Error e14) {
                                                e = e14;
                                                byteArrayOutputStream = null;
                                            } catch (Exception e15) {
                                                e = e15;
                                                byteArrayOutputStream = null;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                r10 = httpsURLConnection2;
                                                outputStream2 = outputStream3;
                                                r11 = 0;
                                                if (r10 != 0) {
                                                    r10.disconnect();
                                                }
                                                if (outputStream2 != null) {
                                                    outputStream2.close();
                                                }
                                                if (inputStream != null) {
                                                    inputStream.close();
                                                }
                                                if (r11 != 0) {
                                                    throw th;
                                                }
                                                r11.close();
                                                throw th;
                                            }
                                        } else {
                                            AbstractC3744f abstractC3744f6 = AbstractC3744f.this;
                                            abstractC3744f6.f17765ej = null;
                                            abstractC3744f6.mo15756a(false);
                                            inputStream2 = null;
                                            byteArrayOutputStream2 = null;
                                        }
                                        httpsURLConnection2.disconnect();
                                        try {
                                            outputStream3.close();
                                        } catch (Exception unused8) {
                                            Log.d("baidu_location_service", "close os IOException!");
                                        }
                                        if (inputStream2 != null) {
                                            try {
                                                inputStream2.close();
                                            } catch (Exception unused9) {
                                                Log.d("baidu_location_service", "close is IOException!");
                                            }
                                        }
                                        if (byteArrayOutputStream2 != null) {
                                            byteArrayOutputStream2.close();
                                        }
                                    } catch (Error e16) {
                                        e = e16;
                                        byteArrayOutputStream = null;
                                        inputStream = null;
                                    } catch (Exception e17) {
                                        e = e17;
                                        byteArrayOutputStream = null;
                                        inputStream = null;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        r10 = httpsURLConnection2;
                                        outputStream2 = outputStream3;
                                        r11 = 0;
                                        inputStream = null;
                                    }
                                } catch (Exception unused10) {
                                    Log.d("baidu_location_service", "close baos IOException!");
                                }
                            } catch (Error e18) {
                                e = e18;
                                byteArrayOutputStream = null;
                                httpsURLConnection2 = null;
                            } catch (Exception e19) {
                                e = e19;
                                byteArrayOutputStream = null;
                                httpsURLConnection2 = null;
                            } catch (Throwable th5) {
                                th = th5;
                                z10 = false;
                                httpsURLConnection = null;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            r10 = abstractC3744f;
                            outputStream2 = outputStream;
                            r11 = jCurrentTimeMillis;
                        }
                    }
                }.start();
            } catch (Throwable unused) {
                mo15756a(false);
            }
        } else if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            new Thread(new Runnable() { // from class: com.baidu.location.e.f.3
                @Override // java.lang.Runnable
                public void run() {
                    AbstractC3744f.this.m16457a(str);
                }
            }).start();
        } else {
            new Thread(new Runnable() { // from class: com.baidu.location.e.f.4
                @Override // java.lang.Runnable
                public void run() {
                    AbstractC3744f.this.m16457a(str);
                }
            }).start();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m16458a(ExecutorService executorService, final String str) {
        try {
            executorService.execute(new Runnable() { // from class: com.baidu.location.e.f.6
                /* JADX WARN: Code duplicated, block: B:110:0x01e8  */
                /* JADX WARN: Code duplicated, block: B:128:0x01ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:139:0x01f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:143:0x01ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:159:? A[SYNTHETIC] */
                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    InputStream inputStream;
                    OutputStream outputStream;
                    ByteArrayOutputStream byteArrayOutputStream;
                    HttpsURLConnection httpsURLConnection;
                    ByteArrayOutputStream byteArrayOutputStream2;
                    AbstractC3744f.this.mo15754a();
                    AbstractC3744f.this.f17763eh = str;
                    HttpsURLConnection httpsURLConnection2 = null;
                    InputStream inputStream2 = null;
                    try {
                        try {
                            StringBuffer stringBuffer = new StringBuffer();
                            boolean zM15935a = C3659l.m15931a().m15935a(AbstractC3744f.this.f17763eh);
                            httpsURLConnection = (HttpsURLConnection) (!zM15935a ? new URL(AbstractC3744f.this.f17763eh) : new URL(C3659l.m15931a().m15937b(AbstractC3744f.this.f17763eh))).openConnection();
                            try {
                                httpsURLConnection.setInstanceFollowRedirects(false);
                                httpsURLConnection.setDoOutput(true);
                                httpsURLConnection.setDoInput(true);
                                httpsURLConnection.setConnectTimeout(C3736a.f17664a);
                                httpsURLConnection.setReadTimeout(C3736a.f17665b);
                                httpsURLConnection.setRequestMethod("POST");
                                httpsURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                                httpsURLConnection.setRequestProperty("Accept-Encoding", Constants.CP_GZIP);
                                String str2 = C3746h.f17869aw;
                                if (str2 != null) {
                                    httpsURLConnection.setRequestProperty("bd-loc-android", str2);
                                }
                                if (zM15935a) {
                                    httpsURLConnection.setRequestProperty("Host", C3742d.f17729a);
                                }
                                for (Map.Entry<String, Object> entry : AbstractC3744f.this.f17767el.entrySet()) {
                                    stringBuffer.append(entry.getKey());
                                    stringBuffer.append("=");
                                    stringBuffer.append(entry.getValue());
                                    stringBuffer.append("&");
                                }
                                if (stringBuffer.length() > 0) {
                                    stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                                }
                                outputStream = httpsURLConnection.getOutputStream();
                                try {
                                    outputStream.write(stringBuffer.toString().getBytes());
                                    outputStream.flush();
                                    if (httpsURLConnection.getResponseCode() == 200) {
                                        inputStream = httpsURLConnection.getInputStream();
                                        try {
                                            String contentEncoding = httpsURLConnection.getContentEncoding();
                                            if (contentEncoding != null && contentEncoding.contains(Constants.CP_GZIP)) {
                                                inputStream = new GZIPInputStream(new BufferedInputStream(inputStream));
                                            }
                                            byteArrayOutputStream2 = new ByteArrayOutputStream();
                                            try {
                                                byte[] bArr = new byte[1024];
                                                while (true) {
                                                    int i10 = inputStream.read(bArr);
                                                    if (i10 == -1) {
                                                        break;
                                                    } else {
                                                        byteArrayOutputStream2.write(bArr, 0, i10);
                                                    }
                                                }
                                                AbstractC3744f.this.f17765ej = new String(byteArrayOutputStream2.toByteArray(), DataUtil.UTF8);
                                                AbstractC3744f.this.mo15756a(true);
                                                inputStream2 = inputStream;
                                            } catch (Error e10) {
                                                e = e10;
                                                e.printStackTrace();
                                                Log.i("baidu_location_service", "https NetworkCommunicationError!");
                                                AbstractC3744f abstractC3744f = AbstractC3744f.this;
                                                abstractC3744f.f17765ej = null;
                                                abstractC3744f.mo15756a(false);
                                                if (httpsURLConnection != null) {
                                                    httpsURLConnection.disconnect();
                                                }
                                                if (outputStream != null) {
                                                    try {
                                                        outputStream.close();
                                                    } catch (Exception unused) {
                                                        Log.d("baidu_location_service", "close os IOException!");
                                                    }
                                                }
                                                if (inputStream != null) {
                                                    try {
                                                        inputStream.close();
                                                    } catch (Exception unused2) {
                                                        Log.d("baidu_location_service", "close is IOException!");
                                                    }
                                                }
                                                if (byteArrayOutputStream2 == null) {
                                                    return;
                                                }
                                            } catch (Exception e11) {
                                                e = e11;
                                                e.printStackTrace();
                                                Log.i("baidu_location_service", "https NetworkCommunicationException!");
                                                AbstractC3744f abstractC3744f2 = AbstractC3744f.this;
                                                abstractC3744f2.f17765ej = null;
                                                abstractC3744f2.mo15756a(false);
                                                if (httpsURLConnection != null) {
                                                    httpsURLConnection.disconnect();
                                                }
                                                if (outputStream != null) {
                                                    try {
                                                        outputStream.close();
                                                    } catch (Exception unused3) {
                                                        Log.d("baidu_location_service", "close os IOException!");
                                                    }
                                                }
                                                if (inputStream != null) {
                                                    try {
                                                        inputStream.close();
                                                    } catch (Exception unused4) {
                                                        Log.d("baidu_location_service", "close is IOException!");
                                                    }
                                                }
                                                if (byteArrayOutputStream2 == null) {
                                                    return;
                                                }
                                            }
                                        } catch (Error e12) {
                                            e = e12;
                                            byteArrayOutputStream2 = null;
                                        } catch (Exception e13) {
                                            e = e13;
                                            byteArrayOutputStream2 = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            byteArrayOutputStream = null;
                                            httpsURLConnection2 = httpsURLConnection;
                                            if (httpsURLConnection2 != null) {
                                                httpsURLConnection2.disconnect();
                                            }
                                            if (outputStream != null) {
                                                try {
                                                    outputStream.close();
                                                } catch (Exception unused5) {
                                                    Log.d("baidu_location_service", "close os IOException!");
                                                }
                                            }
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (Exception unused6) {
                                                    Log.d("baidu_location_service", "close is IOException!");
                                                }
                                            }
                                            if (byteArrayOutputStream != null) {
                                                throw th;
                                            }
                                            try {
                                                byteArrayOutputStream.close();
                                                throw th;
                                            } catch (Exception unused7) {
                                                Log.d("baidu_location_service", "close baos IOException!");
                                                throw th;
                                            }
                                        }
                                    } else {
                                        AbstractC3744f abstractC3744f3 = AbstractC3744f.this;
                                        abstractC3744f3.f17765ej = null;
                                        abstractC3744f3.mo15756a(false);
                                        byteArrayOutputStream2 = null;
                                    }
                                    httpsURLConnection.disconnect();
                                    try {
                                        outputStream.close();
                                    } catch (Exception unused8) {
                                        Log.d("baidu_location_service", "close os IOException!");
                                    }
                                    if (inputStream2 != null) {
                                        try {
                                            inputStream2.close();
                                        } catch (Exception unused9) {
                                            Log.d("baidu_location_service", "close is IOException!");
                                        }
                                    }
                                    if (byteArrayOutputStream2 == null) {
                                        return;
                                    }
                                } catch (Error e14) {
                                    e = e14;
                                    inputStream = null;
                                    byteArrayOutputStream2 = null;
                                } catch (Exception e15) {
                                    e = e15;
                                    inputStream = null;
                                    byteArrayOutputStream2 = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    inputStream = null;
                                    byteArrayOutputStream = null;
                                }
                            } catch (Error e16) {
                                e = e16;
                                inputStream = null;
                                outputStream = null;
                                byteArrayOutputStream2 = null;
                            } catch (Exception e17) {
                                e = e17;
                                inputStream = null;
                                outputStream = null;
                                byteArrayOutputStream2 = null;
                            } catch (Throwable th4) {
                                th = th4;
                                inputStream = null;
                                outputStream = null;
                                byteArrayOutputStream = null;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    } catch (Error e18) {
                        e = e18;
                        inputStream = null;
                        outputStream = null;
                        httpsURLConnection = null;
                        byteArrayOutputStream2 = null;
                    } catch (Exception e19) {
                        e = e19;
                        inputStream = null;
                        outputStream = null;
                        httpsURLConnection = null;
                        byteArrayOutputStream2 = null;
                    } catch (Throwable th6) {
                        th = th6;
                        inputStream = null;
                        outputStream = null;
                        byteArrayOutputStream = null;
                        if (httpsURLConnection2 != null) {
                            httpsURLConnection2.disconnect();
                        }
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (byteArrayOutputStream != null) {
                            throw th;
                        }
                        byteArrayOutputStream.close();
                        throw th;
                    }
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Exception unused10) {
                        Log.d("baidu_location_service", "close baos IOException!");
                    }
                }
            });
        } catch (Throwable unused) {
            mo15756a(false);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m16459a(ExecutorService executorService, final boolean z10, final String str) {
        try {
            executorService.execute(new Runnable() { // from class: com.baidu.location.e.f.2
                /* JADX WARN: Code duplicated, block: B:109:0x01d7 A[Catch: Exception -> 0x01b1, TRY_ENTER, TRY_LEAVE, TryCatch #8 {Exception -> 0x01b1, blocks: (B:91:0x01ad, B:109:0x01d7), top: B:141:0x01ad }] */
                /* JADX WARN: Code duplicated, block: B:113:0x01de A[LOOP:0: B:3:0x001a->B:113:0x01de, LOOP_END] */
                /* JADX WARN: Code duplicated, block: B:115:0x01e4  */
                /* JADX WARN: Code duplicated, block: B:130:0x0205  */
                /* JADX WARN: Code duplicated, block: B:131:0x0214  */
                /* JADX WARN: Code duplicated, block: B:135:0x01e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:139:0x01f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:141:0x01ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:143:0x019b A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:147:0x01a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:151:0x01c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:153:0x01ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:155:0x01fb A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:170:0x0203 A[EDGE_INSN: B:170:0x0203->B:129:0x0203 BREAK  A[LOOP:0: B:3:0x001a->B:113:0x01de], SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:173:? A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:81:0x0196  */
                /* JADX WARN: Code duplicated, block: B:99:0x01c0  */
                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    OutputStream outputStream;
                    OutputStream outputStream2;
                    ByteArrayOutputStream byteArrayOutputStream;
                    InputStream inputStream;
                    InputStream inputStream2;
                    boolean z11;
                    AbstractC3744f abstractC3744f = AbstractC3744f.this;
                    abstractC3744f.f17763eh = C3742d.f17733e;
                    abstractC3744f.mo15754a();
                    HttpsURLConnection httpsURLConnection = null;
                    for (int i10 = AbstractC3744f.this.f17764ei; i10 > 0; i10--) {
                        try {
                            URL url = new URL(AbstractC3744f.this.f17763eh);
                            StringBuffer stringBuffer = new StringBuffer();
                            for (Map.Entry<String, Object> entry : AbstractC3744f.this.f17767el.entrySet()) {
                                stringBuffer.append(entry.getKey());
                                stringBuffer.append("=");
                                stringBuffer.append(entry.getValue());
                                stringBuffer.append("&");
                            }
                            if (stringBuffer.length() > 0) {
                                stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                            }
                            HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) url.openConnection();
                            try {
                                httpsURLConnection2.setRequestMethod("POST");
                                httpsURLConnection2.setDoInput(true);
                                httpsURLConnection2.setDoOutput(true);
                                httpsURLConnection2.setUseCaches(false);
                                httpsURLConnection2.setConnectTimeout(C3736a.f17664a);
                                httpsURLConnection2.setReadTimeout(C3736a.f17664a);
                                httpsURLConnection2.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
                                httpsURLConnection2.setRequestProperty("Accept-Charset", "UTF-8");
                                httpsURLConnection2.setRequestProperty("Accept-Encoding", Constants.CP_GZIP);
                                String str2 = C3746h.f17869aw;
                                if (str2 != null) {
                                    httpsURLConnection2.setRequestProperty("bd-loc-android", str2);
                                }
                                if (!TextUtils.isEmpty(str)) {
                                    httpsURLConnection2.setRequestProperty("Host", str);
                                }
                                httpsURLConnection2.setHostnameVerifier(new a(httpsURLConnection2));
                                OutputStream outputStream3 = httpsURLConnection2.getOutputStream();
                                try {
                                    outputStream3.write(stringBuffer.toString().getBytes());
                                    outputStream3.flush();
                                    if (httpsURLConnection2.getResponseCode() == 200) {
                                        inputStream2 = httpsURLConnection2.getInputStream();
                                        try {
                                            String contentEncoding = httpsURLConnection2.getContentEncoding();
                                            if (contentEncoding != null && contentEncoding.contains(Constants.CP_GZIP)) {
                                                inputStream2 = new GZIPInputStream(new BufferedInputStream(inputStream2));
                                            }
                                            byteArrayOutputStream = new ByteArrayOutputStream();
                                            try {
                                                byte[] bArr = new byte[1024];
                                                while (true) {
                                                    int i11 = inputStream2.read(bArr);
                                                    if (i11 == -1) {
                                                        break;
                                                    } else {
                                                        byteArrayOutputStream.write(bArr, 0, i11);
                                                    }
                                                }
                                                AbstractC3744f.this.f17765ej = new String(byteArrayOutputStream.toByteArray(), DataUtil.UTF8);
                                                if (z10) {
                                                    AbstractC3744f.this.f17769en = byteArrayOutputStream.toByteArray();
                                                }
                                                AbstractC3744f.this.mo15756a(true);
                                                z11 = true;
                                            } catch (Error unused) {
                                                outputStream = outputStream3;
                                                httpsURLConnection = httpsURLConnection2;
                                                try {
                                                    Log.d("baidu_location_service", "NetworkCommunicationError!");
                                                    if (httpsURLConnection != null) {
                                                        httpsURLConnection.disconnect();
                                                    }
                                                    if (outputStream != null) {
                                                        try {
                                                            outputStream.close();
                                                        } catch (Exception unused2) {
                                                            Log.d("baidu_location_service", "close os IOException!");
                                                        }
                                                    }
                                                    if (inputStream2 != null) {
                                                        try {
                                                            inputStream2.close();
                                                        } catch (Exception unused3) {
                                                            Log.d("baidu_location_service", "close is IOException!");
                                                        }
                                                    }
                                                    if (byteArrayOutputStream != null) {
                                                        try {
                                                            byteArrayOutputStream.close();
                                                        } catch (Exception unused4) {
                                                            Log.d("baidu_location_service", "close baos IOException!");
                                                        }
                                                    }
                                                    z11 = false;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    inputStream = inputStream2;
                                                    if (httpsURLConnection != null) {
                                                        httpsURLConnection.disconnect();
                                                    }
                                                    if (outputStream != null) {
                                                        try {
                                                            outputStream.close();
                                                        } catch (Exception unused5) {
                                                            Log.d("baidu_location_service", "close os IOException!");
                                                        }
                                                    }
                                                    if (inputStream != null) {
                                                        try {
                                                            inputStream.close();
                                                        } catch (Exception unused6) {
                                                            Log.d("baidu_location_service", "close is IOException!");
                                                        }
                                                    }
                                                    if (byteArrayOutputStream == null) {
                                                        throw th;
                                                    }
                                                    try {
                                                        byteArrayOutputStream.close();
                                                        throw th;
                                                    } catch (Exception unused7) {
                                                        Log.d("baidu_location_service", "close baos IOException!");
                                                        throw th;
                                                    }
                                                }
                                            } catch (Exception unused8) {
                                                outputStream2 = outputStream3;
                                                httpsURLConnection = httpsURLConnection2;
                                                Log.d("baidu_location_service", "NetworkCommunicationException!");
                                                if (httpsURLConnection != null) {
                                                    httpsURLConnection.disconnect();
                                                }
                                                if (outputStream2 != null) {
                                                    try {
                                                        outputStream2.close();
                                                    } catch (Exception unused9) {
                                                        Log.d("baidu_location_service", "close os IOException!");
                                                    }
                                                }
                                                if (inputStream2 != null) {
                                                    try {
                                                        inputStream2.close();
                                                    } catch (Exception unused10) {
                                                        Log.d("baidu_location_service", "close is IOException!");
                                                    }
                                                }
                                                if (byteArrayOutputStream != null) {
                                                    byteArrayOutputStream.close();
                                                }
                                                z11 = false;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                outputStream = outputStream3;
                                                httpsURLConnection = httpsURLConnection2;
                                                inputStream = inputStream2;
                                                if (httpsURLConnection != null) {
                                                    httpsURLConnection.disconnect();
                                                }
                                                if (outputStream != null) {
                                                    outputStream.close();
                                                }
                                                if (inputStream != null) {
                                                    inputStream.close();
                                                }
                                                if (byteArrayOutputStream == null) {
                                                    throw th;
                                                }
                                                byteArrayOutputStream.close();
                                                throw th;
                                            }
                                        } catch (Error unused11) {
                                            outputStream = outputStream3;
                                            httpsURLConnection = httpsURLConnection2;
                                            byteArrayOutputStream = null;
                                            Log.d("baidu_location_service", "NetworkCommunicationError!");
                                            if (httpsURLConnection != null) {
                                                httpsURLConnection.disconnect();
                                            }
                                            if (outputStream != null) {
                                                outputStream.close();
                                            }
                                            if (inputStream2 != null) {
                                                inputStream2.close();
                                            }
                                            if (byteArrayOutputStream != null) {
                                                byteArrayOutputStream.close();
                                            }
                                            z11 = false;
                                            if (z11) {
                                                break;
                                                if (i10 > 0) {
                                                    AbstractC3744f.f17762et = 0;
                                                    return;
                                                }
                                                AbstractC3744f.f17762et++;
                                                AbstractC3744f abstractC3744f2 = AbstractC3744f.this;
                                                abstractC3744f2.f17765ej = null;
                                                abstractC3744f2.mo15756a(false);
                                            }
                                        } catch (Exception unused12) {
                                            outputStream2 = outputStream3;
                                            httpsURLConnection = httpsURLConnection2;
                                            byteArrayOutputStream = null;
                                            Log.d("baidu_location_service", "NetworkCommunicationException!");
                                            if (httpsURLConnection != null) {
                                                httpsURLConnection.disconnect();
                                            }
                                            if (outputStream2 != null) {
                                                outputStream2.close();
                                            }
                                            if (inputStream2 != null) {
                                                inputStream2.close();
                                            }
                                            if (byteArrayOutputStream != null) {
                                                byteArrayOutputStream.close();
                                            }
                                            z11 = false;
                                            if (z11) {
                                                break;
                                                if (i10 > 0) {
                                                    AbstractC3744f.f17762et = 0;
                                                    return;
                                                }
                                                AbstractC3744f.f17762et++;
                                                AbstractC3744f abstractC3744f3 = AbstractC3744f.this;
                                                abstractC3744f3.f17765ej = null;
                                                abstractC3744f3.mo15756a(false);
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            outputStream = outputStream3;
                                            httpsURLConnection = httpsURLConnection2;
                                            inputStream = inputStream2;
                                            byteArrayOutputStream = null;
                                            if (httpsURLConnection != null) {
                                                httpsURLConnection.disconnect();
                                            }
                                            if (outputStream != null) {
                                                outputStream.close();
                                            }
                                            if (inputStream != null) {
                                                inputStream.close();
                                            }
                                            if (byteArrayOutputStream == null) {
                                                throw th;
                                            }
                                            byteArrayOutputStream.close();
                                            throw th;
                                        }
                                    } else {
                                        z11 = false;
                                        inputStream2 = null;
                                        byteArrayOutputStream = null;
                                    }
                                    httpsURLConnection2.disconnect();
                                    try {
                                        outputStream3.close();
                                    } catch (Exception unused13) {
                                        Log.d("baidu_location_service", "close os IOException!");
                                    }
                                    if (inputStream2 != null) {
                                        try {
                                            inputStream2.close();
                                        } catch (Exception unused14) {
                                            Log.d("baidu_location_service", "close is IOException!");
                                        }
                                    }
                                    if (byteArrayOutputStream != null) {
                                        try {
                                            byteArrayOutputStream.close();
                                        } catch (Exception unused15) {
                                            Log.d("baidu_location_service", "close baos IOException!");
                                        }
                                    }
                                    httpsURLConnection = httpsURLConnection2;
                                } catch (Error unused16) {
                                    outputStream = outputStream3;
                                    httpsURLConnection = httpsURLConnection2;
                                    inputStream2 = null;
                                    byteArrayOutputStream = null;
                                    Log.d("baidu_location_service", "NetworkCommunicationError!");
                                    if (httpsURLConnection != null) {
                                        httpsURLConnection.disconnect();
                                    }
                                    if (outputStream != null) {
                                        outputStream.close();
                                    }
                                    if (inputStream2 != null) {
                                        inputStream2.close();
                                    }
                                    if (byteArrayOutputStream != null) {
                                        byteArrayOutputStream.close();
                                    }
                                    z11 = false;
                                    if (z11) {
                                        break;
                                        if (i10 > 0) {
                                            AbstractC3744f.f17762et = 0;
                                            return;
                                        }
                                        AbstractC3744f.f17762et++;
                                        AbstractC3744f abstractC3744f4 = AbstractC3744f.this;
                                        abstractC3744f4.f17765ej = null;
                                        abstractC3744f4.mo15756a(false);
                                    }
                                } catch (Exception unused17) {
                                    outputStream2 = outputStream3;
                                    httpsURLConnection = httpsURLConnection2;
                                    inputStream2 = null;
                                    byteArrayOutputStream = null;
                                    Log.d("baidu_location_service", "NetworkCommunicationException!");
                                    if (httpsURLConnection != null) {
                                        httpsURLConnection.disconnect();
                                    }
                                    if (outputStream2 != null) {
                                        outputStream2.close();
                                    }
                                    if (inputStream2 != null) {
                                        inputStream2.close();
                                    }
                                    if (byteArrayOutputStream != null) {
                                        byteArrayOutputStream.close();
                                    }
                                    z11 = false;
                                    if (z11) {
                                        break;
                                        if (i10 > 0) {
                                            AbstractC3744f.f17762et = 0;
                                            return;
                                        }
                                        AbstractC3744f.f17762et++;
                                        AbstractC3744f abstractC3744f5 = AbstractC3744f.this;
                                        abstractC3744f5.f17765ej = null;
                                        abstractC3744f5.mo15756a(false);
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    outputStream = outputStream3;
                                    httpsURLConnection = httpsURLConnection2;
                                    byteArrayOutputStream = null;
                                    inputStream = null;
                                    if (httpsURLConnection != null) {
                                        httpsURLConnection.disconnect();
                                    }
                                    if (outputStream != null) {
                                        outputStream.close();
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (byteArrayOutputStream == null) {
                                        throw th;
                                    }
                                    byteArrayOutputStream.close();
                                    throw th;
                                }
                            } catch (Error unused18) {
                                httpsURLConnection = httpsURLConnection2;
                                outputStream = null;
                                inputStream2 = null;
                                byteArrayOutputStream = null;
                                Log.d("baidu_location_service", "NetworkCommunicationError!");
                                if (httpsURLConnection != null) {
                                    httpsURLConnection.disconnect();
                                }
                                if (outputStream != null) {
                                    outputStream.close();
                                }
                                if (inputStream2 != null) {
                                    inputStream2.close();
                                }
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                                z11 = false;
                                if (z11) {
                                    break;
                                    if (i10 > 0) {
                                        AbstractC3744f.f17762et = 0;
                                        return;
                                    }
                                    AbstractC3744f.f17762et++;
                                    AbstractC3744f abstractC3744f6 = AbstractC3744f.this;
                                    abstractC3744f6.f17765ej = null;
                                    abstractC3744f6.mo15756a(false);
                                }
                            } catch (Exception unused19) {
                                httpsURLConnection = httpsURLConnection2;
                                outputStream2 = null;
                                inputStream2 = null;
                                byteArrayOutputStream = null;
                                Log.d("baidu_location_service", "NetworkCommunicationException!");
                                if (httpsURLConnection != null) {
                                    httpsURLConnection.disconnect();
                                }
                                if (outputStream2 != null) {
                                    outputStream2.close();
                                }
                                if (inputStream2 != null) {
                                    inputStream2.close();
                                }
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                                z11 = false;
                                if (z11) {
                                    break;
                                    if (i10 > 0) {
                                        AbstractC3744f.f17762et = 0;
                                        return;
                                    }
                                    AbstractC3744f.f17762et++;
                                    AbstractC3744f abstractC3744f7 = AbstractC3744f.this;
                                    abstractC3744f7.f17765ej = null;
                                    abstractC3744f7.mo15756a(false);
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                httpsURLConnection = httpsURLConnection2;
                                outputStream = null;
                                byteArrayOutputStream = null;
                                inputStream = null;
                                if (httpsURLConnection != null) {
                                    httpsURLConnection.disconnect();
                                }
                                if (outputStream != null) {
                                    outputStream.close();
                                }
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                if (byteArrayOutputStream == null) {
                                    throw th;
                                }
                                byteArrayOutputStream.close();
                                throw th;
                            }
                        } catch (Error unused20) {
                        } catch (Exception unused21) {
                        } catch (Throwable th7) {
                            th = th7;
                        }
                        if (z11) {
                            break;
                        }
                    }
                    if (i10 > 0) {
                        AbstractC3744f.f17762et = 0;
                        return;
                    }
                    AbstractC3744f.f17762et++;
                    AbstractC3744f abstractC3744f8 = AbstractC3744f.this;
                    abstractC3744f8.f17765ej = null;
                    abstractC3744f8.mo15756a(false);
                }
            });
        } catch (Throwable unused) {
            mo15756a(false);
        }
    }
}
