package com.umeng.analytics.pro;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.umeng.analytics.pro.i */
/* JADX INFO: loaded from: classes3.dex */
class C11872i {

    /* JADX INFO: renamed from: b */
    private static SQLiteOpenHelper f67536b;

    /* JADX INFO: renamed from: d */
    private static Context f67537d;

    /* JADX INFO: renamed from: a */
    private AtomicInteger f67538a;

    /* JADX INFO: renamed from: c */
    private SQLiteDatabase f67539c;

    /* JADX INFO: renamed from: com.umeng.analytics.pro.i$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C11872i f67540a = new C11872i();

        private a() {
        }
    }

    private C11872i() {
        this.f67538a = new AtomicInteger();
    }

    /* JADX INFO: renamed from: a */
    public synchronized SQLiteDatabase m65060a() {
        try {
            if (this.f67538a.incrementAndGet() == 1) {
                this.f67539c = f67536b.getWritableDatabase();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f67539c;
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m65061b() {
        try {
            if (this.f67538a.decrementAndGet() == 0) {
                this.f67539c.close();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static C11872i m65059a(Context context) {
        if (f67537d == null && context != null) {
            Context applicationContext = context.getApplicationContext();
            f67537d = applicationContext;
            f67536b = C11871h.m65048a(applicationContext);
        }
        return a.f67540a;
    }
}
