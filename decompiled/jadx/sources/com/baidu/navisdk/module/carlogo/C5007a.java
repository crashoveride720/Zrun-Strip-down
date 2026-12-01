package com.baidu.navisdk.module.carlogo;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.baidu.navisdk.util.common.C7276m;
import com.baidu.navisdk.util.common.C7285q0;
import com.baidu.navisdk.util.common.C7294v;
import com.baidu.navisdk.util.common.C7302z;
import com.baidu.navisdk.util.common.LogUtil;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5007a {
    /* JADX WARN: Code duplicated, block: B:45:0x00a9 A[Catch: all -> 0x009f, TRY_LEAVE, TryCatch #6 {all -> 0x009f, blocks: (B:35:0x0095, B:43:0x00a5, B:45:0x00a9), top: B:60:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static String m22918a(String str, String str2, byte[] bArr) throws Throwable {
        int iLastIndexOf;
        FileOutputStream fileOutputStream;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("CarLogoFileCache", "cacheFile() url=" + str);
        }
        FileOutputStream fileOutputStream2 = null;
        if (!m22919a() && TextUtils.isEmpty(str)) {
            return null;
        }
        String strM22920b = m22920b();
        if (TextUtils.isEmpty(strM22920b) || (iLastIndexOf = str.lastIndexOf(46)) < 0 || iLastIndexOf >= str.length() - 1) {
            return null;
        }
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
            sb2.append(strM22920b);
            sb2.append(File.separator);
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
            sb2.append(str2);
            sb2.append(strM38345b);
            sb2.append(strSubstring);
            String string = sb2.toString();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("CarLogoFileCache", "cacheFile() fp=".concat(string));
            }
            fileOutputStream = new FileOutputStream(string);
            try {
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
                    if (LogUtil.LOGGABLE) {
                        e.printStackTrace();
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception unused2) {
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (Exception unused3) {
                    }
                }
                throw th;
            }
        } catch (Exception e11) {
            e = e11;
            fileOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
            throw th;
        }
        if (LogUtil.LOGGABLE) {
            e.printStackTrace();
        }
        if (fileOutputStream != null) {
            fileOutputStream.close();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static String m22921b(String str, String str2) {
        int iLastIndexOf;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("CarLogoFileCache", "createUnzipDirPath() filePath=" + str);
        }
        if (m22919a() && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(m22920b()) && (iLastIndexOf = str.lastIndexOf(46)) >= 0 && iLastIndexOf < str.length() - 1) {
            try {
                String strSubstring = str.substring(0, iLastIndexOf);
                if (TextUtils.isEmpty(strSubstring)) {
                    return null;
                }
                String str3 = strSubstring + str2;
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("CarLogoFileCache", "createUnzipDirPath: ".concat(str3));
                }
                C7294v.m38312a(str3);
                File file = new File(str3);
                if (!file.exists()) {
                    file.mkdir();
                }
                return str3;
            } catch (Exception e10) {
                if (LogUtil.LOGGABLE) {
                    e10.printStackTrace();
                }
                LogUtil.m37974e("CarLogoFileCache", "createUnzipDirPath() Exception = " + e10.toString());
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static String m22922c(String str, String str2) {
        int iLastIndexOf;
        LogUtil.m37974e("CarLogoFileCache", "getCacheFilePath() url=" + str);
        if (m22919a() && !TextUtils.isEmpty(str)) {
            String strM22920b = m22920b();
            if (!TextUtils.isEmpty(strM22920b) && (iLastIndexOf = str.lastIndexOf(46)) >= 0 && iLastIndexOf < str.length() - 1) {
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
                    sb2.append(strM22920b);
                    sb2.append(File.separator);
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "";
                    }
                    sb2.append(str2);
                    sb2.append(strM38345b);
                    sb2.append(strSubstring);
                    String string = sb2.toString();
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("CarLogoFileCache", "getCacheFilePath() fp=".concat(string));
                    }
                    if (new File(string).exists()) {
                        if (LogUtil.LOGGABLE) {
                            LogUtil.m37974e("CarLogoFileCache", "getCacheFilePath() got it.");
                        }
                        return string;
                    }
                } catch (Exception e10) {
                    if (LogUtil.LOGGABLE) {
                        e10.printStackTrace();
                    }
                    LogUtil.m37974e("CarLogoFileCache", "getCacheFilePath() Exception = " + e10.toString());
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static String m22923d(String str, String str2) {
        int iLastIndexOf;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("CarLogoFileCache", "getCacheUnzipDirPathByUrl() url=" + str);
        }
        if (m22919a() && !TextUtils.isEmpty(str)) {
            String strM22920b = m22920b();
            if (!TextUtils.isEmpty(strM22920b) && (iLastIndexOf = str.lastIndexOf(46)) >= 0 && iLastIndexOf < str.length() - 1) {
                try {
                    if (TextUtils.isEmpty(str.substring(iLastIndexOf, str.length()))) {
                        return null;
                    }
                    String strM38345b = C7302z.m38345b(str);
                    if (TextUtils.isEmpty(strM38345b)) {
                        return null;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(strM22920b);
                    sb2.append(File.separator);
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "";
                    }
                    sb2.append(str2);
                    sb2.append(strM38345b);
                    String string = sb2.toString();
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("CarLogoFileCache", "getCacheUnzipDirPathByUrl() fp=".concat(string));
                    }
                    File file = new File(string);
                    if (file.exists() && file.isDirectory()) {
                        return string;
                    }
                } catch (Exception e10) {
                    if (LogUtil.LOGGABLE) {
                        e10.printStackTrace();
                    }
                    LogUtil.m37974e("CarLogoFileCache", "getCacheUnzipDirPathByUrl() Exception = " + e10.toString());
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static Bitmap m22924e(String str, String str2) {
        int iLastIndexOf;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("CarLogoFileCache", "loadBitmapCache() url=" + str);
        }
        if (!m22919a() && TextUtils.isEmpty(str)) {
            return null;
        }
        String strM22920b = m22920b();
        if (!TextUtils.isEmpty(strM22920b) && (iLastIndexOf = str.lastIndexOf(46)) >= 0 && iLastIndexOf < str.length() - 1) {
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
                sb2.append(strM22920b);
                sb2.append(File.separator);
                if (TextUtils.isEmpty(str2)) {
                    str2 = "";
                }
                sb2.append(str2);
                sb2.append(strM38345b);
                sb2.append(strSubstring);
                String string = sb2.toString();
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("CarLogoFileCache", "loadBitmapCache() fp=".concat(string));
                }
                if (new File(string).exists()) {
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("CarLogoFileCache", "loadBitmapCache() got it.");
                    }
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
    public static String m22920b() {
        String strM38250f = C7285q0.m38240j().m38250f();
        if (TextUtils.isEmpty(strM38250f)) {
            return null;
        }
        return strM38250f + File.separator + "navi_car_logo";
    }

    /* JADX INFO: renamed from: a */
    public static String m22917a(String str, String str2) {
        int iLastIndexOf;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("CarLogoFileCache", "createCacheFilePath() url=" + str);
        }
        if (m22919a() && !TextUtils.isEmpty(str)) {
            String strM22920b = m22920b();
            if (!TextUtils.isEmpty(strM22920b) && (iLastIndexOf = str.lastIndexOf(46)) >= 0 && iLastIndexOf < str.length() - 1) {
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
                    sb2.append(strM22920b);
                    sb2.append(File.separator);
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "";
                    }
                    sb2.append(str2);
                    sb2.append(strM38345b);
                    sb2.append(strSubstring);
                    String string = sb2.toString();
                    if (!LogUtil.LOGGABLE) {
                        return string;
                    }
                    LogUtil.m37974e("CarLogoFileCache", "createCacheFilePath() fp=".concat(string));
                    return string;
                } catch (Exception e10) {
                    if (LogUtil.LOGGABLE) {
                        e10.printStackTrace();
                    }
                    LogUtil.m37974e("CarLogoFileCache", "createCacheFilePath() Exception = " + e10.toString());
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m22919a() {
        String strM38250f = C7285q0.m38240j().m38250f();
        if (TextUtils.isEmpty(strM38250f)) {
            return false;
        }
        try {
            File file = new File(strM38250f + File.separator + "navi_car_logo");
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
}
