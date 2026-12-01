package com.baidu.navisdk.util.p167db.table;

import android.content.ContentValues;
import android.database.Cursor;
import com.baidu.navisdk.util.p167db.object.C7309c;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.util.db.table.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C7312c extends AbstractC7310a<C7309c> {
    static {
        new a(null);
    }

    @Override // com.baidu.navisdk.util.p167db.table.AbstractC7310a
    /* JADX INFO: renamed from: a */
    public C7309c mo38382a(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        int columnIndex = cursor.getColumnIndex("cuid");
        int columnIndex2 = cursor.getColumnIndex("event_type");
        int columnIndex3 = cursor.getColumnIndex("event_sub_type");
        int columnIndex4 = cursor.getColumnIndex("event_id");
        int columnIndex5 = cursor.getColumnIndex("last_inquiry_time_ms");
        String string = cursor.getString(columnIndex);
        string.getClass();
        String string2 = cursor.getString(columnIndex2);
        string2.getClass();
        String string3 = cursor.getString(columnIndex3);
        string3.getClass();
        String string4 = cursor.getString(columnIndex4);
        string4.getClass();
        return new C7309c(string, string2, string3, string4, cursor.getLong(columnIndex5));
    }

    @Override // com.baidu.navisdk.util.p167db.table.AbstractC7310a
    /* JADX INFO: renamed from: c */
    public String mo38393c() {
        return "";
    }

    @Override // com.baidu.navisdk.util.p167db.table.AbstractC7310a
    /* JADX INFO: renamed from: d */
    public Object mo38394d() {
        return new Object();
    }

    @Override // com.baidu.navisdk.util.p167db.table.AbstractC7310a
    /* JADX INFO: renamed from: e */
    public String mo38395e() {
        return "ugc_inquiry_event";
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.db.table.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.util.p167db.table.AbstractC7310a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ContentValues mo38381a(C7309c c7309c) {
        ContentValues contentValues = new ContentValues();
        if (c7309c != null) {
            contentValues.put("cuid", c7309c.m38376a());
            contentValues.put("event_type", c7309c.m38379d());
            contentValues.put("event_sub_type", c7309c.m38378c());
            contentValues.put("event_id", c7309c.m38377b());
            contentValues.put("last_inquiry_time_ms", Long.valueOf(c7309c.m38380e()));
        }
        return contentValues;
    }
}
