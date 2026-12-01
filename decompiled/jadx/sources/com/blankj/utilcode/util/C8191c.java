package com.blankj.utilcode.util;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import java.util.Locale;

/* JADX INFO: renamed from: com.blankj.utilcode.util.c */
/* JADX INFO: loaded from: classes3.dex */
public class C8191c {
    /* JADX INFO: renamed from: a */
    public static void m43372a(Activity activity) {
        String strM76682d = C8198j.m43527q().m76682d("KEY_LOCALE");
        if (TextUtils.isEmpty(strM76682d)) {
            return;
        }
        Locale localeM43373b = "VALUE_FOLLOW_SYSTEM".equals(strM76682d) ? m43373b(Resources.getSystem().getConfiguration()) : m43377f(strM76682d);
        if (localeM43373b == null) {
            return;
        }
        m43379h(activity, localeM43373b);
        m43379h(C8196h.m43469a(), localeM43373b);
    }

    /* JADX INFO: renamed from: b */
    public static Locale m43373b(Configuration configuration) {
        return configuration.getLocales().get(0);
    }

    /* JADX INFO: renamed from: c */
    public static Locale m43374c() {
        return m43373b(Resources.getSystem().getConfiguration());
    }

    /* JADX INFO: renamed from: d */
    public static boolean m43375d(String str) {
        int i10 = 0;
        for (char c10 : str.toCharArray()) {
            if (c10 == '$') {
                if (i10 >= 1) {
                    return false;
                }
                i10++;
            }
        }
        return i10 == 1;
    }

    /* JADX INFO: renamed from: e */
    public static void m43376e(Configuration configuration, Locale locale) {
        configuration.setLocale(locale);
    }

    /* JADX INFO: renamed from: f */
    public static Locale m43377f(String str) {
        Locale localeM43378g = m43378g(str);
        if (localeM43378g == null) {
            Log.e("LanguageUtils", "The string of " + str + " is not in the correct format.");
            C8198j.m43527q().m76688k("KEY_LOCALE");
        }
        return localeM43378g;
    }

    /* JADX INFO: renamed from: g */
    public static Locale m43378g(String str) {
        if (!m43375d(str)) {
            return null;
        }
        try {
            int iIndexOf = str.indexOf("$");
            return new Locale(str.substring(0, iIndexOf), str.substring(iIndexOf + 1));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m43379h(Context context, Locale locale) {
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        m43376e(configuration, locale);
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
    }
}
