package com.baidu.mshield.p088b.p089a;

import android.os.Build;
import android.os.Process;
import com.baidu.mshield.p088b.p091c.C4134a;

/* JADX INFO: renamed from: com.baidu.mshield.b.a.e */
/* JADX INFO: loaded from: classes2.dex */
public class C4130e {
    /* JADX INFO: renamed from: a */
    public static String m17948a() {
        try {
            String[] strArr = Build.SUPPORTED_ABIS;
            StringBuilder sb2 = new StringBuilder();
            for (String str : strArr) {
                sb2.append(str);
                sb2.append(',');
            }
            String string = sb2.toString();
            return string.substring(0, string.length() - 1);
        } catch (Throwable th2) {
            C4134a.m17966a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m17949b() {
        try {
            return Runtime.getRuntime().availableProcessors();
        } catch (Throwable th2) {
            C4134a.m17966a(th2);
            return 0;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m17950c() {
        return Process.is64Bit();
    }
}
