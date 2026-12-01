package com.baidu.mshield.p102x0.p107f;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.baidu.mshield.p102x0.p104d.C4176a;
import com.baidu.mshield.p102x0.p104d.C4179d;
import com.umeng.analytics.pro.C11807bt;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.mshield.x0.f.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4189a {

    /* JADX INFO: renamed from: a */
    public static C4189a f20804a;

    /* JADX INFO: renamed from: d */
    public a f20807d;

    /* JADX INFO: renamed from: e */
    public SQLiteDatabase f20808e;

    /* JADX INFO: renamed from: b */
    public String f20805b = "msvolcano.db";

    /* JADX INFO: renamed from: c */
    public int f20806c = 1;

    /* JADX INFO: renamed from: f */
    public String f20809f = "msal";

    /* JADX INFO: renamed from: g */
    public String f20810g = "CREATE TABLE IF NOT EXISTS " + this.f20809f + "(a TEXT PRIMARY KEY ON CONFLICT ABORT,b INTEGER,c TEXT)";

    /* JADX INFO: renamed from: com.baidu.mshield.x0.f.a$a */
    public class a extends SQLiteOpenHelper {
        public a(Context context) {
            super(context, C4189a.this.f20805b, (SQLiteDatabase.CursorFactory) null, C4189a.this.f20806c);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                sQLiteDatabase.execSQL(C4189a.this.f20810g);
            } catch (Throwable th2) {
                C4179d.m18270a(th2);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        }
    }

    public C4189a(Context context) {
        try {
            context.getApplicationContext();
            a aVar = new a(context.getApplicationContext());
            this.f20807d = aVar;
            this.f20808e = aVar.getWritableDatabase();
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007b A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:35:0x0081  */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public C4176a m18329a(String str) {
        Cursor cursorQuery;
        C4176a c4176a;
        boolean zIsClosed;
        C4176a c4176a2 = null;
        if (this.f20808e != null) {
            try {
                String strM18276b = C4179d.m18276b(str);
                if (!TextUtils.isEmpty(strM18276b)) {
                    cursorQuery = this.f20808e.query(this.f20809f, null, "a=?", new String[]{strM18276b}, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.getCount() > 0) {
                                while (cursorQuery.moveToNext()) {
                                    c4176a = new C4176a();
                                    try {
                                        c4176a.f20773a = C4179d.m18258a(cursorQuery.getString(cursorQuery.getColumnIndex(C11807bt.f67018aB)));
                                        c4176a.f20774b = cursorQuery.getInt(cursorQuery.getColumnIndex("b"));
                                        c4176a.f20775c = Long.parseLong(cursorQuery.getString(cursorQuery.getColumnIndex(C11807bt.f67028aL)));
                                        c4176a2 = c4176a;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        try {
                                            C4179d.m18270a(th);
                                            if (cursorQuery != null) {
                                                return c4176a;
                                            }
                                            if (!zIsClosed) {
                                                return c4176a;
                                            }
                                            c4176a2 = c4176a;
                                            return c4176a2;
                                        } finally {
                                            if (cursorQuery != null && !cursorQuery.isClosed()) {
                                                cursorQuery.close();
                                            }
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            c4176a = c4176a2;
                            C4179d.m18270a(th);
                            if (cursorQuery != null) {
                                return c4176a;
                            }
                            if (!zIsClosed) {
                                return c4176a;
                            }
                            c4176a2 = c4176a;
                            return c4176a2;
                        }
                    }
                    if (cursorQuery == null || cursorQuery.isClosed()) {
                        return c4176a2;
                    }
                    return c4176a2;
                }
            } catch (Throwable th4) {
                th = th4;
                cursorQuery = null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m18331b(String str) {
        SQLiteDatabase sQLiteDatabase = this.f20808e;
        boolean z10 = false;
        if (sQLiteDatabase == null) {
            return false;
        }
        Cursor cursorQuery = null;
        try {
            cursorQuery = sQLiteDatabase.query(this.f20809f, null, "a=?", new String[]{str}, null, null, null);
            if (cursorQuery != null && cursorQuery.getCount() > 0) {
                z10 = true;
            }
            if (cursorQuery == null || cursorQuery.isClosed()) {
                return z10;
            }
        } catch (Throwable th2) {
            try {
                C4179d.m18270a(th2);
                return z10;
            } finally {
                if (cursorQuery != null && !cursorQuery.isClosed()) {
                    cursorQuery.close();
                }
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C4189a m18325a(Context context) {
        try {
            if (f20804a == null) {
                f20804a = new C4189a(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f20804a;
    }

    /* JADX INFO: renamed from: a */
    public int m18328a(C4176a c4176a) {
        if (c4176a != null && this.f20808e != null) {
            try {
                String strM18276b = C4179d.m18276b(c4176a.f20773a);
                if (!TextUtils.isEmpty(strM18276b)) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(C11807bt.f67018aB, strM18276b);
                    contentValues.put("b", Integer.valueOf(c4176a.f20774b));
                    contentValues.put(C11807bt.f67028aL, Long.valueOf(c4176a.f20775c));
                    boolean zM18331b = m18331b(strM18276b);
                    SQLiteDatabase sQLiteDatabase = this.f20808e;
                    if (zM18331b) {
                        return sQLiteDatabase.update(this.f20809f, contentValues, "a= ?", new String[]{strM18276b});
                    }
                    return (int) sQLiteDatabase.insert(this.f20809f, null, contentValues);
                }
            } catch (Throwable th2) {
                C4179d.m18270a(th2);
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public List<C4176a> m18330a() {
        Cursor cursorQuery = null;
        if (this.f20808e == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            cursorQuery = this.f20808e.query(this.f20809f, null, null, null, null, null, "b DESC");
            if (cursorQuery != null && cursorQuery.getCount() > 0) {
                while (cursorQuery.moveToNext()) {
                    C4176a c4176a = new C4176a();
                    c4176a.f20773a = C4179d.m18258a(cursorQuery.getString(cursorQuery.getColumnIndex(C11807bt.f67018aB)));
                    c4176a.f20774b = cursorQuery.getInt(cursorQuery.getColumnIndex("b"));
                    c4176a.f20775c = Long.parseLong(cursorQuery.getString(cursorQuery.getColumnIndex(C11807bt.f67028aL)));
                    arrayList.add(c4176a);
                }
            }
            if (cursorQuery != null && !cursorQuery.isClosed()) {
            }
        } catch (Throwable th2) {
            try {
                C4179d.m18270a(th2);
            } finally {
                if (cursorQuery != null && !cursorQuery.isClosed()) {
                    cursorQuery.close();
                }
            }
        }
        return arrayList;
    }
}
