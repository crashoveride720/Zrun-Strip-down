package com.baidu.tts.emstatistics;

import android.content.Context;
import com.baidu.tts.C8031h2;
import com.baidu.tts.C8038i2;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.tools.GetCUID;
import com.baidu.tts.tools.Utility;
import com.iflytek.sparkchain.utils.DataUtil;
import com.qix.library.sdk.BTConstants;
import com.umeng.analytics.pro.C11807bt;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import javax.net.ssl.SSLException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class TtsStatsUpload {
    public static String TTSLOGURL = "https://upl.baidu.com/slp/upload_monitor?log_sn=";

    /* JADX INFO: renamed from: e */
    public static int f38761e;
    public static TtsStatsUpload ttsStatsUpload;

    /* JADX INFO: renamed from: a */
    public Context f38762a;

    /* JADX INFO: renamed from: c */
    public String f38764c;

    /* JADX INFO: renamed from: b */
    public HttpURLConnection f38763b = null;

    /* JADX INFO: renamed from: d */
    public boolean f38765d = true;

    public static TtsStatsUpload getInstance() {
        if (ttsStatsUpload == null) {
            ttsStatsUpload = new TtsStatsUpload();
        }
        return ttsStatsUpload;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x018c A[PHI: r1 r10 r11
      0x018c: PHI (r1v6 int) = (r1v4 int), (r1v5 int), (r1v8 int) binds: [B:54:0x018a, B:59:0x01af, B:63:0x01cf] A[DONT_GENERATE, DONT_INLINE]
      0x018c: PHI (r10v9 java.net.HttpURLConnection) = (r10v6 java.net.HttpURLConnection), (r10v8 java.net.HttpURLConnection), (r10v13 java.net.HttpURLConnection) binds: [B:54:0x018a, B:59:0x01af, B:63:0x01cf] A[DONT_GENERATE, DONT_INLINE]
      0x018c: PHI (r11v7 int) = (r11v5 int), (r11v6 int), (r11v10 int) binds: [B:54:0x018a, B:59:0x01af, B:63:0x01cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x0190 A[PHI: r1 r11
      0x0190: PHI (r1v7 int) = (r1v4 int), (r1v5 int), (r1v8 int) binds: [B:54:0x018a, B:59:0x01af, B:63:0x01cf] A[DONT_GENERATE, DONT_INLINE]
      0x0190: PHI (r11v9 int) = (r11v5 int), (r11v6 int), (r11v10 int) binds: [B:54:0x018a, B:59:0x01af, B:63:0x01cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:70:0x01eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x01ed  */
    /* JADX WARN: Instruction removed from duplicated block: B:68:0x01d9, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public final int m42911a(String str, Map map, byte[] bArr, C8038i2.c cVar) {
        int i10;
        int i11;
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2;
        int responseCode;
        if (!this.f38765d) {
            return 4;
        }
        try {
            try {
                LoggerProxy.m42870d("TtsStatsUpload", "statistics url=" + str);
                HttpURLConnection httpURLConnection3 = (HttpURLConnection) new URL(str).openConnection();
                this.f38763b = httpURLConnection3;
                httpURLConnection3.setConnectTimeout(3000);
                this.f38763b.setReadTimeout(4000);
                this.f38763b.setRequestMethod("POST");
                for (Map.Entry entry : map.entrySet()) {
                    this.f38763b.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                i11 = (bArr[1] & 255) | ((bArr[2] << 8) & 65280) | ((bArr[3] << BTConstants.NOTIFY_TYPE_MEITUAN) >>> 8) | (bArr[4] << BTConstants.NOTIFY_TYPE_MEITUAN);
                try {
                    LoggerProxy.m42870d("TtsStatsUpload", "httpRequest======" + ((int) bArr[0]) + "===dataLen：" + i11 + "===url:" + str);
                    if (bArr.length > 0) {
                        this.f38763b.setDoOutput(true);
                        DataOutputStream dataOutputStream = new DataOutputStream(this.f38763b.getOutputStream());
                        LoggerProxy.m42870d("TtsStatsUpload", "do real log send to: " + str);
                        dataOutputStream.write(bArr);
                        dataOutputStream.flush();
                        dataOutputStream.close();
                    }
                    InputStream inputStream = this.f38763b.getInputStream();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                    try {
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            if (line.length() > 0) {
                                LoggerProxy.m42870d("TtsStatsUpload", "httpRequest====== response " + line + "" + str);
                                boolean zOptBoolean = new JSONObject(line).optBoolean("upload_permission");
                                if (cVar != null) {
                                    ((C8031h2) cVar).m42929a(zOptBoolean);
                                } else if (!zOptBoolean) {
                                    C8038i2.m42948a().getClass();
                                    C8038i2.f38877j = false;
                                }
                                setUploadPermission(zOptBoolean);
                            }
                            LoggerProxy.m42870d("TtsStatsUpload", "SocketTimeoutException: " + e.toString());
                            e.printStackTrace();
                            httpURLConnection = this.f38763b;
                            if (httpURLConnection != null) {
                                int i12 = i10;
                                httpURLConnection2 = httpURLConnection;
                                responseCode = i12;
                                httpURLConnection2.disconnect();
                            } else {
                                responseCode = i10;
                            }
                            if (responseCode == 200) {
                                LoggerProxy.m42870d("TtsStatsUpload", "Number of data uploaded to the file:" + i11);
                                return 2;
                            }
                            if (cVar != null) {
                                try {
                                    ((C8031h2) cVar).m42929a(false);
                                } catch (Exception e10) {
                                    e10.printStackTrace();
                                }
                            }
                            LoggerProxy.m42870d("TtsStatsUpload", "上传文件失败了");
                            return 4;
                        }
                        bufferedReader.close();
                        inputStream.close();
                        httpURLConnection2 = this.f38763b;
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                    } catch (SocketTimeoutException e11) {
                        i10 = responseCode;
                        e = e11;
                        LoggerProxy.m42870d("TtsStatsUpload", "SocketTimeoutException: " + e.toString());
                        e.printStackTrace();
                        httpURLConnection = this.f38763b;
                        if (httpURLConnection != null) {
                            int i13 = i10;
                            httpURLConnection2 = httpURLConnection;
                            responseCode = i13;
                            httpURLConnection2.disconnect();
                        } else {
                            responseCode = i10;
                        }
                    } catch (SSLException e12) {
                        i10 = responseCode;
                        e = e12;
                        LoggerProxy.m42870d("TtsStatsUpload", "SSLException: " + e.toString());
                        e.printStackTrace();
                        httpURLConnection = this.f38763b;
                        if (httpURLConnection != null) {
                            int i14 = i10;
                            httpURLConnection2 = httpURLConnection;
                            responseCode = i14;
                            httpURLConnection2.disconnect();
                        } else {
                            responseCode = i10;
                        }
                    } catch (Exception e13) {
                        i10 = responseCode;
                        e = e13;
                        LoggerProxy.m42870d("TtsStatsUpload", "Exception: " + e.toString());
                        e.printStackTrace();
                        httpURLConnection = this.f38763b;
                        if (httpURLConnection != null) {
                            int i15 = i10;
                            httpURLConnection2 = httpURLConnection;
                            responseCode = i15;
                            httpURLConnection2.disconnect();
                        } else {
                            responseCode = i10;
                        }
                    }
                    responseCode = this.f38763b.getResponseCode();
                } catch (SocketTimeoutException e14) {
                    e = e14;
                    i10 = 0;
                } catch (SSLException e15) {
                    e = e15;
                    i10 = 0;
                } catch (Exception e16) {
                    e = e16;
                    i10 = 0;
                }
            } catch (Throwable th2) {
                HttpURLConnection httpURLConnection4 = this.f38763b;
                if (httpURLConnection4 != null) {
                    httpURLConnection4.disconnect();
                }
                throw th2;
            }
        } catch (SocketTimeoutException e17) {
            e = e17;
            i10 = 0;
            i11 = 0;
        } catch (SSLException e18) {
            e = e18;
            i10 = 0;
            i11 = 0;
        } catch (Exception e19) {
            e = e19;
            i10 = 0;
            i11 = 0;
        }
        if (responseCode == 200) {
            LoggerProxy.m42870d("TtsStatsUpload", "Number of data uploaded to the file:" + i11);
            return 2;
        }
        if (cVar != null) {
            ((C8031h2) cVar).m42929a(false);
        }
        LoggerProxy.m42870d("TtsStatsUpload", "上传文件失败了");
        return 4;
    }

    public boolean checkIsUpload() {
        try {
            Context context = this.f38762a;
            C8038i2.m42948a();
            Map<String, String> mapM42910a = m42910a(context, C8038i2.f38878k);
            String str = TTSLOGURL + UUID.randomUUID().toString();
            this.f38764c = str;
            m42911a(str, mapM42910a, new byte[5], null);
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public int dataCallBack(int i10, byte[] bArr, int i11, boolean z10) {
        try {
            Context context = this.f38762a;
            C8038i2.m42948a();
            Map<String, String> mapM42910a = m42910a(context, C8038i2.f38878k);
            this.f38764c = TTSLOGURL + UUID.randomUUID().toString();
            LoggerProxy.m42870d("TtsStatsUpload", "上传文件到: " + this.f38764c);
            return m42911a(this.f38764c, mapM42910a, bArr, null);
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0;
        }
    }

    public int dataCollectStat(byte[] bArr, C8038i2.c cVar, String str) {
        try {
            Map<String, String> mapM42910a = m42910a(this.f38762a, str);
            String str2 = TTSLOGURL + UUID.randomUUID().toString();
            this.f38764c = str2;
            return m42911a(str2, mapM42910a, bArr, cVar);
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0;
        }
    }

    public boolean isOnlineDoneFlag() {
        return this.f38765d;
    }

    public void setContext(Context context) {
        this.f38762a = context;
    }

    public void setOnlineDoneFlag(boolean z10) {
        this.f38765d = z10;
    }

    public void setTtsLogUrl(String str) {
        TTSLOGURL = str;
    }

    public void setUploadPermission(boolean z10) {
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, String> m42910a(Context context, String str) {
        HashMap map = new HashMap();
        try {
            StringBuilder sb2 = new StringBuilder("");
            int i10 = f38761e;
            f38761e = i10 + 1;
            sb2.append(i10);
            map.put("log-id", sb2.toString());
            map.put("real", URLEncoder.encode("1", DataUtil.UTF8));
            map.put("uid", URLEncoder.encode(GetCUID.getCUID(context), DataUtil.UTF8));
            map.put("appname", URLEncoder.encode(Utility.getAppName(context), DataUtil.UTF8));
            map.put("sdk-version", URLEncoder.encode("3.2.7.163009b", DataUtil.UTF8));
            map.put("data-collect-version", URLEncoder.encode(str + ".1.0.3"));
            map.put(C11807bt.f67116x, URLEncoder.encode(Utility.getOS(), DataUtil.UTF8));
            return map;
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            return map;
        }
    }
}
