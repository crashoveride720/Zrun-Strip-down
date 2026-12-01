package com.baidu.mshield.p114x6.p119f;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p088b.p093e.C4139a;
import com.baidu.mshield.p114x6.p115b.C4204b;
import com.baidu.mshield.p114x6.p116c.C4207b;
import com.baidu.sec.privacy.p232f.C7973c;
import com.baidu.tts.client.SpeechSynthesizer;
import com.hjq.permissions.Permission;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

/* JADX INFO: renamed from: com.baidu.mshield.x6.f.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4219b {
    /* JADX INFO: renamed from: a */
    public static String m18607a(Context context) {
        String strM18436A;
        String strM18613b;
        String strM18608a;
        try {
            if (C4207b.m18563b()) {
                strM18436A = new C4204b(context).m18452Q();
                strM18613b = m18613b(context, "x_o_b_d");
                strM18608a = m18608a(context, ".x_o_b_d");
            } else {
                strM18436A = new C4204b(context).m18436A();
                strM18613b = m18613b(context, "x_b_d");
                strM18608a = m18608a(context, ".x_b_d");
            }
            boolean zM18665a = C4228k.m18665a(context, new String[]{Permission.WRITE_EXTERNAL_STORAGE});
            boolean zM18665a2 = C4228k.m18665a(context, new String[]{Permission.WRITE_SETTINGS});
            if (zM18665a && zM18665a2) {
                if (TextUtils.isEmpty(strM18436A) && TextUtils.isEmpty(strM18613b) && TextUtils.isEmpty(strM18608a)) {
                    return "1";
                }
                if (TextUtils.isEmpty(strM18436A) || TextUtils.isEmpty(strM18613b) || TextUtils.isEmpty(strM18608a)) {
                    return (!TextUtils.isEmpty(strM18436A) || TextUtils.isEmpty(strM18613b) || TextUtils.isEmpty(strM18608a)) ? "4" : "3";
                }
                return SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
            }
            if (zM18665a && !zM18665a2) {
                if (TextUtils.isEmpty(strM18436A) && TextUtils.isEmpty(strM18608a)) {
                    return "1";
                }
                if (TextUtils.isEmpty(strM18436A) || TextUtils.isEmpty(strM18608a)) {
                    return (!TextUtils.isEmpty(strM18436A) || TextUtils.isEmpty(strM18608a)) ? "4" : "3";
                }
                return SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
            }
            if (zM18665a || !zM18665a2) {
                return !TextUtils.isEmpty(strM18436A) ? SpeechSynthesizer.REQUEST_HTTP_DNS_ON : "4";
            }
            if (TextUtils.isEmpty(strM18436A) && TextUtils.isEmpty(strM18613b)) {
                return "1";
            }
            if (TextUtils.isEmpty(strM18436A) || TextUtils.isEmpty(strM18613b)) {
                return (!TextUtils.isEmpty(strM18436A) || TextUtils.isEmpty(strM18613b)) ? "4" : "3";
            }
            return SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
            return "4";
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m18612b(Context context) {
        try {
            String strM18452Q = C4207b.m18563b() ? new C4204b(context).m18452Q() : new C4204b(context).m18436A();
            if (TextUtils.isEmpty(strM18452Q)) {
                strM18452Q = C4207b.m18563b() ? m18613b(context, "x_o_b_d") : m18613b(context, "x_b_d");
            }
            if (TextUtils.isEmpty(strM18452Q)) {
                return C4207b.m18563b() ? m18608a(context, ".x_o_b_d") : m18608a(context, ".x_b_d");
            }
            return strM18452Q;
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m18616c(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (C4207b.m18563b()) {
                new C4204b(context).m18511p(str);
                m18614b(context, str, "g_m_o_bs");
                m18610a(context, str, ".g_m_o_bs");
            } else {
                new C4204b(context).m18481f(str);
                m18614b(context, str, "g_m_b_s");
                m18610a(context, str, ".g_m_b_s");
            }
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m18617d(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (C4207b.m18563b()) {
                new C4204b(context).m18513q(str);
                m18614b(context, str, "x_o_b_d");
                m18610a(context, str, ".x_o_b_d");
            } else {
                new C4204b(context).m18493i(str);
                m18614b(context, str, "x_b_d");
                m18610a(context, str, ".x_b_d");
            }
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m18618e(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            new C4204b(context).m18529y(str);
            m18614b(context, str, "g_b_d_v");
            m18610a(context, str, ".g_b_d_v");
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m18615c(Context context) {
        try {
            C4204b c4204b = new C4204b(context);
            String strM18612b = m18612b(context);
            if (!TextUtils.isEmpty(strM18612b) && !c4204b.m18502l()) {
                if (!m18611a(strM18612b)) {
                    return;
                }
                m18609a(context, 1);
                m18609a(context, 2);
                m18609a(context, 3);
            }
            c4204b.m18482f(true);
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m18614b(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || !C4228k.m18665a(context, new String[]{Permission.WRITE_SETTINGS})) {
            return;
        }
        try {
            C4139a.m17990a(context, str2, str);
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m18613b(Context context, String str) {
        try {
            return C4139a.m17996d(context, str);
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m18608a(Context context, String str) {
        try {
            if (!C7973c.m42774d(context) || !C4228k.m18665a(context, new String[]{Permission.READ_EXTERNAL_STORAGE})) {
                return "";
            }
            File fileM17986a = C4139a.m17986a(context, Environment.getExternalStorageDirectory() + File.separator + str);
            if (fileM17986a == null || !fileM17986a.exists()) {
                return "";
            }
            BufferedReader bufferedReader = new BufferedReader(new FileReader(fileM17986a));
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb2.append(line);
                } else {
                    bufferedReader.close();
                    return sb2.toString().trim();
                }
            }
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m18611a(String str) {
        try {
            return !TextUtils.isEmpty(str) && str.length() > 70;
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m18609a(Context context, int i10) {
        String str;
        String str2;
        try {
            C4204b c4204b = new C4204b(context);
            if (i10 == 1) {
                if (C4207b.m18563b()) {
                    c4204b.m18513q("");
                    str = "x_o_b_d";
                    str2 = ".x_o_b_d";
                } else {
                    c4204b.m18493i("");
                    str = "x_b_d";
                    str2 = ".x_b_d";
                }
            } else if (i10 == 2) {
                c4204b.m18529y("");
                str = "g_b_d_v";
                str2 = ".g_b_d_v";
            } else if (i10 == 3) {
                c4204b.m18499k("");
                str = "g_c_o_m";
                str2 = ".g_c_o_m";
            } else {
                str = "";
                str2 = str;
            }
            try {
                if (!TextUtils.isEmpty(str) && C4228k.m18665a(context, new String[]{Permission.WRITE_SETTINGS})) {
                    C4139a.m17990a(context, str, "");
                }
            } catch (Throwable th2) {
                C4223f.m18642b(th2);
            }
            try {
                if (!TextUtils.isEmpty(str2) && C7973c.m42774d(context) && C4228k.m18665a(context, new String[]{Permission.WRITE_EXTERNAL_STORAGE})) {
                    File fileM17986a = C4139a.m17986a(context, Environment.getExternalStorageDirectory() + File.separator + str2);
                    if (fileM17986a == null || !fileM17986a.exists()) {
                        return;
                    }
                    fileM17986a.delete();
                    return;
                }
                return;
            } catch (Throwable th3) {
                C4223f.m18642b(th3);
                return;
            }
        } catch (Throwable th4) {
            C4223f.m18642b(th4);
        }
        C4223f.m18642b(th4);
    }

    /* JADX INFO: renamed from: a */
    public static void m18610a(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT <= 28 && C7973c.m42774d(context) && C4228k.m18665a(context, new String[]{Permission.WRITE_EXTERNAL_STORAGE})) {
                C4134a.m17965a("write Ext id");
                File fileM17986a = C4139a.m17986a(context, Environment.getExternalStorageDirectory() + File.separator + str2);
                new File(fileM17986a.getParent()).mkdirs();
                FileWriter fileWriter = new FileWriter(fileM17986a, false);
                fileWriter.write(str);
                fileWriter.flush();
                fileWriter.close();
            }
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }
}
