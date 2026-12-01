package com.baidu.tts;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: renamed from: com.baidu.tts.e1 */
/* JADX INFO: loaded from: classes3.dex */
public class C8009e1 {

    /* JADX INFO: renamed from: a */
    public C8065m3 f38748a;

    /* JADX INFO: renamed from: b */
    public C8016f1 f38749b;

    /* JADX INFO: renamed from: c */
    public ReadWriteLock f38750c;

    /* JADX INFO: renamed from: d */
    public Lock f38751d;

    /* JADX INFO: renamed from: e */
    public Lock f38752e;

    public C8009e1(C8065m3 c8065m3) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f38750c = reentrantReadWriteLock;
        this.f38751d = reentrantReadWriteLock.writeLock();
        this.f38752e = this.f38750c.readLock();
        this.f38748a = c8065m3;
        this.f38749b = new C8016f1(this.f38748a.m43000b());
    }

    /* JADX INFO: renamed from: a */
    public List<Map<String, String>> m42894a(String str, String[] strArr) {
        ArrayList arrayList;
        this.f38752e.lock();
        SQLiteDatabase readableDatabase = null;
        try {
            try {
                try {
                    arrayList = new ArrayList();
                    try {
                        readableDatabase = this.f38749b.getReadableDatabase();
                        Cursor cursorRawQuery = readableDatabase.rawQuery(str, strArr);
                        if (cursorRawQuery != null) {
                            if (cursorRawQuery.moveToFirst()) {
                                String[] columnNames = cursorRawQuery.getColumnNames();
                                do {
                                    HashMap map = new HashMap();
                                    for (String str2 : columnNames) {
                                        map.put(str2, cursorRawQuery.getString(cursorRawQuery.getColumnIndex(str2)));
                                    }
                                    arrayList.add(map);
                                } while (cursorRawQuery.moveToNext());
                            }
                            cursorRawQuery.close();
                        }
                    } catch (Exception e10) {
                        e = e10;
                        e.printStackTrace();
                        if (readableDatabase != null) {
                        }
                        this.f38752e.unlock();
                        return arrayList;
                    }
                } catch (Exception e11) {
                    e = e11;
                    arrayList = null;
                }
                readableDatabase.close();
                this.f38752e.unlock();
                return arrayList;
            } catch (Throwable th2) {
                if (readableDatabase != null) {
                    readableDatabase.close();
                }
                throw th2;
            }
        } catch (Throwable th3) {
            this.f38752e.unlock();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: b */
    public Map<String, String> m42899b(String str, String[] strArr) {
        this.f38752e.lock();
        try {
            SQLiteDatabase readableDatabase = this.f38749b.getReadableDatabase();
            HashMap map = null;
            try {
                try {
                    Cursor cursorRawQuery = readableDatabase.rawQuery(str, strArr);
                    if (cursorRawQuery != null) {
                        if (cursorRawQuery.moveToFirst()) {
                            HashMap map2 = new HashMap();
                            try {
                                for (String str2 : cursorRawQuery.getColumnNames()) {
                                    map2.put(str2, cursorRawQuery.getString(cursorRawQuery.getColumnIndex(str2)));
                                }
                                map = map2;
                            } catch (Exception e10) {
                                e = e10;
                                map = map2;
                                e.printStackTrace();
                                if (readableDatabase != null) {
                                }
                                this.f38752e.unlock();
                                return map;
                            }
                        }
                        cursorRawQuery.close();
                    }
                } catch (Exception e11) {
                    e = e11;
                }
                readableDatabase.close();
                this.f38752e.unlock();
                return map;
            } catch (Throwable th2) {
                if (readableDatabase != null) {
                    readableDatabase.close();
                }
                throw th2;
            }
        } catch (Throwable th3) {
            this.f38752e.unlock();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: a */
    public Map<String, String> m42895a(String str) {
        return m42899b("select * from speechModel where id=?", new String[]{str});
    }

    /* JADX INFO: renamed from: a */
    public void m42897a(String str, String str2, String str3) {
        SQLiteDatabase writableDatabase = this.f38749b.getWritableDatabase();
        if (writableDatabase != null) {
            StringBuffer stringBuffer = new StringBuffer("alter table ");
            stringBuffer.append(str);
            stringBuffer.append(" add ");
            stringBuffer.append(str2);
            stringBuffer.append(" ");
            stringBuffer.append(str3);
            writableDatabase.execSQL(stringBuffer.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m42898a(String str, String str2) {
        boolean z10 = false;
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = this.f38749b.getWritableDatabase().rawQuery("select * from sqlite_master where name = ? and sql like ?", new String[]{str, "%" + str2 + "%"});
            if (cursorRawQuery != null && cursorRawQuery.moveToFirst()) {
                z10 = true;
            }
            if (cursorRawQuery == null || cursorRawQuery.isClosed()) {
                return z10;
            }
        } catch (Exception unused) {
            if (cursorRawQuery != null && !cursorRawQuery.isClosed()) {
            }
            return z10;
        } catch (Throwable th2) {
            if (cursorRawQuery != null && !cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
            throw th2;
        }
        cursorRawQuery.close();
        return z10;
    }

    /* JADX INFO: renamed from: a */
    public void m42896a(String str, int i10) {
        this.f38751d.lock();
        try {
            String[] strArr = {str, String.valueOf(i10)};
            SQLiteDatabase writableDatabase = this.f38749b.getWritableDatabase();
            try {
                writableDatabase.execSQL("replace into fsFileInfo (absPath,state) values (?, ?)", strArr);
                writableDatabase.close();
                this.f38751d.unlock();
            } catch (Throwable th2) {
                writableDatabase.close();
                throw th2;
            }
        } catch (Throwable th3) {
            this.f38751d.unlock();
            throw th3;
        }
    }
}
