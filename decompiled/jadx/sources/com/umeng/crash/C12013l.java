package com.umeng.crash;

import android.content.Context;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.p055ar.baidumap.bean.NavigationLuaField;
import com.baidu.p055ar.constants.HttpConstants;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: renamed from: com.umeng.crash.l */
/* JADX INFO: loaded from: classes5.dex */
final class C12013l {
    /* JADX INFO: renamed from: a */
    private static boolean m65983a(String str, File file, boolean z10) throws Exception {
        int i10;
        int i11;
        FileInputStream fileInputStream;
        long jCurrentTimeMillis = System.currentTimeMillis();
        UCrash.m65937a().mo65953b("UCrash.Upload", "upload to " + str + "\n" + file.getName() + ", file size: " + file.length());
        if (file.length() < 256) {
            UCrash.m65937a().mo65955d("UCrash.Upload", "file length < 256B, ignored");
            file.delete();
            return false;
        }
        if (file.length() > 819200) {
            UCrash.m65937a().mo65955d("UCrash.Upload", "file length > 800K, ignored");
            file.delete();
            return false;
        }
        String str2 = C12004c.m65944a().f68576b;
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        try {
            httpURLConnection.setDoInput(false);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setUseCaches(false);
            if (z10) {
                i10 = 1000;
                i11 = 3000;
            } else {
                i10 = 10000;
                i11 = 30000;
            }
            int i12 = i11;
            httpURLConnection.setConnectTimeout(i10);
            httpURLConnection.setReadTimeout(i12);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Connection", NavigationLuaField.NAVI_LUA_NPC_CLOSE);
            httpURLConnection.setRequestProperty("ak", str2);
            httpURLConnection.setRequestProperty("ts", String.valueOf(jCurrentTimeMillis));
            httpURLConnection.setRequestProperty(HttpConstants.SIGN, UMUtils.MD5(str2 + "7EC2papS9acZxgIb" + jCurrentTimeMillis));
            httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data;boundary=".concat("----WebKitFormBoundaryP0Rfzlf32iRoMhmb"));
            DataOutputStream dataOutputStream = null;
            try {
                DataOutputStream dataOutputStream2 = new DataOutputStream(httpURLConnection.getOutputStream());
                try {
                    dataOutputStream2.writeBytes("------WebKitFormBoundaryP0Rfzlf32iRoMhmb\r\n");
                    dataOutputStream2.writeBytes("Content-Disposition: form-data; name=\"file\";filename=\"" + file.getName() + "\"\r\n");
                    dataOutputStream2.writeBytes("\r\n");
                    fileInputStream = new FileInputStream(file);
                    try {
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int i13 = fileInputStream.read(bArr);
                            if (i13 <= 0) {
                                break;
                            }
                            dataOutputStream2.write(bArr, 0, i13);
                        }
                        dataOutputStream2.writeBytes("\r\n");
                        dataOutputStream2.writeBytes(HttpClient.ENDFLAG + "----WebKitFormBoundaryP0Rfzlf32iRoMhmb" + HttpClient.ENDFLAG + "\r\n");
                        dataOutputStream2.flush();
                        C12012k.m65968a((Closeable) dataOutputStream2);
                        C12012k.m65968a(fileInputStream);
                        int responseCode = httpURLConnection.getResponseCode();
                        UCrash.m65937a().mo65953b("UCrash.Upload", "resp code: ".concat(String.valueOf(responseCode)));
                        boolean z11 = responseCode == 200;
                        try {
                            httpURLConnection.disconnect();
                        } catch (Throwable th2) {
                            UCrash.m65937a().mo65952a("UCrash.Upload", "disconnect failed", th2);
                        }
                        UCrash.m65937a().mo65951a("UCrash.Upload", "upload cost: " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                        return z11;
                    } catch (Throwable th3) {
                        th = th3;
                        dataOutputStream = dataOutputStream2;
                        C12012k.m65968a((Closeable) dataOutputStream);
                        C12012k.m65968a(fileInputStream);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    fileInputStream = null;
                }
            } catch (Throwable th5) {
                th = th5;
                fileInputStream = null;
            }
        } catch (Throwable th6) {
            try {
                httpURLConnection.disconnect();
            } catch (Throwable th7) {
                UCrash.m65937a().mo65952a("UCrash.Upload", "disconnect failed", th7);
            }
            UCrash.m65937a().mo65951a("UCrash.Upload", "upload cost: " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
            throw th6;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m65982a(Context context, String str, File file, boolean z10) {
        try {
            if (!C12011j.m65964a(context, file)) {
                UCrash.m65937a().mo65953b("UCrash.Upload", "not send. limit skipped!");
                return;
            }
            if (z10 && !UMFrUtils.isOnline(context)) {
                UCrash.m65937a().mo65953b("UCrash.Upload", "not send. no network!");
                return;
            }
            UCrash.m65937a().mo65951a("UCrash.Upload", "send file: " + file.getName());
            if (m65983a(str, file, z10)) {
                C12011j.m65965b(context, file);
                file.delete();
            }
        } catch (Throwable th2) {
            UCrash.m65937a().mo65952a("UCrash.Upload", "upload failed", th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m65981a(Context context, String str) {
        for (File file : C12012k.m65975b()) {
            m65982a(context, str, file, false);
        }
    }

    /* JADX INFO: renamed from: a */
    public static File m65980a(File file) {
        FileInputStream fileInputStream;
        Throwable th2;
        GZIPOutputStream gZIPOutputStream;
        C12012k.m65971a(file.getPath());
        File file2 = new File(file.getParent(), file.getName() + ".gz");
        try {
            fileInputStream = new FileInputStream(file);
            try {
                gZIPOutputStream = new GZIPOutputStream(new FileOutputStream(file2, false));
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i10 = fileInputStream.read(bArr);
                        if (i10 <= 0) {
                            break;
                        }
                        gZIPOutputStream.write(bArr, 0, i10);
                    }
                    gZIPOutputStream.finish();
                    UCrash.m65937a().mo65953b("UCrash.Upload", "zip success, file: " + file2.getName());
                } catch (Throwable th3) {
                    th2 = th3;
                    try {
                        UCrash.m65937a().mo65952a("UCrash.Upload", "zip failed, file: " + file2.getName(), th2);
                    } finally {
                        C12012k.m65968a((Closeable) gZIPOutputStream);
                        C12012k.m65968a(fileInputStream);
                    }
                }
            } catch (Throwable th4) {
                th2 = th4;
                gZIPOutputStream = null;
            }
        } catch (Throwable th5) {
            fileInputStream = null;
            th2 = th5;
            gZIPOutputStream = null;
        }
        return file2;
    }
}
