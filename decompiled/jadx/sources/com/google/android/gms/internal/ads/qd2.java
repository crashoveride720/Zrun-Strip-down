package com.google.android.gms.internal.ads;

import ae.C0201u;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.RemoteException;
import java.util.concurrent.Callable;
import p657ud.C19070s;
import p658ue.BinderC19072b;
import p680vd.C19327a0;
import p781zd.C21148d2;
import p781zd.C21183m1;
import p781zd.InterfaceC21192p0;

/* JADX INFO: loaded from: classes4.dex */
public final class qd2 extends am3 {

    /* JADX INFO: renamed from: a */
    public final Context f54915a;

    /* JADX INFO: renamed from: b */
    public final tf4 f54916b;

    public qd2(Context context, tf4 tf4Var) {
        super(context, "AdMobOfflineBufferedPings.db", null, ((Integer) C19327a0.m93451c().m58502d(b40.f43683T9)).intValue(), cm3.f45422a);
        this.f54915a = context;
        this.f54916b = tf4Var;
    }

    /* JADX INFO: renamed from: D */
    public static void m54663D(SQLiteDatabase sQLiteDatabase, C0201u c0201u) throws Throwable {
        SQLiteDatabase sQLiteDatabase2;
        String string;
        sQLiteDatabase.beginTransaction();
        try {
            String[] strArr = {"timestamp", "url"};
            StringBuilder sb2 = new StringBuilder(15);
            sb2.append("event_state = 1");
            String string2 = sb2.toString();
            sQLiteDatabase2 = sQLiteDatabase;
            try {
                Cursor cursorQuery = sQLiteDatabase2.query("offline_buffered_pings", strArr, string2, null, null, null, "timestamp ASC", null);
                int count = cursorQuery.getCount();
                String[] strArr2 = new String[count];
                int i10 = 0;
                while (cursorQuery.moveToNext()) {
                    int columnIndex = cursorQuery.getColumnIndex("timestamp");
                    int columnIndex2 = cursorQuery.getColumnIndex("url");
                    if (columnIndex2 != -1) {
                        long j10 = cursorQuery.getLong(columnIndex);
                        String string3 = cursorQuery.getString(columnIndex2);
                        if (string3 == null) {
                            string = "";
                        } else {
                            Uri uri = Uri.parse(string3);
                            long jMo89628b = C19070s.m92449o().mo89628b() - j10;
                            String encodedQuery = uri.getEncodedQuery();
                            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                            builderClearQuery.appendQueryParameter("bd", Long.toString(jMo89628b));
                            String strValueOf = String.valueOf(builderClearQuery.build());
                            StringBuilder sb3 = new StringBuilder(strValueOf.length() + 1 + String.valueOf(encodedQuery).length());
                            sb3.append(strValueOf);
                            sb3.append("&");
                            sb3.append(encodedQuery);
                            string = sb3.toString();
                        }
                        strArr2[i10] = string;
                    }
                    i10++;
                }
                cursorQuery.close();
                sQLiteDatabase2.delete("offline_buffered_pings", "event_state = ?", new String[]{Integer.toString(1)});
                sQLiteDatabase2.setTransactionSuccessful();
                sQLiteDatabase2.endTransaction();
                for (int i11 = 0; i11 < count; i11++) {
                    c0201u.m919b(strArr2[i11], null);
                }
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                sQLiteDatabase2.endTransaction();
                throw th3;
            }
        } catch (Throwable th4) {
            th = th4;
            sQLiteDatabase2 = sQLiteDatabase;
        }
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ Void m54664k(C0201u c0201u, SQLiteDatabase sQLiteDatabase) throws Throwable {
        m54663D(sQLiteDatabase, c0201u);
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m54665l(SQLiteDatabase sQLiteDatabase, String str, C0201u c0201u) throws Throwable {
        ContentValues contentValues = new ContentValues();
        contentValues.put("event_state", (Integer) 1);
        sQLiteDatabase.update("offline_buffered_pings", contentValues, "gws_query_id = ?", new String[]{str});
        m54663D(sQLiteDatabase, c0201u);
    }

    /* JADX INFO: renamed from: n */
    public static final void m54666n(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.delete("offline_buffered_pings", "gws_query_id = ? AND event_state = ?", new String[]{str, Integer.toString(0)});
    }

    /* JADX INFO: renamed from: c */
    public final void m54667c(h93 h93Var) {
        Callable callable = new Callable() { // from class: com.google.android.gms.internal.ads.pd2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f54425a.getWritableDatabase();
            }
        };
        tf4 tf4Var = this.f54916b;
        jf4.m51336s(tf4Var.submit(callable), new jd2(this, h93Var), tf4Var);
    }

    /* JADX INFO: renamed from: d */
    public final void m54668d(final SQLiteDatabase sQLiteDatabase, final C0201u c0201u, final String str) {
        this.f54916b.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.kd2
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() throws Throwable {
                qd2.m54665l(sQLiteDatabase, str, c0201u);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public final void m54669e(final C0201u c0201u, final String str) {
        m54667c(new h93() { // from class: com.google.android.gms.internal.ads.ld2
            @Override // com.google.android.gms.internal.ads.h93
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Object mo48183a(Object obj) {
                this.f51944a.m54668d((SQLiteDatabase) obj, c0201u, str);
                return null;
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public final void m54670g(final String str) {
        m54667c(new h93(this) { // from class: com.google.android.gms.internal.ads.md2
            @Override // com.google.android.gms.internal.ads.h93
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Object mo48183a(Object obj) {
                qd2.m54666n((SQLiteDatabase) obj, str);
                return null;
            }
        });
    }

    /* JADX INFO: renamed from: j */
    public final void m54671j(final sd2 sd2Var) {
        m54667c(new h93() { // from class: com.google.android.gms.internal.ads.nd2
            @Override // com.google.android.gms.internal.ads.h93
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Object mo48183a(Object obj) {
                this.f53261a.m54672m(sd2Var, (SQLiteDatabase) obj);
                return null;
            }
        });
    }

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Void m54672m(sd2 sd2Var, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("timestamp", Long.valueOf(sd2Var.f56386a));
        contentValues.put("gws_query_id", sd2Var.f56387b);
        contentValues.put("url", sd2Var.f56388c);
        contentValues.put("event_state", Integer.valueOf(sd2Var.f56389d - 1));
        sQLiteDatabase.insert("offline_buffered_pings", null, contentValues);
        C19070s.m92441g();
        Context context = this.f54915a;
        InterfaceC21192p0 interfaceC21192p0M98816c = C21148d2.m98816c(context);
        if (interfaceC21192p0M98816c != null) {
            try {
                interfaceC21192p0M98816c.zzf(BinderC19072b.m92462n1(context));
            } catch (RemoteException e10) {
                C21183m1.m98903l("Failed to schedule offline ping sender.", e10);
            }
        }
        return null;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE offline_buffered_pings (timestamp INTEGER PRIMARY_KEY, gws_query_id TEXT, url TEXT, event_state INTEGER)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS offline_buffered_pings");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS offline_buffered_pings");
    }
}
