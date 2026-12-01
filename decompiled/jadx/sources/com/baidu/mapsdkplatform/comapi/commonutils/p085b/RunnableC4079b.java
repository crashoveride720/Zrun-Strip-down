package com.baidu.mapsdkplatform.comapi.commonutils.p085b;

import com.baidu.mapapi.http.HttpClient;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.commonutils.b.b */
/* JADX INFO: loaded from: classes2.dex */
public class RunnableC4079b implements Runnable {

    /* JADX INFO: renamed from: a */
    private String f20329a;

    /* JADX INFO: renamed from: b */
    private File f20330b;

    /* JADX INFO: renamed from: c */
    private C4078a f20331c;

    /* JADX INFO: renamed from: d */
    private C4080c.c f20332d;

    /* JADX INFO: renamed from: e */
    private volatile boolean f20333e = false;

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.commonutils.b.b$a */
    public static class a implements HostnameVerifier {
        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession);
        }
    }

    public RunnableC4079b(String str, File file, C4078a c4078a, C4080c.c cVar) {
        this.f20329a = str;
        this.f20330b = file;
        this.f20331c = c4078a;
        this.f20332d = cVar;
    }

    /* JADX INFO: renamed from: a */
    public boolean m17523a() {
        return this.f20333e;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00bb A[Catch: IOException -> 0x00b7, TRY_LEAVE, TryCatch #0 {IOException -> 0x00b7, blocks: (B:34:0x00b3, B:38:0x00bb), top: B:54:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d5 A[Catch: IOException -> 0x00d1, TRY_LEAVE, TryCatch #4 {IOException -> 0x00d1, blocks: (B:45:0x00cd, B:49:0x00d5), top: B:59:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() throws Throwable {
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2;
        HttpURLConnection httpURLConnection;
        InputStream inputStream = null;
        try {
            try {
                URL url = new URL(this.f20329a);
                if (HttpClient.isHttpsEnable) {
                    HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
                    httpsURLConnection.setHostnameVerifier(new a());
                    httpURLConnection = httpsURLConnection;
                } else {
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                }
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setRequestProperty(JNISearchConst.JNI_RANGE, "bytes=" + this.f20331c.m17522b() + "-" + this.f20331c.m17520a());
                httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
                randomAccessFile2 = new RandomAccessFile(this.f20330b, "rw");
                try {
                    randomAccessFile2.seek(this.f20331c.m17522b());
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 200 || responseCode == 206) {
                        byte[] bArr = new byte[1048576];
                        inputStream = httpURLConnection.getInputStream();
                        while (true) {
                            int i10 = inputStream.read(bArr);
                            if (i10 == -1) {
                                break;
                            } else {
                                randomAccessFile2.write(bArr, 0, i10);
                            }
                        }
                    }
                    this.f20333e = true;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e10) {
                            e10.printStackTrace();
                        }
                    }
                    randomAccessFile2.close();
                } catch (Exception unused) {
                    this.f20333e = false;
                    this.f20332d.mo17531b(this);
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                            if (randomAccessFile2 != null) {
                                randomAccessFile2.close();
                            }
                        } catch (IOException e11) {
                            e11.printStackTrace();
                        }
                    } else if (randomAccessFile2 != null) {
                        randomAccessFile2.close();
                    }
                }
            } catch (Throwable th2) {
                randomAccessFile = "bytes=";
                th = th2;
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (IOException e12) {
                        e12.printStackTrace();
                        throw th;
                    }
                }
                if (randomAccessFile != 0) {
                    throw th;
                }
                randomAccessFile.close();
                throw th;
            }
        } catch (Exception unused2) {
            randomAccessFile2 = null;
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile = 0;
            if (0 != 0) {
                inputStream.close();
            }
            if (randomAccessFile != 0) {
                throw th;
            }
            randomAccessFile.close();
            throw th;
        }
        this.f20332d.mo17530a(this);
    }
}
