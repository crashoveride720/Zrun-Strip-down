package com.baidu.navisdk.util.http.custom;

import android.text.TextUtils;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.custom.listeners.InterfaceC7345a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.util.http.custom.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7343a implements InterfaceC7344b {

    /* JADX INFO: renamed from: a */
    private List<String> f35061a = Collections.synchronizedList(new ArrayList(6));

    /* JADX INFO: renamed from: b */
    private boolean m38589b(String str) {
        return !this.f35061a.contains(str);
    }

    /* JADX WARN: Code duplicated, block: B:122:0x01d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:124:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:176:? A[RETURN, SYNTHETIC] */
    @Override // com.baidu.navisdk.util.http.custom.InterfaceC7344b
    /* JADX INFO: renamed from: a */
    public void mo38590a(String str, InterfaceC7345a interfaceC7345a, File file) {
        int contentLength;
        InputStream inputStream;
        HttpURLConnection httpURLConnection;
        String message;
        String str2;
        InterfaceC7345a interfaceC7345a2;
        int i10;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNFileDownload", "downloadFile: " + str + ", file:" + file);
        }
        if (TextUtils.isEmpty(str) || file == null) {
            if (interfaceC7345a != null) {
                interfaceC7345a.mo22915a(str, file, "url is empty || file is null");
                return;
            }
            return;
        }
        this.f35061a.add(str);
        boolean z10 = false;
        FileOutputStream fileOutputStream = null;
        fileOutputStream = null;
        fileOutputStream = null;
        fileOutputStream = null;
        try {
            m38588a(file);
            file.createNewFile();
            if (interfaceC7345a != null) {
                interfaceC7345a2 = interfaceC7345a;
                interfaceC7345a2.mo22913a(str, 0L, 0);
            } else {
                interfaceC7345a2 = interfaceC7345a;
            }
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.connect();
                if (m38589b(str)) {
                    m38588a(file);
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("BNFileDownload", "downloadFile: cancel 1：" + str);
                    }
                    this.f35061a.remove(str);
                    httpURLConnection.disconnect();
                    return;
                }
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode != 200) {
                    this.f35061a.remove(str);
                    if (interfaceC7345a2 != null) {
                        interfaceC7345a2.mo22915a(str, file, "responseCode:" + responseCode);
                    }
                    this.f35061a.remove(str);
                    httpURLConnection.disconnect();
                    return;
                }
                inputStream = httpURLConnection.getInputStream();
                try {
                    contentLength = httpURLConnection.getContentLength();
                    try {
                        if (inputStream == null) {
                            throw new RuntimeException("stream is null");
                        }
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[4096];
                            int i11 = 0;
                            while (true) {
                                if (m38589b(str)) {
                                    m38588a(file);
                                    if (LogUtil.LOGGABLE) {
                                        LogUtil.m37974e("BNFileDownload", "downloadFile: cancel 2：" + str);
                                    }
                                    this.f35061a.remove(str);
                                    try {
                                        inputStream.close();
                                    } catch (IOException e10) {
                                        e10.printStackTrace();
                                    }
                                    try {
                                        fileOutputStream2.close();
                                    } catch (IOException e11) {
                                        e11.printStackTrace();
                                    }
                                    httpURLConnection.disconnect();
                                    return;
                                }
                                int i12 = inputStream.read(bArr);
                                if (i12 == -1) {
                                    fileOutputStream2.flush();
                                    if (!m38589b(str)) {
                                        this.f35061a.remove(str);
                                        try {
                                            inputStream.close();
                                        } catch (IOException e12) {
                                            e12.printStackTrace();
                                        }
                                        try {
                                            fileOutputStream2.close();
                                        } catch (IOException e13) {
                                            e13.printStackTrace();
                                        }
                                        z10 = true;
                                        break;
                                    }
                                    m38588a(file);
                                    if (LogUtil.LOGGABLE) {
                                        LogUtil.m37974e("BNFileDownload", "downloadFile: cancel 3：" + str);
                                    }
                                    this.f35061a.remove(str);
                                    try {
                                        inputStream.close();
                                    } catch (IOException e14) {
                                        e14.printStackTrace();
                                    }
                                    try {
                                        fileOutputStream2.close();
                                    } catch (IOException e15) {
                                        e15.printStackTrace();
                                    }
                                    httpURLConnection.disconnect();
                                    return;
                                }
                                fileOutputStream2.write(bArr, 0, i12);
                                int i13 = i11 + i12;
                                if (interfaceC7345a2 != null) {
                                    i10 = i13;
                                    interfaceC7345a2.mo22913a(str, i13, contentLength);
                                } else {
                                    i10 = i13;
                                }
                                interfaceC7345a2 = interfaceC7345a;
                                i11 = i10;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream = fileOutputStream2;
                            try {
                                message = th.getMessage();
                                if (LogUtil.LOGGABLE) {
                                    LogUtil.m37974e("BNFileDownload", "downloadFile exception: " + message);
                                }
                                this.f35061a.remove(str);
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (IOException e16) {
                                        e16.printStackTrace();
                                    }
                                }
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (IOException e17) {
                                        e17.printStackTrace();
                                    }
                                }
                                str2 = httpURLConnection != null ? message : null;
                                if (interfaceC7345a != null) {
                                    if (z10) {
                                        interfaceC7345a.mo22915a(str, file, message);
                                        return;
                                    }
                                    long j10 = contentLength;
                                    interfaceC7345a.mo22913a(str, j10, j10);
                                    interfaceC7345a.mo22914a(str, file);
                                }
                            } catch (Throwable th3) {
                                this.f35061a.remove(str);
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (IOException e18) {
                                        e18.printStackTrace();
                                    }
                                }
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (IOException e19) {
                                        e19.printStackTrace();
                                    }
                                }
                                if (httpURLConnection == null) {
                                    throw th3;
                                }
                                httpURLConnection.disconnect();
                                throw th3;
                            }
                        }
                        httpURLConnection.disconnect();
                        message = str2;
                        if (interfaceC7345a != null) {
                            if (z10) {
                                interfaceC7345a.mo22915a(str, file, message);
                                return;
                            }
                            long j11 = contentLength;
                            interfaceC7345a.mo22913a(str, j11, j11);
                            interfaceC7345a.mo22914a(str, file);
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    contentLength = 0;
                }
            } catch (Throwable th6) {
                th = th6;
                contentLength = 0;
                inputStream = null;
            }
        } catch (Throwable th7) {
            th = th7;
            contentLength = 0;
            inputStream = null;
            httpURLConnection = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m38588a(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        file.delete();
    }

    @Override // com.baidu.navisdk.util.http.custom.InterfaceC7344b
    /* JADX INFO: renamed from: a */
    public boolean mo38591a(String str) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNFileDownload", "cancelDownloadFile: " + str);
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.f35061a.remove(str);
    }
}
