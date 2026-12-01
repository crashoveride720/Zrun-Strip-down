package com.umeng.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.mapcontrol.MapParams;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.pro.C11791bd;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;

/* JADX INFO: renamed from: com.umeng.common.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C11907b {

    /* JADX INFO: renamed from: a */
    private static C11907b f67905a;

    /* JADX INFO: renamed from: b */
    private static Context f67906b;

    /* JADX INFO: renamed from: c */
    private static String f67907c;

    /* JADX INFO: renamed from: d */
    private static final String f67908d = C11791bd.m64668b().m64671b(C11791bd.f66940m);

    /* JADX INFO: renamed from: com.umeng.common.b$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private static final C11907b f67909a = new C11907b();

        private a() {
        }
    }

    /* JADX INFO: renamed from: e */
    private SharedPreferences m65331e() {
        Context context = f67906b;
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences(f67908d + f67907c, 0);
    }

    /* JADX INFO: renamed from: a */
    public String[] m65335a() {
        SharedPreferences sharedPreferencesM65331e = m65331e();
        if (sharedPreferencesM65331e != null) {
            String string = sharedPreferencesM65331e.getString("au_p", null);
            String string2 = sharedPreferencesM65331e.getString("au_u", null);
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                return new String[]{string, string2};
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void m65336b() {
        SharedPreferences sharedPreferencesM65331e = m65331e();
        if (sharedPreferencesM65331e != null) {
            sharedPreferencesM65331e.edit().remove("au_p").remove("au_u").commit();
        }
    }

    /* JADX INFO: renamed from: c */
    public String m65337c() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f67906b);
        if (sharedPreferences != null) {
            return sharedPreferences.getString("st", null);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public int m65338d() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f67906b);
        if (sharedPreferences != null) {
            return sharedPreferences.getInt(MapParams.PanoramaKeys.EVENT_TYPE, 0);
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public void m65334a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        SharedPreferences.Editor editorEdit = m65331e().edit();
        editorEdit.putString("au_p", str);
        editorEdit.putString("au_u", str2);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C11907b m65327a(Context context) {
        try {
            if (f67906b == null && context != null) {
                f67906b = context.getApplicationContext();
            }
            if (f67906b != null) {
                f67907c = context.getPackageName();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return a.f67909a;
    }

    /* JADX INFO: renamed from: a */
    public void m65333a(String str) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f67906b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("st", str).commit();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m65332a(int i10) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f67906b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putInt(MapParams.PanoramaKeys.EVENT_TYPE, i10).commit();
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m65328a(Context context, String str, String str2) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = context.getApplicationContext().getSharedPreferences(str, 0)) == null) {
            return "";
        }
        return sharedPreferences.getString(str2, "");
    }

    /* JADX INFO: renamed from: a */
    public static void m65330a(Context context, String str, String str2, String str3) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        if (context == null || (sharedPreferences = context.getApplicationContext().getSharedPreferences(str, 0)) == null || (editorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        editorEdit.putString(str2, str3);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: a */
    public static void m65329a(Context context, String str) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(str, 0).edit();
        editorEdit.remove("debugkey");
        editorEdit.remove(AnalyticsConfig.RTD_PERIOD);
        editorEdit.remove(AnalyticsConfig.RTD_START_TIME);
        editorEdit.clear();
        editorEdit.commit();
    }
}
