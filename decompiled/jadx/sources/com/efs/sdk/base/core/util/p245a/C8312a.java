package com.efs.sdk.base.core.util.p245a;

import com.baidu.p055ar.baidumap.bean.NavigationLuaField;
import com.efs.sdk.base.core.util.FileUtil;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.http.HttpResponse;
import com.efs.sdk.base.http.IHttpUtil;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: com.efs.sdk.base.core.util.a.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C8312a implements IHttpUtil {

    /* JADX INFO: renamed from: com.efs.sdk.base.core.util.a.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C8312a f40235a = new C8312a(0);
    }

    public /* synthetic */ C8312a(byte b10) {
        this();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.io.Closeable] */
    /* JADX INFO: renamed from: a */
    private static HttpResponse m44053a(String str, Map<String, String> map, File file, byte[] bArr) {
        FileInputStream fileInputStream;
        OutputStream outputStream;
        DataOutputStream dataOutputStream;
        FileInputStream fileInputStream2;
        FileInputStream fileInputStream3;
        FileInputStream fileInputStream4;
        HttpResponse httpResponse = new HttpResponse();
        HttpURLConnection httpURLConnection = null;
        fileInputStream = null;
        fileInputStream = null;
        fileInputStream = null;
        FileInputStream fileInputStream5 = null;
        httpURLConnection = null;
        httpURLConnection = null;
        httpURLConnection = null;
        try {
            try {
                HttpURLConnection httpURLConnectionM44055a = m44055a(str, map);
                try {
                    httpURLConnectionM44055a.setRequestMethod("POST");
                    httpURLConnectionM44055a.setRequestProperty("Connection", NavigationLuaField.NAVI_LUA_NPC_CLOSE);
                    httpURLConnectionM44055a.setRequestProperty("Content-Type", "multipart/form-data;boundary=----WebKitFormBoundaryP0Rfzlf32iRoMhmb");
                    outputStream = httpURLConnectionM44055a.getOutputStream();
                    try {
                        dataOutputStream = new DataOutputStream(outputStream);
                        try {
                            dataOutputStream.writeBytes("------WebKitFormBoundaryP0Rfzlf32iRoMhmb\r\n");
                            if (bArr == 0) {
                                if (file != null && file.exists()) {
                                    dataOutputStream.writeBytes("Content-Disposition: form-data;name=\"file\";filename=\"" + file.getName() + "\"\r\n");
                                    dataOutputStream.writeBytes("\r\n");
                                    fileInputStream4 = new FileInputStream(file);
                                    try {
                                        byte[] bArr2 = new byte[4096];
                                        while (true) {
                                            int i10 = fileInputStream4.read(bArr2);
                                            if (i10 == -1) {
                                                break;
                                            }
                                            dataOutputStream.write(bArr2, 0, i10);
                                        }
                                        fileInputStream5 = fileInputStream4;
                                    } catch (SocketTimeoutException e10) {
                                        e = e10;
                                        httpURLConnection = httpURLConnectionM44055a;
                                        fileInputStream3 = fileInputStream4;
                                        httpResponse.setHttpCode(-3);
                                        Log.m44026e("efs.util.http", "post file '" + str + "' error", e);
                                        bArr = fileInputStream3;
                                        m44056b(httpURLConnection);
                                        FileUtil.safeClose(outputStream);
                                        FileUtil.safeClose(dataOutputStream);
                                        FileUtil.safeClose(bArr);
                                    } catch (UnknownHostException e11) {
                                        e = e11;
                                        httpURLConnection = httpURLConnectionM44055a;
                                        fileInputStream2 = fileInputStream4;
                                        httpResponse.setHttpCode(-2);
                                        Log.m44026e("efs.util.http", "post file '" + str + "' error， maybe network is disconnect", e);
                                        bArr = fileInputStream2;
                                        m44056b(httpURLConnection);
                                        FileUtil.safeClose(outputStream);
                                        FileUtil.safeClose(dataOutputStream);
                                        FileUtil.safeClose(bArr);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        httpURLConnection = httpURLConnectionM44055a;
                                        fileInputStream = fileInputStream4;
                                        Log.m44026e("efs.util.http", "post file '" + str + "' error", th);
                                        bArr = fileInputStream;
                                        m44056b(httpURLConnection);
                                        FileUtil.safeClose(outputStream);
                                        FileUtil.safeClose(dataOutputStream);
                                        FileUtil.safeClose(bArr);
                                    }
                                }
                                m44056b(httpURLConnectionM44055a);
                                FileUtil.safeClose(outputStream);
                                FileUtil.safeClose(dataOutputStream);
                                FileUtil.safeClose(null);
                                return httpResponse;
                            }
                            dataOutputStream.writeBytes("Content-Disposition: form-data;name=\"file\";filename=\"f\"\r\n");
                            dataOutputStream.writeBytes("\r\n");
                            dataOutputStream.write(bArr, 0, bArr.length);
                            dataOutputStream.writeBytes("\r\n");
                            dataOutputStream.writeBytes("------WebKitFormBoundaryP0Rfzlf32iRoMhmb--\r\n");
                            httpResponse = m44054a(httpURLConnectionM44055a);
                            m44056b(httpURLConnectionM44055a);
                            FileUtil.safeClose(outputStream);
                            FileUtil.safeClose(dataOutputStream);
                            FileUtil.safeClose(fileInputStream5);
                        } catch (SocketTimeoutException e12) {
                            e = e12;
                            fileInputStream4 = fileInputStream5;
                        } catch (UnknownHostException e13) {
                            e = e13;
                            fileInputStream4 = fileInputStream5;
                        } catch (Throwable th3) {
                            th = th3;
                            fileInputStream4 = fileInputStream5;
                        }
                    } catch (SocketTimeoutException e14) {
                        e = e14;
                        fileInputStream4 = null;
                        dataOutputStream = null;
                    } catch (UnknownHostException e15) {
                        e = e15;
                        fileInputStream4 = null;
                        dataOutputStream = null;
                    } catch (Throwable th4) {
                        th = th4;
                        fileInputStream4 = null;
                        dataOutputStream = null;
                    }
                } catch (SocketTimeoutException e16) {
                    e = e16;
                    fileInputStream4 = null;
                    outputStream = null;
                    dataOutputStream = null;
                } catch (UnknownHostException e17) {
                    e = e17;
                    fileInputStream4 = null;
                    outputStream = null;
                    dataOutputStream = null;
                } catch (Throwable th5) {
                    th = th5;
                    fileInputStream4 = null;
                    outputStream = null;
                    dataOutputStream = null;
                }
            } catch (Throwable th6) {
                m44056b(httpURLConnection);
                FileUtil.safeClose(outputStream);
                FileUtil.safeClose(dataOutputStream);
                FileUtil.safeClose(bArr);
                throw th6;
            }
        } catch (SocketTimeoutException e18) {
            e = e18;
            fileInputStream3 = null;
            outputStream = null;
            dataOutputStream = null;
        } catch (UnknownHostException e19) {
            e = e19;
            fileInputStream2 = null;
            outputStream = null;
            dataOutputStream = null;
        } catch (Throwable th7) {
            th = th7;
            fileInputStream = null;
            outputStream = null;
            dataOutputStream = null;
        }
        httpResponse.setReqUrl(str);
        return httpResponse;
    }

    /* JADX INFO: renamed from: b */
    private static void m44056b(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
            try {
                FileUtil.safeClose(httpURLConnection.getInputStream());
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.efs.sdk.base.http.IHttpUtil
    public final HttpResponse get(String str, Map<String, String> map) {
        HttpResponse httpResponse = new HttpResponse();
        int i10 = 0;
        while (i10 < 3) {
            HttpURLConnection httpURLConnectionM44055a = null;
            try {
                try {
                    httpURLConnectionM44055a = m44055a(str, map);
                    httpURLConnectionM44055a.setRequestMethod("GET");
                    httpURLConnectionM44055a.setInstanceFollowRedirects(true);
                    httpURLConnectionM44055a.setRequestProperty("Connection", NavigationLuaField.NAVI_LUA_NPC_CLOSE);
                    httpURLConnectionM44055a.connect();
                    httpResponse = m44054a(httpURLConnectionM44055a);
                    m44056b(httpURLConnectionM44055a);
                    break;
                } catch (Throwable th2) {
                    try {
                        Log.m44026e("efs.util.http", "get request '" + str + "' error", th2);
                        i10++;
                        m44056b(httpURLConnectionM44055a);
                    } catch (Throwable th3) {
                        m44056b(httpURLConnectionM44055a);
                        throw th3;
                    }
                }
            } catch (SocketTimeoutException e10) {
                httpResponse.setHttpCode(-3);
                Log.m44026e("efs.util.http", "post file '" + str + "' error", e10);
                i10++;
                m44056b(httpURLConnectionM44055a);
            } catch (UnknownHostException e11) {
                httpResponse.setHttpCode(-2);
                Log.m44026e("efs.util.http", "get request '" + str + "' error， maybe network is disconnect", e11);
                i10++;
                m44056b(httpURLConnectionM44055a);
            }
        }
        httpResponse.setReqUrl(str);
        return httpResponse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.Map, java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.net.HttpURLConnection] */
    @Override // com.efs.sdk.base.http.IHttpUtil
    public final HttpResponse post(String str, Map<String, String> map, byte[] bArr) {
        HttpResponse httpResponse = new HttpResponse();
        OutputStream outputStream = null;
        try {
            try {
                map = m44055a(str, map);
                try {
                    map.setRequestMethod("POST");
                    map.setRequestProperty("Connection", NavigationLuaField.NAVI_LUA_NPC_CLOSE);
                    outputStream = map.getOutputStream();
                    outputStream.write(bArr);
                    httpResponse = m44054a(map);
                } catch (SocketTimeoutException e10) {
                    e = e10;
                    httpResponse.setHttpCode(-3);
                    Log.m44026e("efs.util.http", "post file '" + str + "' error", e);
                    map = map;
                } catch (UnknownHostException e11) {
                    e = e11;
                    httpResponse.setHttpCode(-2);
                    Log.m44026e("efs.util.http", "post data to '" + str + "' error， maybe network is disconnect", e);
                    map = map;
                } catch (Throwable th2) {
                    th = th2;
                    Log.m44026e("efs.util.http", "post data '" + str + "' error", th);
                    map = map;
                }
            } catch (Throwable th3) {
                FileUtil.safeClose(outputStream);
                m44056b(map);
                throw th3;
            }
        } catch (SocketTimeoutException e12) {
            e = e12;
            map = 0;
        } catch (UnknownHostException e13) {
            e = e13;
            map = 0;
        } catch (Throwable th4) {
            th = th4;
            map = 0;
        }
        FileUtil.safeClose(outputStream);
        m44056b(map);
        httpResponse.setReqUrl(str);
        return httpResponse;
    }

    @Override // com.efs.sdk.base.http.IHttpUtil
    public final HttpResponse postAsFile(String str, Map<String, String> map, byte[] bArr) {
        return m44053a(str, map, null, bArr);
    }

    private C8312a() {
    }

    @Override // com.efs.sdk.base.http.IHttpUtil
    public final HttpResponse post(String str, Map<String, String> map, File file) {
        return m44053a(str, map, file, null);
    }

    /* JADX INFO: renamed from: a */
    private static HttpURLConnection m44055a(String str, Map<String, String> map) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(10000);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setUseCaches(false);
        if (map == null) {
            map = Collections.EMPTY_MAP;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
        return httpURLConnection;
    }

    /* JADX INFO: renamed from: a */
    private static HttpResponse m44054a(HttpURLConnection httpURLConnection) {
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th2;
        InputStream inputStream;
        HttpResponse httpResponse = new HttpResponse();
        if (httpURLConnection == null) {
            return httpResponse;
        }
        try {
            httpResponse.setHttpCode(httpURLConnection.getResponseCode());
            inputStream = httpURLConnection.getInputStream();
            try {
                byte[] bArr = new byte[1024];
                byteArrayOutputStream = new ByteArrayOutputStream(inputStream.available());
                while (true) {
                    try {
                        int i10 = inputStream.read(bArr);
                        if (i10 == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i10);
                    } catch (Throwable th3) {
                        th2 = th3;
                        try {
                            Log.m44026e("efs.util.http", "get response error", th2);
                        } finally {
                            FileUtil.safeClose(inputStream);
                            FileUtil.safeClose(byteArrayOutputStream);
                        }
                    }
                }
                httpResponse.data = byteArrayOutputStream.toString();
            } catch (Throwable th4) {
                byteArrayOutputStream = null;
                th2 = th4;
            }
        } catch (Throwable th5) {
            byteArrayOutputStream = null;
            th2 = th5;
            inputStream = null;
        }
        return httpResponse;
    }

    /* JADX INFO: renamed from: a */
    public static C8312a m44052a() {
        return a.f40235a;
    }
}
