package com.baidu.navisdk.util.p167db.table;

import android.content.ContentValues;
import android.database.Cursor;
import com.baidu.navisdk.util.p167db.object.C7308b;

/* JADX INFO: renamed from: com.baidu.navisdk.util.db.table.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7311b extends AbstractC7310a<C7308b> {

    /* JADX INFO: renamed from: e */
    public static final Object f34879e = new Object();

    @Override // com.baidu.navisdk.util.p167db.table.AbstractC7310a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ContentValues mo38381a(C7308b c7308b) {
        ContentValues contentValues = new ContentValues();
        if (c7308b == null) {
            return contentValues;
        }
        contentValues.put("name", c7308b.mName);
        contentValues.put("description", c7308b.mDescription);
        contentValues.put("is_from", Integer.valueOf(c7308b.mFrom));
        contentValues.put("latitude", Integer.valueOf(c7308b.getLatitudeE6()));
        contentValues.put("longitude", Integer.valueOf(c7308b.getLongitudeE6()));
        contentValues.put("arg1", Integer.valueOf(c7308b.m38370a()));
        contentValues.put("arg2", Integer.valueOf(c7308b.m38372b()));
        String str = c7308b.mUID;
        if (str == null || str.trim().length() <= 0) {
            contentValues.put("poi_origin_uid", "");
            return contentValues;
        }
        contentValues.put("poi_origin_uid", c7308b.mUID);
        return contentValues;
    }

    @Override // com.baidu.navisdk.util.p167db.table.AbstractC7310a
    /* JADX INFO: renamed from: c */
    public String mo38393c() {
        return "routeplan_id";
    }

    @Override // com.baidu.navisdk.util.p167db.table.AbstractC7310a
    /* JADX INFO: renamed from: d */
    public Object mo38394d() {
        return f34879e;
    }

    @Override // com.baidu.navisdk.util.p167db.table.AbstractC7310a
    /* JADX INFO: renamed from: e */
    public String mo38395e() {
        return "route_plan_node";
    }

    @Override // com.baidu.navisdk.util.p167db.table.AbstractC7310a
    /* JADX INFO: renamed from: a */
    public C7308b mo38382a(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        int columnIndex = cursor.getColumnIndex("name");
        int columnIndex2 = cursor.getColumnIndex("description");
        int columnIndex3 = cursor.getColumnIndex("is_from");
        int columnIndex4 = cursor.getColumnIndex("latitude");
        int columnIndex5 = cursor.getColumnIndex("longitude");
        int columnIndex6 = cursor.getColumnIndex("poi_origin_uid");
        int columnIndex7 = cursor.getColumnIndex("routeplan_id");
        int columnIndex8 = cursor.getColumnIndex("arg1");
        int columnIndex9 = cursor.getColumnIndex("arg2");
        C7308b c7308b = new C7308b(cursor.getInt(columnIndex4), cursor.getInt(columnIndex5), cursor.getInt(columnIndex3), cursor.getString(columnIndex), cursor.getString(columnIndex2), cursor.getString(columnIndex6));
        c7308b.mo38367a(cursor.getString(columnIndex7));
        c7308b.m38371a(cursor.getInt(columnIndex8));
        c7308b.m38373b(cursor.getInt(columnIndex9));
        return c7308b;
    }
}
