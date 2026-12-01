package com.baidu.lbsapi.auth;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import com.efs.sdk.base.core.util.NetworkUtil;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.Authenticator;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: renamed from: com.baidu.lbsapi.auth.i */
/* JADX INFO: loaded from: classes2.dex */
public class C3620i {

    /* JADX INFO: renamed from: a */
    private Context f16532a;

    /* JADX INFO: renamed from: e */
    private String f16536e;

    /* JADX INFO: renamed from: g */
    private String f16538g;

    /* JADX INFO: renamed from: h */
    private String f16539h;

    /* JADX INFO: renamed from: b */
    private String f16533b = null;

    /* JADX INFO: renamed from: c */
    private HashMap f16534c = null;

    /* JADX INFO: renamed from: d */
    private String f16535d = null;

    /* JADX INFO: renamed from: f */
    private int f16537f = -1;

    public C3620i(Context context) {
        this.f16532a = context;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0194 A[Catch: all -> 0x012d, TryCatch #10 {all -> 0x012d, blocks: (B:7:0x002b, B:80:0x0132, B:82:0x0136, B:83:0x0139, B:93:0x0162, B:95:0x0166, B:96:0x0169, B:106:0x0190, B:108:0x0194, B:109:0x0197), top: B:141:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:123:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:125:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:135:0x0156 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x01b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x0104 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x0184 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00be A[Catch: all -> 0x00da, TryCatch #19 {all -> 0x00da, blocks: (B:48:0x00ba, B:50:0x00be, B:53:0x00dc), top: B:147:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:64:0x010e A[PHI: r5 r9 r13
      0x010e: PHI (r5v1 boolean) = (r5v0 boolean), (r5v0 boolean), (r5v0 boolean), (r5v3 boolean) binds: [B:89:0x015d, B:102:0x018b, B:115:0x01bb, B:63:0x010c] A[DONT_GENERATE, DONT_INLINE]
      0x010e: PHI (r9v6 int) = (r3v2 int), (r3v2 int), (r3v2 int), (r9v22 int) binds: [B:89:0x015d, B:102:0x018b, B:115:0x01bb, B:63:0x010c] A[DONT_GENERATE, DONT_INLINE]
      0x010e: PHI (r13v21 'e' java.io.IOException) = 
      (r13v9 'e' java.io.IOException)
      (r13v14 'e' java.io.IOException)
      (r13v19 'e' java.io.IOException)
      (r13v43 'e' java.io.IOException)
     binds: [B:89:0x015d, B:102:0x018b, B:115:0x01bb, B:63:0x010c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x0115 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:82:0x0136 A[Catch: all -> 0x012d, TryCatch #10 {all -> 0x012d, blocks: (B:7:0x002b, B:80:0x0132, B:82:0x0136, B:83:0x0139, B:93:0x0162, B:95:0x0166, B:96:0x0169, B:106:0x0190, B:108:0x0194, B:109:0x0197), top: B:141:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0166 A[Catch: all -> 0x012d, TryCatch #10 {all -> 0x012d, blocks: (B:7:0x002b, B:80:0x0132, B:82:0x0136, B:83:0x0139, B:93:0x0162, B:95:0x0166, B:96:0x0169, B:106:0x0190, B:108:0x0194, B:109:0x0197), top: B:141:0x002b }] */
    /* JADX WARN: Instruction removed from duplicated block: B:125:0x01f9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x00be, please report this as an issue */
    /* JADX INFO: renamed from: a */
    private void m15653a(HttpsURLConnection httpsURLConnection) throws Throwable {
        BufferedReader bufferedReader;
        C3613b.m15622a("https Post start,url:" + this.f16533b);
        if (this.f16534c == null) {
            this.f16535d = ErrorMessage.m15591a("httpsPost request paramters is null.");
            return;
        }
        int responseCode = -1;
        OutputStream outputStream = null;
        BufferedReader bufferedReader2 = null;
        inputStream = null;
        InputStream inputStream = null;
        OutputStream outputStream2 = null;
        OutputStream outputStream3 = null;
        OutputStream outputStream4 = null;
        boolean z10 = false;
        try {
            try {
                OutputStream outputStream5 = httpsURLConnection.getOutputStream();
                try {
                    try {
                        try {
                            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream5, "UTF-8"));
                            bufferedWriter.write(m15652a(this.f16534c));
                            C3613b.m15622a(m15652a(this.f16534c));
                            bufferedWriter.flush();
                            bufferedWriter.close();
                            httpsURLConnection.connect();
                            try {
                                InputStream inputStream2 = httpsURLConnection.getInputStream();
                                try {
                                    responseCode = httpsURLConnection.getResponseCode();
                                    if (200 == responseCode) {
                                        try {
                                            bufferedReader = new BufferedReader(new InputStreamReader(inputStream2, "UTF-8"));
                                            try {
                                                StringBuffer stringBuffer = new StringBuffer();
                                                while (true) {
                                                    int i10 = bufferedReader.read();
                                                    if (i10 == -1) {
                                                        break;
                                                    } else {
                                                        stringBuffer.append((char) i10);
                                                    }
                                                }
                                                this.f16535d = stringBuffer.toString();
                                                bufferedReader2 = bufferedReader;
                                            } catch (IOException e10) {
                                                e = e10;
                                                inputStream = inputStream2;
                                                try {
                                                    if (C3613b.f16513a) {
                                                        e.printStackTrace();
                                                        C3613b.m15622a("httpsPost parse failed;" + e.getMessage());
                                                    }
                                                    this.f16535d = ErrorMessage.m15590a(-11, "httpsPost failed,IOException:" + e.getMessage());
                                                    if (inputStream != null) {
                                                        bufferedReader.close();
                                                        inputStream.close();
                                                    }
                                                    httpsURLConnection.disconnect();
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    if (inputStream != null && bufferedReader != null) {
                                                        bufferedReader.close();
                                                        inputStream.close();
                                                    }
                                                    httpsURLConnection.disconnect();
                                                    throw th;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                inputStream = inputStream2;
                                                if (inputStream != null) {
                                                    bufferedReader.close();
                                                    inputStream.close();
                                                }
                                                httpsURLConnection.disconnect();
                                                throw th;
                                            }
                                        } catch (IOException e11) {
                                            e = e11;
                                            bufferedReader = null;
                                            inputStream = inputStream2;
                                            if (C3613b.f16513a) {
                                                e.printStackTrace();
                                                C3613b.m15622a("httpsPost parse failed;" + e.getMessage());
                                            }
                                            this.f16535d = ErrorMessage.m15590a(-11, "httpsPost failed,IOException:" + e.getMessage());
                                            if (inputStream != null && bufferedReader != null) {
                                                bufferedReader.close();
                                                inputStream.close();
                                            }
                                            httpsURLConnection.disconnect();
                                            if (outputStream5 != null) {
                                                try {
                                                    outputStream5.close();
                                                } catch (IOException e12) {
                                                    e = e12;
                                                    if (C3613b.f16513a) {
                                                        e.printStackTrace();
                                                    }
                                                }
                                            }
                                            if (!z10) {
                                            }
                                            if (this.f16535d == null) {
                                                C3613b.m15622a("httpsPost failed,mResult is null");
                                                this.f16535d = ErrorMessage.m15590a(-1, "httpsPost failed,internal error");
                                            } else {
                                                C3613b.m15622a("httpsPost success end,parse result = " + this.f16535d);
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            bufferedReader = null;
                                            inputStream = inputStream2;
                                            if (inputStream != null) {
                                                bufferedReader.close();
                                                inputStream.close();
                                            }
                                            httpsURLConnection.disconnect();
                                            throw th;
                                        }
                                    }
                                    if (inputStream2 != null && bufferedReader2 != null) {
                                        bufferedReader2.close();
                                        inputStream2.close();
                                    }
                                    httpsURLConnection.disconnect();
                                    z10 = true;
                                } catch (IOException e13) {
                                    e = e13;
                                    responseCode = -1;
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            } catch (IOException e14) {
                                e = e14;
                                responseCode = -1;
                                bufferedReader = null;
                            } catch (Throwable th6) {
                                th = th6;
                                bufferedReader = null;
                            }
                            if (outputStream5 != null) {
                                outputStream5.close();
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            outputStream2 = outputStream5;
                            if (outputStream2 != null) {
                                try {
                                    outputStream2.close();
                                } catch (IOException e15) {
                                    if (C3613b.f16513a) {
                                        e15.printStackTrace();
                                    }
                                }
                            }
                            throw th;
                        }
                    } catch (MalformedURLException e16) {
                        e = e16;
                        outputStream3 = outputStream5;
                        if (C3613b.f16513a) {
                            e.printStackTrace();
                        }
                        this.f16535d = ErrorMessage.m15590a(-11, "httpsPost failed,MalformedURLException:" + e.getMessage());
                        if (outputStream3 != null) {
                            try {
                                outputStream3.close();
                            } catch (IOException e17) {
                                e = e17;
                                if (C3613b.f16513a) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    } catch (IOException e18) {
                        e = e18;
                        outputStream4 = outputStream5;
                        if (C3613b.f16513a) {
                            e.printStackTrace();
                        }
                        this.f16535d = ErrorMessage.m15590a(-11, "httpsPost failed,IOException:" + e.getMessage());
                        if (outputStream4 != null) {
                            try {
                                outputStream4.close();
                            } catch (IOException e19) {
                                e = e19;
                                if (C3613b.f16513a) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    } catch (Exception e20) {
                        e = e20;
                        outputStream = outputStream5;
                        if (C3613b.f16513a) {
                            e.printStackTrace();
                        }
                        this.f16535d = ErrorMessage.m15590a(-11, "httpsPost failed,Exception:" + e.getMessage());
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e21) {
                                e = e21;
                                if (C3613b.f16513a) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    }
                } catch (MalformedURLException e22) {
                    e = e22;
                    outputStream3 = outputStream5;
                    if (C3613b.f16513a) {
                        e.printStackTrace();
                    }
                    this.f16535d = ErrorMessage.m15590a(-11, "httpsPost failed,MalformedURLException:" + e.getMessage());
                    if (outputStream3 != null) {
                        outputStream3.close();
                    }
                } catch (IOException e23) {
                    e = e23;
                    outputStream4 = outputStream5;
                    if (C3613b.f16513a) {
                        e.printStackTrace();
                    }
                    this.f16535d = ErrorMessage.m15590a(-11, "httpsPost failed,IOException:" + e.getMessage());
                    if (outputStream4 != null) {
                        outputStream4.close();
                    }
                } catch (Exception e24) {
                    e = e24;
                    outputStream = outputStream5;
                    if (C3613b.f16513a) {
                        e.printStackTrace();
                    }
                    this.f16535d = ErrorMessage.m15590a(-11, "httpsPost failed,Exception:" + e.getMessage());
                    if (outputStream != null) {
                        outputStream.close();
                    }
                }
            } catch (Throwable th8) {
                th = th8;
            }
        } catch (MalformedURLException e25) {
            e = e25;
        } catch (IOException e26) {
            e = e26;
        } catch (Exception e27) {
            e = e27;
        }
        if (!z10 && 200 != responseCode) {
            C3613b.m15622a("httpsPost failed,statusCode:" + responseCode);
            this.f16535d = ErrorMessage.m15590a(-11, "httpsPost failed,statusCode:" + responseCode);
            return;
        }
        if (this.f16535d == null) {
            C3613b.m15622a("httpsPost failed,mResult is null");
            this.f16535d = ErrorMessage.m15590a(-1, "httpsPost failed,internal error");
        } else {
            C3613b.m15622a("httpsPost success end,parse result = " + this.f16535d);
        }
    }

    /* JADX INFO: renamed from: b */
    private HttpsURLConnection m15656b() {
        String str;
        URLConnection uRLConnectionOpenConnection;
        try {
            URL url = new URL(this.f16533b);
            C3613b.m15622a("https URL: " + this.f16533b);
            String strM15650a = m15650a(this.f16532a);
            if (strM15650a != null && !strM15650a.equals("")) {
                if (TextUtils.isEmpty(this.f16536e) || this.f16537f == -1) {
                    C3613b.m15622a("checkNetwork = ".concat(strM15650a));
                    uRLConnectionOpenConnection = url.openConnection();
                } else {
                    C3613b.m15622a("Proxy mProxyHost: = " + this.f16536e + " mProxyPort: " + this.f16537f);
                    Proxy proxy = new Proxy(Proxy.Type.SOCKS, new InetSocketAddress(this.f16536e, this.f16537f));
                    Authenticator.setDefault(new C3621j(this));
                    uRLConnectionOpenConnection = url.openConnection(proxy);
                }
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
                httpsURLConnection.setHostnameVerifier(new C3622k(this));
                httpsURLConnection.setDoInput(true);
                httpsURLConnection.setDoOutput(true);
                httpsURLConnection.setRequestMethod("POST");
                httpsURLConnection.setConnectTimeout(50000);
                httpsURLConnection.setReadTimeout(50000);
                return httpsURLConnection;
            }
            C3613b.m15624c("Current network is not available.");
            this.f16535d = ErrorMessage.m15590a(-10, "Current network is not available.");
            return null;
        } catch (MalformedURLException e10) {
            if (C3613b.f16513a) {
                e10.printStackTrace();
                C3613b.m15622a(e10.getMessage());
            }
            str = "Auth server could not be parsed as a URL.";
            this.f16535d = ErrorMessage.m15590a(-11, str);
            return null;
        } catch (Exception e11) {
            if (C3613b.f16513a) {
                e11.printStackTrace();
                C3613b.m15622a(e11.getMessage());
            }
            str = "Init httpsurlconnection failed.";
            this.f16535d = ErrorMessage.m15590a(-11, str);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private HashMap m15655b(HashMap map) {
        HashMap map2 = new HashMap();
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            String string = ((String) it.next()).toString();
            map2.put(string, map.get(string));
        }
        return map2;
    }

    /* JADX INFO: renamed from: a */
    private static String m15652a(HashMap map) throws UnsupportedEncodingException {
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = true;
        for (Map.Entry entry : map.entrySet()) {
            if (z10) {
                z10 = false;
            } else {
                sb2.append("&");
            }
            sb2.append(URLEncoder.encode((String) entry.getKey(), "UTF-8"));
            sb2.append("=");
            sb2.append(URLEncoder.encode((String) entry.getValue(), "UTF-8"));
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public String m15657a(HashMap map, String str, int i10, String str2, String str3) throws Throwable {
        HashMap mapM15655b = m15655b(map);
        this.f16534c = mapM15655b;
        this.f16533b = (String) mapM15655b.get("url");
        this.f16536e = str;
        this.f16537f = i10;
        this.f16538g = str2;
        this.f16539h = str3;
        HttpsURLConnection httpsURLConnectionM15656b = m15656b();
        if (httpsURLConnectionM15656b == null) {
            C3613b.m15624c("syncConnect failed,httpsURLConnection is null");
        } else {
            m15653a(httpsURLConnectionM15656b);
        }
        return this.f16535d;
    }

    /* JADX INFO: renamed from: a */
    private String m15650a(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return null;
            }
            if (Build.VERSION.SDK_INT < 29) {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                    String extraInfo = activeNetworkInfo.getExtraInfo();
                    if (extraInfo == null) {
                        return NetworkUtil.NETWORK_TYPE_WIFI;
                    }
                    if (extraInfo.trim().toLowerCase().equals("cmwap") || extraInfo.trim().toLowerCase().equals("uniwap") || extraInfo.trim().toLowerCase().equals("3gwap") || extraInfo.trim().toLowerCase().equals("ctwap")) {
                        return extraInfo.trim().toLowerCase().equals("ctwap") ? "ctwap" : "cmwap";
                    }
                    return NetworkUtil.NETWORK_TYPE_WIFI;
                }
                return null;
            }
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities == null) {
                return NetworkUtil.NETWORK_TYPE_WIFI;
            }
            boolean zHasTransport = networkCapabilities.hasTransport(1);
            boolean zHasTransport2 = networkCapabilities.hasTransport(0);
            boolean zHasTransport3 = networkCapabilities.hasTransport(3);
            boolean zHasTransport4 = networkCapabilities.hasTransport(6);
            boolean zHasTransport5 = networkCapabilities.hasTransport(4);
            boolean zHasTransport6 = networkCapabilities.hasTransport(5);
            if (zHasTransport) {
                return "WIFI";
            }
            if (zHasTransport2) {
                return "CELLULAR";
            }
            if (zHasTransport3) {
                return "ETHERNET";
            }
            if (zHasTransport4) {
                return "LoWPAN";
            }
            if (zHasTransport5) {
                return "VPN";
            }
            return zHasTransport6 ? "WifiAware" : NetworkUtil.NETWORK_TYPE_WIFI;
        } catch (Exception e10) {
            if (C3613b.f16513a) {
                e10.printStackTrace();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m15658a() {
        C3613b.m15622a("checkNetwork start");
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f16532a.getSystemService("connectivity");
            if (connectivityManager == null) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 29) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                return networkCapabilities != null && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16);
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
                return false;
            }
            C3613b.m15622a("checkNetwork end");
            return true;
        } catch (Exception e10) {
            if (C3613b.f16513a) {
                e10.printStackTrace();
            }
            return false;
        }
    }
}
