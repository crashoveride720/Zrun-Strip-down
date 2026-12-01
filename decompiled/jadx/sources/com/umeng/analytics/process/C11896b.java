package com.umeng.analytics.process;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.umeng.analytics.pro.C11873j;
import java.io.File;

/* JADX INFO: renamed from: com.umeng.analytics.process.b */
/* JADX INFO: loaded from: classes3.dex */
class C11896b extends SQLiteOpenHelper {
    public C11896b(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i10) {
        super(context, str, cursorFactory, i10);
    }

    /* JADX INFO: renamed from: a */
    public static String m65260a(Context context) {
        return C11873j.m65069b(context) + InterfaceC11895a.f67786a;
    }

    /* JADX INFO: renamed from: b */
    public static String m65262b(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = InterfaceC11895a.f67793h;
        }
        String strM65069b = C11873j.m65069b(context) + InterfaceC11895a.f67786a;
        if (InterfaceC11895a.f67793h.equals(str)) {
            strM65069b = C11873j.m65069b(context);
        }
        File file = new File(strM65069b);
        if (!file.exists()) {
            file.mkdirs();
        }
        return String.format(strM65069b + InterfaceC11895a.f67790e, str);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        m65261a(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }

    /* JADX INFO: renamed from: a */
    private void m65261a(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("create table if not exists __et_p(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __pn TEXT, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static C11896b m65259a(Context context, String str) {
        String strM65262b = m65262b(context, str);
        InterfaceC11895a.f67793h.equals(str);
        return new C11896b(context, strM65262b, null, 1);
    }
}
