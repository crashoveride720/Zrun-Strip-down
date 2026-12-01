package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.pro.C11791bd;

/* JADX INFO: renamed from: com.umeng.commonsdk.internal.utils.j */
/* JADX INFO: loaded from: classes3.dex */
public class C11948j {

    /* JADX INFO: renamed from: a */
    private static final String f68180a = C11791bd.m64668b().m64671b(C11791bd.f66945r);

    /* JADX INFO: renamed from: b */
    private static final String f68181b = "um_common_strength";

    /* JADX INFO: renamed from: c */
    private static final String f68182c = "um_common_battery";

    /* JADX INFO: renamed from: a */
    public static void m65487a(Context context, String str) {
        SharedPreferences sharedPreferences;
        if (context == null || TextUtils.isEmpty(str) || (sharedPreferences = context.getApplicationContext().getSharedPreferences(f68180a, 0)) == null) {
            return;
        }
        sharedPreferences.edit().putString(f68182c, str).commit();
    }

    /* JADX INFO: renamed from: a */
    public static String m65486a(Context context) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = context.getApplicationContext().getSharedPreferences(f68180a, 0)) == null) {
            return null;
        }
        return sharedPreferences.getString(f68182c, null);
    }
}
