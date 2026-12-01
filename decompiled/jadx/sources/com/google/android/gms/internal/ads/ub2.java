package com.google.android.gms.internal.ads;

import ae.C0192l;
import ae.C0195o;
import android.content.Context;
import android.text.TextUtils;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.C19466x;
import p781zd.C21183m1;
import se.C18472k;

/* JADX INFO: loaded from: classes4.dex */
public final class ub2 implements h93 {

    /* JADX INFO: renamed from: a */
    public final Context f57868a;

    /* JADX INFO: renamed from: b */
    public final String f57869b;

    /* JADX INFO: renamed from: c */
    public final String f57870c;

    public ub2(Context context, String str, im0 im0Var, int i10, String str2) {
        this.f57868a = context;
        this.f57869b = str;
        this.f57870c = str2;
    }

    @Override // com.google.android.gms.internal.ads.h93
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final tb2 mo48183a(sb2 sb2Var) throws g72 {
        return m56496c(sb2Var.f56326a, sb2Var.f56327b, sb2Var.f56328c, sb2Var.f56329d, sb2Var.f56330e, C19070s.m92449o().mo89627a());
    }

    /* JADX INFO: renamed from: c */
    public final tb2 m56496c(String str, int i10, Map map, byte[] bArr, String str2, long j10) throws g72, MalformedURLException {
        HttpURLConnection httpURLConnection;
        URL url;
        InputStreamReader inputStreamReader;
        try {
            tb2 tb2Var = new tb2();
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44083q3)).booleanValue() && C19466x.m93626e()) {
                tb2Var.f56932a = 410;
                return tb2Var;
            }
            String str3 = this.f57869b;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 13);
            sb2.append("SDK version: ");
            sb2.append(str3);
            String string = sb2.toString();
            int i11 = C21183m1.f102850b;
            C0195o.m906e(string);
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 39);
            sb3.append("AdRequestServiceImpl: Sending request: ");
            sb3.append(str);
            C0195o.m902a(sb3.toString());
            URL url2 = new URL(str);
            HashMap map2 = new HashMap();
            int i12 = 0;
            while (true) {
                int i13 = dm3.f46057a;
                httpURLConnection = (HttpURLConnection) url2.openConnection();
                String str4 = this.f57870c;
                if (str4 != null) {
                    httpURLConnection.setRequestMethod(str4);
                }
                try {
                    try {
                        C19070s.m92441g().m98849M(this.f57868a, str3, false, httpURLConnection, false, i10);
                        for (Map.Entry entry : map.entrySet()) {
                            httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                        }
                        if (!TextUtils.isEmpty(str2)) {
                            httpURLConnection.setRequestProperty("Content-Type", str2);
                        }
                        BufferedOutputStream bufferedOutputStream = null;
                        C0192l c0192l = new C0192l(null);
                        try {
                            c0192l.m885a(httpURLConnection, bArr);
                        } catch (Throwable th2) {
                            C0195o.m905d("Network request logging failed.", th2);
                            C19070s.m92446l().m57512m(th2, "HttpRequestFunction.logAdRequest");
                        }
                        int length = bArr.length;
                        if (length > 0) {
                            httpURLConnection.setDoOutput(true);
                            httpURLConnection.setFixedLengthStreamingMode(length);
                            try {
                                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(httpURLConnection.getOutputStream());
                                try {
                                    bufferedOutputStream2.write(bArr);
                                    C18472k.m89649a(bufferedOutputStream2);
                                } catch (Throwable th3) {
                                    th = th3;
                                    bufferedOutputStream = bufferedOutputStream2;
                                    C18472k.m89649a(bufferedOutputStream);
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        }
                        int responseCode = httpURLConnection.getResponseCode();
                        for (Map.Entry<String, List<String>> entry2 : httpURLConnection.getHeaderFields().entrySet()) {
                            String key = entry2.getKey();
                            List<String> value = entry2.getValue();
                            if (map2.containsKey(key)) {
                                ((List) map2.get(key)).addAll(value);
                            } else {
                                map2.put(key, new ArrayList(value));
                            }
                        }
                        c0192l.m887c(httpURLConnection, responseCode);
                        tb2Var.f56932a = responseCode;
                        tb2Var.f56933b = map2;
                        tb2Var.f56934c = "";
                        if (responseCode >= 200 && responseCode < 300) {
                            try {
                                InputStreamReader inputStreamReader2 = new InputStreamReader(httpURLConnection.getInputStream());
                                try {
                                    C19070s.m92441g();
                                    StringBuilder sb4 = new StringBuilder(8192);
                                    char[] cArr = new char[2048];
                                    while (true) {
                                        int i14 = inputStreamReader2.read(cArr);
                                        if (i14 == -1) {
                                            break;
                                        }
                                        sb4.append(cArr, 0, i14);
                                    }
                                    String string2 = sb4.toString();
                                    C18472k.m89649a(inputStreamReader2);
                                    c0192l.m889e(string2);
                                    tb2Var.f56934c = string2;
                                    if (TextUtils.isEmpty(string2)) {
                                        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43578N6)).booleanValue()) {
                                            throw new g72(3);
                                        }
                                    }
                                    tb2Var.f56935d = C19070s.m92449o().mo89627a() - j10;
                                    break;
                                } catch (Throwable th5) {
                                    th = th5;
                                    inputStreamReader = inputStreamReader2;
                                    C18472k.m89649a(inputStreamReader);
                                    throw th;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                inputStreamReader = null;
                            }
                        } else {
                            if (responseCode < 300 || responseCode >= 400) {
                                StringBuilder sb5 = new StringBuilder(String.valueOf(responseCode).length() + 35);
                                sb5.append("Received error HTTP response code: ");
                                sb5.append(responseCode);
                                C0195o.m907f(sb5.toString());
                                StringBuilder sb6 = new StringBuilder(String.valueOf(responseCode).length() + 35);
                                sb6.append("Received error HTTP response code: ");
                                sb6.append(responseCode);
                                throw new g72(1, sb6.toString());
                            }
                            String headerField = httpURLConnection.getHeaderField("Location");
                            if (TextUtils.isEmpty(headerField)) {
                                C0195o.m907f("No location header to follow redirect.");
                                throw new g72(1, "No location header to follow redirect");
                            }
                            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43963j9)).booleanValue()) {
                                try {
                                    url = new URI(headerField).toURL();
                                } catch (URISyntaxException e10) {
                                    throw new g72(1, e10.getMessage(), e10);
                                }
                            } else {
                                url = new URL(headerField);
                            }
                            int i15 = i12 + 1;
                            if (i15 > ((Integer) C19327a0.m93451c().m58502d(b40.f44194w6)).intValue()) {
                                C0195o.m907f("Too many redirects.");
                                throw new g72(1, "Too many redirects");
                            }
                            httpURLConnection.disconnect();
                            i12 = i15;
                            url2 = url;
                        }
                    } catch (g72 e11) {
                        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43632Q9)).booleanValue()) {
                            throw e11;
                        }
                        tb2Var.f56935d = C19070s.m92449o().mo89627a() - j10;
                    }
                } catch (Throwable th7) {
                    httpURLConnection.disconnect();
                    throw th7;
                }
            }
            httpURLConnection.disconnect();
            return tb2Var;
        } catch (IOException e12) {
            String strValueOf = String.valueOf(e12.getMessage());
            int i16 = C21183m1.f102850b;
            String strConcat = "Error while connecting to ad server: ".concat(strValueOf);
            C0195o.m907f(strConcat);
            throw new g72(1, strConcat, e12);
        }
    }
}
