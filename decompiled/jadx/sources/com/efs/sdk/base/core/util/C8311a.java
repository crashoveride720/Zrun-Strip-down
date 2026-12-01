package com.efs.sdk.base.core.util;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: com.efs.sdk.base.core.util.a */
/* JADX INFO: loaded from: classes3.dex */
public class C8311a {

    /* JADX INFO: renamed from: a */
    private static String f40233a = "efs";

    /* JADX INFO: renamed from: b */
    private static File f40234b;

    /* JADX INFO: renamed from: a */
    public static File m44040a(Context context) {
        File dir = context.getDir(f40233a, 0);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return dir;
    }

    /* JADX INFO: renamed from: b */
    public static File m44043b(Context context, String str) {
        return new File(m44051j(context, str), "efs_config");
    }

    /* JADX INFO: renamed from: c */
    public static File m44044c(Context context, String str) {
        return new File(m44051j(context, str), "efs_flow");
    }

    /* JADX INFO: renamed from: d */
    public static File m44045d(Context context, String str) {
        File file = new File(m44051j(context, str), "ready");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: renamed from: e */
    public static File m44046e(Context context, String str) {
        File file = new File(m44051j(context, str), "ready_codelog");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: renamed from: f */
    public static File m44047f(Context context, String str) {
        File file = new File(m44045d(context, str), String.valueOf(ProcessUtil.myPid()));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: renamed from: g */
    public static File m44048g(Context context, String str) {
        File file = new File(m44046e(context, str), String.valueOf(ProcessUtil.myPid()));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: renamed from: h */
    public static File m44049h(Context context, String str) {
        File file = new File(m44051j(context, str), "upload");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: renamed from: i */
    public static File m44050i(Context context, String str) {
        File file = new File(m44051j(context, str), "upload_codelog");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: renamed from: j */
    private static File m44051j(Context context, String str) {
        if (f40234b == null) {
            synchronized (C8311a.class) {
                try {
                    if (f40234b == null) {
                        f40234b = m44040a(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        File file = new File(f40234b, str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: renamed from: a */
    public static void m44042a(String str) {
        f40233a = str;
    }

    /* JADX INFO: renamed from: a */
    public static File m44041a(Context context, String str) {
        return new File(m44051j(context, str), "efs_cst");
    }
}
