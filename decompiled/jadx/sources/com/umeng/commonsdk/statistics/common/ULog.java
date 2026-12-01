package com.umeng.commonsdk.statistics.common;

import android.text.TextUtils;
import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Formatter;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class ULog {
    public static boolean DEBUG = false;
    private static final int LEVEL_DEBUG = 2;
    private static final int LEVEL_ERROR = 5;
    private static final int LEVEL_INFO = 3;
    private static final int LEVEL_VERBOSE = 1;
    private static final int LEVEL_WARN = 4;
    private static int LOG_MAXLENGTH = 2000;
    private static String TAG = "ULog";

    private ULog() {
    }

    /* JADX INFO: renamed from: d */
    public static void m65594d(String str, Object... objArr) {
        try {
            if (str.contains("%")) {
                m65592d(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
            } else {
                m65592d(str, objArr != null ? (String) objArr[0] : "", (Throwable) null);
            }
        } catch (Throwable th2) {
            m65601e(th2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m65600e(String str, Object... objArr) {
        try {
            if (str.contains("%")) {
                m65598e(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
            } else {
                m65598e(str, objArr != null ? (String) objArr[0] : "", (Throwable) null);
            }
        } catch (Throwable th2) {
            m65601e(th2);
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
    public static void m65606i(String str, Object... objArr) {
        try {
            if (str.contains("%")) {
                m65604i(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
            } else {
                m65604i(str, objArr != null ? (String) objArr[0] : "", (Throwable) null);
            }
        } catch (Throwable th2) {
            m65601e(th2);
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
    public static void m65612v(String str, Object... objArr) {
        try {
            if (str.contains("%")) {
                m65610v(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
            } else {
                m65610v(str, objArr != null ? (String) objArr[0] : "", (Throwable) null);
            }
        } catch (Throwable th2) {
            m65601e(th2);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m65618w(String str, Object... objArr) {
        try {
            if (str.contains("%")) {
                m65616w(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
            } else {
                m65616w(str, objArr != null ? (String) objArr[0] : "", (Throwable) null);
            }
        } catch (Throwable th2) {
            m65601e(th2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m65596d(Locale locale, String str, Object... objArr) {
        try {
            m65592d(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th2) {
            m65601e(th2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m65602e(Locale locale, String str, Object... objArr) {
        try {
            m65598e(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th2) {
            m65601e(th2);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m65608i(Locale locale, String str, Object... objArr) {
        try {
            m65604i(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th2) {
            m65601e(th2);
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m65614v(Locale locale, String str, Object... objArr) {
        try {
            m65610v(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th2) {
            m65601e(th2);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m65620w(Locale locale, String str, Object... objArr) {
        try {
            m65616w(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th2) {
            m65601e(th2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m65595d(Throwable th2) {
        m65592d(TAG, (String) null, th2);
    }

    /* JADX INFO: renamed from: e */
    public static void m65601e(Throwable th2) {
        m65598e(TAG, (String) null, th2);
    }

    /* JADX INFO: renamed from: i */
    public static void m65607i(Throwable th2) {
        m65604i(TAG, (String) null, th2);
    }

    /* JADX INFO: renamed from: v */
    public static void m65613v(Throwable th2) {
        m65610v(TAG, (String) null, th2);
    }

    /* JADX INFO: renamed from: w */
    public static void m65619w(Throwable th2) {
        m65616w(TAG, (String) null, th2);
    }

    /* JADX INFO: renamed from: d */
    public static void m65593d(String str, Throwable th2) {
        m65592d(TAG, str, th2);
    }

    /* JADX INFO: renamed from: e */
    public static void m65599e(String str, Throwable th2) {
        m65598e(TAG, str, th2);
    }

    /* JADX INFO: renamed from: i */
    public static void m65605i(String str, Throwable th2) {
        m65604i(TAG, str, th2);
    }

    /* JADX INFO: renamed from: v */
    public static void m65611v(String str, Throwable th2) {
        m65610v(TAG, str, th2);
    }

    /* JADX INFO: renamed from: w */
    public static void m65617w(String str, Throwable th2) {
        m65616w(TAG, str, th2);
    }

    /* JADX INFO: renamed from: d */
    public static void m65591d(String str) {
        m65592d(TAG, str, (Throwable) null);
    }

    /* JADX INFO: renamed from: e */
    public static void m65597e(String str) {
        m65598e(TAG, str, (Throwable) null);
    }

    /* JADX INFO: renamed from: i */
    public static void m65603i(String str) {
        m65604i(TAG, str, (Throwable) null);
    }

    /* JADX INFO: renamed from: v */
    public static void m65609v(String str) {
        m65610v(TAG, str, (Throwable) null);
    }

    /* JADX INFO: renamed from: w */
    public static void m65615w(String str) {
        m65616w(TAG, str, (Throwable) null);
    }

    /* JADX INFO: renamed from: d */
    public static void m65592d(String str, String str2, Throwable th2) {
        if (DEBUG) {
            print(2, str, str2, th2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m65598e(String str, String str2, Throwable th2) {
        if (DEBUG) {
            print(5, str, str2, th2);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m65604i(String str, String str2, Throwable th2) {
        if (DEBUG) {
            print(3, str, str2, th2);
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m65610v(String str, String str2, Throwable th2) {
        if (DEBUG) {
            print(1, str, str2, th2);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m65616w(String str, String str2, Throwable th2) {
        if (DEBUG) {
            print(4, str, str2, th2);
        }
    }
}
