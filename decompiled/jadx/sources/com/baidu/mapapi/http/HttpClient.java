package com.baidu.mapapi.http;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.JNIInitializer;
import com.baidu.mapapi.common.Logger;
import com.baidu.mapapi.http.wrapper.FileWrapper;
import com.baidu.mapsdkplatform.comapi.util.C4119f;
import com.baidu.p057b.p065d.C3573d;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes2.dex */
public class HttpClient {
    public static final String BOUNDRYSTR = "bd_map_sdk_cc";
    public static final String ENDFLAG = "--";
    public static final String FILE_TEMPLATE = "Content-Disposition: form-data; name=\"%s\"; filename=\"%s\"";
    public static final String NEWLINE = "\r\n";
    public static final String PARAM_TEMPLATE = "Content-Disposition: form-data; name=\"%s\"";
    public static boolean isHttpsEnable = true;

    /* JADX INFO: renamed from: c */
    private HttpURLConnection f18055c;

    /* JADX INFO: renamed from: f */
    private final String f18058f;

    /* JADX INFO: renamed from: g */
    private ProtoResultCallback f18059g;

    /* JADX INFO: renamed from: h */
    private HttpHeader f18060h;

    /* JADX INFO: renamed from: a */
    private String f18053a = null;

    /* JADX INFO: renamed from: b */
    private String f18054b = null;

    /* JADX INFO: renamed from: d */
    private int f18056d = 10000;

    /* JADX INFO: renamed from: e */
    private int f18057e = 10000;

    public enum HttpStateError {
        NO_ERROR,
        NETWORK_ERROR,
        INNER_ERROR,
        REQUEST_ERROR,
        SERVER_ERROR
    }

    public static abstract class ProtoResultCallback {
        public abstract void onFailed(HttpStateError httpStateError);

        public abstract void onSuccess(String str);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.http.HttpClient$b */
    public static class C3772b implements HostnameVerifier {
        private C3772b() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession);
        }
    }

    public HttpClient(String str, ProtoResultCallback protoResultCallback) {
        this.f18058f = str;
        this.f18059g = protoResultCallback;
    }

    /* JADX INFO: renamed from: a */
    private void m16595a(Map<String, List<FileWrapper>> map, OutputStream outputStream) throws IOException {
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, List<FileWrapper>> entry : map.entrySet()) {
                for (FileWrapper fileWrapper : entry.getValue()) {
                    if (fileWrapper.getRawFile() != null) {
                        File rawFile = fileWrapper.getRawFile();
                        outputStream.write(("--bd_map_sdk_cc\r\n" + String.format(FILE_TEMPLATE, entry.getKey(), rawFile.getName()) + "\r\n" + String.format("Content-Type: %s", URLConnection.getFileNameMap().getContentTypeFor(rawFile.getName())) + "\r\n\r\n").getBytes());
                        m16591a(rawFile, outputStream);
                        outputStream.write("\r\n".getBytes());
                    } else {
                        byte[] file = fileWrapper.getFile();
                        String mimeType = fileWrapper.getMimeType();
                        String name = fileWrapper.getName();
                        if (file != null && file.length > 0 && !TextUtils.isEmpty(mimeType) && !TextUtils.isEmpty(name)) {
                            outputStream.write(("--bd_map_sdk_cc\r\n" + String.format(FILE_TEMPLATE, entry.getKey(), name) + "\r\n" + String.format("Content-Type: %s", mimeType) + "\r\n\r\n").getBytes());
                            outputStream.write(file);
                            outputStream.write("\r\n".getBytes());
                        }
                    }
                }
            }
        }
        outputStream.write("--bd_map_sdk_cc--\r\n".getBytes());
    }

    public static String getAuthToken() {
        return C4119f.f20626F;
    }

    public static String getPhoneInfo() {
        return C4119f.m17895h();
    }

    public boolean checkNetwork() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) JNIInitializer.getCachedContext().getSystemService("connectivity");
            if (connectivityManager == null) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 29) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                return networkCapabilities != null && networkCapabilities.hasCapability(12);
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isAvailable();
        } catch (Exception e10) {
            if (Logger.debugEnable()) {
                e10.printStackTrace();
            } else {
                Logger.logW("HttpClient", e10.getMessage());
            }
            e10.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:88:0x015c A[Catch: all -> 0x00ae, TryCatch #4 {all -> 0x00ae, blocks: (B:34:0x009d, B:35:0x00a2, B:37:0x00a9, B:42:0x00b4, B:86:0x0156, B:88:0x015c, B:90:0x0167, B:92:0x0170, B:93:0x0175, B:89:0x0160), top: B:118:0x0081 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0160 A[Catch: all -> 0x00ae, TryCatch #4 {all -> 0x00ae, blocks: (B:34:0x009d, B:35:0x00a2, B:37:0x00a9, B:42:0x00b4, B:86:0x0156, B:88:0x015c, B:90:0x0167, B:92:0x0170, B:93:0x0175, B:89:0x0160), top: B:118:0x0081 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0170 A[Catch: all -> 0x00ae, TryCatch #4 {all -> 0x00ae, blocks: (B:34:0x009d, B:35:0x00a2, B:37:0x00a9, B:42:0x00b4, B:86:0x0156, B:88:0x015c, B:90:0x0167, B:92:0x0170, B:93:0x0175, B:89:0x0160), top: B:118:0x0081 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x018a A[Catch: Exception -> 0x00c3, TryCatch #3 {Exception -> 0x00c3, blocks: (B:28:0x0076, B:44:0x00bc, B:47:0x00c6, B:49:0x00ca, B:103:0x0192, B:104:0x0198, B:106:0x019c, B:107:0x019f, B:96:0x0180, B:97:0x0186, B:99:0x018a, B:81:0x014a, B:83:0x014e), top: B:117:0x0076 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v14, types: [int] */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public HttpResponse request(String str, String str2, String str3, Map<String, List<FileWrapper>> map) throws Throwable {
        ?? r10;
        Throwable th2;
        ?? r11;
        ?? r12;
        BufferedReader bufferedReader;
        Exception e10;
        ?? r13;
        ProtoResultCallback protoResultCallback;
        HttpURLConnection httpURLConnection;
        HttpStateError httpStateError;
        this.f18053a = str;
        if (str2 != null && !str2.isEmpty()) {
            this.f18053a += "?" + str2;
        }
        if (!checkNetwork()) {
            ProtoResultCallback protoResultCallback2 = this.f18059g;
            if (protoResultCallback2 != null) {
                protoResultCallback2.onFailed(HttpStateError.NETWORK_ERROR);
            }
            return new HttpResponse(HttpStateError.NETWORK_ERROR);
        }
        HttpURLConnection httpURLConnectionM16590a = m16590a();
        this.f18055c = httpURLConnectionM16590a;
        if (httpURLConnectionM16590a == null) {
            Log.e("HttpClient", "url connection failed");
            ProtoResultCallback protoResultCallback3 = this.f18059g;
            if (protoResultCallback3 != null) {
                protoResultCallback3.onFailed(HttpStateError.INNER_ERROR);
            }
            return new HttpResponse(HttpStateError.INNER_ERROR);
        }
        if (TextUtils.isEmpty(this.f18053a)) {
            ProtoResultCallback protoResultCallback4 = this.f18059g;
            if (protoResultCallback4 != null) {
                protoResultCallback4.onFailed(HttpStateError.REQUEST_ERROR);
            }
            return new HttpResponse(HttpStateError.REQUEST_ERROR);
        }
        try {
            this.f18055c.connect();
            m16594a(this.f18055c, str3, map);
            try {
                try {
                    ?? responseCode = this.f18055c.getResponseCode();
                    try {
                        if (200 != responseCode) {
                            Log.e("HttpClient", "responseCode is: " + responseCode);
                            if (responseCode >= 500) {
                                httpStateError = HttpStateError.SERVER_ERROR;
                            } else {
                                httpStateError = responseCode >= 400 ? HttpStateError.REQUEST_ERROR : HttpStateError.INNER_ERROR;
                            }
                            if (Logger.debugEnable()) {
                                Logger.logW("HttpClient", this.f18055c.getErrorStream().toString());
                            } else {
                                Logger.logW("HttpClient", "Get response from server failed, http response code=" + responseCode + ", error=" + httpStateError);
                            }
                            ProtoResultCallback protoResultCallback5 = this.f18059g;
                            if (protoResultCallback5 != null) {
                                protoResultCallback5.onFailed(httpStateError);
                            }
                            HttpResponse httpResponse = new HttpResponse(httpStateError);
                            HttpURLConnection httpURLConnection2 = this.f18055c;
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                            return httpResponse;
                        }
                        InputStream inputStream = this.f18055c.getInputStream();
                        bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
                        try {
                            StringBuffer stringBuffer = new StringBuffer();
                            while (true) {
                                int i10 = bufferedReader.read();
                                if (i10 == -1) {
                                    break;
                                }
                                stringBuffer.append((char) i10);
                            }
                            this.f18054b = stringBuffer.toString();
                            if (inputStream != null) {
                                bufferedReader.close();
                                inputStream.close();
                            }
                            HttpURLConnection httpURLConnection3 = this.f18055c;
                            if (httpURLConnection3 != null) {
                                httpURLConnection3.disconnect();
                            }
                            ProtoResultCallback protoResultCallback6 = this.f18059g;
                            if (protoResultCallback6 != null) {
                                protoResultCallback6.onSuccess(this.f18054b);
                            }
                            return new HttpResponse(this.f18054b);
                        } catch (Exception e11) {
                            e10 = e11;
                            r13 = inputStream;
                            if (Logger.debugEnable()) {
                                e10.printStackTrace();
                            } else {
                                Logger.logW("HttpClient", e10.getMessage());
                            }
                            Log.e("HttpClient", "Catch exception. INNER_ERROR", e10);
                            protoResultCallback = this.f18059g;
                            if (protoResultCallback != null) {
                                protoResultCallback.onFailed(HttpStateError.INNER_ERROR);
                            }
                            HttpResponse httpResponse2 = new HttpResponse(HttpStateError.INNER_ERROR);
                            if (r13 != 0 && bufferedReader != null) {
                                bufferedReader.close();
                                r13.close();
                            }
                            httpURLConnection = this.f18055c;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            return httpResponse2;
                        }
                    } catch (Exception e12) {
                        r12 = responseCode;
                        e = e12;
                        ?? r14 = r12;
                        bufferedReader = null;
                        e10 = e;
                        r13 = r14;
                        if (Logger.debugEnable()) {
                            e10.printStackTrace();
                        } else {
                            Logger.logW("HttpClient", e10.getMessage());
                        }
                        Log.e("HttpClient", "Catch exception. INNER_ERROR", e10);
                        protoResultCallback = this.f18059g;
                        if (protoResultCallback != null) {
                            protoResultCallback.onFailed(HttpStateError.INNER_ERROR);
                        }
                        HttpResponse httpResponse3 = new HttpResponse(HttpStateError.INNER_ERROR);
                        if (r13 != 0) {
                            bufferedReader.close();
                            r13.close();
                        }
                        httpURLConnection = this.f18055c;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        return httpResponse3;
                    } catch (Throwable th3) {
                        r10 = 0;
                        th2 = th3;
                        r11 = responseCode;
                        if (r11 != 0 && r10 != 0) {
                            r10.close();
                            r11.close();
                        }
                        HttpURLConnection httpURLConnection4 = this.f18055c;
                        if (httpURLConnection4 != null) {
                            httpURLConnection4.disconnect();
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    r11 = str3;
                    r10 = map;
                }
            } catch (Exception e13) {
                e = e13;
                r12 = 0;
            } catch (Throwable th5) {
                r10 = 0;
                th2 = th5;
                r11 = 0;
            }
        } catch (Exception e14) {
            if (Logger.debugEnable()) {
                e14.printStackTrace();
            } else {
                Logger.logW("HttpClient", e14.getMessage());
            }
            Log.e("HttpClient", "Catch connection exception, INNER_ERROR", e14);
            ProtoResultCallback protoResultCallback7 = this.f18059g;
            if (protoResultCallback7 != null) {
                protoResultCallback7.onFailed(HttpStateError.INNER_ERROR);
            }
            return new HttpResponse(HttpStateError.INNER_ERROR);
        }
    }

    public void setHeader(HttpHeader httpHeader) {
        this.f18060h = httpHeader;
    }

    public void setMaxTimeOut(int i10) {
        this.f18056d = i10;
    }

    public void setReadTimeOut(int i10) {
        this.f18057e = i10;
    }

    public static class HttpResponse {

        /* JADX INFO: renamed from: a */
        private String f18066a;

        /* JADX INFO: renamed from: b */
        private HttpStateError f18067b;

        public HttpResponse(String str) {
            this.f18066a = str;
            this.f18067b = HttpStateError.NO_ERROR;
        }

        public String getData() {
            return this.f18066a;
        }

        public HttpStateError getError() {
            return this.f18067b;
        }

        public void setData(String str) {
            this.f18066a = str;
        }

        public void setError(HttpStateError httpStateError) {
            this.f18067b = httpStateError;
        }

        public HttpResponse(HttpStateError httpStateError) {
            this.f18067b = httpStateError;
        }
    }

    public static class HttpHeader {

        /* JADX INFO: renamed from: a */
        private String f18061a;

        /* JADX INFO: renamed from: b */
        private String f18062b;

        /* JADX INFO: renamed from: c */
        private String f18063c;

        /* JADX INFO: renamed from: d */
        private String f18064d;

        /* JADX INFO: renamed from: e */
        private Map<String, Object> f18065e;

        public HttpHeader(String str, String str2, String str3, String str4) {
            this.f18061a = str;
            this.f18062b = str2;
            this.f18063c = str3;
            this.f18064d = str4;
        }

        public String getAccept() {
            return this.f18064d;
        }

        public String getCharset() {
            return this.f18062b;
        }

        public String getConnection() {
            return this.f18061a;
        }

        public String getContentType() {
            return this.f18063c;
        }

        public Map<String, Object> getCustom() {
            return this.f18065e;
        }

        public HttpHeader setAccept(String str) {
            this.f18064d = str;
            return this;
        }

        public HttpHeader setCharset(String str) {
            this.f18062b = str;
            return this;
        }

        public HttpHeader setConnection(String str) {
            this.f18061a = str;
            return this;
        }

        public HttpHeader setContentType(String str) {
            this.f18063c = str;
            return this;
        }

        public HttpHeader setCustom(Map<String, Object> map) {
            this.f18065e = map;
            return this;
        }

        public HttpHeader() {
        }
    }

    public HttpClient(String str) {
        this.f18058f = str;
    }

    /* JADX INFO: renamed from: a */
    private void m16593a(HttpURLConnection httpURLConnection) {
        HttpHeader httpHeader = this.f18060h;
        if (httpHeader == null || httpURLConnection == null) {
            return;
        }
        if (httpHeader.getConnection() != null && !this.f18060h.getConnection().isEmpty()) {
            httpURLConnection.setRequestProperty("Connection", this.f18060h.getConnection());
        }
        if (this.f18060h.getCharset() != null && !this.f18060h.getCharset().isEmpty()) {
            httpURLConnection.setRequestProperty("Charset", this.f18060h.getCharset());
        }
        if (this.f18060h.getContentType() != null && !this.f18060h.getContentType().isEmpty()) {
            httpURLConnection.setRequestProperty("Content-Type", this.f18060h.getContentType());
        }
        if (this.f18060h.getAccept() != null && !this.f18060h.getAccept().isEmpty()) {
            httpURLConnection.setRequestProperty("accept", this.f18060h.getAccept());
        }
        Map<String, Object> custom = this.f18060h.getCustom();
        if (custom == null || custom.isEmpty()) {
            return;
        }
        for (Map.Entry<String, Object> entry : custom.entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), String.valueOf(entry.getValue()));
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16594a(HttpURLConnection httpURLConnection, String str, Map<String, List<FileWrapper>> map) {
        if ("GET".equalsIgnoreCase(this.f18058f)) {
            return;
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            m16592a(str, outputStream);
            m16595a(map, outputStream);
            outputStream.flush();
            outputStream.close();
        } catch (IOException e10) {
            C3573d.m15456a(e10);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16592a(String str, OutputStream outputStream) throws IOException {
        if (str == null || str.isEmpty()) {
            return;
        }
        outputStream.write(str.getBytes());
    }

    /* JADX INFO: renamed from: a */
    private HttpURLConnection m16590a() {
        HttpURLConnection httpURLConnection;
        try {
            URL url = new URL(this.f18053a);
            if (isHttpsEnable) {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
                httpsURLConnection.setHostnameVerifier(new C3772b());
                httpURLConnection = httpsURLConnection;
            } else {
                httpURLConnection = (HttpURLConnection) url.openConnection();
            }
            httpURLConnection.setRequestMethod(this.f18058f);
            httpURLConnection.setDoOutput(!"GET".equalsIgnoreCase(this.f18058f));
            httpURLConnection.setDoInput(true);
            httpURLConnection.setConnectTimeout(this.f18056d);
            httpURLConnection.setReadTimeout(this.f18057e);
            m16593a(httpURLConnection);
            return httpURLConnection;
        } catch (Exception e10) {
            Log.e("HttpClient", "url connect failed");
            if (!Logger.debugEnable()) {
                Logger.logW("HttpClient", e10.getMessage());
            } else {
                e10.printStackTrace();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16591a(File file, OutputStream outputStream) throws IOException {
        int i10;
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[1024];
        do {
            i10 = fileInputStream.read(bArr);
            if (i10 > 0) {
                outputStream.write(bArr, 0, i10);
            }
        } while (i10 > 0);
        fileInputStream.close();
    }

    public void request(String str) throws Throwable {
        request(str, null, null, null);
    }
}
