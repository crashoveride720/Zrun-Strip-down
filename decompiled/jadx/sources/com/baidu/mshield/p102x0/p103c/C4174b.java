package com.baidu.mshield.p102x0.p103c;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p088b.p093e.C4141c;
import java.io.File;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.mshield.x0.c.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4174b {
    /* JADX INFO: renamed from: a */
    public static String[] m18242a(Context context, String str) {
        String[] strArr = {"", "", ""};
        try {
            String parent = context.getExternalFilesDir(null).getParentFile().getParent();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(parent);
            String str2 = File.separator;
            sb2.append(str2);
            sb2.append(str);
            File file = new File(sb2.toString());
            if (file.exists()) {
                strArr[0] = file.getAbsolutePath();
            }
            File file2 = new File(parent + str2 + str + str2 + "files");
            if (file2.exists()) {
                strArr[1] = file2.getAbsolutePath();
            }
            File file3 = new File(parent + str2 + str + str2 + "cache");
            if (file3.exists()) {
                strArr[2] = file3.getAbsolutePath();
            }
            return strArr;
        } catch (Throwable th2) {
            C4134a.m17966a(th2);
            return strArr;
        }
    }

    /* JADX INFO: renamed from: b */
    public static PackageInfo m18243b(Context context, String str) {
        try {
            return C4141c.m17999a(context, str, 0);
        } catch (Throwable th2) {
            C4134a.m17966a(th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m18244c(Context context, String str) {
        try {
            String parent = context.getExternalFilesDir(null).getParentFile().getParent();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(parent);
            sb2.append(File.separator);
            sb2.append(str);
            return new File(sb2.toString()).exists();
        } catch (Throwable th2) {
            C4134a.m17966a(th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m18241a(Context context, String str, List<String> list) {
        try {
            if (m18244c(context, str)) {
                return 0;
            }
            if (list != null && list.size() != 0) {
                boolean z10 = false;
                for (int i10 = 0; i10 < list.size(); i10++) {
                    String str2 = list.get(i10);
                    if (!TextUtils.isEmpty(str2)) {
                        File file = new File(str2);
                        if (file.exists()) {
                            PackageInfo packageInfoM18243b = m18243b(context, str);
                            if (packageInfoM18243b != null && packageInfoM18243b.firstInstallTime >= file.lastModified()) {
                                return 0;
                            }
                            z10 = true;
                        } else {
                            continue;
                        }
                    }
                }
                if (!z10) {
                    return 2;
                }
            }
            return 1;
        } catch (Throwable th2) {
            C4134a.m17966a(th2);
        }
        return 1;
    }
}
