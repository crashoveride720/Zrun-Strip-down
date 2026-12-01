package com.google.android.gms.internal.ads;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.umeng.analytics.pro.C11807bt;

/* JADX INFO: loaded from: classes4.dex */
public final class xc2 {
    /* JADX INFO: renamed from: a */
    public static void m57804a(SQLiteDatabase sQLiteDatabase) {
        m57812i(sQLiteDatabase, C11807bt.f67011V, 0);
        m57812i(sQLiteDatabase, "total_requests", 0);
        m57812i(sQLiteDatabase, "completed_requests", 0);
        ContentValues contentValues = new ContentValues();
        contentValues.put("statistic_name", "last_successful_request_time");
        contentValues.put("value", (Long) 0L);
        sQLiteDatabase.insert("offline_signal_statistics", null, contentValues);
    }

    /* JADX INFO: renamed from: b */
    public static void m57805b(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.delete("offline_signal_contents", null, null);
        m57811h(sQLiteDatabase, C11807bt.f67011V, 0);
        m57811h(sQLiteDatabase, "total_requests", 0);
        m57811h(sQLiteDatabase, "completed_requests", 0);
    }

    /* JADX INFO: renamed from: c */
    public static int m57806c(SQLiteDatabase sQLiteDatabase, int i10) {
        int i11 = 0;
        if (i10 == 2) {
            return 0;
        }
        Cursor cursorM57810g = m57810g(sQLiteDatabase, i10);
        if (cursorM57810g.getCount() > 0) {
            cursorM57810g.moveToNext();
            i11 = cursorM57810g.getInt(cursorM57810g.getColumnIndexOrThrow("value"));
        }
        cursorM57810g.close();
        return i11;
    }

    /* JADX INFO: renamed from: d */
    public static long m57807d(SQLiteDatabase sQLiteDatabase, int i10) {
        long j10;
        Cursor cursorM57810g = m57810g(sQLiteDatabase, 2);
        if (cursorM57810g.getCount() > 0) {
            cursorM57810g.moveToNext();
            j10 = cursorM57810g.getLong(cursorM57810g.getColumnIndexOrThrow("value"));
        } else {
            j10 = 0;
        }
        cursorM57810g.close();
        return j10;
    }

    /* JADX INFO: renamed from: e */
    public static void m57808e(SQLiteDatabase sQLiteDatabase, long j10, byte[] bArr) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("timestamp", Long.valueOf(j10));
        contentValues.put("serialized_proto_data", bArr);
        if (sQLiteDatabase.update("offline_signal_contents", contentValues, "timestamp = ?", new String[]{String.valueOf(j10)}) == 0) {
            sQLiteDatabase.insert("offline_signal_contents", null, contentValues);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m57809f(SQLiteDatabase sQLiteDatabase, boolean z10, boolean z11) {
        if (!z11) {
            sQLiteDatabase.execSQL(String.format("UPDATE offline_signal_statistics SET value = value+1 WHERE statistic_name = '%s'", "total_requests"));
            return;
        }
        sQLiteDatabase.execSQL(String.format("UPDATE offline_signal_statistics SET value = value+1 WHERE statistic_name = '%s'", "completed_requests"));
        if (z10) {
            return;
        }
        sQLiteDatabase.execSQL(String.format("UPDATE offline_signal_statistics SET value = value+1 WHERE statistic_name = '%s'", C11807bt.f67011V));
    }

    /* JADX INFO: renamed from: g */
    public static Cursor m57810g(SQLiteDatabase sQLiteDatabase, int i10) {
        String[] strArr = {"value"};
        String[] strArr2 = new String[1];
        if (i10 == 0) {
            strArr2[0] = C11807bt.f67011V;
        } else if (i10 == 1) {
            strArr2[0] = "total_requests";
        } else if (i10 != 2) {
            strArr2[0] = "completed_requests";
        } else {
            strArr2[0] = "last_successful_request_time";
        }
        return sQLiteDatabase.query("offline_signal_statistics", strArr, "statistic_name = ?", strArr2, null, null, null);
    }

    /* JADX INFO: renamed from: h */
    public static void m57811h(SQLiteDatabase sQLiteDatabase, String str, int i10) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("value", (Integer) 0);
        sQLiteDatabase.update("offline_signal_statistics", contentValues, "statistic_name = ?", new String[]{str});
    }

    /* JADX INFO: renamed from: i */
    public static void m57812i(SQLiteDatabase sQLiteDatabase, String str, int i10) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("statistic_name", str);
        contentValues.put("value", (Integer) 0);
        sQLiteDatabase.insert("offline_signal_statistics", null, contentValues);
    }
}
