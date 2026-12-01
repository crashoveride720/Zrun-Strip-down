package com.umeng.commonsdk.statistics.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.mapcontrol.MapParams;
import com.umeng.analytics.pro.C11791bd;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;

/* JADX INFO: renamed from: com.umeng.commonsdk.statistics.common.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C11963d {

    /* JADX INFO: renamed from: a */
    private static C11963d f68263a;

    /* JADX INFO: renamed from: b */
    private static Context f68264b;

    /* JADX INFO: renamed from: c */
    private static String f68265c;

    /* JADX INFO: renamed from: d */
    private static final String f68266d = C11791bd.m64668b().m64671b(C11791bd.f66940m);

    public C11963d(Context context) {
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C11963d m65636a(Context context) {
        try {
            f68264b = context.getApplicationContext();
            f68265c = context.getPackageName();
            if (f68263a == null) {
                f68263a = new C11963d(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f68263a;
    }

    /* JADX INFO: renamed from: f */
    private SharedPreferences m65637f() {
        return f68264b.getSharedPreferences(f68266d + f68265c, 0);
    }

    /* JADX INFO: renamed from: b */
    public String m65642b() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f68264b);
        if (sharedPreferences != null) {
            return sharedPreferences.getString("st", null);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public boolean m65643c() {
        return UMFrUtils.envelopeFileNumber(f68264b) > 0;
    }

    /* JADX INFO: renamed from: d */
    public String[] m65644d() {
        try {
            SharedPreferences sharedPreferencesM65637f = m65637f();
            String string = sharedPreferencesM65637f.getString("au_p", null);
            String string2 = sharedPreferencesM65637f.getString("au_u", null);
            if (string == null || string2 == null) {
                return null;
            }
            return new String[]{string, string2};
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m65645e() {
        m65637f().edit().remove("au_p").remove("au_u").commit();
    }

    /* JADX INFO: renamed from: a */
    public void m65639a(int i10) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f68264b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putInt(MapParams.PanoramaKeys.EVENT_TYPE, i10).commit();
        }
    }

    /* JADX INFO: renamed from: a */
    public int m65638a() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f68264b);
        if (sharedPreferences != null) {
            return sharedPreferences.getInt(MapParams.PanoramaKeys.EVENT_TYPE, 0);
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public void m65640a(String str) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f68264b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("st", str).commit();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m65641a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        SharedPreferences.Editor editorEdit = m65637f().edit();
        editorEdit.putString("au_p", str);
        editorEdit.putString("au_u", str2);
        editorEdit.commit();
    }
}
