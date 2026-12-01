package com.umeng.analytics.pro;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.umeng.analytics.pro.h */
/* JADX INFO: loaded from: classes3.dex */
class C11871h extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: b */
    private static Context f67533b;

    /* JADX INFO: renamed from: a */
    private String f67534a;

    /* JADX INFO: renamed from: com.umeng.analytics.pro.h$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C11871h f67535a = new C11871h(C11871h.f67533b, C11873j.m65069b(C11871h.f67533b), C11870g.f67467b, null, 2);

        private a() {
        }
    }

    private C11871h(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i10) {
        super(context, TextUtils.isEmpty(str) ? C11870g.f67467b : str, cursorFactory, i10);
        this.f67534a = null;
        m65057a();
    }

    /* JADX INFO: renamed from: b */
    private void m65052b(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f67534a = "create table if not exists __et(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __et(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    private void m65053c(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f67534a = "create table if not exists __sd(id INTEGER primary key autoincrement, __ii TEXT unique, __a TEXT, __b TEXT, __c TEXT, __d TEXT, __e TEXT, __f TEXT, __g TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __sd(id INTEGER primary key autoincrement, __ii TEXT unique, __a TEXT, __b TEXT, __c TEXT, __d TEXT, __e TEXT, __f TEXT, __g TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    private void m65054d(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f67534a = "create table if not exists __is(id INTEGER primary key autoincrement, __ii TEXT unique, __e TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __is(id INTEGER primary key autoincrement, __ii TEXT unique, __e TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    private void m65055e(SQLiteDatabase sQLiteDatabase) {
        if (!C11873j.m65067a(sQLiteDatabase, C11870g.d.f67508a, "__av")) {
            C11873j.m65066a(sQLiteDatabase, C11870g.d.f67508a, "__sp", "TEXT");
            C11873j.m65066a(sQLiteDatabase, C11870g.d.f67508a, "__pp", "TEXT");
            C11873j.m65066a(sQLiteDatabase, C11870g.d.f67508a, "__av", "TEXT");
            C11873j.m65066a(sQLiteDatabase, C11870g.d.f67508a, "__vc", "TEXT");
        }
        if (!C11873j.m65067a(sQLiteDatabase, C11870g.b.f67482a, "__av")) {
            C11873j.m65066a(sQLiteDatabase, C11870g.b.f67482a, "__av", "TEXT");
            C11873j.m65066a(sQLiteDatabase, C11870g.b.f67482a, "__vc", "TEXT");
        }
        if (C11873j.m65067a(sQLiteDatabase, C11870g.a.f67471a, "__av")) {
            return;
        }
        C11873j.m65066a(sQLiteDatabase, C11870g.a.f67471a, "__av", "TEXT");
        C11873j.m65066a(sQLiteDatabase, C11870g.a.f67471a, "__vc", "TEXT");
    }

    /* JADX INFO: renamed from: f */
    private void m65056f(SQLiteDatabase sQLiteDatabase) {
        m65050a(sQLiteDatabase, C11870g.d.f67508a);
        m65050a(sQLiteDatabase, C11870g.b.f67482a);
        m65050a(sQLiteDatabase, C11870g.a.f67471a);
        m65057a();
    }

    /* JADX INFO: renamed from: a */
    public void m65057a() {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (!C11873j.m65068a(C11870g.d.f67508a, writableDatabase)) {
                m65053c(writableDatabase);
            }
            if (!C11873j.m65068a(C11870g.c.f67495a, writableDatabase)) {
                m65054d(writableDatabase);
            }
            if (!C11873j.m65068a(C11870g.b.f67482a, writableDatabase)) {
                m65052b(writableDatabase);
            }
            if (C11873j.m65068a(C11870g.a.f67471a, writableDatabase)) {
                return;
            }
            m65049a(writableDatabase);
        } catch (Exception unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            try {
                try {
                    sQLiteDatabase.beginTransaction();
                    m65053c(sQLiteDatabase);
                    m65054d(sQLiteDatabase);
                    m65052b(sQLiteDatabase);
                    m65049a(sQLiteDatabase);
                    sQLiteDatabase.setTransactionSuccessful();
                    sQLiteDatabase.endTransaction();
                } catch (Throwable unused) {
                }
            } catch (Throwable th2) {
                if (sQLiteDatabase != null) {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Throwable unused2) {
                    }
                }
                throw th2;
            }
        } catch (SQLiteDatabaseCorruptException unused3) {
            C11873j.m65065a(f67533b);
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.endTransaction();
        } catch (Throwable unused4) {
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.endTransaction();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        if (i11 <= i10 || i10 != 1) {
            return;
        }
        try {
            try {
                m65055e(sQLiteDatabase);
            } catch (Exception unused) {
                m65056f(sQLiteDatabase);
            }
        } catch (Exception unused2) {
            m65055e(sQLiteDatabase);
        }
    }

    private C11871h(Context context, String str, String str2, SQLiteDatabase.CursorFactory cursorFactory, int i10) {
        this(new C11867e(context, str), str2, cursorFactory, i10);
    }

    /* JADX INFO: renamed from: a */
    public static C11871h m65048a(Context context) {
        if (f67533b == null) {
            f67533b = context.getApplicationContext();
        }
        return a.f67535a;
    }

    /* JADX INFO: renamed from: a */
    private void m65049a(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f67534a = "create table if not exists __er(id INTEGER primary key autoincrement, __i TEXT, __a TEXT, __t INTEGER, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __er(id INTEGER primary key autoincrement, __i TEXT, __a TEXT, __t INTEGER, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m65050a(SQLiteDatabase sQLiteDatabase, String str) {
        try {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
        } catch (SQLException unused) {
        }
    }
}
