package com.iflytek.sparkchain.utils.log;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.p055ar.util.SystemInfoUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class LogUtil {

    /* JADX INFO: renamed from: A */
    private static final int f64195A = 6;

    /* JADX INFO: renamed from: D */
    private static final int f64196D = 2;
    private static final String DEFAULT_MESSAGE = "A.I.Kit";

    /* JADX INFO: renamed from: E */
    private static final int f64197E = 5;

    /* JADX INFO: renamed from: I */
    private static final int f64198I = 3;
    private static boolean IS_SHOW_LOG = true;
    private static final int JSON = 7;
    private static final int JSON_INDENT = 4;
    private static final String LINE_SEPARATOR = System.getProperty("line.separator");

    /* JADX INFO: renamed from: V */
    private static final int f64199V = 1;

    /* JADX INFO: renamed from: W */
    private static final int f64200W = 4;

    /* JADX INFO: renamed from: a */
    public static void m61782a() {
        printLog(6, null, DEFAULT_MESSAGE);
    }

    /* JADX INFO: renamed from: d */
    public static void m61785d() {
        printLog(2, null, DEFAULT_MESSAGE);
    }

    /* JADX INFO: renamed from: e */
    public static void m61788e() {
        printLog(5, null, DEFAULT_MESSAGE);
    }

    /* JADX INFO: renamed from: i */
    public static void m61791i() {
        printLog(3, null, DEFAULT_MESSAGE);
    }

    public static void init(boolean z10) {
        IS_SHOW_LOG = z10;
    }

    public static void json(String str) {
        printLog(7, null, str);
    }

    private static void printLine(String str, boolean z10) {
        Log.w(str, z10 ? "╔═══════════════════════════════════════════════════════════════════════════════════════" : "╚═══════════════════════════════════════════════════════════════════════════════════════");
    }

    private static void printLog(int i10, String str, Object obj) {
        if (IS_SHOW_LOG) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String fileName = stackTrace[4].getFileName();
            String methodName = stackTrace[4].getMethodName();
            int lineNumber = stackTrace[4].getLineNumber();
            if (str == null) {
                str = fileName;
            }
            String str2 = methodName.substring(0, 1).toUpperCase() + methodName.substring(1);
            StringBuilder sb2 = new StringBuilder("[ (");
            sb2.append(fileName);
            sb2.append(SystemInfoUtil.COLON);
            sb2.append(lineNumber);
            sb2.append(")#");
            sb2.append(str2);
            sb2.append(" ] ");
            String string = obj == null ? "Log with null Object" : obj.toString();
            if (string != null && i10 != 7) {
                sb2.append(string);
            }
            String string2 = sb2.toString();
            switch (i10) {
                case 1:
                    Log.v(str, string2);
                    break;
                case 2:
                    Log.d(str, string2);
                    break;
                case 3:
                    Log.i(str, string2);
                    break;
                case 4:
                    Log.w(str, string2);
                    break;
                case 5:
                    Log.e(str, string2);
                    break;
                case 6:
                    Log.wtf(str, string2);
                    break;
                case 7:
                    if (TextUtils.isEmpty(string)) {
                        Log.d(str, "Empty or Null json content");
                    } else {
                        try {
                            String string3 = string.startsWith("{") ? new JSONObject(string).toString(4) : string.startsWith("[") ? new JSONArray(string).toString(4) : null;
                            printLine(str, true);
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(string2);
                            String str3 = LINE_SEPARATOR;
                            sb3.append(str3);
                            sb3.append(string3);
                            String[] strArrSplit = sb3.toString().split(str3);
                            StringBuilder sb4 = new StringBuilder();
                            for (String str4 : strArrSplit) {
                                sb4.append("║ ");
                                sb4.append(str4);
                                sb4.append(LINE_SEPARATOR);
                            }
                            if (sb4.toString().length() > 3200) {
                                Log.w(str, "jsonContent.length = " + sb4.toString().length());
                                int length = sb4.toString().length() / 3200;
                                int i11 = 0;
                                while (i11 <= length) {
                                    int i12 = i11 + 1;
                                    int i13 = i12 * 3200;
                                    Log.w(str, i13 >= sb4.toString().length() ? sb4.toString().substring(i11 * 3200) : sb4.toString().substring(i11 * 3200, i13));
                                    i11 = i12;
                                }
                            } else {
                                Log.w(str, sb4.toString());
                            }
                            printLine(str, false);
                        } catch (JSONException e10) {
                            m61790e(str, e10.getCause().getMessage() + "\n" + string);
                            return;
                        }
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m61794v() {
        printLog(1, null, DEFAULT_MESSAGE);
    }

    /* JADX INFO: renamed from: w */
    public static void m61797w() {
        printLog(4, null, DEFAULT_MESSAGE);
    }

    public static void json(String str, String str2) {
        printLog(7, str, str2);
    }

    /* JADX INFO: renamed from: a */
    public static void m61783a(Object obj) {
        printLog(6, null, obj);
    }

    /* JADX INFO: renamed from: d */
    public static void m61786d(Object obj) {
        printLog(2, null, obj);
    }

    /* JADX INFO: renamed from: e */
    public static void m61789e(Object obj) {
        printLog(5, null, obj);
    }

    /* JADX INFO: renamed from: i */
    public static void m61792i(Object obj) {
        printLog(3, null, obj);
    }

    /* JADX INFO: renamed from: v */
    public static void m61795v(Object obj) {
        printLog(1, null, obj);
    }

    /* JADX INFO: renamed from: w */
    public static void m61798w(Object obj) {
        printLog(4, null, obj);
    }

    /* JADX INFO: renamed from: a */
    public static void m61784a(String str, Object obj) {
        printLog(6, str, obj);
    }

    /* JADX INFO: renamed from: d */
    public static void m61787d(String str, Object obj) {
        printLog(2, str, obj);
    }

    /* JADX INFO: renamed from: e */
    public static void m61790e(String str, Object obj) {
        printLog(5, str, obj);
    }

    /* JADX INFO: renamed from: i */
    public static void m61793i(String str, Object obj) {
        printLog(3, str, obj);
    }

    /* JADX INFO: renamed from: v */
    public static void m61796v(String str, String str2) {
        printLog(1, str, str2);
    }

    /* JADX INFO: renamed from: w */
    public static void m61799w(String str, Object obj) {
        printLog(4, str, obj);
    }
}
