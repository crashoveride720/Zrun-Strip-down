package com.baidu.platform.comapi.walknavi.p186g.p187i.p191h.p192e;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.h.e.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7730b {
    /* JADX INFO: renamed from: a */
    public static boolean m41387a(String str, File file, C7731c.c cVar) throws Throwable {
        InputStream inputStream;
        InputStream inputStream2;
        HttpURLConnection httpURLConnection = null;
        inputStream = null;
        InputStream inputStream3 = null;
        HttpURLConnection httpURLConnection2 = null;
        try {
            HttpURLConnection httpURLConnection3 = (HttpURLConnection) new URL(str).openConnection();
            try {
                inputStream3 = httpURLConnection3.getInputStream();
                C7731c.m41390a(inputStream3, file, httpURLConnection3.getContentLength(), cVar);
                C7731c.m41388a(inputStream3);
                m41386a(httpURLConnection3);
                return true;
            } catch (IOException unused) {
                InputStream inputStream4 = inputStream3;
                httpURLConnection2 = httpURLConnection3;
                inputStream2 = inputStream4;
                C7731c.m41388a(inputStream2);
                m41386a(httpURLConnection2);
                return false;
            } catch (Throwable th2) {
                th = th2;
                InputStream inputStream5 = inputStream3;
                httpURLConnection = httpURLConnection3;
                inputStream = inputStream5;
                C7731c.m41388a(inputStream);
                m41386a(httpURLConnection);
                throw th;
            }
        } catch (IOException unused2) {
            inputStream2 = null;
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m41386a(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }
}
