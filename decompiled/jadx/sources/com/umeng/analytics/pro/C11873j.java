package com.umeng.analytics.pro;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.umeng.analytics.pro.j */
/* JADX INFO: loaded from: classes3.dex */
public class C11873j {
    /* JADX INFO: renamed from: a */
    public static boolean m65068a(String str, SQLiteDatabase sQLiteDatabase) {
        boolean z10 = false;
        if (str == null) {
            return false;
        }
        Cursor cursorQuery = null;
        try {
            cursorQuery = sQLiteDatabase.query("sqlite_master", new String[]{"count(*)"}, "type=? and name=?", new String[]{"table", str.trim()}, null, null, null, null);
            if (cursorQuery.moveToNext() && cursorQuery.getInt(0) > 0) {
                z10 = true;
            }
            cursorQuery.close();
            return z10;
        } catch (Exception unused) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return false;
        } catch (Throwable th2) {
            if (cursorQuery == null) {
                throw th2;
            }
            cursorQuery.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static List<String> m65070b(List<String> list) {
        ArrayList arrayList = new ArrayList();
        try {
            for (String str : list) {
                if (Collections.frequency(arrayList, str) < 1) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (Exception e10) {
            e10.printStackTrace();
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m65071c(Context context) {
        return m65069b(context) + C11870g.f67466a;
    }

    /* JADX INFO: renamed from: b */
    public static String m65069b(Context context) {
        return context.getDatabasePath(C11870g.f67467b).getParent() + File.separator;
    }

    /* JADX INFO: renamed from: a */
    public static void m65065a(Context context) {
        if (context == null) {
            return;
        }
        try {
            File databasePath = context.getDatabasePath(C11870g.f67467b);
            if (databasePath != null && databasePath.exists()) {
                databasePath.delete();
            }
            C11871h.m65048a(context).m65057a();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m65063a(List<String> list) {
        return TextUtils.join("!", list);
    }

    /* JADX INFO: renamed from: a */
    public static List<String> m65064a(String str) {
        return new ArrayList(Arrays.asList(str.split("!")));
    }

    /* JADX INFO: renamed from: a */
    public static boolean m65067a(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        boolean z10 = false;
        Cursor cursorQuery = null;
        try {
            cursorQuery = sQLiteDatabase.query(str, null, null, null, null, null, "LIMIT 0");
            if (cursorQuery != null && cursorQuery.getColumnIndex(str2) != -1) {
                z10 = true;
            }
            return z10;
        } catch (Exception unused) {
            return false;
        } finally {
            if (cursorQuery != null && !cursorQuery.isClosed()) {
                cursorQuery.close();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m65066a(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3) {
        sQLiteDatabase.execSQL("alter table " + str + " add " + str2 + " " + str3);
    }
}
