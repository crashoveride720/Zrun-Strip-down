package com.p259uc.crashsdk.p260a;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.baidu.p057b.p058a.C3531m;
import com.baidu.tts.client.SpeechSynthesizer;
import com.iflytek.sparkchain.utils.DataUtil;
import com.p259uc.crashsdk.C11739b;
import com.p259uc.crashsdk.C11744g;
import com.p259uc.crashsdk.JNIBridge;
import com.zijun.baidu.location.BaiduLocationProvider;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.security.MessageDigest;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.uc.crashsdk.a.g */
/* JADX INFO: loaded from: classes3.dex */
public class C11736g {

    /* JADX INFO: renamed from: a */
    static final /* synthetic */ boolean f66504a = true;

    /* JADX INFO: renamed from: b */
    private static Context f66505b = null;

    /* JADX INFO: renamed from: c */
    private static String f66506c = null;

    /* JADX INFO: renamed from: d */
    private static String f66507d = null;

    /* JADX INFO: renamed from: e */
    private static String f66508e = null;

    /* JADX INFO: renamed from: f */
    private static String f66509f = null;

    /* JADX INFO: renamed from: g */
    private static String f66510g = null;

    /* JADX INFO: renamed from: h */
    private static boolean f66511h = false;

    /* JADX INFO: renamed from: i */
    private static final Object f66512i = new Object();

    /* JADX INFO: renamed from: j */
    private static final char[] f66513j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: a */
    private static String m64012a(String[] strArr) {
        BufferedReader bufferedReader;
        InputStreamReader inputStreamReader;
        String strTrim = null;
        try {
            inputStreamReader = new InputStreamReader(Runtime.getRuntime().exec(strArr).getInputStream());
            try {
                bufferedReader = new BufferedReader(inputStreamReader, 512);
                try {
                    StringBuilder sb2 = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb2.append(line);
                    }
                    strTrim = sb2.toString().trim();
                    m64016a(bufferedReader);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        m64019a(th, false);
                        m64016a(bufferedReader);
                    } catch (Throwable th3) {
                        m64016a(bufferedReader);
                        m64016a(inputStreamReader);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = null;
            }
        } catch (Throwable th5) {
            th = th5;
            bufferedReader = null;
            inputStreamReader = null;
        }
        m64016a(inputStreamReader);
        return strTrim;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m64028b(String str) {
        return !m64023a(str);
    }

    /* JADX INFO: renamed from: c */
    public static String m64031c(File file) {
        if (!file.exists()) {
            return "";
        }
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                byte[] bArr = new byte[256];
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    int i10 = fileInputStream2.read(bArr);
                    if (i10 <= 0) {
                        String string = sb2.toString();
                        m64016a(fileInputStream2);
                        return string;
                    }
                    sb2.append(new String(bArr, 0, i10));
                }
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = fileInputStream2;
                try {
                    m64019a(th, false);
                    return "";
                } finally {
                    m64016a(fileInputStream);
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m64034d(String str) {
        try {
            byte[] bytes = str.getBytes(DataUtil.UTF8);
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
            for (byte b10 : bArrDigest) {
                char[] cArr = f66513j;
                char c10 = cArr[(b10 & 240) >> 4];
                char c11 = cArr[b10 & 15];
                sb2.append(c10);
                sb2.append(c11);
            }
            return sb2.toString();
        } catch (Exception e10) {
            C11730a.m63967a("crashsdk", "getMD5: ", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m64036e(File file) {
        FileInputStream fileInputStream;
        if (!file.exists()) {
            return null;
        }
        try {
            byte[] bArr = new byte[(int) file.length()];
            fileInputStream = new FileInputStream(file);
            try {
                fileInputStream.read(bArr);
                m64016a(fileInputStream);
                return bArr;
            } catch (Throwable th2) {
                th = th2;
                try {
                    m64019a(th, false);
                    return null;
                } finally {
                    m64016a(fileInputStream);
                }
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m64037f() {
        String str = Build.TAGS;
        return str != null && str.contains("test-keys");
    }

    /* JADX INFO: renamed from: g */
    public static boolean m64038g() {
        int iIndexOf;
        String strM64040i = m64040i();
        if (!m64023a(strM64040i) && (iIndexOf = strM64040i.indexOf(" root ")) > 0) {
            String strSubstring = strM64040i.substring(0, iIndexOf);
            if (strSubstring.contains("x") || strSubstring.contains("s")) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public static String m64039h() {
        m64043l();
        return m64023a(f66509f) ? "" : f66509f;
    }

    /* JADX INFO: renamed from: i */
    public static String m64040i() {
        m64043l();
        return m64023a(f66510g) ? "" : f66510g;
    }

    /* JADX INFO: renamed from: j */
    public static void m64041j() {
        C11735f.m64005a(0, new RunnableC11734e(800), BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS);
    }

    /* JADX INFO: renamed from: k */
    public static void m64042k() {
        if (C11739b.f66572d && f66511h) {
            JNIBridge.set(123, f66509f);
            JNIBridge.set(124, f66510g);
        }
    }

    /* JADX INFO: renamed from: l */
    private static void m64043l() {
        String strTrim;
        int iIndexOf;
        int iIndexOf2;
        if (f66511h) {
            return;
        }
        synchronized (f66512i) {
            try {
                if (f66511h) {
                    return;
                }
                String strM64012a = m64012a(new String[]{"sh", "-c", "type su"});
                if (!m64023a(strM64012a) && (iIndexOf = (strTrim = strM64012a.trim()).indexOf(32)) > 0 && strTrim.contains("/su") && (iIndexOf2 = strTrim.indexOf(47, iIndexOf + 1)) > 0) {
                    String strSubstring = strTrim.substring(iIndexOf2);
                    f66509f = strSubstring;
                    String strM64012a2 = m64012a(new String[]{"ls", "-l", strSubstring});
                    if (!m64023a(strM64012a2)) {
                        f66510g = strM64012a2.trim();
                    }
                }
                f66511h = true;
                m64042k();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m64026b(File file) {
        m64021a(file, "");
    }

    /* JADX INFO: renamed from: b */
    public static void m64027b(Throwable th2) {
        m64019a(th2, true);
    }

    /* JADX INFO: renamed from: b */
    public static String m64025b() {
        return f66506c;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m64035e() {
        if (m64038g()) {
            return true;
        }
        return m64037f();
    }

    /* JADX INFO: renamed from: c */
    public static long m64029c(String str) {
        if (!m64023a(str)) {
            try {
                long j10 = Long.parseLong(str.trim());
                if (j10 < 0) {
                    return 0L;
                }
                return j10;
            } catch (NumberFormatException unused) {
            }
        }
        return 0L;
    }

    /* JADX INFO: renamed from: c */
    public static String m64030c() {
        return f66507d;
    }

    /* JADX INFO: renamed from: d */
    public static String m64032d() {
        String str = f66508e;
        return str != null ? str : "";
    }

    /* JADX INFO: renamed from: d */
    public static String m64033d(File file) {
        return m64010a(file, 64, true);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m64020a(File file) {
        String[] list;
        if (file.isDirectory() && (list = file.list()) != null) {
            for (String str : list) {
                if (!m64020a(new File(file, str))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    /* JADX INFO: renamed from: a */
    public static String m64010a(File file, int i10, boolean z10) {
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[i10];
                int i11 = fileInputStream.read(bArr);
                if (i11 > 0) {
                    String str = new String(bArr, 0, i11);
                    m64016a(fileInputStream);
                    return str;
                }
            } catch (Throwable th2) {
                th = th2;
                if (z10) {
                    try {
                        m64019a(th, false);
                    } finally {
                        m64016a(fileInputStream);
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList<String> m64013a(File file, int i10) {
        BufferedReader bufferedReader;
        ArrayList<String> arrayList = new ArrayList<>();
        FileReader fileReader = null;
        try {
            FileReader fileReader2 = new FileReader(file);
            try {
                bufferedReader = new BufferedReader(fileReader2, 512);
                int i11 = 0;
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        arrayList.add(line);
                        i11++;
                        if (i10 > 0 && i11 >= i10) {
                            break;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileReader = fileReader2;
                        try {
                            m64019a(th, false);
                            m64016a(fileReader);
                        } catch (Throwable th3) {
                            m64016a(fileReader);
                            m64016a(bufferedReader);
                            throw th3;
                        }
                    }
                }
                m64016a(fileReader2);
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = null;
            }
        } catch (Throwable th5) {
            th = th5;
            bufferedReader = null;
        }
        m64016a(bufferedReader);
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m64022a(File file, byte[] bArr) {
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                fileOutputStream2.write(bArr);
                fileOutputStream2.flush();
                m64016a(fileOutputStream2);
                return true;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
                try {
                    m64019a(th, false);
                    return false;
                } finally {
                    m64016a(fileOutputStream);
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m64021a(File file, String str) {
        FileWriter fileWriter = null;
        try {
            FileWriter fileWriter2 = new FileWriter(file);
            try {
                fileWriter2.write(str, 0, str.length());
                m64016a(fileWriter2);
                return true;
            } catch (Throwable th2) {
                th = th2;
                fileWriter = fileWriter2;
                try {
                    m64019a(th, false);
                    return false;
                } finally {
                    m64016a(fileWriter);
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m64016a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th2) {
                m64019a(th2, true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029 A[PHI: r2
      0x0029: PHI (r2v2 java.lang.String) = (r2v1 java.lang.String), (r2v3 java.lang.String) binds: [B:7:0x0017, B:9:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    public static String m64011a(String str, String str2, boolean z10) throws Throwable {
        String str3 = null;
        if (new File(str).exists()) {
            String strM63972a = C11731b.m63972a(str);
            if (!m64023a(strM63972a)) {
                if (z10) {
                    strM63972a = strM63972a.trim();
                    if (strM63972a.toLowerCase().startsWith(SpeechSynthesizer.REQUEST_PROTOCOL_HTTP)) {
                        str3 = strM63972a;
                    }
                } else {
                    str3 = strM63972a;
                }
            }
        }
        return str3 == null ? str2 : str3;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m64023a(String str) {
        return str == null || str.trim().length() == 0;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m64024a(StringBuffer stringBuffer) {
        return stringBuffer == null || stringBuffer.length() == 0;
    }

    /* JADX INFO: renamed from: a */
    public static void m64018a(Throwable th2) {
        m64019a(th2, false);
    }

    /* JADX INFO: renamed from: a */
    private static void m64019a(Throwable th2, boolean z10) {
        if (!z10) {
            try {
                if (!C11744g.m64369P()) {
                    return;
                }
            } catch (Throwable unused) {
                return;
            }
        }
        th2.printStackTrace();
    }

    /* JADX INFO: renamed from: a */
    public static void m64015a(Context context) {
        if (f66505b != null) {
            C11730a.m63968b("mContext is existed");
        }
        f66505b = context;
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        f66506c = applicationInfo.dataDir;
        f66507d = applicationInfo.sourceDir;
        try {
            Field declaredField = ApplicationInfo.class.getDeclaredField("primaryCpuAbi");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(applicationInfo);
            if (obj == null || !(obj instanceof String)) {
                return;
            }
            f66508e = (String) obj;
        } catch (Throwable th2) {
            m64019a(th2, false);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Context m64009a() {
        return f66505b;
    }

    /* JADX INFO: renamed from: a */
    public static void m64014a(int i10) {
        if (i10 != 800) {
            if (f66504a) {
                return;
            }
            C3531m.m15300a();
            return;
        }
        m64043l();
    }

    /* JADX INFO: renamed from: a */
    public static void m64017a(File file, File file2) throws Throwable {
        FileOutputStream fileOutputStream;
        byte[] bArr = new byte[524288];
        File parentFile = file2.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        if (file2.isDirectory()) {
            file2 = new File(file2, file.getName());
        }
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                while (true) {
                    try {
                        int i10 = fileInputStream2.read(bArr);
                        if (i10 == -1) {
                            m64016a(fileInputStream2);
                            m64016a(fileOutputStream);
                            return;
                        }
                        fileOutputStream.write(bArr, 0, i10);
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = fileInputStream2;
                        m64016a(fileInputStream);
                        m64016a(fileOutputStream);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }
}
