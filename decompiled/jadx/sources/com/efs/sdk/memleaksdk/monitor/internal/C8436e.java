package com.efs.sdk.memleaksdk.monitor.internal;

import android.os.StatFs;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.efs.sdk.memleaksdk.monitor.UMonitor;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.e */
/* JADX INFO: loaded from: classes3.dex */
public class C8436e {

    /* JADX INFO: renamed from: a */
    private static String f41118a;

    /* JADX INFO: renamed from: b */
    private static String f41119b;

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.e$a */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public abstract boolean mo44112a(String str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.efs.sdk.memleaksdk.monitor.internal.e$a] */
    /* JADX INFO: renamed from: a */
    public static void m44626a(File file, a aVar) throws Throwable {
        FileInputStream fileInputStream;
        ?? line;
        if (file.exists()) {
            ?? r10 = 0;
            bufferedReader = null;
            BufferedReader bufferedReader = null;
            r10 = 0;
            try {
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(fileInputStream, "UTF-8"));
                        do {
                            try {
                                line = bufferedReader2.readLine();
                                if (line == 0) {
                                    break;
                                } else {
                                    line = aVar.mo44112a(line);
                                }
                            } catch (Exception e10) {
                                e = e10;
                                bufferedReader = bufferedReader2;
                                C8438g.m44644b(UMonitor.TAG, "read file failed", e);
                                C8440i.m44652a(bufferedReader);
                                r10 = bufferedReader;
                            } catch (Throwable th2) {
                                th = th2;
                                r10 = bufferedReader2;
                                C8440i.m44652a(r10);
                                C8440i.m44652a(fileInputStream);
                                throw th;
                            }
                        } while (line != 0);
                        C8440i.m44652a(bufferedReader2);
                        r10 = line;
                    } catch (Exception e11) {
                        e = e11;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e12) {
                e = e12;
                fileInputStream = null;
            } catch (Throwable th4) {
                th = th4;
                fileInputStream = null;
            }
            C8440i.m44652a(fileInputStream);
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m44631b(File file) {
        BufferedReader bufferedReader;
        FileInputStream fileInputStream;
        String string = null;
        if (!file.exists()) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(file);
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream, "UTF-8"));
                try {
                    StringBuilder sb2 = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb2.append(line);
                    }
                    string = sb2.toString();
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        C8438g.m44644b(UMonitor.TAG, "read file failed", th);
                    } finally {
                        C8440i.m44652a(bufferedReader);
                        C8440i.m44652a(fileInputStream);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
            fileInputStream = null;
        }
        return string;
    }

    /* JADX INFO: renamed from: c */
    public static File m44633c(Date date) {
        String str = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss_SSS", Locale.CHINESE).format(date);
        return new File(m44632c(), f41118a + JNISearchConst.LAYER_ID_DIVIDER + str + ".hprof");
    }

    /* JADX INFO: renamed from: d */
    public static File m44634d() {
        File file = new File(m44623a(), "thread");
        file.mkdirs();
        return file;
    }

    /* JADX INFO: renamed from: e */
    public static File m44635e() {
        File file = new File(m44623a(), "fd");
        file.mkdirs();
        return file;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m44636f() {
        StatFs statFs = new StatFs(m44629b().getPath());
        return ((double) (statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong())) > 1258291.2d;
    }

    /* JADX INFO: renamed from: c */
    public static File m44632c() {
        File file = new File(m44623a(), "memory/hprof_script");
        file.mkdirs();
        return file;
    }

    /* JADX INFO: renamed from: b */
    public static File m44630b(Date date) {
        String str = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss_SSS", Locale.CHINESE).format(date);
        return new File(m44629b(), f41118a + JNISearchConst.LAYER_ID_DIVIDER + str + ".json");
    }

    /* JADX INFO: renamed from: b */
    public static File m44629b() {
        File file = new File(m44623a(), "memory/hprof_analysis");
        file.mkdirs();
        return file;
    }

    /* JADX INFO: renamed from: a */
    public static File m44623a() {
        return new File(f41119b);
    }

    /* JADX INFO: renamed from: a */
    public static File m44625a(Date date) {
        String str = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss_SSS", Locale.CHINESE).format(date);
        return new File(m44629b(), f41118a + JNISearchConst.LAYER_ID_DIVIDER + str + ".hprof");
    }

    /* JADX INFO: renamed from: a */
    public static File m44624a(File file) {
        return new File(file, "dump.txt");
    }

    /* JADX INFO: renamed from: a */
    public static void m44628a(String str) {
        if (str != null) {
            f41119b = str;
        }
        f41118a = UMUtils.getAppVersionName(UMonitor.getContext());
    }

    /* JADX INFO: renamed from: a */
    public static void m44627a(File file, String str) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, false);
                try {
                    fileOutputStream2.write(str.getBytes("UTF-8"));
                    C8440i.m44652a(fileOutputStream2);
                } catch (Exception e10) {
                    e = e10;
                    fileOutputStream = fileOutputStream2;
                    C8438g.m44644b(UMonitor.TAG, "write file failed", e);
                    C8440i.m44652a(fileOutputStream);
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    C8440i.m44652a(fileOutputStream);
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
