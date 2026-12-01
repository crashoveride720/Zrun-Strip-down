package com.baidu.navisdk.util.common;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.t */
/* JADX INFO: loaded from: classes3.dex */
public class C7290t {

    /* JADX INFO: renamed from: a */
    public static String f34838a = "";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.Closeable] */
    /* JADX INFO: renamed from: a */
    public static String m38282a(Context context) throws Throwable {
        FileReader fileReader;
        if (!f34838a.isEmpty()) {
            return f34838a;
        }
        C7269i0 c7269i0M38129a = C7269i0.m38129a(context);
        String strM38134a = c7269i0M38129a.m38134a("cpu_name", "");
        f34838a = strM38134a;
        if (!strM38134a.isEmpty()) {
            return f34838a;
        }
        ?? IsEmpty = 0;
        bufferedReader = null;
        BufferedReader bufferedReader = null;
        IsEmpty = 0;
        try {
            try {
                fileReader = new FileReader("/proc/cpuinfo");
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(fileReader);
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            if (line.contains("Hardware")) {
                                f34838a = line.split(SystemInfoUtil.COLON)[1].trim();
                            }
                        } catch (Exception unused) {
                            bufferedReader = bufferedReader2;
                            f34838a = "INVALID";
                            m38284a(fileReader);
                            m38284a(bufferedReader);
                        } catch (Throwable th2) {
                            th = th2;
                            IsEmpty = bufferedReader2;
                            m38284a(fileReader);
                            m38284a((Closeable) IsEmpty);
                            throw th;
                        }
                    }
                    m38284a(fileReader);
                    m38284a(bufferedReader2);
                } catch (Exception unused2) {
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception unused3) {
            fileReader = null;
        } catch (Throwable th4) {
            th = th4;
            fileReader = null;
        }
        IsEmpty = TextUtils.isEmpty(f34838a);
        if (IsEmpty == 0) {
            String strReplace = f34838a.replace(SystemInfoUtil.COMMA, " ");
            f34838a = strReplace;
            c7269i0M38129a.m38143b("cpu_name", strReplace);
        }
        return f34838a;
    }

    /* JADX INFO: renamed from: b */
    public static String m38286b(Context context) {
        C7269i0 c7269i0M38129a = C7269i0.m38129a(context);
        int iM38131a = c7269i0M38129a.m38131a("cpu_max_freq", 0);
        if (iM38131a > 0) {
            return String.valueOf(iM38131a);
        }
        int iM38285b = m38285b();
        for (int i10 = 0; i10 < iM38285b; i10++) {
            String strM38283a = m38283a("/sys/devices/system/cpu/cpu" + i10 + "/cpufreq/cpuinfo_max_freq");
            if (!TextUtils.isEmpty(strM38283a) && TextUtils.isDigitsOnly(strM38283a)) {
                iM38131a = Math.max(iM38131a, Integer.parseInt(strM38283a));
            }
        }
        c7269i0M38129a.m38141b("cpu_max_freq", iM38131a);
        return String.valueOf(iM38131a);
    }

    /* JADX INFO: renamed from: c */
    public static String m38287c() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m38290f());
        sb2.append(SystemInfoUtil.COMMA);
        sb2.append(m38291g());
        sb2.append(SystemInfoUtil.COMMA);
        if (!TextUtils.isEmpty(f34838a)) {
            sb2.append(f34838a);
            sb2.append(SystemInfoUtil.COMMA);
        }
        sb2.append(m38289e());
        sb2.append(SystemInfoUtil.COMMA);
        sb2.append(m38281a());
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    public static String m38288d() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getDeclaredMethod("get", String.class).invoke(cls, "ro.build.version.emui");
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m38289e() {
        return Build.HARDWARE;
    }

    /* JADX INFO: renamed from: f */
    public static String m38290f() {
        return Build.MANUFACTURER;
    }

    /* JADX INFO: renamed from: g */
    public static String m38291g() {
        return Build.MODEL;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m38292h() {
        return "HUAWEI".equals(Build.MANUFACTURER);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m38293i() {
        if (Build.VERSION.SDK_INT != 29) {
            return false;
        }
        String str = Build.MANUFACTURER;
        return TextUtils.equals(str, "Xiaomi") || TextUtils.equals(str, "meizu");
    }

    /* JADX INFO: renamed from: j */
    public static boolean m38294j() {
        return "vivo".equals(Build.MANUFACTURER);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m38295k() {
        return "xiaomi".equalsIgnoreCase(Build.MANUFACTURER);
    }

    /* JADX INFO: renamed from: b */
    public static int m38285b() {
        return Runtime.getRuntime().availableProcessors();
    }

    /* JADX INFO: renamed from: a */
    public static String m38283a(String str) {
        StringBuilder sb2 = new StringBuilder();
        try {
            InputStream inputStream = new ProcessBuilder("/system/bin/cat", str).start().getInputStream();
            byte[] bArr = new byte[24];
            while (inputStream.read(bArr) != -1) {
                sb2.append(new String(bArr));
            }
            inputStream.close();
        } catch (IOException e10) {
            e10.printStackTrace();
            sb2 = new StringBuilder(SystemInfoUtil.f16166NA);
        }
        return sb2.toString().trim();
    }

    /* JADX INFO: renamed from: a */
    public static String m38281a() {
        return Build.BOARD;
    }

    /* JADX INFO: renamed from: a */
    public static void m38284a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }
}
