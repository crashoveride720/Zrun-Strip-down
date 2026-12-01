package com.umeng.commonsdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.pro.C11791bd;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: renamed from: com.umeng.commonsdk.utils.c */
/* JADX INFO: loaded from: classes3.dex */
public class C11995c {

    /* JADX INFO: renamed from: b */
    private static final String f68458b = "lastReqTime";

    /* JADX INFO: renamed from: c */
    private static final int f68459c = 48;

    /* JADX INFO: renamed from: d */
    private static final int f68460d = 1;

    /* JADX INFO: renamed from: e */
    private static final int f68461e = 720;

    /* JADX INFO: renamed from: f */
    private static final String f68462f = "iss";

    /* JADX INFO: renamed from: g */
    private static final String f68463g = "sinr";

    /* JADX INFO: renamed from: h */
    private static final String f68464h = "clean";

    /* JADX INFO: renamed from: i */
    private static boolean f68465i;

    /* JADX INFO: renamed from: j */
    private static int f68466j;

    /* JADX INFO: renamed from: a */
    private static final String f68457a = C11791bd.m64668b().m64671b(C11791bd.f66953z);

    /* JADX INFO: renamed from: k */
    private static Object f68467k = new Object();

    static {
        f68465i = false;
        f68466j = 720;
        Context appContext = UMGlobalContext.getAppContext();
        if (appContext != null) {
            String strImprintProperty = UMEnvelopeBuild.imprintProperty(appContext, f68462f, "");
            if (TextUtils.isEmpty(strImprintProperty) || !"1".equals(strImprintProperty)) {
                return;
            }
            synchronized (f68467k) {
                f68465i = true;
            }
            String strImprintProperty2 = UMEnvelopeBuild.imprintProperty(appContext, f68463g, "");
            if (TextUtils.isEmpty(strImprintProperty)) {
                f68466j = 48;
                return;
            }
            try {
                f68466j = m65921a(Integer.parseInt(strImprintProperty2));
            } catch (Throwable unused) {
                f68466j = 48;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m65925a(long j10, long j11, int i10) {
        Date date = new Date(j11);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(j10));
        calendar.add(10, i10);
        return date.after(calendar.getTime());
    }

    /* JADX INFO: renamed from: b */
    public static long m65926b(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f68457a, 0);
        if (sharedPreferences != null) {
            return sharedPreferences.getLong(f68458b, 0L);
        }
        return 0L;
    }

    /* JADX INFO: renamed from: c */
    public static void m65927c(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f68457a, 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putBoolean(f68464h, true).commit();
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m65928d(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f68457a, 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putBoolean(f68464h, false).commit();
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m65929e(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f68457a, 0);
        if (sharedPreferences != null) {
            return sharedPreferences.getBoolean(f68464h, false);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m65924a() {
        boolean z10;
        synchronized (f68467k) {
            z10 = f68465i;
        }
        return z10;
    }

    /* JADX INFO: renamed from: a */
    public static int m65922a(Context context) {
        int i10;
        synchronized (f68467k) {
            i10 = f68466j;
        }
        return i10;
    }

    /* JADX INFO: renamed from: a */
    private static int m65921a(int i10) {
        if (i10 > 720) {
            return 720;
        }
        if (i10 < 1) {
            return 1;
        }
        return i10;
    }

    /* JADX INFO: renamed from: a */
    public static void m65923a(Context context, long j10) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f68457a, 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putLong(f68458b, j10).commit();
        }
    }
}
