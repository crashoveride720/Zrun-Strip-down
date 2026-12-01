package com.baidu.mshield.p095rp.p097c;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Base64;
import com.artillery.ctc.uitls.TimeConstants;
import com.baidu.mshield.p087ac.C4124F;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p095rp.p098d.C4155a;
import com.baidu.mshield.p095rp.p101f.C4158a;
import com.baidu.mshield.sharedpreferences.C4159a;
import com.baidu.mshield.utility.C4162a;
import com.iflytek.sparkchain.utils.DataUtil;
import com.umeng.analytics.pro.C11807bt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.mshield.rp.c.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4154a {

    /* JADX INFO: renamed from: a */
    public static C4154a f20695a;

    /* JADX INFO: renamed from: b */
    public a f20696b;

    /* JADX INFO: renamed from: c */
    public SQLiteDatabase f20697c;

    /* JADX INFO: renamed from: d */
    public Context f20698d;

    /* JADX INFO: renamed from: com.baidu.mshield.rp.c.a$a */
    public class a extends SQLiteOpenHelper {
        public a(C4154a c4154a, Context context) {
            super(context, "msre.db", (SQLiteDatabase.CursorFactory) null, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL("create table if not exists r(a integer primary key autoincrement, b text, c integer, e integer,f integer,h text, g integer, i integer, j text, d long);");
            sQLiteDatabase.execSQL("create table if not exists c(a integer primary key autoincrement, b text); ");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        }
    }

    public C4154a(Context context) {
        this.f20698d = context;
        this.f20696b = new a(this, context);
        C4159a.m18089a(context);
        m18061d();
    }

    /* JADX INFO: renamed from: a */
    public List<C4155a> m18056a(boolean z10, int i10) {
        String str;
        Cursor cursor;
        Cursor cursorQuery;
        ArrayList arrayList = new ArrayList();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z10) {
                str = "(d < (" + jCurrentTimeMillis + "-f*3600000) and f!= 0)";
            } else {
                str = "d<=" + (jCurrentTimeMillis - 259200000);
            }
            String str2 = str;
            try {
                try {
                    if (i10 == 2) {
                        cursorQuery = this.f20697c.query("r", null, str2, null, null, null, "d desc", "100");
                    } else {
                        int iM18134h = C4159a.m18089a(this.f20698d).m18134h();
                        C4134a.m17967b("sj-trigger report 3g limit" + Integer.toString(iM18134h));
                        cursorQuery = this.f20697c.query("r", null, str2, null, null, null, "d desc", Integer.toString(iM18134h));
                    }
                    cursor = cursorQuery;
                    if (cursor != null) {
                        while (cursor.moveToNext()) {
                            try {
                                C4155a c4155a = new C4155a();
                                c4155a.f20699a = cursor.getInt(cursor.getColumnIndex(C11807bt.f67018aB));
                                c4155a.f20700b = cursor.getString(cursor.getColumnIndex("b"));
                                c4155a.f20701c = cursor.getInt(cursor.getColumnIndex(C11807bt.f67028aL));
                                c4155a.f20703e = cursor.getLong(cursor.getColumnIndex("d"));
                                c4155a.f20704f = cursor.getInt(cursor.getColumnIndex("g"));
                                c4155a.f20705g = cursor.getInt(cursor.getColumnIndex("e"));
                                c4155a.f20706h = cursor.getInt(cursor.getColumnIndex("f"));
                                c4155a.f20707i = cursor.getInt(cursor.getColumnIndex(C11807bt.f67025aI));
                                c4155a.f20708j = cursor.getString(cursor.getColumnIndex("j"));
                                String string = cursor.getString(cursor.getColumnIndex(C11807bt.f67029aM));
                                try {
                                    string = new String(C4124F.getInstance().mo17926ad(Base64.decode(string, 0), "xVOTuxgN3lkRN2v4".getBytes(DataUtil.UTF8)));
                                } catch (Exception e10) {
                                    C4162a.m18186a(e10);
                                }
                                c4155a.f20702d = string;
                                arrayList.add(c4155a);
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    C4162a.m18186a(th);
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    return arrayList;
                                } catch (Throwable th3) {
                                    if (cursor == null) {
                                        throw th3;
                                    }
                                    try {
                                        cursor.close();
                                        throw th3;
                                    } catch (Throwable th4) {
                                        C4162a.m18186a(th4);
                                        throw th3;
                                    }
                                    return arrayList;
                                }
                            }
                        }
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                } catch (Throwable th5) {
                    C4162a.m18186a(th5);
                }
            } catch (Throwable th6) {
                th = th6;
                cursor = null;
            }
        } catch (Throwable th7) {
            C4162a.m18186a(th7);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public List<C4155a> m18058b(int i10) {
        String str;
        Cursor cursor;
        Cursor cursorQuery;
        ArrayList arrayList = new ArrayList();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C4159a c4159aM18089a = C4159a.m18089a(this.f20698d);
            int iM18095F = c4159aM18089a.m18095F() * TimeConstants.HOUR;
            if (i10 == 2) {
                str = "(d <= (" + jCurrentTimeMillis + "-e*3600000) or e=0 )";
            } else {
                str = "(d <= (" + jCurrentTimeMillis + "-e*3600000) or e=0 ) and (g!=2 or d<=" + (jCurrentTimeMillis - ((long) iM18095F)) + ")";
            }
            String str2 = str;
            try {
                try {
                    if (i10 == 2) {
                        cursorQuery = this.f20697c.query("r", null, str2, null, null, null, "d desc", Integer.toString(100));
                    } else {
                        cursorQuery = this.f20697c.query("r", null, str2, null, null, null, "d desc", Integer.toString(c4159aM18089a.m18134h()));
                    }
                    cursor = cursorQuery;
                    if (cursor != null) {
                        while (cursor.moveToNext()) {
                            try {
                                C4155a c4155a = new C4155a();
                                c4155a.f20699a = cursor.getInt(cursor.getColumnIndex(C11807bt.f67018aB));
                                c4155a.f20700b = cursor.getString(cursor.getColumnIndex("b"));
                                c4155a.f20701c = cursor.getInt(cursor.getColumnIndex(C11807bt.f67028aL));
                                c4155a.f20703e = cursor.getLong(cursor.getColumnIndex("d"));
                                c4155a.f20704f = cursor.getInt(cursor.getColumnIndex("g"));
                                c4155a.f20705g = cursor.getInt(cursor.getColumnIndex("e"));
                                c4155a.f20706h = cursor.getInt(cursor.getColumnIndex("f"));
                                c4155a.f20707i = cursor.getInt(cursor.getColumnIndex(C11807bt.f67025aI));
                                c4155a.f20708j = cursor.getString(cursor.getColumnIndex("j"));
                                String string = cursor.getString(cursor.getColumnIndex(C11807bt.f67029aM));
                                try {
                                    string = new String(C4124F.getInstance().mo17926ad(Base64.decode(string, 0), "xVOTuxgN3lkRN2v4".getBytes(DataUtil.UTF8)));
                                } catch (Exception e10) {
                                    C4162a.m18186a(e10);
                                }
                                c4155a.f20702d = string;
                                arrayList.add(c4155a);
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    C4162a.m18186a(th);
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    return arrayList;
                                } catch (Throwable th3) {
                                    if (cursor == null) {
                                        throw th3;
                                    }
                                    try {
                                        cursor.close();
                                        throw th3;
                                    } catch (Throwable th4) {
                                        C4162a.m18186a(th4);
                                        throw th3;
                                    }
                                    return arrayList;
                                }
                            }
                        }
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                } catch (Throwable th5) {
                    C4162a.m18186a(th5);
                }
            } catch (Throwable th6) {
                th = th6;
                cursor = null;
            }
        } catch (Throwable th7) {
            C4162a.m18186a(th7);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public List<C4155a> m18060c() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.f20697c.query("r", null, "i=5", null, null, null, "d desc", "100");
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        C4155a c4155a = new C4155a();
                        c4155a.f20699a = cursorQuery.getInt(cursorQuery.getColumnIndex(C11807bt.f67018aB));
                        c4155a.f20700b = cursorQuery.getString(cursorQuery.getColumnIndex("b"));
                        c4155a.f20701c = cursorQuery.getInt(cursorQuery.getColumnIndex(C11807bt.f67028aL));
                        c4155a.f20703e = cursorQuery.getLong(cursorQuery.getColumnIndex("d"));
                        c4155a.f20704f = cursorQuery.getInt(cursorQuery.getColumnIndex("g"));
                        c4155a.f20705g = cursorQuery.getInt(cursorQuery.getColumnIndex("e"));
                        c4155a.f20706h = cursorQuery.getInt(cursorQuery.getColumnIndex("f"));
                        c4155a.f20707i = cursorQuery.getInt(cursorQuery.getColumnIndex(C11807bt.f67025aI));
                        c4155a.f20708j = cursorQuery.getString(cursorQuery.getColumnIndex("j"));
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex(C11807bt.f67029aM));
                        try {
                            string = new String(C4124F.getInstance().mo17926ad(Base64.decode(string, 0), "xVOTuxgN3lkRN2v4".getBytes(DataUtil.UTF8)));
                        } catch (Exception e10) {
                            C4162a.m18186a(e10);
                        }
                        c4155a.f20702d = string;
                        arrayList.add(c4155a);
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable th2) {
                try {
                    C4162a.m18186a(th2);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } catch (Throwable th3) {
                    if (cursorQuery == null) {
                        throw th3;
                    }
                    try {
                        cursorQuery.close();
                        throw th3;
                    } catch (Throwable th4) {
                        C4162a.m18186a(th4);
                        throw th3;
                    }
                }
            }
        } catch (Throwable th5) {
            C4162a.m18186a(th5);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final void m18061d() {
        try {
            this.f20697c = this.f20696b.getWritableDatabase();
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public long m18054a(C4155a c4155a) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("b", c4155a.f20700b);
            contentValues.put(C11807bt.f67028aL, Integer.valueOf(c4155a.f20701c));
            contentValues.put("d", Long.valueOf(c4155a.f20703e));
            contentValues.put("e", Integer.valueOf(c4155a.f20705g));
            contentValues.put("g", Integer.valueOf(c4155a.f20704f));
            contentValues.put("f", Integer.valueOf(c4155a.f20706h));
            contentValues.put(C11807bt.f67025aI, Integer.valueOf(c4155a.f20707i));
            contentValues.put("j", c4155a.f20708j);
            String strEncodeToString = c4155a.f20702d;
            try {
                strEncodeToString = Base64.encodeToString(C4124F.getInstance().mo17927ae(strEncodeToString.getBytes(), "xVOTuxgN3lkRN2v4".getBytes(DataUtil.UTF8)), 0);
            } catch (Exception e10) {
                C4162a.m18186a(e10);
            }
            contentValues.put(C11807bt.f67029aM, strEncodeToString);
            try {
                return this.f20697c.insert("r", null, contentValues);
            } catch (Throwable th2) {
                C4162a.m18186a(th2);
                return -1L;
            }
        } catch (Throwable th3) {
            C4162a.m18186a(th3);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m18059b(String str) {
        boolean z10 = true;
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.f20697c.query(C11807bt.f67028aL, null, "b=?", new String[]{str}, null, null, null);
                if (cursorQuery != null && cursorQuery.getCount() > 0) {
                    z10 = false;
                }
                if (cursorQuery == null) {
                    return z10;
                }
                cursorQuery.close();
                return z10;
            } catch (Throwable th2) {
                C4162a.m18186a(th2);
                return true;
            }
        } catch (Throwable th3) {
            try {
                C4162a.m18186a(th3);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return true;
            } catch (Throwable th4) {
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                        throw th4;
                    } catch (Throwable th5) {
                        C4162a.m18186a(th5);
                        throw th4;
                    }
                }
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public int m18057b() {
        Cursor cursorQuery = null;
        int count = 0;
        try {
            try {
                cursorQuery = this.f20697c.query("r", null, null, null, null, null, null, null);
                if (cursorQuery != null) {
                    count = cursorQuery.getCount();
                }
                if (cursorQuery == null) {
                    return count;
                }
                cursorQuery.close();
                return count;
            } catch (Throwable th2) {
                C4162a.m18186a(th2);
                return count;
            }
        } catch (Throwable th3) {
            try {
                C4162a.m18186a(th3);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return count;
            } catch (Throwable th4) {
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                        throw th4;
                    } catch (Throwable th5) {
                        C4162a.m18186a(th5);
                        throw th4;
                    }
                }
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public long m18055a(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("b", str);
        try {
            return this.f20697c.insert(C11807bt.f67028aL, null, contentValues);
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
            return -1L;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m18052a(int i10) {
        try {
            return this.f20697c.delete("r", "a=?", new String[]{i10 + ""});
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
            return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m18053a(List<Integer> list) {
        int iM18052a = -1;
        try {
            this.f20697c.beginTransaction();
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                iM18052a = m18052a(it.next().intValue());
                if (iM18052a <= 0) {
                    C4158a.f20713a = System.currentTimeMillis();
                }
            }
            this.f20697c.setTransactionSuccessful();
            try {
                this.f20697c.endTransaction();
            } catch (Throwable th2) {
                C4162a.m18186a(th2);
                C4158a.f20713a = System.currentTimeMillis();
            }
        } catch (Throwable th3) {
            try {
                C4162a.m18186a(th3);
                C4158a.f20713a = System.currentTimeMillis();
            } finally {
                try {
                    this.f20697c.endTransaction();
                } catch (Throwable th4) {
                    C4162a.m18186a(th4);
                    C4158a.f20713a = System.currentTimeMillis();
                }
            }
        }
        return iM18052a;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C4154a m18050a(Context context) {
        try {
            if (f20695a == null) {
                f20695a = new C4154a(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f20695a;
    }

    /* JADX INFO: renamed from: a */
    public int m18051a() {
        C4159a c4159aM18089a = C4159a.m18089a(this.f20698d);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            return this.f20697c.delete("r", "(d <= ? or (d < (" + jCurrentTimeMillis + "-f*3600000) and f!= 0)) and b != '1001001'and i != 5 ", new String[]{String.valueOf(jCurrentTimeMillis - ((long) (c4159aM18089a.m18098I() * TimeConstants.DAY)))});
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
            return -1;
        }
    }
}
