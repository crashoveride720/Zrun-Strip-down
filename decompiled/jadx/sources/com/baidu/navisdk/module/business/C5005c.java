package com.baidu.navisdk.module.business;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.baidu.navisdk.util.common.C7276m;
import com.baidu.navisdk.util.common.C7285q0;
import com.baidu.navisdk.util.common.C7302z;
import com.baidu.navisdk.util.common.LogUtil;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: renamed from: com.baidu.navisdk.module.business.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5005c {

    /* JADX INFO: renamed from: a */
    private static final String f23901a = "c";

    /* JADX INFO: renamed from: a */
    public static String m22898a(String str, String str2) {
        int iLastIndexOf;
        String str3 = f23901a;
        LogUtil.m37974e(str3, "getCacheFilePath() url=" + str);
        if (m22900a() && !TextUtils.isEmpty(str)) {
            String strM22902b = m22902b();
            if (!TextUtils.isEmpty(strM22902b) && (iLastIndexOf = str.lastIndexOf(46)) >= 0 && iLastIndexOf < str.length() - 1) {
                try {
                    String strSubstring = str.substring(iLastIndexOf, str.length());
                    if (TextUtils.isEmpty(strSubstring)) {
                        return null;
                    }
                    String strM38345b = C7302z.m38345b(str);
                    if (TextUtils.isEmpty(strM38345b)) {
                        return null;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(strM22902b);
                    sb2.append(File.separator);
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "";
                    }
                    sb2.append(str2);
                    sb2.append(strM38345b);
                    sb2.append(strSubstring);
                    String string = sb2.toString();
                    LogUtil.m37974e(str3, "getCacheFilePath() fp=".concat(string));
                    if (new File(string).exists()) {
                        LogUtil.m37974e(str3, "getCacheFilePath() got it.");
                        return string;
                    }
                } catch (Exception e10) {
                    if (LogUtil.LOGGABLE) {
                        e10.printStackTrace();
                    }
                    LogUtil.m37974e(f23901a, "getCacheFilePath() Exception = " + e10.toString());
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static Bitmap m22901b(String str, String str2) {
        int iLastIndexOf;
        String str3 = f23901a;
        LogUtil.m37974e(str3, "loadBitmapCache() url=" + str);
        if (!m22900a() && TextUtils.isEmpty(str)) {
            return null;
        }
        String strM22902b = m22902b();
        if (!TextUtils.isEmpty(strM22902b) && (iLastIndexOf = str.lastIndexOf(46)) >= 0 && iLastIndexOf < str.length() - 1) {
            try {
                String strSubstring = str.substring(iLastIndexOf, str.length());
                if (TextUtils.isEmpty(strSubstring)) {
                    return null;
                }
                String strM38345b = C7302z.m38345b(str);
                if (TextUtils.isEmpty(strM38345b)) {
                    return null;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(strM22902b);
                sb2.append(File.separator);
                if (TextUtils.isEmpty(str2)) {
                    str2 = "";
                }
                sb2.append(str2);
                sb2.append(strM38345b);
                sb2.append(strSubstring);
                String string = sb2.toString();
                LogUtil.m37974e(str3, "loadBitmapCache() fp=".concat(string));
                if (new File(string).exists()) {
                    LogUtil.m37974e(str3, "loadBitmapCache() got it.");
                    return C7276m.m38171a(string);
                }
            } catch (Exception e10) {
                if (LogUtil.LOGGABLE) {
                    e10.printStackTrace();
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static String m22902b() {
        String strM38250f = C7285q0.m38240j().m38250f();
        if (TextUtils.isEmpty(strM38250f)) {
            return null;
        }
        return strM38250f + File.separator + "navi_activity";
    }

    /* JADX INFO: renamed from: a */
    public static boolean m22900a() {
        String strM38250f = C7285q0.m38240j().m38250f();
        if (TextUtils.isEmpty(strM38250f)) {
            return false;
        }
        try {
            File file = new File(strM38250f + File.separator + "navi_activity");
            if (file.exists()) {
                return true;
            }
            return file.mkdirs();
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                e10.printStackTrace();
            }
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.FileOutputStream] */
    /* JADX INFO: renamed from: a */
    public static String m22899a(String str, String str2, byte[] bArr) throws Throwable {
        int iLastIndexOf;
        FileOutputStream fileOutputStream;
        String str3 = f23901a;
        LogUtil.m37974e(str3, "cacheFile() url=" + str);
        ?? r10 = 0;
        if (!m22900a() && TextUtils.isEmpty(str)) {
            return null;
        }
        String strM22902b = m22902b();
        if (!TextUtils.isEmpty(strM22902b) && (iLastIndexOf = str.lastIndexOf(46)) >= 0) {
            try {
                if (iLastIndexOf < str.length() - 1) {
                    try {
                        String strSubstring = str.substring(iLastIndexOf, str.length());
                        if (TextUtils.isEmpty(strSubstring)) {
                            return null;
                        }
                        String strM38345b = C7302z.m38345b(str);
                        if (TextUtils.isEmpty(strM38345b)) {
                            return null;
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(strM22902b);
                        sb2.append(File.separator);
                        if (TextUtils.isEmpty(str2)) {
                            str2 = "";
                        }
                        sb2.append(str2);
                        sb2.append(strM38345b);
                        sb2.append(strSubstring);
                        String string = sb2.toString();
                        LogUtil.m37974e(str3, "cacheFile() fp=".concat(string));
                        fileOutputStream = new FileOutputStream(string);
                        try {
                            fileOutputStream.write(bArr);
                            fileOutputStream.flush();
                            try {
                                fileOutputStream.close();
                            } catch (Exception unused) {
                            }
                            return string;
                        } catch (Exception e10) {
                            e = e10;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        fileOutputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        if (r10 != 0) {
                            try {
                                r10.close();
                            } catch (Exception unused2) {
                            }
                        }
                        throw th;
                    }
                    if (LogUtil.LOGGABLE) {
                        e.printStackTrace();
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception unused3) {
                        }
                    }
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
                r10 = str2;
            }
        }
        return null;
    }
}
