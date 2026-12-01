package com.baidu.mapauto.auth.net;

import android.text.TextUtils;
import com.baidu.mapauto.auth.net.base.InterfaceC3941a;
import com.baidu.mapauto.auth.net.format.C3943a;
import com.baidu.mapauto.auth.util.LogUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.StringWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.net.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C3939a implements InterfaceC3941a {

    /* JADX INFO: renamed from: b */
    public static final String f19942b = "a";

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ boolean f19943c = true;

    /* JADX INFO: renamed from: a */
    public C3942c f19944a;

    public C3939a(C3942c c3942c) {
        this.f19944a = c3942c;
    }

    /* JADX INFO: renamed from: a */
    public final C3940b m17299a(String str, HashMap map) throws Exception {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2;
        C3943a c3943a = new C3943a();
        HttpURLConnection httpURLConnection3 = null;
        try {
            C3942c c3942c = this.f19944a;
            if (c3942c == null) {
                throw new IllegalArgumentException("net config 不能为空");
            }
            String str2 = c3942c.f19950b;
            if (TextUtils.isEmpty(str2) || (!str2.startsWith(SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS) && !str2.startsWith("HTTPS"))) {
                throw new IllegalArgumentException("net config 检验失败");
            }
            String str3 = c3942c.f19950b + str;
            URL url = new URL(str3);
            if (str3.startsWith(SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS) || str3.startsWith("HTTPS")) {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
                try {
                    HostnameVerifier hostnameVerifier = c3942c.f19952d;
                    httpURLConnection2 = httpsURLConnection;
                    if (hostnameVerifier != null) {
                        httpsURLConnection.setHostnameVerifier(hostnameVerifier);
                        httpURLConnection2 = httpsURLConnection;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    httpURLConnection = httpsURLConnection;
                }
            } else {
                httpURLConnection2 = (HttpURLConnection) url.openConnection();
            }
            httpURLConnection3 = httpURLConnection2;
            httpURLConnection3.setRequestMethod("POST");
            httpURLConnection3.setDoInput(true);
            httpURLConnection3.setDoOutput(true);
            httpURLConnection3.setReadTimeout(c3942c.f19949a);
            httpURLConnection3.setConnectTimeout(5000);
            Map<String, Object> map2 = c3942c.f19951c;
            if (map2 != null) {
                for (String str4 : map2.keySet()) {
                    Object obj = map2.get(str4);
                    Objects.requireNonNull(obj);
                    httpURLConnection3.setRequestProperty(str4, obj.toString());
                }
            }
            httpURLConnection3.setRequestProperty("content-type", "multipart/form-data; boundary=" + C3943a.f19957a);
            LogUtil logUtil = LogUtil.getInstance();
            String str5 = f19942b;
            logUtil.mo17297i(str5, "请求地址: " + str3);
            LogUtil.getInstance().mo17297i(str5, "请求方式: POST");
            LogUtil.getInstance().mo17297i(str5, "请求头: " + map2);
            LogUtil.getInstance().mo17297i(str5, "请求参数: " + map);
            OutputStream outputStream = httpURLConnection3.getOutputStream();
            String strM17306a = c3943a.m17306a(map);
            DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
            try {
                dataOutputStream.writeBytes(strM17306a);
                dataOutputStream.flush();
                dataOutputStream.close();
                httpURLConnection3.connect();
                C3940b c3940b = new C3940b();
                int responseCode = httpURLConnection3.getResponseCode();
                c3940b.f19945a = Integer.valueOf(responseCode);
                c3940b.f19946b = httpURLConnection3.getResponseMessage();
                if (responseCode == 200) {
                    c3940b.f19947c = m17298a(httpURLConnection3.getInputStream());
                }
                httpURLConnection3.disconnect();
                return c3940b;
            } catch (Throwable th3) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Throwable th5) {
            th = th5;
            httpURLConnection = httpURLConnection3;
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        throw th;
    }

    public C3939a() {
    }

    /* JADX INFO: renamed from: a */
    public static String m17298a(InputStream inputStream) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            try {
                StringWriter stringWriter = new StringWriter();
                char[] cArr = new char[8192];
                while (true) {
                    int i10 = bufferedReader.read(cArr);
                    if (i10 < 0) {
                        String string = stringWriter.toString();
                        bufferedReader.close();
                        return string;
                    }
                    stringWriter.write(cArr, 0, i10);
                    return null;
                }
            } catch (Throwable th2) {
                try {
                    bufferedReader.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Exception unused) {
            return null;
        }
    }
}
