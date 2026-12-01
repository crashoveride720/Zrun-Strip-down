package com.google.android.gms.internal.ads;

import java.io.DataOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.hl */
/* JADX INFO: loaded from: classes4.dex */
public final class C9047hl extends AbstractC9493tk {
    public C9047hl(InterfaceC9010gl interfaceC9010gl, SSLSocketFactory sSLSocketFactory) {
    }

    /* JADX INFO: renamed from: b */
    public static List m50378b(Map map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new C9604wj((String) entry.getKey(), (String) it.next()));
                }
            }
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9493tk
    /* JADX INFO: renamed from: a */
    public final C8898dl mo50379a(AbstractC8971fk abstractC8971fk, Map map) throws Throwable {
        String strM49308g = abstractC8971fk.m49308g();
        HashMap map2 = new HashMap();
        map2.putAll(map);
        map2.putAll(abstractC8971fk.mo49314o());
        URL url = new URL(strM49308g);
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        int iM49316r = abstractC8971fk.m49316r();
        httpURLConnection.setConnectTimeout(iM49316r);
        httpURLConnection.setReadTimeout(iM49316r);
        boolean z10 = false;
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        url.getProtocol();
        try {
            for (String str : map2.keySet()) {
                httpURLConnection.setRequestProperty(str, (String) map2.get(str));
            }
            if (abstractC8971fk.m49310k() != 0) {
                httpURLConnection.setRequestMethod("POST");
                byte[] bArrMo49315q = abstractC8971fk.mo49315q();
                if (bArrMo49315q != null) {
                    httpURLConnection.setDoOutput(true);
                    if (!httpURLConnection.getRequestProperties().containsKey("Content-Type")) {
                        httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
                    }
                    DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                    dataOutputStream.write(bArrMo49315q);
                    dataOutputStream.close();
                }
            } else {
                httpURLConnection.setRequestMethod("GET");
            }
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == -1) {
                throw new IOException("Could not retrieve response code from HttpUrlConnection.");
            }
            abstractC8971fk.m49310k();
            if ((responseCode >= 100 && responseCode < 200) || responseCode == 204 || responseCode == 304) {
                C8898dl c8898dl = new C8898dl(responseCode, m50378b(httpURLConnection.getHeaderFields()), -1, null);
                httpURLConnection.disconnect();
                return c8898dl;
            }
            try {
                return new C8898dl(responseCode, m50378b(httpURLConnection.getHeaderFields()), httpURLConnection.getContentLength(), new C8934el(httpURLConnection));
            } catch (Throwable th2) {
                th = th2;
                z10 = true;
                if (!z10) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
