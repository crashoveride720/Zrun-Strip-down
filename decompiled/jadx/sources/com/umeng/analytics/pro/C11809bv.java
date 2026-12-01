package com.umeng.analytics.pro;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteOpenHelper;
import com.umeng.commonsdk.debug.UMRTLog;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bv */
/* JADX INFO: loaded from: classes3.dex */
public class C11809bv extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: b */
    private static final Object f67163b = new Object();

    /* JADX INFO: renamed from: c */
    private static C11809bv f67164c = null;

    /* JADX INFO: renamed from: d */
    private static final String f67165d = "CREATE TABLE IF NOT EXISTS stf(_id INTEGER PRIMARY KEY AUTOINCREMENT, _tp TEXT, _hd TEXT, _bd TEXT, _ts TEXT, _uuid TEXT, _re1 TEXT, _re2 TEXT)";

    /* JADX INFO: renamed from: e */
    private static final String f67166e = "DROP TABLE IF EXISTS stf";

    /* JADX INFO: renamed from: f */
    private static final String f67167f = "DELETE FROM stf WHERE _id IN( SELECT _id FROM stf ORDER BY _id LIMIT 1)";

    /* JADX INFO: renamed from: a */
    private final Context f67168a;

    private C11809bv(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i10) {
        super(context, str, cursorFactory, i10);
        this.f67168a = context;
    }

    /* JADX INFO: renamed from: d */
    private void m64796d() {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase == null || !writableDatabase.isOpen()) {
                return;
            }
            try {
                writableDatabase.execSQL(f67167f);
            } catch (Throwable unused) {
            }
            writableDatabase.close();
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    public C11810bw m64798a(String str) {
        Cursor cursorM64797a;
        C11810bw c11810bw = null;
        try {
            cursorM64797a = m64797a(str, new String[]{C11811bx.f67183i, C11811bx.f67179e, C11811bx.f67180f, C11811bx.f67181g, C11811bx.f67184j, C11811bx.f67185k}, null, null, null, null, null, "1");
            if (cursorM64797a != null) {
                try {
                    if (cursorM64797a.moveToFirst()) {
                        C11810bw c11810bw2 = new C11810bw();
                        try {
                            c11810bw2.f67169a = cursorM64797a.getString(0);
                            c11810bw2.f67170b = cursorM64797a.getString(1);
                            String string = cursorM64797a.getString(2);
                            String string2 = cursorM64797a.getString(3);
                            c11810bw2.f67171c = C11874k.m65073a(this.f67168a).m65099d(string);
                            c11810bw2.f67172d = C11874k.m65073a(this.f67168a).m65099d(string2);
                            c11810bw2.f67173e = cursorM64797a.getString(4);
                            c11810bw2.f67174f = cursorM64797a.getString(5);
                            c11810bw = c11810bw2;
                        } catch (Throwable unused) {
                            c11810bw = c11810bw2;
                            try {
                                m64796d();
                                return c11810bw;
                            } finally {
                                if (cursorM64797a != null) {
                                    cursorM64797a.close();
                                }
                            }
                        }
                    }
                } catch (Throwable unused2) {
                }
            }
            if (cursorM64797a != null) {
                cursorM64797a.close();
            }
            return c11810bw;
        } catch (Throwable unused3) {
            cursorM64797a = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m64803b(String str) {
        SQLiteDatabase writableDatabase;
        Cursor cursorQuery = null;
        try {
            writableDatabase = getWritableDatabase();
            if (writableDatabase != null) {
                try {
                    if (writableDatabase.isOpen()) {
                        cursorQuery = writableDatabase.query(str, null, null, null, null, null, null, null);
                    }
                } catch (Throwable unused) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    if (writableDatabase == null) {
                        return false;
                    }
                }
            }
            if (cursorQuery != null && cursorQuery.getCount() > 0) {
                cursorQuery.close();
                if (writableDatabase != null) {
                    writableDatabase.close();
                }
                return true;
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            if (writableDatabase == null) {
                return false;
            }
            writableDatabase.close();
            return false;
        } catch (Throwable unused2) {
            writableDatabase = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m64804c() {
        return !m64803b(C11811bx.f67177c);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        m64795b(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }

    /* JADX INFO: renamed from: b */
    public void m64802b() {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase == null || !writableDatabase.isOpen()) {
                return;
            }
            writableDatabase.close();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    private void m64795b(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL(f67165d);
        } catch (SQLiteDatabaseCorruptException unused) {
            m64794a(sQLiteDatabase);
        } catch (Throwable th2) {
            UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> [有状态]创建二级缓存数据库失败: " + th2.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static C11809bv m64793a(Context context) {
        C11809bv c11809bv;
        synchronized (f67163b) {
            try {
                if (f67164c == null) {
                    f67164c = new C11809bv(context, C11811bx.f67176b, null, 1);
                }
                c11809bv = f67164c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c11809bv;
    }

    /* JADX INFO: renamed from: a */
    private void m64794a(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL(f67166e);
            sQLiteDatabase.execSQL(f67165d);
        } catch (SQLException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m64799a(String str, ContentValues contentValues) {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase == null || !writableDatabase.isOpen()) {
                return;
            }
            try {
                writableDatabase.beginTransaction();
                writableDatabase.insert(str, null, contentValues);
                writableDatabase.setTransactionSuccessful();
                UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> [有状态]插入二级缓存数据记录 成功。");
            } catch (Throwable unused) {
            }
            writableDatabase.endTransaction();
            writableDatabase.close();
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m64801a(String str, String str2, String[] strArr) {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase == null || !writableDatabase.isOpen()) {
                return;
            }
            try {
                writableDatabase.beginTransaction();
                writableDatabase.delete(str, str2, strArr);
                writableDatabase.setTransactionSuccessful();
            } catch (Throwable unused) {
            }
            writableDatabase.endTransaction();
            writableDatabase.close();
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static final int m64792a() {
        return 1;
    }

    /* JADX INFO: renamed from: a */
    public void m64800a(String str, String str2) {
        m64801a(str, "_uuid=?", new String[]{str2});
    }

    /* JADX INFO: renamed from: a */
    public Cursor m64797a(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase == null || !writableDatabase.isOpen()) {
                return null;
            }
            return writableDatabase.query(str, strArr, str2, strArr2, str3, str4, str5, str6);
        } catch (Throwable unused) {
            return null;
        }
    }
}
