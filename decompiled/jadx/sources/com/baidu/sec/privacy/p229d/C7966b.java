package com.baidu.sec.privacy.p229d;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.mshield.p087ac.C4124F;
import com.baidu.sec.privacy.InterfaceC7961a;
import com.baidu.sec.privacy.InterfaceC7964c;
import com.baidu.sec.privacy.p228b.C7963b;
import com.baidu.sec.privacy.p232f.C7973c;
import com.umeng.ccg.C11902a;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.baidu.sec.privacy.d.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7966b {

    /* JADX INFO: renamed from: a */
    public static boolean f38448a = false;

    /* JADX INFO: renamed from: b */
    public static String f38449b = "";

    /* JADX INFO: renamed from: c */
    public static String f38450c = "";

    /* JADX INFO: renamed from: a */
    public static void m42707a(String str, boolean z10, InterfaceC7964c interfaceC7964c) {
        try {
            if (z10) {
                if (interfaceC7964c == null) {
                    return;
                }
                f38450c = interfaceC7964c.m42690b();
                f38449b = interfaceC7964c.m42691c();
                return;
            }
            if ("sofire".equals(str)) {
                str = "";
            }
            f38450c = "leroad" + str + C11902a.f67827l;
            f38449b = "p_s_p_c";
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m42710b(String str) {
        try {
            if (f38448a) {
                return true;
            }
            if (C7963b.m42688d()) {
                InterfaceC7964c interfaceC7964cM42687c = C7963b.m42687c();
                if (interfaceC7964cM42687c != null) {
                    f38448a = interfaceC7964cM42687c.m42689a();
                }
                return f38448a;
            }
            InterfaceC7961a interfaceC7961aM42686b = C7963b.m42686b();
            if (interfaceC7961aM42686b != null) {
                boolean zMo17919a = interfaceC7961aM42686b.mo17919a();
                f38448a = zMo17919a;
                return zMo17919a;
            }
            try {
                Class<?> cls = Class.forName("com.baidu." + str + ".ac.F");
                Method method = null;
                Object objInvoke = cls.getDeclaredMethod("getInstance", null).invoke(cls, null);
                for (Method method2 : Class.forName("com.baidu." + str + ".ac.FI").getDeclaredMethods()) {
                    if ("cp".equals(method2.getName())) {
                        method = method2;
                        break;
                    }
                }
                if (method == null) {
                    f38448a = m42708a();
                } else {
                    f38448a = ((Boolean) method.invoke(objInvoke, C7963b.m42680a())).booleanValue();
                }
            } catch (Throwable unused) {
                f38448a = m42708a();
            }
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
        }
        return f38448a;
    }

    /* JADX INFO: renamed from: c */
    public static SharedPreferences m42711c() {
        return m42705a("getPlatformSharedSharedPreferences");
    }

    /* JADX INFO: renamed from: a */
    public static String m42706a(String str, SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        try {
            SharedPreferences sharedPreferencesM42709b = m42709b();
            if (sharedPreferencesM42709b == null) {
                sharedPreferencesM42709b = C7963b.m42680a().getSharedPreferences(f38450c, 0);
            }
            sharedPreferencesM42709b.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            return sharedPreferencesM42709b.getString(f38449b, "");
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m42708a() {
        try {
            SharedPreferences sharedPreferencesM42711c = m42711c();
            if (sharedPreferencesM42711c == null) {
                sharedPreferencesM42711c = C7963b.m42680a().getSharedPreferences("leroadcfg", 0);
            }
            return sharedPreferencesM42711c.getBoolean("s_a_pl", false);
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static SharedPreferences m42705a(String str) {
        try {
            return (SharedPreferences) C4124F.class.getDeclaredMethod(str, Context.class).invoke(C4124F.class.getDeclaredMethod("getInstance", null).invoke(C4124F.class, null), C7963b.m42680a());
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static SharedPreferences m42709b() {
        return m42705a("getPlatformPrivateSharedPreferences");
    }
}
