package com.umeng.analytics.process;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.umeng.analytics.process.c */
/* JADX INFO: loaded from: classes3.dex */
class C11897c {

    /* JADX INFO: renamed from: a */
    private static C11897c f67802a;

    /* JADX INFO: renamed from: b */
    private ConcurrentHashMap<String, a> f67803b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c */
    private Context f67804c;

    private C11897c() {
    }

    /* JADX INFO: renamed from: a */
    public static C11897c m65263a(Context context) {
        if (f67802a == null) {
            synchronized (C11897c.class) {
                try {
                    if (f67802a == null) {
                        f67802a = new C11897c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        C11897c c11897c = f67802a;
        c11897c.f67804c = context;
        return c11897c;
    }

    /* JADX INFO: renamed from: c */
    private a m65264c(String str) {
        if (this.f67803b.get(str) != null) {
            return this.f67803b.get(str);
        }
        a aVarM65267a = a.m65267a(this.f67804c, str);
        this.f67803b.put(str, aVarM65267a);
        return aVarM65267a;
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m65266b(String str) {
        m65264c(str).m65269b();
    }

    /* JADX INFO: renamed from: com.umeng.analytics.process.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private AtomicInteger f67805a = new AtomicInteger();

        /* JADX INFO: renamed from: b */
        private SQLiteOpenHelper f67806b;

        /* JADX INFO: renamed from: c */
        private SQLiteDatabase f67807c;

        private a() {
        }

        /* JADX INFO: renamed from: a */
        public synchronized SQLiteDatabase m65268a() {
            try {
                if (this.f67805a.incrementAndGet() == 1) {
                    this.f67807c = this.f67806b.getWritableDatabase();
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return this.f67807c;
        }

        /* JADX INFO: renamed from: b */
        public synchronized void m65269b() {
            try {
                if (this.f67805a.decrementAndGet() == 0) {
                    this.f67807c.close();
                }
            } catch (Throwable unused) {
            }
        }

        /* JADX INFO: renamed from: a */
        public static a m65267a(Context context, String str) {
            Context appContext = UMGlobalContext.getAppContext(context);
            a aVar = new a();
            aVar.f67806b = C11896b.m65259a(appContext, str);
            return aVar;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized SQLiteDatabase m65265a(String str) {
        return m65264c(str).m65268a();
    }
}
