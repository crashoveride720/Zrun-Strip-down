package com.baidu.tts;

import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.tools.CommonUtility;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.tts.h4 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8033h4 extends AbstractC8040i4 {

    /* JADX INFO: renamed from: b */
    public final File f38859b;

    /* JADX INFO: renamed from: c */
    public final boolean f38860c;

    /* JADX INFO: renamed from: d */
    public File f38861d;

    /* JADX INFO: renamed from: e */
    public long f38862e;

    /* JADX INFO: renamed from: f */
    public boolean f38863f;

    public AbstractC8033h4(File file) {
        CommonUtility.asserts(file != null, "File passed into FileAsyncHttpResponseHandler constructor must not be null");
        if (!file.isDirectory() && !file.getParentFile().isDirectory()) {
            CommonUtility.asserts(file.getParentFile().mkdirs(), "Cannot create parent directories for requested File location");
        }
        if (file.isDirectory() && !file.mkdirs()) {
            LoggerProxy.m42870d("FileAsyncHttpRH", "Cannot create directories for requested Directory location, might not be a problem");
        }
        this.f38859b = file;
        this.f38860c = false;
        this.f38862e = 0L;
        this.f38863f = false;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo42940a(int i10, Map<String, List<String>> map, File file);

    /* JADX INFO: renamed from: a */
    public abstract void mo42941a(int i10, Map<String, List<String>> map, Throwable th2, File file);

    @Override // com.baidu.tts.AbstractC8040i4
    /* JADX INFO: renamed from: a */
    public void mo42943a(C8005d4 c8005d4) {
        if (Thread.currentThread().isInterrupted()) {
            return;
        }
        int i10 = c8005d4.f38688d;
        Map<String, List<String>> map = c8005d4.f38687c;
        if (i10 == 416) {
            if (Thread.currentThread().isInterrupted()) {
                return;
            }
            mo42941a(i10, map, (Throwable) null, (File) null);
            return;
        }
        if (i10 > 300) {
            if (Thread.currentThread().isInterrupted()) {
                return;
            }
            mo42941a(i10, map, new Exception("response failed "), (File) null);
            return;
        }
        if (Thread.currentThread().isInterrupted()) {
            return;
        }
        List<String> list = map.get("Content-Range");
        if (list == null) {
            this.f38863f = false;
            this.f38862e = 0L;
        } else {
            LoggerProxy.m42873v("RangeFileAsyncHttpRH", " HEADER_CONTENT_RANGE: " + ((Object) list.get(0)));
        }
        try {
            InputStream inputStream = c8005d4.f38686b;
            if (inputStream == null) {
                throw new IllegalStateException("response getInputstream is null");
            }
            long j10 = c8005d4.f38685a;
            FileOutputStream fileOutputStream = new FileOutputStream(m42945b(), this.f38863f);
            try {
                byte[] bArr = new byte[4096];
                int i11 = 0;
                while (true) {
                    int i12 = inputStream.read(bArr);
                    if (i12 == -1 || Thread.currentThread().isInterrupted()) {
                        break;
                    }
                    i11 += i12;
                    fileOutputStream.write(bArr, 0, i12);
                    mo42942a(i11, j10);
                }
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (Throwable th2) {
                fileOutputStream.flush();
                fileOutputStream.close();
                throw th2;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        mo42940a(i10, map, m42945b());
    }

    /* JADX INFO: renamed from: b */
    public File m42945b() {
        File fileM42939a;
        String strConcat;
        if (this.f38861d == null) {
            if (m42939a().isDirectory()) {
                CommonUtility.asserts(m42939a().isDirectory(), "Target file is not a directory, cannot proceed");
                int i10 = 0;
                CommonUtility.asserts(this.f38898a != null, "RequestURI is null, cannot proceed");
                String string = this.f38898a.toString();
                String strSubstring = string.substring(string.lastIndexOf(47) + 1, string.length());
                fileM42939a = new File(m42939a(), strSubstring);
                if (fileM42939a.exists() && this.f38860c) {
                    if (strSubstring.contains(".")) {
                        strConcat = strSubstring.substring(0, strSubstring.lastIndexOf(46)) + " (%d)" + strSubstring.substring(strSubstring.lastIndexOf(46), strSubstring.length());
                    } else {
                        strConcat = strSubstring.concat(" (%d)");
                    }
                    while (true) {
                        fileM42939a = new File(m42939a(), String.format(strConcat, Integer.valueOf(i10)));
                        if (!fileM42939a.exists()) {
                            break;
                        }
                        i10++;
                    }
                }
            } else {
                fileM42939a = m42939a();
            }
            this.f38861d = fileM42939a;
        }
        return this.f38861d;
    }

    /* JADX INFO: renamed from: a */
    public void mo42942a(long j10, long j11) {
    }

    /* JADX INFO: renamed from: a */
    public void m42944a(HttpURLConnection httpURLConnection) {
        if (this.f38859b.exists() && this.f38859b.canWrite()) {
            this.f38862e = this.f38859b.length();
        }
        if (this.f38862e > 0) {
            this.f38863f = true;
            httpURLConnection.setRequestProperty(JNISearchConst.JNI_RANGE, "bytes=" + this.f38862e + "-");
        }
    }

    /* JADX INFO: renamed from: a */
    public File m42939a() {
        CommonUtility.asserts(this.f38859b != null, "Target file is null, fatal!");
        return this.f38859b;
    }

    @Override // com.baidu.tts.AbstractC8040i4
    /* JADX INFO: renamed from: a */
    public void mo42851a(int i10, Map map, String str, byte[] bArr) {
        mo42940a(i10, map, m42945b());
    }

    @Override // com.baidu.tts.AbstractC8040i4
    /* JADX INFO: renamed from: a */
    public void mo42852a(int i10, Map map, String str, byte[] bArr, Throwable th2) {
        mo42941a(i10, (Map<String, List<String>>) map, th2, m42945b());
    }
}
