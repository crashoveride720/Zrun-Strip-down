package com.baidu.navisdk.util.p167db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.util.db.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7303a extends SQLiteOpenHelper {
    public C7303a(Context context) {
        super(context, "navi.common.db", (SQLiteDatabase.CursorFactory) null, 3);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        LogUtil.m37974e(C7304b.class.getName(), "db create!");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS route_plan_node(routeplan_id TEXT PRIMARY KEY ,name TEXT,description TEXT,latitude INTEGER DEFAULT 0,longitude INTEGER DEFAULT 0,is_from INTEGER DEFAULT 0, poi_origin_uid TEXT,arg1 INTEGER DEFAULT 0,arg2 INTEGER DEFAULT 0);");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS nav_trace(guid TEXT PRIMARY KEY,status TEXT,start_time TEXT,cur_time TEXT,mock TEXT,start_node TEXT,end_node TEXT,plate_num TEXT,poi_list TEXT);");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS ugc_inquiry_event(cuid TEXT,event_type TEXT,event_sub_type TEXT,event_id TEXT,last_inquiry_time_ms LONG)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        LogUtil.m37974e(C7304b.class.getName(), "Upgrading database from version " + i10 + " to " + i11 + ", which will destroy all old data");
        if (i10 < 2) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS nav_trace(guid TEXT PRIMARY KEY,status TEXT,start_time TEXT,cur_time TEXT,mock TEXT,start_node TEXT,end_node TEXT,plate_num TEXT,poi_list TEXT);");
        }
        if (i10 < 3) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS ugc_inquiry_event(cuid TEXT,event_type TEXT,event_sub_type TEXT,event_id TEXT,last_inquiry_time_ms LONG)");
        }
    }
}
