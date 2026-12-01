package com.baidu.navisdk.util.p167db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: renamed from: com.baidu.navisdk.util.db.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7304b {

    /* JADX INFO: renamed from: a */
    private static SQLiteDatabase f34856a;

    /* JADX INFO: renamed from: b */
    private static C7303a f34857b;

    /* JADX INFO: renamed from: c */
    private static final Object f34858c = new Object();

    /* JADX INFO: renamed from: d */
    private static int f34859d;

    private C7304b() {
    }

    /* JADX INFO: renamed from: a */
    public static void m38354a() {
        synchronized (f34858c) {
            try {
                int i10 = f34859d - 1;
                f34859d = i10;
                if (i10 <= 0) {
                    f34859d = 0;
                    SQLiteDatabase sQLiteDatabase = f34856a;
                    if (sQLiteDatabase != null) {
                        sQLiteDatabase.close();
                        f34856a = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static SQLiteDatabase m38356b() {
        return f34856a;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m38357c() {
        C7303a c7303a;
        try {
            synchronized (f34858c) {
                try {
                    if (f34856a == null && (c7303a = f34857b) != null) {
                        f34856a = c7303a.getWritableDatabase();
                    }
                    f34859d++;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m38355a(Context context) {
        if (f34857b == null) {
            f34857b = new C7303a(context);
        }
    }
}
