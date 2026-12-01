package com.baidu.navisdk.module.cloudconfig;

import android.content.SharedPreferences;
import com.baidu.navisdk.framework.C4665a;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5032a {

    /* JADX INFO: renamed from: c */
    private static volatile C5032a f24048c;

    /* JADX INFO: renamed from: d */
    private static HashMap<String, Object> f24049d = new HashMap<>();

    /* JADX INFO: renamed from: a */
    private SharedPreferences f24050a;

    /* JADX INFO: renamed from: b */
    private SharedPreferences.Editor f24051b;

    public C5032a() {
        SharedPreferences sharedPreferences = C4665a.m20958c().m20959a().getSharedPreferences("navi_cloud", 0);
        this.f24050a = sharedPreferences;
        this.f24051b = sharedPreferences.edit();
    }

    /* JADX INFO: renamed from: a */
    public boolean m23104a(String str) {
        return this.f24050a.contains(str);
    }

    /* JADX INFO: renamed from: b */
    public boolean m23110b(String str, boolean z10) {
        Object obj;
        if (f24049d.containsKey(str) && (obj = f24049d.get(str)) != null) {
            return ((Boolean) obj).booleanValue();
        }
        boolean zM23105a = m23105a(str, z10);
        f24049d.put(str, Boolean.valueOf(zM23105a));
        return zM23105a;
    }

    /* JADX INFO: renamed from: c */
    public boolean m23111c(String str) {
        if (!m23104a(str)) {
            return true;
        }
        this.f24051b.remove(str);
        return true;
    }

    /* JADX INFO: renamed from: d */
    public boolean m23116d(String str, boolean z10) {
        this.f24051b.putBoolean(str, z10);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m23105a(String str, boolean z10) {
        return this.f24050a.getBoolean(str, z10);
    }

    /* JADX INFO: renamed from: a */
    public float m23100a(String str, float f10) {
        return this.f24050a.getFloat(str, f10);
    }

    /* JADX INFO: renamed from: a */
    public int m23101a(String str, int i10) {
        return this.f24050a.getInt(str, i10);
    }

    /* JADX INFO: renamed from: a */
    public String m23102a(String str, String str2) {
        return this.f24050a.getString(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public void m23103a() {
        this.f24051b.apply();
    }

    /* JADX INFO: renamed from: c */
    public boolean m23112c(String str, float f10) {
        this.f24051b.putFloat(str, f10);
        return true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m23114c(String str, String str2) {
        this.f24051b.putString(str, str2);
        return true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m23113c(String str, int i10) {
        this.f24051b.putInt(str, i10);
        return true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m23115c(String str, boolean z10) {
        this.f24051b.putBoolean(str, z10);
        this.f24051b.apply();
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static C5032a m23099b() {
        if (f24048c == null) {
            synchronized (C5032a.class) {
                try {
                    if (f24048c == null) {
                        f24048c = new C5032a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f24048c;
    }

    /* JADX INFO: renamed from: b */
    public boolean m23108b(String str, int i10) {
        this.f24051b.putInt(str, i10);
        this.f24051b.apply();
        return true;
    }

    /* JADX INFO: renamed from: b */
    public boolean m23107b(String str, float f10) {
        this.f24051b.putFloat(str, f10);
        this.f24051b.apply();
        return true;
    }

    /* JADX INFO: renamed from: b */
    public boolean m23109b(String str, String str2) {
        this.f24051b.putString(str, str2);
        this.f24051b.apply();
        return true;
    }

    /* JADX INFO: renamed from: b */
    public boolean m23106b(String str) {
        if (!m23104a(str)) {
            return true;
        }
        this.f24051b.remove(str);
        this.f24051b.apply();
        return true;
    }
}
