package com.baidu.mapsdkplatform.comapi.p083a.p084a;

import android.content.Context;
import android.os.Build;
import com.baidu.mapapi.NetworkUtil;
import com.baidu.mapsdkplatform.comapi.util.C4118e;
import com.baidu.mapsdkplatform.comapi.util.C4119f;
import com.baidu.mapsdkplatform.comapi.util.SyncSysInfo;
import com.baidu.mapsdkplatform.comjni.util.JNIHandler;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.efs.sdk.base.Constants;
import com.jieli.watchtool.tool.upgrade.OTAManager;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.a.a.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4069b {

    /* JADX INFO: renamed from: a */
    private static String f20243a = "";

    /* JADX INFO: renamed from: b */
    private static String f20244b = "";

    /* JADX INFO: renamed from: c */
    private static String f20245c = "";

    /* JADX INFO: renamed from: d */
    private Context f20246d;

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.a.a.b$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            File[] fileArrListFiles;
            if (C4118e.m17873b().m17874a() == null) {
                return;
            }
            File file = new File(C4069b.f20243a);
            if (!file.exists() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) {
                return;
            }
            try {
                Arrays.sort(fileArrListFiles, new C4070c());
            } catch (Exception unused) {
            }
            int length = fileArrListFiles.length;
            if (length > 10) {
                length = 10;
            }
            for (int i10 = 0; i10 < length; i10++) {
                File file2 = fileArrListFiles[i10];
                if (!file2.isDirectory() && file2.exists() && file2.isFile() && file2.getName().contains(C4069b.f20244b)) {
                    if (file2.getName().endsWith(".txt")) {
                        C4069b.this.m17483b(file2);
                    } else if (file2.getName().endsWith(OTAManager.OTA_ZIP_SUFFIX) && file2.exists()) {
                        C4069b.this.m17483b(file2);
                    }
                }
            }
            if (fileArrListFiles.length > 10) {
                C4069b.this.m17479a(fileArrListFiles);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.a.a.b$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private static final C4069b f20248a = new C4069b();
    }

    /* JADX INFO: renamed from: a */
    private StringBuilder m17476a(File file) {
        String[] strArrSplit = file.getName().substring(0, file.getName().length() - 4).split(JNISearchConst.LAYER_ID_DIVIDER);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("--bd_map_sdk_cc\r\nContent-Disposition: form-data; name=\"phoneinfo\"\r\n\r\n");
        sb2.append(URLDecoder.decode(SyncSysInfo.getPhoneInfo() + "&abi=" + f20245c));
        sb2.append("\r\n--bd_map_sdk_cc\r\n");
        String str = strArrSplit[0];
        if (str != null && !str.isEmpty()) {
            sb2.append("Content-Disposition: form-data; name=\"packname\"\r\n\r\n");
            sb2.append(strArrSplit[0]);
            sb2.append("\r\n--bd_map_sdk_cc\r\n");
        }
        String str2 = strArrSplit[1];
        if (str2 != null && !str2.isEmpty()) {
            sb2.append("Content-Disposition: form-data; name=\"version\"\r\n\r\n");
            sb2.append(strArrSplit[1]);
            sb2.append("\r\n--bd_map_sdk_cc\r\n");
        }
        String str3 = strArrSplit[2];
        if (str3 != null && !str3.isEmpty()) {
            sb2.append("Content-Disposition: form-data; name=\"timestamp\"\r\n\r\n");
            sb2.append(strArrSplit[2]);
            sb2.append("\r\n--bd_map_sdk_cc\r\n");
        }
        sb2.append("Content-Disposition: form-data; name=\"os\"\r\n\r\nandroid\r\n--bd_map_sdk_cc\r\n");
        return sb2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:106:0x00f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:? A[Catch: all -> 0x000f, SYNTHETIC, TRY_ENTER, TRY_LEAVE, TryCatch #11 {all -> 0x000f, blocks: (B:7:0x000b, B:44:0x00d6, B:47:0x00dd, B:48:0x00e3, B:61:0x00f8, B:64:0x00ff, B:66:0x0107, B:67:0x010a, B:70:0x0110, B:73:0x0117, B:75:0x011f), top: B:103:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0107 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public synchronized boolean m17483b(File file) {
        HttpURLConnection httpURLConnectionM17486e;
        OutputStream outputStream;
        InputStream inputStream;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        bufferedReader = null;
        bufferedReader2 = null;
        InputStream inputStream2 = null;
        bufferedReader = null;
        bufferedReader2 = null;
        BufferedReader bufferedReader3 = null;
        try {
            try {
                httpURLConnectionM17486e = m17486e();
                if (httpURLConnectionM17486e == null) {
                    if (httpURLConnectionM17486e != null) {
                        try {
                            httpURLConnectionM17486e.disconnect();
                        } catch (Exception unused) {
                        }
                    }
                    return false;
                }
                try {
                    httpURLConnectionM17486e.connect();
                    outputStream = httpURLConnectionM17486e.getOutputStream();
                    try {
                        outputStream.write(m17481a(m17476a(file).toString().getBytes()));
                        outputStream.write(m17481a("--bd_map_sdk_cc\r\nContent-Disposition: form-data; name=\"file\"; filename=\"c.txt\"\r\n\r\n".getBytes()));
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int) file.length());
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i10 = dataInputStream.read(bArr);
                            if (i10 == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i10);
                            if (outputStream != null) {
                                try {
                                    outputStream.close();
                                } catch (Exception unused2) {
                                }
                            }
                            if (inputStream != null && bufferedReader3 != null) {
                                try {
                                    inputStream.close();
                                    bufferedReader3.close();
                                } catch (Exception unused3) {
                                }
                            }
                            if (httpURLConnectionM17486e != null) {
                                try {
                                    httpURLConnectionM17486e.disconnect();
                                } catch (Exception unused4) {
                                }
                            }
                            return false;
                        }
                        outputStream.write(m17481a(byteArrayOutputStream.toByteArray()));
                        dataInputStream.close();
                        byteArrayOutputStream.close();
                        outputStream.write(m17481a("\r\n--bd_map_sdk_cc--\r\n".getBytes()));
                        outputStream.flush();
                        if (httpURLConnectionM17486e.getResponseCode() == 200) {
                            inputStream = httpURLConnectionM17486e.getInputStream();
                            try {
                                bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                                try {
                                    try {
                                        StringBuffer stringBuffer = new StringBuffer();
                                        while (true) {
                                            int i11 = bufferedReader.read();
                                            if (i11 == -1) {
                                                break;
                                            }
                                            stringBuffer.append((char) i11);
                                        }
                                        try {
                                            JSONObject jSONObject = new JSONObject(stringBuffer.toString());
                                            if (jSONObject.has("status") && jSONObject.getInt("status") == 0 && file.exists()) {
                                                file.delete();
                                            }
                                        } catch (Exception unused5) {
                                        }
                                        inputStream2 = inputStream;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        bufferedReader2 = bufferedReader;
                                        if (outputStream != null) {
                                            try {
                                                outputStream.close();
                                            } catch (Exception unused6) {
                                            }
                                        }
                                        if (inputStream != null && bufferedReader2 != null) {
                                            try {
                                                inputStream.close();
                                                bufferedReader2.close();
                                            } catch (Exception unused7) {
                                            }
                                        }
                                        if (httpURLConnectionM17486e != null) {
                                            throw th;
                                        }
                                        try {
                                            httpURLConnectionM17486e.disconnect();
                                            throw th;
                                        } catch (Exception unused8) {
                                            throw th;
                                        }
                                    }
                                } catch (Exception unused9) {
                                    bufferedReader3 = bufferedReader;
                                }
                            } catch (Exception unused10) {
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            bufferedReader = null;
                        }
                        try {
                            outputStream.close();
                        } catch (Exception unused11) {
                        }
                        if (inputStream2 != null && bufferedReader != null) {
                            try {
                                inputStream2.close();
                                bufferedReader.close();
                            } catch (Exception unused12) {
                            }
                        }
                        try {
                            httpURLConnectionM17486e.disconnect();
                        } catch (Exception unused13) {
                        }
                        return true;
                    } catch (Exception unused14) {
                        inputStream = null;
                    } catch (Throwable th4) {
                        th = th4;
                        inputStream = null;
                    }
                } catch (Exception unused15) {
                    outputStream = null;
                    inputStream = outputStream;
                } catch (Throwable th5) {
                    th = th5;
                    outputStream = null;
                    inputStream = outputStream;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                        bufferedReader2.close();
                    }
                    if (httpURLConnectionM17486e != null) {
                        throw th;
                    }
                    httpURLConnectionM17486e.disconnect();
                    throw th;
                }
            } catch (Throwable th6) {
                throw th6;
            }
        } catch (Exception unused16) {
            httpURLConnectionM17486e = null;
            outputStream = null;
        } catch (Throwable th7) {
            th = th7;
            httpURLConnectionM17486e = null;
            outputStream = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static C4069b m17484c() {
        return b.f20248a;
    }

    /* JADX INFO: renamed from: d */
    private void m17485d() {
        File filesDir;
        Context context = this.f20246d;
        if (context == null || (filesDir = context.getFilesDir()) == null) {
            return;
        }
        String path = filesDir.getPath();
        if (path.isEmpty()) {
            return;
        }
        String str = path + File.separator + "crash";
        File file = new File(str);
        if (file.exists()) {
            f20243a = str;
        } else if (file.mkdir()) {
            f20243a = str;
        } else {
            f20243a = path;
        }
    }

    /* JADX INFO: renamed from: e */
    private HttpURLConnection m17486e() {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://api.map.baidu.com/lbs_sdkcc/report").openConnection();
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Connection", "keep-alive");
            httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data; boundary=bd_map_sdk_cc");
            httpURLConnection.setRequestProperty("Cache-Control", "no-cache");
            httpURLConnection.setRequestProperty("Content-Encoding", Constants.CP_GZIP);
            httpURLConnection.setConnectTimeout(10000);
            return httpURLConnection;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    private void m17487f() {
        String str;
        String str2 = f20243a;
        if (str2 == null || str2.isEmpty() || (str = f20244b) == null || str.isEmpty()) {
            return;
        }
        String str3 = f20243a + File.separator + f20244b;
        C4068a.m17471a().m17473a(str3);
        JNIHandler.registerNativeHandler(str3);
    }

    /* JADX INFO: renamed from: g */
    private void m17488g() {
        if (NetworkUtil.isNetworkAvailable(this.f20246d)) {
            new Thread(new a()).start();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m17489a(Context context) {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            f20245c = strArr[0];
        }
        this.f20246d = context;
        String strM17894g = C4119f.m17894g();
        if (strM17894g.isEmpty()) {
            return;
        }
        if (strM17894g.contains(JNISearchConst.LAYER_ID_DIVIDER)) {
            strM17894g = strM17894g.replaceAll(JNISearchConst.LAYER_ID_DIVIDER, "");
        }
        f20244b = strM17894g + JNISearchConst.LAYER_ID_DIVIDER + C4119f.m17901n() + JNISearchConst.LAYER_ID_DIVIDER;
        m17485d();
        m17487f();
        m17488g();
    }

    /* JADX INFO: renamed from: a */
    public void m17490a(String str, String str2) {
        JNIHandler.addLog(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m17479a(File[] fileArr) {
        int length = fileArr.length;
        for (int i10 = 0; i10 < length - 10; i10++) {
            int i11 = i10 + 10;
            File file = fileArr[i11];
            if (file != null && file.exists()) {
                fileArr[i11].delete();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private byte[] m17481a(byte[] bArr) throws Exception {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
        m17478a(byteArrayInputStream, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.flush();
        byteArrayOutputStream.close();
        byteArrayInputStream.close();
        return byteArray;
    }

    /* JADX INFO: renamed from: a */
    private void m17478a(InputStream inputStream, OutputStream outputStream) throws Exception {
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
        byte[] bArr = new byte[1024];
        while (true) {
            int i10 = inputStream.read(bArr, 0, 1024);
            if (i10 != -1) {
                gZIPOutputStream.write(bArr, 0, i10);
            } else {
                gZIPOutputStream.flush();
                gZIPOutputStream.close();
                try {
                    outputStream.close();
                    inputStream.close();
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
        }
    }
}
