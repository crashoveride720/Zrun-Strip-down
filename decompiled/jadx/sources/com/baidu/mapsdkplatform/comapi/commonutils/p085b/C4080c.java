package com.baidu.mapsdkplatform.comapi.commonutils.p085b;

import android.text.TextUtils;
import com.baidu.mapapi.http.HttpClient;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLDecoder;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.commonutils.b.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4080c {

    /* JADX INFO: renamed from: d */
    private d f20337d;

    /* JADX INFO: renamed from: b */
    private int f20335b = 1;

    /* JADX INFO: renamed from: c */
    private List<RunnableC4079b> f20336c = new LinkedList();

    /* JADX INFO: renamed from: a */
    private ExecutorService f20334a = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.commonutils.b.c$b */
    public class b implements c {

        /* JADX INFO: renamed from: a */
        private File f20338a;

        private b(File file) {
            this.f20338a = file;
        }

        @Override // com.baidu.mapsdkplatform.comapi.commonutils.p085b.C4080c.c
        /* JADX INFO: renamed from: a */
        public void mo17530a(RunnableC4079b runnableC4079b) {
            if (C4080c.this.f20336c == null || C4080c.this.f20336c.size() == 0 || runnableC4079b == null || !runnableC4079b.m17523a() || C4080c.this.f20336c == null) {
                return;
            }
            C4080c.this.f20336c.remove(runnableC4079b);
            if (C4080c.this.f20336c.size() == 0) {
                C4080c.this.f20337d.mo17533a(this.f20338a);
            }
        }

        @Override // com.baidu.mapsdkplatform.comapi.commonutils.p085b.C4080c.c
        /* JADX INFO: renamed from: b */
        public void mo17531b(RunnableC4079b runnableC4079b) {
            if (C4080c.this.f20336c == null || C4080c.this.f20336c.size() == 0 || runnableC4079b == null) {
                return;
            }
            C4080c.this.f20336c.clear();
            if (C4080c.this.f20337d != null) {
                C4080c.this.f20337d.mo17532a();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.commonutils.b.c$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo17530a(RunnableC4079b runnableC4079b);

        /* JADX INFO: renamed from: b */
        void mo17531b(RunnableC4079b runnableC4079b);
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.commonutils.b.c$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo17532a();

        /* JADX INFO: renamed from: a */
        void mo17533a(File file);
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.commonutils.b.c$e */
    public static class e implements HostnameVerifier {
        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m17527a(String str, String str2, String str3) {
        String headerField;
        File file = new File(str2);
        if (file.exists() || file.mkdirs()) {
            HttpURLConnection httpURLConnectionM17524a = m17524a(str);
            if (httpURLConnectionM17524a != null) {
                try {
                    if (httpURLConnectionM17524a.getResponseCode() == 200) {
                        int contentLength = httpURLConnectionM17524a.getContentLength();
                        if (contentLength <= 0) {
                            throw new RuntimeException("unKnow file length");
                        }
                        if (str3 != null || ((headerField = httpURLConnectionM17524a.getHeaderField("Content-Disposition")) != null && headerField.length() != 0 && (str3 = URLDecoder.decode(headerField.substring(headerField.indexOf("filename=") + 9), "UTF-8")) != null && str3.length() != 0)) {
                            File file2 = new File(file, str3);
                            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
                            randomAccessFile.setLength(contentLength);
                            randomAccessFile.close();
                            httpURLConnectionM17524a.disconnect();
                            int i10 = this.f20335b;
                            int i11 = contentLength % i10;
                            int i12 = contentLength / i10;
                            if (i11 != 0) {
                                i12++;
                            }
                            m17526a(str, file2, i12, contentLength);
                            return;
                        }
                        return;
                    }
                } catch (Exception unused) {
                    return;
                }
            }
            throw new RuntimeException("server no response.");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m17529a(String str, String str2, String str3, int i10, d dVar) {
        if (i10 <= 0 || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        this.f20335b = i10;
        this.f20337d = dVar;
        m17527a(str, str2, str3);
    }

    /* JADX INFO: renamed from: a */
    private void m17526a(String str, File file, int i10, int i11) {
        if (TextUtils.isEmpty(str) || file == null || i10 <= 0 || i11 <= 0) {
            return;
        }
        int i12 = 0;
        while (i12 < this.f20335b) {
            int i13 = i12 + 1;
            C4078a c4078a = new C4078a(i12, i12 * i10, (i13 * i10) - 1);
            if (i12 == this.f20335b - 1) {
                c4078a.m17521a(i11);
            }
            RunnableC4079b runnableC4079b = new RunnableC4079b(str, file, c4078a, new b(file));
            List<RunnableC4079b> list = this.f20336c;
            if (list != null) {
                list.add(runnableC4079b);
            }
            ExecutorService executorService = this.f20334a;
            if (executorService != null && !executorService.isShutdown()) {
                this.f20334a.submit(runnableC4079b);
            }
            i12 = i13;
        }
    }

    /* JADX INFO: renamed from: a */
    private HttpURLConnection m17524a(String str) {
        HttpURLConnection httpURLConnection;
        try {
            URL url = new URL(str);
            if (HttpClient.isHttpsEnable) {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
                httpsURLConnection.setHostnameVerifier(new e());
                httpURLConnection = httpsURLConnection;
            } else {
                httpURLConnection = (HttpURLConnection) url.openConnection();
            }
            httpURLConnection.setConnectTimeout(5000);
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.connect();
            return httpURLConnection;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
