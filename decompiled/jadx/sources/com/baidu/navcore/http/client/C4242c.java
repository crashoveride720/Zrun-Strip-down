package com.baidu.navcore.http.client;

import com.baidu.navcore.http.C4237a;
import com.baidu.navcore.http.C4243d;
import com.baidu.navcore.http.handler.AbstractC4246a;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navcore.http.client.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4242c {
    /* JADX INFO: renamed from: a */
    public void m18716a(String str, String str2, C4243d c4243d, AbstractC4246a abstractC4246a) {
        URL url;
        try {
            if ("GET".equals(str2)) {
                url = new URL(m18714a(str, c4243d));
            } else {
                if (c4243d.m18719a() != null) {
                    HashMap map = new HashMap();
                    for (Map.Entry<String, C4243d.a> entry : c4243d.m18719a().entrySet()) {
                        if (entry.getValue().f20963a != null) {
                            map.put(entry.getKey(), entry.getValue().f20963a.getPath());
                        }
                    }
                    String strM18708a = C4240a.m18708a(str, c4243d.m18725d(), map);
                    abstractC4246a.m18737a(true);
                    abstractC4246a.m18738b(200, strM18708a.getBytes());
                    return;
                }
                url = new URL(str);
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setRequestMethod(str2);
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setDoInput(true);
            if ("POST".equals(str2)) {
                httpURLConnection.setDoOutput(true);
            }
            httpURLConnection.connect();
            if ("POST".equals(str2)) {
                OutputStream outputStream = httpURLConnection.getOutputStream();
                outputStream.write(c4243d.m18723b().trim().getBytes());
                outputStream.flush();
                outputStream.close();
            }
            abstractC4246a.m18737a(true);
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode < 300) {
                InputStream inputStream = httpURLConnection.getInputStream();
                C4237a c4237a = new C4237a(httpURLConnection.getContent().toString().length());
                byte[] bArr = new byte[4096];
                while (true) {
                    int i10 = inputStream.read(bArr);
                    if (i10 == -1) {
                        break;
                    } else {
                        c4237a.m18685a(bArr, 0, i10);
                    }
                }
                abstractC4246a.m18738b(responseCode, c4237a.m18686a());
                inputStream.close();
            } else {
                abstractC4246a.m18739b(responseCode, null, null);
            }
            httpURLConnection.disconnect();
        } catch (Throwable th2) {
            abstractC4246a.m18739b(-1, null, th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m18717b(String str, C4243d c4243d, AbstractC4246a abstractC4246a) {
        m18716a(str, "POST", c4243d, abstractC4246a);
    }

    /* JADX INFO: renamed from: a */
    public void m18715a(String str, C4243d c4243d, AbstractC4246a abstractC4246a) {
        m18716a(str, "GET", c4243d, abstractC4246a);
    }

    /* JADX INFO: renamed from: a */
    private String m18714a(String str, C4243d c4243d) {
        if (str == null) {
            return null;
        }
        if (c4243d == null) {
            return str;
        }
        String strTrim = c4243d.m18723b().trim();
        if ("".equals(strTrim)) {
            return str;
        }
        if ("?".equals(strTrim)) {
            return str;
        }
        return str.concat(str.contains("?") ? "&" : "?") + strTrim;
    }
}
