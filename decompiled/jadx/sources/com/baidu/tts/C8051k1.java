package com.baidu.tts;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: renamed from: com.baidu.tts.k1 */
/* JADX INFO: loaded from: classes3.dex */
public class C8051k1 {

    /* JADX INFO: renamed from: a */
    public SQLiteDatabase f38935a;

    /* JADX INFO: renamed from: b */
    public a f38936b;

    /* JADX INFO: renamed from: com.baidu.tts.k1$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo42925a(SQLiteDatabase sQLiteDatabase);
    }

    public C8051k1(SQLiteDatabase sQLiteDatabase, a aVar) {
        this.f38935a = sQLiteDatabase;
        this.f38936b = aVar;
    }

    /* JADX INFO: renamed from: a */
    public boolean m42968a() {
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        boolean zMo42925a = false;
        if (this.f38936b == null || (sQLiteDatabase = this.f38935a) == null) {
            return false;
        }
        try {
            sQLiteDatabase.beginTransaction();
            zMo42925a = this.f38936b.mo42925a(this.f38935a);
            if (zMo42925a) {
                this.f38935a.setTransactionSuccessful();
            }
            sQLiteDatabase2 = this.f38935a;
            if (sQLiteDatabase2 == null) {
                return zMo42925a;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            sQLiteDatabase2 = this.f38935a;
            if (sQLiteDatabase2 != null) {
            }
            return zMo42925a;
        } finally {
            SQLiteDatabase sQLiteDatabase3 = this.f38935a;
            if (sQLiteDatabase3 != null) {
                sQLiteDatabase3.endTransaction();
                this.f38935a.close();
            }
        }
        sQLiteDatabase2.endTransaction();
        return zMo42925a;
    }
}
