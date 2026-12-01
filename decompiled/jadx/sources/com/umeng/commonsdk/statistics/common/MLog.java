package com.umeng.commonsdk.statistics.common;

import android.text.TextUtils;
import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Formatter;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class MLog {
    public static boolean DEBUG = false;
    private static final int LEVEL_DEBUG = 2;
    private static final int LEVEL_ERROR = 5;
    private static final int LEVEL_INFO = 3;
    private static final int LEVEL_VERBOSE = 1;
    private static final int LEVEL_WARN = 4;
    private static int LOG_MAXLENGTH = 2000;
    private static String TAG = "MobclickAgent";

    private MLog() {
    }

    /* JADX INFO: renamed from: d */
    public static void m65564d(String str, Object... objArr) {
        try {
            if (str.contains("%")) {
                m65562d(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
            } else {
                m65562d(str, objArr != null ? (String) objArr[0] : "", (Throwable) null);
            }
        } catch (Throwable th2) {
            m65571e(th2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m65570e(String str, Object... objArr) {
        try {
            if (str.contains("%")) {
                m65568e(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
            } else {
                m65568e(str, objArr != null ? (String) objArr[0] : "", (Throwable) null);
            }
        } catch (Throwable th2) {
            m65571e(th2);
        }
    }

    public static String getStackTrace(Throwable th2) {
        PrintWriter printWriter;
        StringWriter stringWriter = null;
        try {
            StringWriter stringWriter2 = new StringWriter();
            try {
                printWriter = new PrintWriter(stringWriter2);
                try {
                    th2.printStackTrace(printWriter);
                    printWriter.flush();
                    stringWriter2.flush();
                    String string = stringWriter2.toString();
                    try {
                        stringWriter2.close();
                    } catch (Throwable unused) {
                    }
                    printWriter.close();
                    return string;
                } catch (Throwable unused2) {
                    stringWriter = stringWriter2;
                    if (stringWriter != null) {
                        try {
                            stringWriter.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    if (printWriter != null) {
                        printWriter.close();
                    }
                    return "";
                }
            } catch (Throwable unused4) {
                printWriter = null;
            }
        } catch (Throwable unused5) {
            printWriter = null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m65576i(String str, Object... objArr) {
        try {
            if (str.contains("%")) {
                m65574i(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
            } else {
                m65574i(str, objArr != null ? (String) objArr[0] : "", (Throwable) null);
            }
        } catch (Throwable th2) {
            m65571e(th2);
        }
    }

    private static void print(int i10, String str, String str2, Throwable th2) {
        if (!TextUtils.isEmpty(str2)) {
            int length = str2.length();
            int i11 = LOG_MAXLENGTH;
            int i12 = 0;
            int i13 = 0;
            while (i12 < 100) {
                if (length <= i11) {
                    if (i10 == 1) {
                        Log.v(str, str2.substring(i13, length));
                        break;
                    }
                    if (i10 == 2) {
                        Log.d(str, str2.substring(i13, length));
                        break;
                    }
                    if (i10 == 3) {
                        Log.i(str, str2.substring(i13, length));
                        break;
                    } else if (i10 == 4) {
                        Log.w(str, str2.substring(i13, length));
                        break;
                    } else {
                        if (i10 != 5) {
                            break;
                        }
                        Log.e(str, str2.substring(i13, length));
                        break;
                    }
                }
                if (i10 == 1) {
                    Log.v(str, str2.substring(i13, i11));
                } else if (i10 == 2) {
                    Log.d(str, str2.substring(i13, i11));
                } else if (i10 == 3) {
                    Log.i(str, str2.substring(i13, i11));
                } else if (i10 == 4) {
                    Log.w(str, str2.substring(i13, i11));
                } else if (i10 == 5) {
                    Log.e(str, str2.substring(i13, i11));
                }
                i12++;
                i13 = i11;
                i11 = LOG_MAXLENGTH + i11;
            }
        }
        if (th2 != null) {
            String stackTrace = getStackTrace(th2);
            if (TextUtils.isEmpty(stackTrace)) {
                return;
            }
            if (i10 == 1) {
                Log.v(str, stackTrace);
                return;
            }
            if (i10 == 2) {
                Log.d(str, stackTrace);
                return;
            }
            if (i10 == 3) {
                Log.i(str, stackTrace);
            } else if (i10 == 4) {
                Log.w(str, stackTrace);
            } else {
                if (i10 != 5) {
                    return;
                }
                Log.e(str, stackTrace);
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m65582v(String str, Object... objArr) {
        try {
            if (str.contains("%")) {
                m65580v(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
            } else {
                m65580v(str, objArr != null ? (String) objArr[0] : "", (Throwable) null);
            }
        } catch (Throwable th2) {
            m65571e(th2);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m65588w(String str, Object... objArr) {
        try {
            if (str.contains("%")) {
                m65586w(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
            } else {
                m65586w(str, objArr != null ? (String) objArr[0] : "", (Throwable) null);
            }
        } catch (Throwable th2) {
            m65571e(th2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m65566d(Locale locale, String str, Object... objArr) {
        try {
            m65562d(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th2) {
            m65571e(th2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m65572e(Locale locale, String str, Object... objArr) {
        try {
            m65568e(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th2) {
            m65571e(th2);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m65578i(Locale locale, String str, Object... objArr) {
        try {
            m65574i(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th2) {
            m65571e(th2);
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m65584v(Locale locale, String str, Object... objArr) {
        try {
            m65580v(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th2) {
            m65571e(th2);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m65590w(Locale locale, String str, Object... objArr) {
        try {
            m65586w(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th2) {
            m65571e(th2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m65565d(Throwable th2) {
        m65562d(TAG, (String) null, th2);
    }

    /* JADX INFO: renamed from: e */
    public static void m65571e(Throwable th2) {
        m65568e(TAG, (String) null, th2);
    }

    /* JADX INFO: renamed from: i */
    public static void m65577i(Throwable th2) {
        m65574i(TAG, (String) null, th2);
    }

    /* JADX INFO: renamed from: v */
    public static void m65583v(Throwable th2) {
        m65580v(TAG, (String) null, th2);
    }

    /* JADX INFO: renamed from: w */
    public static void m65589w(Throwable th2) {
        m65586w(TAG, (String) null, th2);
    }

    /* JADX INFO: renamed from: d */
    public static void m65563d(String str, Throwable th2) {
        m65562d(TAG, str, th2);
    }

    /* JADX INFO: renamed from: e */
    public static void m65569e(String str, Throwable th2) {
        m65568e(TAG, str, th2);
    }

    /* JADX INFO: renamed from: i */
    public static void m65575i(String str, Throwable th2) {
        m65574i(TAG, str, th2);
    }

    /* JADX INFO: renamed from: v */
    public static void m65581v(String str, Throwable th2) {
        m65580v(TAG, str, th2);
    }

    /* JADX INFO: renamed from: w */
    public static void m65587w(String str, Throwable th2) {
        m65586w(TAG, str, th2);
    }

    /* JADX INFO: renamed from: d */
    public static void m65561d(String str) {
        m65562d(TAG, str, (Throwable) null);
    }

    /* JADX INFO: renamed from: e */
    public static void m65567e(String str) {
        m65568e(TAG, str, (Throwable) null);
    }

    /* JADX INFO: renamed from: i */
    public static void m65573i(String str) {
        m65574i(TAG, str, (Throwable) null);
    }

    /* JADX INFO: renamed from: v */
    public static void m65579v(String str) {
        m65580v(TAG, str, (Throwable) null);
    }

    /* JADX INFO: renamed from: w */
    public static void m65585w(String str) {
        m65586w(TAG, str, (Throwable) null);
    }

    /* JADX INFO: renamed from: d */
    public static void m65562d(String str, String str2, Throwable th2) {
        if (DEBUG) {
            print(2, str, str2, th2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m65568e(String str, String str2, Throwable th2) {
        if (DEBUG) {
            print(5, str, str2, th2);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m65574i(String str, String str2, Throwable th2) {
        if (DEBUG) {
            print(3, str, str2, th2);
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m65580v(String str, String str2, Throwable th2) {
        if (DEBUG) {
            print(1, str, str2, th2);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m65586w(String str, String str2, Throwable th2) {
        if (DEBUG) {
            print(4, str, str2, th2);
        }
    }
}
