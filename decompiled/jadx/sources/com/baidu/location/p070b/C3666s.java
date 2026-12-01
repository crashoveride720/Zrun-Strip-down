package com.baidu.location.p070b;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.location.ServiceC3747f;

/* JADX INFO: renamed from: com.baidu.location.b.s */
/* JADX INFO: loaded from: classes2.dex */
public class C3666s {

    /* JADX INFO: renamed from: a */
    private static Object f17307a = new Object();

    /* JADX INFO: renamed from: b */
    private static C3666s f17308b;

    /* JADX INFO: renamed from: c */
    private SharedPreferences f17309c;

    /* JADX INFO: renamed from: d */
    private SharedPreferences f17310d = null;

    public C3666s() {
        this.f17309c = null;
        if (ServiceC3747f.getServiceContext() != null) {
            this.f17309c = m16033a(ServiceC3747f.getServiceContext());
        }
    }

    /* JADX INFO: renamed from: a */
    public static C3666s m16034a() {
        C3666s c3666s;
        synchronized (f17307a) {
            try {
                if (f17308b == null) {
                    f17308b = new C3666s();
                }
                c3666s = f17308b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c3666s;
    }

    /* JADX INFO: renamed from: b */
    public SharedPreferences m16037b(Context context) {
        if (this.f17310d == null && context != null) {
            try {
                this.f17310d = context.getSharedPreferences("MapCoreServicePregck", 0);
            } catch (Exception e10) {
                e10.printStackTrace();
                this.f17310d = null;
            }
        }
        return this.f17310d;
    }

    /* JADX INFO: renamed from: a */
    public static SharedPreferences m16033a(Context context) {
        if (context != null) {
            try {
                return context.getSharedPreferences("MapCoreServicePreIA", 0);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public synchronized long m16035a(String str, long j10) {
        SharedPreferences sharedPreferences = this.f17309c;
        if (sharedPreferences != null) {
            try {
                j10 = sharedPreferences.getLong(str, j10);
            } catch (Exception unused) {
            }
        }
        return j10;
    }

    /* JADX INFO: renamed from: a */
    public synchronized String m16036a(String str, String str2) {
        SharedPreferences sharedPreferences = this.f17309c;
        if (sharedPreferences != null) {
            try {
                str2 = sharedPreferences.getString(str, str2);
            } catch (Exception unused) {
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m16038b(String str, long j10) {
        SharedPreferences sharedPreferences = this.f17309c;
        if (sharedPreferences != null) {
            try {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putLong(str, j10);
                editorEdit.commit();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m16039b(String str, String str2) {
        SharedPreferences sharedPreferences = this.f17309c;
        if (sharedPreferences != null) {
            try {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(str, str2);
                editorEdit.commit();
            } catch (Exception unused) {
            }
        }
    }
}
