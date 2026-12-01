package com.umeng.analytics.pro;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.umeng.analytics.MobclickAgent;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.C11996d;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.pro.k */
/* JADX INFO: loaded from: classes3.dex */
public class C11874k {

    /* JADX INFO: renamed from: a */
    public static final int f67541a = 2049;

    /* JADX INFO: renamed from: b */
    public static final int f67542b = 2050;

    /* JADX INFO: renamed from: c */
    private static final int f67543c = 1000;

    /* JADX INFO: renamed from: d */
    private static Context f67544d = null;

    /* JADX INFO: renamed from: e */
    private static String f67545e = null;

    /* JADX INFO: renamed from: f */
    private static final String f67546f = "umeng+";

    /* JADX INFO: renamed from: g */
    private static final String f67547g = "ek__id";

    /* JADX INFO: renamed from: h */
    private static final String f67548h = "ek_key";

    /* JADX INFO: renamed from: i */
    private List<String> f67549i;

    /* JADX INFO: renamed from: j */
    private List<Integer> f67550j;

    /* JADX INFO: renamed from: k */
    private String f67551k;

    /* JADX INFO: renamed from: l */
    private List<String> f67552l;

    /* JADX INFO: renamed from: com.umeng.analytics.pro.k$a */
    public enum a {
        AUTOPAGE,
        PAGE,
        BEGIN,
        END,
        NEWSESSION,
        INSTANTSESSIONBEGIN
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.k$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static final C11874k f67560a = new C11874k();

        private b() {
        }
    }

    private C11874k() {
        this.f67549i = new ArrayList();
        this.f67550j = new ArrayList();
        this.f67551k = null;
        this.f67552l = new ArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0250  */
    /* JADX WARN: Code duplicated, block: B:131:0x0213 A[EXC_TOP_SPLITTER, PHI: r0 r6 r16
      0x0213: PHI (r0v6 java.lang.String) = (r0v2 java.lang.String), (r0v3 java.lang.String), (r0v39 java.lang.String), (r0v39 java.lang.String) binds: [B:97:0x0244, B:104:0x0253, B:84:0x020e, B:85:0x0210] A[DONT_GENERATE, DONT_INLINE]
      0x0213: PHI (r6v6 android.database.Cursor) = 
      (r6v3 android.database.Cursor)
      (r6v4 android.database.Cursor)
      (r6v36 android.database.Cursor)
      (r6v36 android.database.Cursor)
     binds: [B:97:0x0244, B:104:0x0253, B:84:0x020e, B:85:0x0210] A[DONT_GENERATE, DONT_INLINE]
      0x0213: PHI (r16v6 android.database.sqlite.SQLiteDatabase) = 
      (r16v3 android.database.sqlite.SQLiteDatabase)
      (r16v4 android.database.sqlite.SQLiteDatabase)
      (r16v28 android.database.sqlite.SQLiteDatabase)
      (r16v28 android.database.sqlite.SQLiteDatabase)
     binds: [B:97:0x0244, B:104:0x0253, B:84:0x020e, B:85:0x0210] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0241  */
    /* JADX INFO: renamed from: a */
    private String m65074a(JSONObject jSONObject, boolean z10) {
        Cursor cursorM65072a;
        SQLiteDatabase sQLiteDatabaseM65060a;
        String str;
        String string = null;
        try {
            try {
                sQLiteDatabaseM65060a = C11872i.m65059a(f67544d).m65060a();
                try {
                    sQLiteDatabaseM65060a.beginTransaction();
                    try {
                        cursorM65072a = m65072a(C11870g.d.f67508a, sQLiteDatabaseM65060a, null, null, null, null, null, null, null);
                        if (cursorM65072a != null) {
                            try {
                                JSONArray jSONArray = new JSONArray();
                                while (true) {
                                    if (!cursorM65072a.moveToNext()) {
                                        cursorM65072a = cursorM65072a;
                                        sQLiteDatabaseM65060a = sQLiteDatabaseM65060a;
                                        break;
                                    }
                                    JSONObject jSONObject2 = new JSONObject();
                                    String string2 = cursorM65072a.getString(cursorM65072a.getColumnIndex(C11870g.d.a.f67515g));
                                    String string3 = cursorM65072a.getString(cursorM65072a.getColumnIndex("__e"));
                                    String string4 = cursorM65072a.getString(cursorM65072a.getColumnIndex(C11870g.d.a.f67516h));
                                    string = cursorM65072a.getString(cursorM65072a.getColumnIndex("__ii"));
                                    try {
                                        if (TextUtils.isEmpty(string2) || TextUtils.isEmpty(string3)) {
                                            str = string;
                                            cursorM65072a = cursorM65072a;
                                            sQLiteDatabaseM65060a = sQLiteDatabaseM65060a;
                                        } else {
                                            if (Long.parseLong(string2) - Long.parseLong(string3) > 0) {
                                                String string5 = cursorM65072a.getString(cursorM65072a.getColumnIndex("__a"));
                                                String string6 = cursorM65072a.getString(cursorM65072a.getColumnIndex(C11870g.d.a.f67511c));
                                                String string7 = cursorM65072a.getString(cursorM65072a.getColumnIndex(C11870g.d.a.f67512d));
                                                String string8 = cursorM65072a.getString(cursorM65072a.getColumnIndex(C11870g.d.a.f67513e));
                                                this.f67549i.add(string);
                                                String string9 = cursorM65072a.getString(cursorM65072a.getColumnIndex("__sp"));
                                                String string10 = cursorM65072a.getString(cursorM65072a.getColumnIndex("__pp"));
                                                jSONObject2.put("id", string);
                                                jSONObject2.put(C11869f.f67455p, string3);
                                                jSONObject2.put(C11869f.f67456q, string2);
                                                str = string;
                                                if (FieldManager.allow(C11996d.f68472E)) {
                                                    try {
                                                        if (Long.parseLong(string4) <= 0) {
                                                            jSONObject2.put("duration", Long.parseLong(string2) - Long.parseLong(string3));
                                                        } else {
                                                            jSONObject2.put("duration", Long.parseLong(string4));
                                                            jSONObject2.put(C11869f.f67458s, Long.parseLong(string2) - Long.parseLong(string3));
                                                        }
                                                    } catch (SQLiteDatabaseCorruptException unused) {
                                                        cursorM65072a = cursorM65072a;
                                                        sQLiteDatabaseM65060a = sQLiteDatabaseM65060a;
                                                        string = str;
                                                        C11873j.m65065a(f67544d);
                                                        if (cursorM65072a != null) {
                                                            cursorM65072a.close();
                                                        }
                                                        if (sQLiteDatabaseM65060a != null) {
                                                            sQLiteDatabaseM65060a.endTransaction();
                                                        }
                                                        C11872i.m65059a(f67544d).m65061b();
                                                        return string;
                                                    } catch (Throwable unused2) {
                                                        cursorM65072a = cursorM65072a;
                                                        sQLiteDatabaseM65060a = sQLiteDatabaseM65060a;
                                                        string = str;
                                                        C11873j.m65065a(f67544d);
                                                        if (cursorM65072a != null) {
                                                            cursorM65072a.close();
                                                        }
                                                        if (sQLiteDatabaseM65060a != null) {
                                                            sQLiteDatabaseM65060a.endTransaction();
                                                        }
                                                        C11872i.m65059a(f67544d).m65061b();
                                                        return string;
                                                    }
                                                } else {
                                                    jSONObject2.put("duration", Long.parseLong(string2) - Long.parseLong(string3));
                                                }
                                                try {
                                                    if (!TextUtils.isEmpty(string5)) {
                                                        jSONObject2.put(C11869f.f67459t, new JSONArray(m65099d(string5)));
                                                    }
                                                    boolean z11 = UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.AUTO;
                                                    if (!TextUtils.isEmpty(string6) && z11) {
                                                        JSONArray jSONArray2 = new JSONArray(m65099d(string6));
                                                        JSONArray jSONArray3 = new JSONArray();
                                                        if (jSONArray2.length() > 0) {
                                                            jSONArray3 = m65079b(jSONArray2);
                                                        }
                                                        jSONObject2.put(C11869f.f67460u, jSONArray3);
                                                    }
                                                    if (!TextUtils.isEmpty(string7)) {
                                                        jSONObject2.put(C11869f.f67379F, new JSONObject(m65099d(string7)));
                                                    }
                                                    if (!TextUtils.isEmpty(string8)) {
                                                        jSONObject2.put(C11869f.f67375B, new JSONArray(m65099d(string8)));
                                                    }
                                                    if (!TextUtils.isEmpty(string9)) {
                                                        jSONObject2.put(C11869f.f67401aA, new JSONObject(m65099d(string9)));
                                                    }
                                                    if (!TextUtils.isEmpty(string10)) {
                                                        jSONObject2.put(C11869f.f67402aB, new JSONObject(m65099d(string10)));
                                                    }
                                                    if (jSONObject2.length() > 0) {
                                                        jSONArray.put(jSONObject2);
                                                    }
                                                } catch (SQLiteDatabaseCorruptException unused3) {
                                                    string = str;
                                                    C11873j.m65065a(f67544d);
                                                    if (cursorM65072a != null) {
                                                        cursorM65072a.close();
                                                    }
                                                    if (sQLiteDatabaseM65060a != null) {
                                                    }
                                                    C11872i.m65059a(f67544d).m65061b();
                                                    return string;
                                                } catch (Throwable unused4) {
                                                    string = str;
                                                    C11873j.m65065a(f67544d);
                                                    if (cursorM65072a != null) {
                                                        cursorM65072a.close();
                                                    }
                                                    if (sQLiteDatabaseM65060a != null) {
                                                    }
                                                    C11872i.m65059a(f67544d).m65061b();
                                                    return string;
                                                }
                                            } else {
                                                str = string;
                                                cursorM65072a = cursorM65072a;
                                                sQLiteDatabaseM65060a = sQLiteDatabaseM65060a;
                                            }
                                            if (z10) {
                                                string = str;
                                                break;
                                            }
                                        }
                                        cursorM65072a = cursorM65072a;
                                        sQLiteDatabaseM65060a = sQLiteDatabaseM65060a;
                                        string = str;
                                    } catch (SQLiteDatabaseCorruptException unused5) {
                                        cursorM65072a = cursorM65072a;
                                        sQLiteDatabaseM65060a = sQLiteDatabaseM65060a;
                                        C11873j.m65065a(f67544d);
                                        if (cursorM65072a != null) {
                                            cursorM65072a.close();
                                        }
                                        if (sQLiteDatabaseM65060a != null) {
                                            sQLiteDatabaseM65060a.endTransaction();
                                        }
                                        C11872i.m65059a(f67544d).m65061b();
                                        return string;
                                    } catch (Throwable unused6) {
                                        cursorM65072a = cursorM65072a;
                                        sQLiteDatabaseM65060a = sQLiteDatabaseM65060a;
                                        C11873j.m65065a(f67544d);
                                        if (cursorM65072a != null) {
                                            cursorM65072a.close();
                                        }
                                        if (sQLiteDatabaseM65060a != null) {
                                            sQLiteDatabaseM65060a.endTransaction();
                                        }
                                        C11872i.m65059a(f67544d).m65061b();
                                        return string;
                                    }
                                }
                                try {
                                    if (this.f67549i.size() < 1) {
                                        cursorM65072a.close();
                                        try {
                                            sQLiteDatabaseM65060a.endTransaction();
                                        } catch (Throwable unused7) {
                                        }
                                        C11872i.m65059a(f67544d).m65061b();
                                        return string;
                                    }
                                    if (jSONArray.length() > 0) {
                                        jSONObject.put(C11869f.f67453n, jSONArray);
                                    }
                                } catch (SQLiteDatabaseCorruptException unused8) {
                                    C11873j.m65065a(f67544d);
                                    if (cursorM65072a != null) {
                                        cursorM65072a.close();
                                    }
                                    if (sQLiteDatabaseM65060a != null) {
                                    }
                                    C11872i.m65059a(f67544d).m65061b();
                                    return string;
                                } catch (Throwable unused9) {
                                    C11873j.m65065a(f67544d);
                                    if (cursorM65072a != null) {
                                        cursorM65072a.close();
                                    }
                                    if (sQLiteDatabaseM65060a != null) {
                                    }
                                    C11872i.m65059a(f67544d).m65061b();
                                    return string;
                                }
                            } catch (SQLiteDatabaseCorruptException unused10) {
                            } catch (Throwable unused11) {
                            }
                        } else {
                            cursorM65072a = cursorM65072a;
                            sQLiteDatabaseM65060a = sQLiteDatabaseM65060a;
                        }
                        sQLiteDatabaseM65060a.setTransactionSuccessful();
                        if (cursorM65072a != null) {
                            cursorM65072a.close();
                        }
                    } catch (SQLiteDatabaseCorruptException unused12) {
                        sQLiteDatabaseM65060a = sQLiteDatabaseM65060a;
                        cursorM65072a = null;
                        C11873j.m65065a(f67544d);
                        if (cursorM65072a != null) {
                            cursorM65072a.close();
                        }
                        if (sQLiteDatabaseM65060a != null) {
                            sQLiteDatabaseM65060a.endTransaction();
                        }
                        C11872i.m65059a(f67544d).m65061b();
                        return string;
                    } catch (Throwable unused13) {
                        sQLiteDatabaseM65060a = sQLiteDatabaseM65060a;
                        cursorM65072a = null;
                        C11873j.m65065a(f67544d);
                        if (cursorM65072a != null) {
                            cursorM65072a.close();
                        }
                        if (sQLiteDatabaseM65060a != null) {
                            sQLiteDatabaseM65060a.endTransaction();
                        }
                        C11872i.m65059a(f67544d).m65061b();
                        return string;
                    }
                } catch (SQLiteDatabaseCorruptException unused14) {
                } catch (Throwable unused15) {
                }
            } catch (Throwable th2) {
                if (cursorM65072a != null) {
                    cursorM65072a.close();
                }
                if (sQLiteDatabaseM65060a != null) {
                    try {
                        sQLiteDatabaseM65060a.endTransaction();
                    } catch (Throwable unused16) {
                    }
                }
                C11872i.m65059a(f67544d).m65061b();
                throw th2;
            }
        } catch (SQLiteDatabaseCorruptException unused17) {
            cursorM65072a = null;
            sQLiteDatabaseM65060a = null;
        } catch (Throwable unused18) {
            cursorM65072a = null;
            sQLiteDatabaseM65060a = null;
        }
        try {
            sQLiteDatabaseM65060a.endTransaction();
        } catch (Throwable unused19) {
        }
        C11872i.m65059a(f67544d).m65061b();
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1 A[EXC_TOP_SPLITTER, PHI: r0 r1 r4
      0x00b1: PHI (r0v6 java.lang.String) = (r0v2 java.lang.String), (r0v3 java.lang.String), (r0v12 java.lang.String), (r0v12 java.lang.String) binds: [B:40:0x00d8, B:47:0x00e8, B:27:0x00ac, B:28:0x00ae] A[DONT_GENERATE, DONT_INLINE]
      0x00b1: PHI (r1v6 android.database.Cursor) = 
      (r1v3 android.database.Cursor)
      (r1v4 android.database.Cursor)
      (r1v11 android.database.Cursor)
      (r1v11 android.database.Cursor)
     binds: [B:40:0x00d8, B:47:0x00e8, B:27:0x00ac, B:28:0x00ae] A[DONT_GENERATE, DONT_INLINE]
      0x00b1: PHI (r4v6 android.database.sqlite.SQLiteDatabase) = 
      (r4v3 android.database.sqlite.SQLiteDatabase)
      (r4v4 android.database.sqlite.SQLiteDatabase)
      (r4v7 android.database.sqlite.SQLiteDatabase)
      (r4v7 android.database.sqlite.SQLiteDatabase)
     binds: [B:40:0x00d8, B:47:0x00e8, B:27:0x00ac, B:28:0x00ae] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    private String m65078b(JSONObject jSONObject, boolean z10) {
        Cursor cursorM65072a;
        SQLiteDatabase sQLiteDatabaseM65060a;
        String string = null;
        try {
            try {
                try {
                    sQLiteDatabaseM65060a = C11872i.m65059a(f67544d).m65060a();
                    try {
                        sQLiteDatabaseM65060a.beginTransaction();
                        try {
                            cursorM65072a = m65072a(C11870g.c.f67495a, sQLiteDatabaseM65060a, null, null, null, null, null, null, null);
                            if (cursorM65072a != null) {
                                try {
                                    JSONArray jSONArray = new JSONArray();
                                    while (cursorM65072a.moveToNext()) {
                                        JSONObject jSONObject2 = new JSONObject();
                                        String string2 = cursorM65072a.getString(cursorM65072a.getColumnIndex("__e"));
                                        string = cursorM65072a.getString(cursorM65072a.getColumnIndex("__ii"));
                                        this.f67552l.add(string);
                                        String string3 = cursorM65072a.getString(cursorM65072a.getColumnIndex("__sp"));
                                        String string4 = cursorM65072a.getString(cursorM65072a.getColumnIndex("__pp"));
                                        if (!TextUtils.isEmpty(string3)) {
                                            jSONObject2.put(C11869f.f67401aA, new JSONObject(m65099d(string3)));
                                        }
                                        if (!TextUtils.isEmpty(string4)) {
                                            jSONObject2.put(C11869f.f67402aB, new JSONObject(m65099d(string4)));
                                        }
                                        if (!TextUtils.isEmpty(string2)) {
                                            jSONObject2.put("id", string);
                                            jSONObject2.put(C11869f.f67455p, string2);
                                            if (jSONObject2.length() > 0) {
                                                jSONArray.put(jSONObject2);
                                            }
                                            if (z10) {
                                                break;
                                            }
                                        }
                                    }
                                    if (jSONArray.length() > 0) {
                                        jSONObject.put(C11869f.f67453n, jSONArray);
                                    }
                                    sQLiteDatabaseM65060a.setTransactionSuccessful();
                                    if (cursorM65072a != null) {
                                        cursorM65072a.close();
                                    }
                                } catch (SQLiteDatabaseCorruptException unused) {
                                    C11873j.m65065a(f67544d);
                                    if (cursorM65072a != null) {
                                        cursorM65072a.close();
                                    }
                                    if (sQLiteDatabaseM65060a != null) {
                                    }
                                    C11872i.m65059a(f67544d).m65061b();
                                    return string;
                                } catch (Throwable unused2) {
                                    C11873j.m65065a(f67544d);
                                    if (cursorM65072a != null) {
                                        cursorM65072a.close();
                                    }
                                    if (sQLiteDatabaseM65060a != null) {
                                    }
                                    C11872i.m65059a(f67544d).m65061b();
                                    return string;
                                }
                            } else {
                                sQLiteDatabaseM65060a.setTransactionSuccessful();
                                if (cursorM65072a != null) {
                                    cursorM65072a.close();
                                }
                            }
                        } catch (SQLiteDatabaseCorruptException unused3) {
                            cursorM65072a = null;
                            C11873j.m65065a(f67544d);
                            if (cursorM65072a != null) {
                                cursorM65072a.close();
                            }
                            if (sQLiteDatabaseM65060a != null) {
                                sQLiteDatabaseM65060a.endTransaction();
                            }
                            C11872i.m65059a(f67544d).m65061b();
                            return string;
                        } catch (Throwable unused4) {
                            cursorM65072a = null;
                            C11873j.m65065a(f67544d);
                            if (cursorM65072a != null) {
                                cursorM65072a.close();
                            }
                            if (sQLiteDatabaseM65060a != null) {
                                sQLiteDatabaseM65060a.endTransaction();
                            }
                            C11872i.m65059a(f67544d).m65061b();
                            return string;
                        }
                    } catch (SQLiteDatabaseCorruptException unused5) {
                    } catch (Throwable unused6) {
                    }
                } catch (Throwable th2) {
                    if (cursorM65072a != null) {
                        cursorM65072a.close();
                    }
                    if (sQLiteDatabaseM65060a != null) {
                        try {
                            sQLiteDatabaseM65060a.endTransaction();
                        } catch (Throwable unused7) {
                        }
                    }
                    C11872i.m65059a(f67544d).m65061b();
                    throw th2;
                }
            } catch (SQLiteDatabaseCorruptException unused8) {
                cursorM65072a = null;
                sQLiteDatabaseM65060a = null;
            } catch (Throwable unused9) {
                cursorM65072a = null;
                sQLiteDatabaseM65060a = null;
            }
            sQLiteDatabaseM65060a.endTransaction();
        } catch (Throwable unused10) {
        }
        C11872i.m65059a(f67544d).m65061b();
        return string;
    }

    /* JADX INFO: renamed from: c */
    private void m65082c(String str, JSONObject jSONObject, SQLiteDatabase sQLiteDatabase) {
        SQLiteDatabase sQLiteDatabase2;
        Cursor cursorM65072a;
        Cursor cursor = null;
        strM65099d = null;
        strM65099d = null;
        String strM65099d = null;
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C11870g.d.a.f67513e);
            if (jSONObjectOptJSONObject != null) {
                sQLiteDatabase2 = sQLiteDatabase;
                cursorM65072a = m65072a(C11870g.d.f67508a, sQLiteDatabase2, new String[]{C11870g.d.a.f67513e}, "__ii=? ", new String[]{str}, null, null, null, null);
                if (cursorM65072a != null) {
                    while (cursorM65072a.moveToNext()) {
                        try {
                            strM65099d = m65099d(cursorM65072a.getString(cursorM65072a.getColumnIndex(C11870g.d.a.f67513e)));
                        } catch (Throwable unused) {
                            cursor = cursorM65072a;
                            if (cursor != null) {
                                cursor.close();
                                return;
                            }
                            return;
                        }
                    }
                }
            } else {
                sQLiteDatabase2 = sQLiteDatabase;
                cursorM65072a = null;
            }
            if (jSONObjectOptJSONObject != null) {
                JSONArray jSONArray = new JSONArray();
                if (!TextUtils.isEmpty(strM65099d)) {
                    jSONArray = new JSONArray(strM65099d);
                }
                jSONArray.put(jSONObjectOptJSONObject);
                String strM65097c = m65097c(jSONArray.toString());
                if (!TextUtils.isEmpty(strM65097c)) {
                    sQLiteDatabase2.execSQL("update  __sd set __d=\"" + strM65097c + "\" where __ii=\"" + str + "\"");
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(C11870g.d.a.f67512d);
            if (jSONObjectOptJSONObject2 != null) {
                String strM65097c2 = m65097c(jSONObjectOptJSONObject2.toString());
                if (!TextUtils.isEmpty(strM65097c2)) {
                    sQLiteDatabase2.execSQL("update  __sd set __c=\"" + strM65097c2 + "\" where __ii=\"" + str + "\"");
                }
            }
            sQLiteDatabase2.execSQL("update  __sd set __f=\"" + String.valueOf(jSONObject.optLong(C11870g.d.a.f67515g)) + "\" where __ii=\"" + str + "\"");
            if (cursorM65072a != null) {
                cursorM65072a.close();
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: k */
    private void m65083k() {
        synchronized (this) {
            m65084l();
            this.f67549i.clear();
            this.f67552l.clear();
            this.f67550j.clear();
        }
    }

    /* JADX INFO: renamed from: l */
    private void m65084l() {
        try {
            if (TextUtils.isEmpty(f67545e)) {
                String multiProcessSP = UMUtils.getMultiProcessSP(f67544d, f67547g);
                if (TextUtils.isEmpty(multiProcessSP)) {
                    multiProcessSP = PreferenceWrapper.getDefault(f67544d).getString(f67547g, null);
                    if (TextUtils.isEmpty(multiProcessSP)) {
                        multiProcessSP = UMUtils.genId();
                    }
                    if (!TextUtils.isEmpty(multiProcessSP)) {
                        UMUtils.setMultiProcessSP(f67544d, f67547g, multiProcessSP);
                    }
                }
                if (!TextUtils.isEmpty(multiProcessSP)) {
                    String strSubstring = multiProcessSP.substring(1, 9);
                    StringBuilder sb2 = new StringBuilder();
                    for (int i10 = 0; i10 < strSubstring.length(); i10++) {
                        char cCharAt = strSubstring.charAt(i10);
                        if (!Character.isDigit(cCharAt)) {
                            sb2.append(cCharAt);
                        } else if (Integer.parseInt(Character.toString(cCharAt)) == 0) {
                            sb2.append(0);
                        } else {
                            sb2.append(10 - Integer.parseInt(Character.toString(cCharAt)));
                        }
                    }
                    f67545e = sb2.toString();
                }
                if (TextUtils.isEmpty(f67545e)) {
                    return;
                }
                f67545e += new StringBuilder(f67545e).reverse().toString();
                String multiProcessSP2 = UMUtils.getMultiProcessSP(f67544d, f67548h);
                if (TextUtils.isEmpty(multiProcessSP2)) {
                    UMUtils.setMultiProcessSP(f67544d, f67548h, m65097c(f67546f));
                } else {
                    if (f67546f.equals(m65099d(multiProcessSP2))) {
                        return;
                    }
                    m65096b(true, false);
                    m65090a(true, false);
                    m65104h();
                    m65105i();
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    public void m65100d() {
        SQLiteDatabase sQLiteDatabaseM65060a = null;
        try {
            try {
                try {
                    sQLiteDatabaseM65060a = C11872i.m65059a(f67544d).m65060a();
                    sQLiteDatabaseM65060a.beginTransaction();
                    String strM65244c = C11886w.m65230a().m65244c();
                    if (TextUtils.isEmpty(strM65244c)) {
                        try {
                            sQLiteDatabaseM65060a.endTransaction();
                        } catch (Throwable unused) {
                        }
                        C11872i.m65059a(f67544d).m65061b();
                        return;
                    }
                    String[] strArr = {"", "-1"};
                    for (int i10 = 0; i10 < 2; i10++) {
                        sQLiteDatabaseM65060a.execSQL("update __et set __i=\"" + strM65244c + "\" where __i=\"" + strArr[i10] + "\"");
                    }
                    sQLiteDatabaseM65060a.setTransactionSuccessful();
                } finally {
                    if (sQLiteDatabaseM65060a != null) {
                        try {
                            sQLiteDatabaseM65060a.endTransaction();
                        } catch (Throwable unused2) {
                        }
                    }
                    C11872i.m65059a(f67544d).m65061b();
                }
            } catch (SQLiteDatabaseCorruptException unused3) {
                C11873j.m65065a(f67544d);
            } catch (Throwable unused4) {
                if (sQLiteDatabaseM65060a != null) {
                }
            }
        } catch (Throwable unused5) {
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m65101e() {
        return this.f67549i.isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0089 A[DONT_GENERATE, EXC_TOP_SPLITTER, PHI: r4 r6
      0x0089: PHI (r4v3 org.json.JSONObject) = (r4v2 org.json.JSONObject), (r4v5 org.json.JSONObject) binds: [B:28:0x0087, B:34:0x00a1] A[DONT_GENERATE, DONT_INLINE]
      0x0089: PHI (r6v3 android.database.sqlite.SQLiteDatabase) = (r6v2 android.database.sqlite.SQLiteDatabase), (r6v4 android.database.sqlite.SQLiteDatabase) binds: [B:28:0x0087, B:34:0x00a1] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public JSONObject m65102f() {
        JSONObject jSONObject;
        SQLiteDatabase sQLiteDatabaseM65060a;
        Cursor cursor = null;
        jSONObject = null;
        jSONObject = null;
        jSONObject = null;
        JSONObject jSONObject2 = null;
        cursor = null;
        cursor = null;
        Cursor cursor2 = null;
        if (this.f67552l.isEmpty()) {
            return null;
        }
        try {
            sQLiteDatabaseM65060a = C11872i.m65059a(f67544d).m65060a();
            try {
                sQLiteDatabaseM65060a.beginTransaction();
                Cursor cursorM65072a = m65072a(C11870g.c.f67495a, sQLiteDatabaseM65060a, null, "__ii=? ", new String[]{this.f67552l.get(0)}, null, null, null, null);
                if (cursorM65072a != null) {
                    try {
                        if (cursorM65072a.moveToNext()) {
                            jSONObject = new JSONObject();
                            try {
                                String string = cursorM65072a.getString(cursorM65072a.getColumnIndex("__av"));
                                String string2 = cursorM65072a.getString(cursorM65072a.getColumnIndex("__vc"));
                                jSONObject.put("__av", string);
                                jSONObject.put("__vc", string2);
                                jSONObject2 = jSONObject;
                            } catch (SQLiteDatabaseCorruptException unused) {
                                cursor2 = cursorM65072a;
                                try {
                                    C11873j.m65065a(f67544d);
                                    return jSONObject;
                                } finally {
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    if (sQLiteDatabaseM65060a != null) {
                                        try {
                                            sQLiteDatabaseM65060a.endTransaction();
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    C11872i.m65059a(f67544d).m65061b();
                                }
                            } catch (Throwable unused3) {
                                cursor = cursorM65072a;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                if (sQLiteDatabaseM65060a != null) {
                                }
                                return jSONObject;
                            }
                        }
                    } catch (SQLiteDatabaseCorruptException unused4) {
                        jSONObject = jSONObject2;
                    } catch (Throwable unused5) {
                        jSONObject = jSONObject2;
                    }
                }
                sQLiteDatabaseM65060a.setTransactionSuccessful();
                if (cursorM65072a != null) {
                    cursorM65072a.close();
                }
                try {
                    sQLiteDatabaseM65060a.endTransaction();
                } catch (Throwable unused6) {
                }
                C11872i.m65059a(f67544d).m65061b();
                return jSONObject2;
            } catch (SQLiteDatabaseCorruptException unused7) {
                jSONObject = null;
            } catch (Throwable unused8) {
                jSONObject = null;
            }
        } catch (SQLiteDatabaseCorruptException unused9) {
            jSONObject = null;
            sQLiteDatabaseM65060a = null;
        } catch (Throwable unused10) {
            jSONObject = null;
            sQLiteDatabaseM65060a = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0089 A[DONT_GENERATE, EXC_TOP_SPLITTER, PHI: r4 r6
      0x0089: PHI (r4v3 org.json.JSONObject) = (r4v2 org.json.JSONObject), (r4v5 org.json.JSONObject) binds: [B:28:0x0087, B:34:0x00a1] A[DONT_GENERATE, DONT_INLINE]
      0x0089: PHI (r6v3 android.database.sqlite.SQLiteDatabase) = (r6v2 android.database.sqlite.SQLiteDatabase), (r6v4 android.database.sqlite.SQLiteDatabase) binds: [B:28:0x0087, B:34:0x00a1] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    public JSONObject m65103g() {
        JSONObject jSONObject;
        SQLiteDatabase sQLiteDatabaseM65060a;
        Cursor cursor = null;
        jSONObject = null;
        jSONObject = null;
        jSONObject = null;
        JSONObject jSONObject2 = null;
        cursor = null;
        cursor = null;
        Cursor cursor2 = null;
        if (this.f67549i.isEmpty()) {
            return null;
        }
        try {
            sQLiteDatabaseM65060a = C11872i.m65059a(f67544d).m65060a();
            try {
                sQLiteDatabaseM65060a.beginTransaction();
                Cursor cursorM65072a = m65072a(C11870g.d.f67508a, sQLiteDatabaseM65060a, null, "__ii=? ", new String[]{this.f67549i.get(0)}, null, null, null, null);
                if (cursorM65072a != null) {
                    try {
                        if (cursorM65072a.moveToNext()) {
                            jSONObject = new JSONObject();
                            try {
                                String string = cursorM65072a.getString(cursorM65072a.getColumnIndex("__av"));
                                String string2 = cursorM65072a.getString(cursorM65072a.getColumnIndex("__vc"));
                                jSONObject.put("__av", string);
                                jSONObject.put("__vc", string2);
                                jSONObject2 = jSONObject;
                            } catch (SQLiteDatabaseCorruptException unused) {
                                cursor2 = cursorM65072a;
                                try {
                                    C11873j.m65065a(f67544d);
                                    return jSONObject;
                                } finally {
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    if (sQLiteDatabaseM65060a != null) {
                                        try {
                                            sQLiteDatabaseM65060a.endTransaction();
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    C11872i.m65059a(f67544d).m65061b();
                                }
                            } catch (Throwable unused3) {
                                cursor = cursorM65072a;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                if (sQLiteDatabaseM65060a != null) {
                                }
                                return jSONObject;
                            }
                        }
                    } catch (SQLiteDatabaseCorruptException unused4) {
                        jSONObject = jSONObject2;
                    } catch (Throwable unused5) {
                        jSONObject = jSONObject2;
                    }
                }
                sQLiteDatabaseM65060a.setTransactionSuccessful();
                if (cursorM65072a != null) {
                    cursorM65072a.close();
                }
                try {
                    sQLiteDatabaseM65060a.endTransaction();
                } catch (Throwable unused6) {
                }
                C11872i.m65059a(f67544d).m65061b();
                return jSONObject2;
            } catch (SQLiteDatabaseCorruptException unused7) {
                jSONObject = null;
            } catch (Throwable unused8) {
                jSONObject = null;
            }
        } catch (SQLiteDatabaseCorruptException unused9) {
            jSONObject = null;
            sQLiteDatabaseM65060a = null;
        } catch (Throwable unused10) {
            jSONObject = null;
            sQLiteDatabaseM65060a = null;
        }
    }

    /* JADX INFO: renamed from: h */
    public void m65104h() {
        SQLiteDatabase sQLiteDatabaseM65060a = null;
        try {
            try {
                try {
                    sQLiteDatabaseM65060a = C11872i.m65059a(f67544d).m65060a();
                    sQLiteDatabaseM65060a.beginTransaction();
                    if (this.f67550j.size() > 0) {
                        for (int i10 = 0; i10 < this.f67550j.size(); i10++) {
                            sQLiteDatabaseM65060a.execSQL("delete from __et where rowid=" + this.f67550j.get(i10));
                        }
                    }
                    this.f67550j.clear();
                    sQLiteDatabaseM65060a.setTransactionSuccessful();
                } finally {
                    if (sQLiteDatabaseM65060a != null) {
                        try {
                            sQLiteDatabaseM65060a.endTransaction();
                        } catch (Throwable unused) {
                        }
                    }
                    C11872i.m65059a(f67544d).m65061b();
                }
            } catch (SQLiteDatabaseCorruptException unused2) {
                C11873j.m65065a(f67544d);
            } catch (Throwable unused3) {
                if (sQLiteDatabaseM65060a != null) {
                }
            }
        } catch (Throwable unused4) {
        }
    }

    /* JADX INFO: renamed from: i */
    public void m65105i() {
        SQLiteDatabase sQLiteDatabaseM65060a = null;
        try {
            try {
                try {
                    sQLiteDatabaseM65060a = C11872i.m65059a(f67544d).m65060a();
                    sQLiteDatabaseM65060a.beginTransaction();
                    sQLiteDatabaseM65060a.execSQL("delete from __er");
                    sQLiteDatabaseM65060a.setTransactionSuccessful();
                } finally {
                    if (sQLiteDatabaseM65060a != null) {
                        try {
                            sQLiteDatabaseM65060a.endTransaction();
                        } catch (Throwable unused) {
                        }
                    }
                    C11872i.m65059a(f67544d).m65061b();
                }
            } catch (SQLiteDatabaseCorruptException unused2) {
                C11873j.m65065a(f67544d);
            } catch (Throwable unused3) {
                if (sQLiteDatabaseM65060a != null) {
                }
            }
        } catch (Throwable unused4) {
        }
    }

    /* JADX INFO: renamed from: j */
    public void m65106j() {
        SQLiteDatabase sQLiteDatabaseM65060a;
        if (!TextUtils.isEmpty(this.f67551k)) {
            try {
                try {
                    sQLiteDatabaseM65060a = C11872i.m65059a(f67544d).m65060a();
                    try {
                        sQLiteDatabaseM65060a.beginTransaction();
                        sQLiteDatabaseM65060a.execSQL("delete from __er where __i=\"" + this.f67551k + "\"");
                        sQLiteDatabaseM65060a.execSQL("delete from __et where __i=\"" + this.f67551k + "\"");
                        sQLiteDatabaseM65060a.setTransactionSuccessful();
                    } catch (SQLiteDatabaseCorruptException unused) {
                        try {
                            C11873j.m65065a(f67544d);
                            if (sQLiteDatabaseM65060a != null) {
                            }
                            C11872i.m65059a(f67544d).m65061b();
                            this.f67551k = null;
                        } catch (Throwable th2) {
                            if (sQLiteDatabaseM65060a != null) {
                                try {
                                    sQLiteDatabaseM65060a.endTransaction();
                                } catch (Throwable unused2) {
                                }
                            }
                            C11872i.m65059a(f67544d).m65061b();
                            throw th2;
                        }
                    } catch (Throwable unused3) {
                        if (sQLiteDatabaseM65060a != null) {
                        }
                        C11872i.m65059a(f67544d).m65061b();
                        this.f67551k = null;
                    }
                } catch (SQLiteDatabaseCorruptException unused4) {
                    sQLiteDatabaseM65060a = null;
                } catch (Throwable unused5) {
                    sQLiteDatabaseM65060a = null;
                }
                sQLiteDatabaseM65060a.endTransaction();
            } catch (Throwable unused6) {
            }
            C11872i.m65059a(f67544d).m65061b();
        }
        this.f67551k = null;
    }

    /* JADX INFO: renamed from: d */
    public String m65099d(String str) {
        try {
            return TextUtils.isEmpty(f67545e) ? str : new String(DataHelper.decrypt(Base64.decode(str.getBytes(), 0), f67545e.getBytes()));
        } catch (Exception unused) {
            if (Build.VERSION.SDK_INT >= 29 && !TextUtils.isEmpty(str)) {
                try {
                    new JSONObject(str);
                    UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> UMStoreManager decrypt failed, return origin data.");
                    return str;
                } catch (Throwable unused2) {
                    return null;
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m65098c() {
        return this.f67552l.isEmpty();
    }

    /* JADX INFO: renamed from: b */
    private void m65080b(String str, JSONObject jSONObject, SQLiteDatabase sQLiteDatabase) {
        String strM65097c;
        try {
            long jLongValue = ((Long) jSONObject.get("__e")).longValue();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("__sp");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("__pp");
            String strM65097c2 = "";
            if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.length() <= 0) {
                strM65097c = "";
            } else {
                strM65097c = m65097c(jSONObjectOptJSONObject.toString());
            }
            if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.length() > 0) {
                strM65097c2 = m65097c(jSONObjectOptJSONObject2.toString());
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("__ii", str);
            contentValues.put("__e", String.valueOf(jLongValue));
            contentValues.put("__sp", strM65097c);
            contentValues.put("__pp", strM65097c2);
            contentValues.put("__av", UMGlobalContext.getInstance(f67544d).getAppVersion());
            contentValues.put("__vc", UMUtils.getAppVersionCode(f67544d));
            sQLiteDatabase.insert(C11870g.c.f67495a, null, contentValues);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public String m65097c(String str) {
        try {
            return TextUtils.isEmpty(f67545e) ? str : Base64.encodeToString(DataHelper.encrypt(str.getBytes(), f67545e.getBytes()), 0);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public JSONObject m65093b(boolean z10) {
        JSONObject jSONObject = new JSONObject();
        m65078b(jSONObject, z10);
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r13v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r13v7, types: [android.database.Cursor] */
    /* JADX INFO: renamed from: b */
    private void m65081b(JSONObject jSONObject, String str) {
        SQLiteDatabase sQLiteDatabaseM65060a;
        Cursor cursorM65072a;
        Cursor cursor = null;
        try {
            try {
                sQLiteDatabaseM65060a = C11872i.m65059a(f67544d).m65060a();
                try {
                    sQLiteDatabaseM65060a.beginTransaction();
                    if (!TextUtils.isEmpty(str)) {
                        cursorM65072a = m65072a(C11870g.a.f67471a, sQLiteDatabaseM65060a, null, "__i=? ", new String[]{str}, null, null, null, null);
                    } else {
                        try {
                            cursorM65072a = m65072a(C11870g.a.f67471a, sQLiteDatabaseM65060a, null, null, null, null, null, null, null);
                        } catch (SQLiteDatabaseCorruptException unused) {
                            jSONObject = cursor;
                            C11873j.m65065a(f67544d);
                            if (jSONObject != 0) {
                                jSONObject.close();
                            }
                            if (sQLiteDatabaseM65060a != null) {
                            }
                            C11872i.m65059a(f67544d).m65061b();
                        } catch (Throwable unused2) {
                            jSONObject = cursor;
                            C11873j.m65065a(f67544d);
                            if (jSONObject != 0) {
                                jSONObject.close();
                            }
                            if (sQLiteDatabaseM65060a != null) {
                            }
                            C11872i.m65059a(f67544d).m65061b();
                        }
                    }
                    cursor = cursorM65072a;
                    if (cursor != null) {
                        JSONArray jSONArray = new JSONArray();
                        while (cursor.moveToNext()) {
                            String string = cursor.getString(cursor.getColumnIndex("__a"));
                            if (!TextUtils.isEmpty(string)) {
                                jSONArray.put(new JSONObject(m65099d(string)));
                            }
                        }
                        if (jSONArray.length() > 0) {
                            jSONObject.put(C11869f.f67394U, jSONArray);
                        }
                    }
                    sQLiteDatabaseM65060a.setTransactionSuccessful();
                    if (cursor != null) {
                        cursor.close();
                    }
                } catch (SQLiteDatabaseCorruptException unused3) {
                } catch (Throwable unused4) {
                }
            } catch (Throwable th2) {
                if (jSONObject != 0) {
                    jSONObject.close();
                }
                if (sQLiteDatabaseM65060a != null) {
                    try {
                        sQLiteDatabaseM65060a.endTransaction();
                    } catch (Throwable unused5) {
                    }
                }
                C11872i.m65059a(f67544d).m65061b();
                throw th2;
            }
        } catch (SQLiteDatabaseCorruptException unused6) {
            jSONObject = 0;
            sQLiteDatabaseM65060a = null;
        } catch (Throwable unused7) {
            jSONObject = 0;
            sQLiteDatabaseM65060a = null;
        }
        try {
            sQLiteDatabaseM65060a.endTransaction();
        } catch (Throwable unused8) {
        }
        C11872i.m65059a(f67544d).m65061b();
    }

    /* JADX INFO: renamed from: b */
    private JSONArray m65079b(JSONArray jSONArray) {
        JSONArray jSONArray2 = new JSONArray();
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optLong("duration") > 0) {
                jSONArray2.put(jSONObjectOptJSONObject);
            }
        }
        return jSONArray2;
    }

    /* JADX INFO: renamed from: b */
    public void m65094b() {
        this.f67552l.clear();
    }

    /* JADX INFO: renamed from: b */
    public void m65096b(boolean z10, boolean z11) {
        SQLiteDatabase sQLiteDatabaseM65060a = null;
        try {
            try {
                try {
                    sQLiteDatabaseM65060a = C11872i.m65059a(f67544d).m65060a();
                    sQLiteDatabaseM65060a.beginTransaction();
                    if (z11) {
                        if (z10) {
                            sQLiteDatabaseM65060a.execSQL("delete from __sd");
                        }
                    } else if (this.f67549i.size() > 0) {
                        for (int i10 = 0; i10 < this.f67549i.size(); i10++) {
                            sQLiteDatabaseM65060a.execSQL("delete from __sd where __ii=\"" + this.f67549i.get(i10) + "\"");
                        }
                    }
                    sQLiteDatabaseM65060a.setTransactionSuccessful();
                } finally {
                    if (sQLiteDatabaseM65060a != null) {
                        try {
                            sQLiteDatabaseM65060a.endTransaction();
                        } catch (Throwable unused) {
                        }
                    }
                    C11872i.m65059a(f67544d).m65061b();
                }
            } catch (SQLiteDatabaseCorruptException unused2) {
                C11873j.m65065a(f67544d);
            } catch (Throwable unused3) {
                if (sQLiteDatabaseM65060a != null) {
                }
            }
        } catch (Throwable unused4) {
        }
    }

    /* JADX INFO: renamed from: b */
    public void m65095b(String str) {
        SQLiteDatabase sQLiteDatabaseM65060a = null;
        try {
            try {
                try {
                    sQLiteDatabaseM65060a = C11872i.m65059a(f67544d).m65060a();
                    sQLiteDatabaseM65060a.beginTransaction();
                    if (!TextUtils.isEmpty(str)) {
                        sQLiteDatabaseM65060a.execSQL("delete from __is where __ii=\"" + str + "\"");
                    }
                    sQLiteDatabaseM65060a.setTransactionSuccessful();
                } finally {
                    if (sQLiteDatabaseM65060a != null) {
                        try {
                            sQLiteDatabaseM65060a.endTransaction();
                        } catch (Throwable unused) {
                        }
                    }
                    C11872i.m65059a(f67544d).m65061b();
                }
            } catch (SQLiteDatabaseCorruptException unused2) {
                C11873j.m65065a(f67544d);
            } catch (Throwable unused3) {
                if (sQLiteDatabaseM65060a != null) {
                }
            }
        } catch (Throwable unused4) {
        }
    }

    /* JADX INFO: renamed from: a */
    private Cursor m65072a(String str, SQLiteDatabase sQLiteDatabase, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
        if (sQLiteDatabase == null) {
            return null;
        }
        try {
            if (sQLiteDatabase.isOpen()) {
                return sQLiteDatabase.query(str, strArr, str2, strArr2, str3, str4, str5, str6);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m65087a() {
        this.f67549i.clear();
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a2, code lost:
    
        if (r2 != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a4, code lost:
    
        r2.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ad, code lost:
    
        if (r2 != null) goto L24;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m65088a(JSONArray jSONArray) {
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseM65060a = C11872i.m65059a(f67544d).m65060a();
                try {
                    try {
                        sQLiteDatabaseM65060a.beginTransaction();
                        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                            try {
                                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                                ContentValues contentValues = new ContentValues();
                                String strOptString = jSONObject.optString("__i");
                                if (TextUtils.isEmpty(strOptString) || "-1".equals(strOptString)) {
                                    strOptString = C11886w.m65230a().m65240b();
                                    if (TextUtils.isEmpty(strOptString)) {
                                        strOptString = "-1";
                                    }
                                }
                                contentValues.put("__i", strOptString);
                                contentValues.put("__e", jSONObject.optString("id"));
                                contentValues.put("__t", Integer.valueOf(jSONObject.optInt("__t")));
                                contentValues.put("__av", UMUtils.getAppVersionName(f67544d));
                                contentValues.put("__vc", UMUtils.getAppVersionCode(f67544d));
                                jSONObject.remove("__i");
                                jSONObject.remove("__t");
                                contentValues.put("__s", m65097c(jSONObject.toString()));
                                sQLiteDatabaseM65060a.insert(C11870g.b.f67482a, null, contentValues);
                            } catch (Exception unused) {
                            }
                        }
                        sQLiteDatabaseM65060a.setTransactionSuccessful();
                        sQLiteDatabaseM65060a.endTransaction();
                    } catch (Throwable unused2) {
                        sQLiteDatabase = sQLiteDatabaseM65060a;
                    }
                } catch (SQLiteDatabaseCorruptException unused3) {
                    sQLiteDatabase = sQLiteDatabaseM65060a;
                    try {
                        C11873j.m65065a(f67544d);
                    } finally {
                        if (sQLiteDatabase != null) {
                            try {
                                sQLiteDatabase.endTransaction();
                            } catch (Throwable unused4) {
                            }
                        }
                        C11872i.m65059a(f67544d).m65061b();
                    }
                }
            } catch (Throwable unused5) {
            }
        } catch (SQLiteDatabaseCorruptException unused6) {
        } catch (Throwable unused7) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0060, code lost:
    
        if (r0 != null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0062, code lost:
    
        r0.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006b, code lost:
    
        if (r0 != null) goto L13;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m65091a(String str, String str2, int i10) {
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseM65060a = C11872i.m65059a(f67544d).m65060a();
                try {
                    sQLiteDatabaseM65060a.beginTransaction();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("__i", str);
                    String strM65097c = m65097c(str2);
                    if (!TextUtils.isEmpty(strM65097c)) {
                        contentValues.put("__a", strM65097c);
                        contentValues.put("__t", Integer.valueOf(i10));
                        contentValues.put("__av", UMUtils.getAppVersionName(f67544d));
                        contentValues.put("__vc", UMUtils.getAppVersionCode(f67544d));
                        sQLiteDatabaseM65060a.insert(C11870g.a.f67471a, null, contentValues);
                    }
                    sQLiteDatabaseM65060a.setTransactionSuccessful();
                    sQLiteDatabaseM65060a.endTransaction();
                } catch (SQLiteDatabaseCorruptException unused) {
                    sQLiteDatabase = sQLiteDatabaseM65060a;
                    try {
                        C11873j.m65065a(f67544d);
                    } finally {
                        if (sQLiteDatabase != null) {
                            try {
                                sQLiteDatabase.endTransaction();
                            } catch (Throwable unused2) {
                            }
                        }
                        C11872i.m65059a(f67544d).m65061b();
                    }
                } catch (Throwable unused3) {
                    sQLiteDatabase = sQLiteDatabaseM65060a;
                }
            } catch (Throwable unused4) {
            }
        } catch (SQLiteDatabaseCorruptException unused5) {
        } catch (Throwable unused6) {
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x008e, code lost:
    
        if (r2 != null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0090, code lost:
    
        r2.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0099, code lost:
    
        if (r2 != null) goto L31;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m65092a(String str, JSONObject jSONObject, a aVar) {
        if (jSONObject == null) {
            return false;
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseM65060a = C11872i.m65059a(f67544d).m65060a();
                try {
                    sQLiteDatabaseM65060a.beginTransaction();
                    if (aVar == a.BEGIN) {
                        long jLongValue = ((Long) jSONObject.opt("__e")).longValue();
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("__ii", str);
                        contentValues.put("__e", String.valueOf(jLongValue));
                        contentValues.put("__av", UMUtils.getAppVersionName(f67544d));
                        contentValues.put("__vc", UMUtils.getAppVersionCode(f67544d));
                        sQLiteDatabaseM65060a.insert(C11870g.d.f67508a, null, contentValues);
                    } else if (aVar == a.INSTANTSESSIONBEGIN) {
                        m65080b(str, jSONObject, sQLiteDatabaseM65060a);
                    } else if (aVar == a.END) {
                        m65075a(str, jSONObject, sQLiteDatabaseM65060a);
                    } else if (aVar == a.PAGE) {
                        m65076a(str, jSONObject, sQLiteDatabaseM65060a, "__a");
                    } else if (aVar == a.AUTOPAGE) {
                        m65076a(str, jSONObject, sQLiteDatabaseM65060a, C11870g.d.a.f67511c);
                    } else if (aVar == a.NEWSESSION) {
                        m65082c(str, jSONObject, sQLiteDatabaseM65060a);
                    }
                    sQLiteDatabaseM65060a.setTransactionSuccessful();
                    sQLiteDatabaseM65060a.endTransaction();
                } catch (SQLiteDatabaseCorruptException unused) {
                    sQLiteDatabase = sQLiteDatabaseM65060a;
                    try {
                        C11873j.m65065a(f67544d);
                    } finally {
                        if (sQLiteDatabase != null) {
                            try {
                                sQLiteDatabase.endTransaction();
                            } catch (Throwable unused2) {
                            }
                        }
                        C11872i.m65059a(f67544d).m65061b();
                    }
                } catch (Throwable unused3) {
                    sQLiteDatabase = sQLiteDatabaseM65060a;
                }
            } catch (Throwable unused4) {
            }
        } catch (SQLiteDatabaseCorruptException unused5) {
        } catch (Throwable unused6) {
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private void m65075a(String str, JSONObject jSONObject, SQLiteDatabase sQLiteDatabase) {
        String strM65097c;
        try {
            long jLongValue = ((Long) jSONObject.opt(C11870g.d.a.f67515g)).longValue();
            Object objOpt = jSONObject.opt(C11870g.d.a.f67516h);
            long jLongValue2 = (objOpt == null || !(objOpt instanceof Long)) ? 0L : ((Long) objOpt).longValue();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("__sp");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("__pp");
            String strM65097c2 = "";
            if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.length() <= 0) {
                strM65097c = "";
            } else {
                strM65097c = m65097c(jSONObjectOptJSONObject.toString());
            }
            if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.length() > 0) {
                strM65097c2 = m65097c(jSONObjectOptJSONObject2.toString());
            }
            sQLiteDatabase.execSQL("update __sd set __f=\"" + jLongValue + "\", __g=\"" + jLongValue2 + "\", __sp=\"" + strM65097c + "\", __pp=\"" + strM65097c2 + "\" where __ii=\"" + str + "\"");
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0055 A[Catch: Exception -> 0x0058, TRY_LEAVE, TryCatch #3 {Exception -> 0x0058, blocks: (B:18:0x0050, B:20:0x0055), top: B:33:0x0050 }] */
    /* JADX INFO: renamed from: a */
    public long m65085a(String str) throws Throwable {
        SQLiteDatabase sQLiteDatabaseM65060a;
        Cursor cursorM65072a = null;
        long j10 = 0;
        try {
            try {
                sQLiteDatabaseM65060a = C11872i.m65059a(f67544d).m65060a();
                try {
                    sQLiteDatabaseM65060a.beginTransaction();
                    cursorM65072a = m65072a(C11870g.d.f67508a, sQLiteDatabaseM65060a, new String[]{C11870g.d.a.f67515g}, "__ii=? ", new String[]{str}, null, null, null, null);
                    if (cursorM65072a != null) {
                        cursorM65072a.moveToFirst();
                        j10 = cursorM65072a.getLong(cursorM65072a.getColumnIndex(C11870g.d.a.f67515g));
                    }
                    if (cursorM65072a != null) {
                        cursorM65072a.close();
                    }
                } catch (Exception unused) {
                    if (cursorM65072a != null) {
                        cursorM65072a.close();
                    }
                    if (sQLiteDatabaseM65060a != null) {
                    }
                    C11872i.m65059a(f67544d).m65061b();
                    return j10;
                } catch (Throwable th2) {
                    th = th2;
                    if (cursorM65072a != null) {
                        try {
                            cursorM65072a.close();
                            if (sQLiteDatabaseM65060a != null) {
                                sQLiteDatabaseM65060a.endTransaction();
                            }
                        } catch (Exception unused2) {
                            C11872i.m65059a(f67544d).m65061b();
                            throw th;
                        }
                    } else if (sQLiteDatabaseM65060a != null) {
                        sQLiteDatabaseM65060a.endTransaction();
                    }
                    C11872i.m65059a(f67544d).m65061b();
                    throw th;
                }
            } catch (Exception unused3) {
            }
        } catch (Exception unused4) {
            sQLiteDatabaseM65060a = null;
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabaseM65060a = null;
        }
        sQLiteDatabaseM65060a.endTransaction();
        C11872i.m65059a(f67544d).m65061b();
        return j10;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0055 A[Catch: all -> 0x0062, LOOP:1: B:53:0x004f->B:23:0x0055, LOOP_END, TryCatch #1 {all -> 0x0062, blocks: (B:21:0x004f, B:23:0x0055, B:25:0x0065, B:27:0x0070, B:28:0x0075, B:35:0x0084, B:37:0x008a, B:39:0x0090, B:41:0x0096, B:43:0x00a4, B:40:0x0093), top: B:53:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0070 A[Catch: all -> 0x0062, TryCatch #1 {all -> 0x0062, blocks: (B:21:0x004f, B:23:0x0055, B:25:0x0065, B:27:0x0070, B:28:0x0075, B:35:0x0084, B:37:0x008a, B:39:0x0090, B:41:0x0096, B:43:0x00a4, B:40:0x0093), top: B:53:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:31:0x007d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x007f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0083  */
    /* JADX WARN: Code duplicated, block: B:39:0x0090 A[Catch: all -> 0x0062, TRY_ENTER, TryCatch #1 {all -> 0x0062, blocks: (B:21:0x004f, B:23:0x0055, B:25:0x0065, B:27:0x0070, B:28:0x0075, B:35:0x0084, B:37:0x008a, B:39:0x0090, B:41:0x0096, B:43:0x00a4, B:40:0x0093), top: B:53:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a4 A[Catch: all -> 0x0062, TRY_LEAVE, TryCatch #1 {all -> 0x0062, blocks: (B:21:0x004f, B:23:0x0055, B:25:0x0065, B:27:0x0070, B:28:0x0075, B:35:0x0084, B:37:0x008a, B:39:0x0090, B:41:0x0096, B:43:0x00a4, B:40:0x0093), top: B:53:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x004f A[EXC_TOP_SPLITTER, LOOP:1: B:53:0x004f->B:23:0x0055, LOOP_START, PHI: r12
      0x004f: PHI (r12v2 java.lang.String) = (r12v7 java.lang.String), (r12v3 java.lang.String) binds: [B:20:0x004d, B:23:0x0055] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x00a4, please report this as an issue */
    @SuppressLint({JNISearchConst.JNI_RANGE})
    /* JADX INFO: renamed from: a */
    private void m65076a(String str, JSONObject jSONObject, SQLiteDatabase sQLiteDatabase, String str2) throws JSONException {
        JSONArray jSONArray;
        JSONArray jSONArrayOptJSONArray;
        Cursor cursorM65072a;
        JSONArray jSONArray2;
        int i10;
        String strM65097c;
        JSONObject jSONObject2;
        Cursor cursor = null;
        strM65099d = null;
        String strM65099d = null;
        try {
            if ("__a".equals(str2)) {
                jSONArrayOptJSONArray = jSONObject.optJSONArray("__a");
                if (jSONArrayOptJSONArray == null) {
                    return;
                }
                if (jSONArrayOptJSONArray.length() <= 0) {
                    return;
                }
            } else {
                if (C11870g.d.a.f67511c.equals(str2)) {
                    jSONArrayOptJSONArray = jSONObject.optJSONArray(C11870g.d.a.f67511c);
                    if (jSONArrayOptJSONArray == null) {
                        return;
                    }
                    if (jSONArrayOptJSONArray.length() <= 0) {
                        return;
                    }
                } else {
                    jSONArray = null;
                }
                cursorM65072a = m65072a(C11870g.d.f67508a, sQLiteDatabase, new String[]{str2}, "__ii=? ", new String[]{str}, null, null, null, null);
                if (cursorM65072a != null) {
                    while (cursorM65072a.moveToNext()) {
                        try {
                            strM65099d = m65099d(cursorM65072a.getString(cursorM65072a.getColumnIndex(str2)));
                        } catch (Throwable unused) {
                            cursor = cursorM65072a;
                            if (cursor != null) {
                                cursor.close();
                                return;
                            }
                            return;
                        }
                    }
                }
                jSONArray2 = new JSONArray();
                if (!TextUtils.isEmpty(strM65099d)) {
                    jSONArray2 = new JSONArray(strM65099d);
                }
                if (jSONArray2.length() > 1000) {
                    if (cursorM65072a != null) {
                        cursorM65072a.close();
                        return;
                    }
                    return;
                }
                for (i10 = 0; i10 < jSONArray.length(); i10++) {
                    try {
                        jSONObject2 = jSONArray.getJSONObject(i10);
                        if (jSONObject2 != null) {
                            jSONArray2.put(jSONObject2);
                        }
                    } catch (JSONException unused2) {
                    }
                }
                strM65097c = m65097c(jSONArray2.toString());
                if (!TextUtils.isEmpty(strM65097c)) {
                    sQLiteDatabase.execSQL("update __sd set " + str2 + "=\"" + strM65097c + "\" where __ii=\"" + str + "\"");
                }
                if (cursorM65072a != null) {
                    cursorM65072a.close();
                }
            }
            jSONArray = jSONArrayOptJSONArray;
            cursorM65072a = m65072a(C11870g.d.f67508a, sQLiteDatabase, new String[]{str2}, "__ii=? ", new String[]{str}, null, null, null, null);
            if (cursorM65072a != null) {
                while (cursorM65072a.moveToNext()) {
                    strM65099d = m65099d(cursorM65072a.getString(cursorM65072a.getColumnIndex(str2)));
                }
            }
            jSONArray2 = new JSONArray();
            if (!TextUtils.isEmpty(strM65099d)) {
                jSONArray2 = new JSONArray(strM65099d);
            }
            if (jSONArray2.length() > 1000) {
                if (cursorM65072a != null) {
                    cursorM65072a.close();
                    return;
                }
                return;
            }
            while (i10 < jSONArray.length()) {
                jSONObject2 = jSONArray.getJSONObject(i10);
                if (jSONObject2 != null) {
                    jSONArray2.put(jSONObject2);
                }
            }
            strM65097c = m65097c(jSONArray2.toString());
            if (!TextUtils.isEmpty(strM65097c)) {
                sQLiteDatabase.execSQL("update __sd set " + str2 + "=\"" + strM65097c + "\" where __ii=\"" + str + "\"");
            }
            if (cursorM65072a != null) {
                cursorM65072a.close();
            }
        } catch (Throwable unused3) {
        }
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m65086a(boolean z10) {
        m65087a();
        this.f67550j.clear();
        JSONObject jSONObject = new JSONObject();
        if (!z10) {
            m65074a(jSONObject, z10);
            m65081b(jSONObject, (String) null);
            m65077a(jSONObject, (String) null);
            return jSONObject;
        }
        String strM65074a = m65074a(jSONObject, z10);
        if (!TextUtils.isEmpty(strM65074a)) {
            m65081b(jSONObject, strM65074a);
            m65077a(jSONObject, strM65074a);
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r13v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r13v7, types: [android.database.Cursor] */
    /* JADX INFO: renamed from: a */
    private void m65077a(JSONObject jSONObject, String str) {
        SQLiteDatabase sQLiteDatabaseM65060a;
        C11874k c11874k;
        Cursor cursorM65072a;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        Cursor cursor = null;
        try {
            try {
                sQLiteDatabaseM65060a = C11872i.m65059a(f67544d).m65060a();
                try {
                    sQLiteDatabaseM65060a.beginTransaction();
                    if (!TextUtils.isEmpty(str)) {
                        cursorM65072a = m65072a(C11870g.b.f67482a, sQLiteDatabaseM65060a, null, "__i=? ", new String[]{str}, null, null, null, null);
                        c11874k = this;
                    } else {
                        c11874k = this;
                        try {
                            cursorM65072a = c11874k.m65072a(C11870g.b.f67482a, sQLiteDatabaseM65060a, null, null, null, null, null, null, null);
                        } catch (SQLiteDatabaseCorruptException unused) {
                            jSONObject = cursor;
                            C11873j.m65065a(f67544d);
                            if (jSONObject != 0) {
                                jSONObject.close();
                            }
                            if (sQLiteDatabaseM65060a != null) {
                            }
                            C11872i.m65059a(f67544d).m65061b();
                        } catch (Throwable unused2) {
                            jSONObject = cursor;
                            C11873j.m65065a(f67544d);
                            if (jSONObject != 0) {
                                jSONObject.close();
                            }
                            if (sQLiteDatabaseM65060a != null) {
                            }
                            C11872i.m65059a(f67544d).m65061b();
                        }
                    }
                    cursor = cursorM65072a;
                    if (cursor != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        JSONObject jSONObject3 = new JSONObject();
                        String strM65240b = C11886w.m65230a().m65240b();
                        while (cursor.moveToNext()) {
                            int i10 = cursor.getInt(cursor.getColumnIndex("__t"));
                            String string = cursor.getString(cursor.getColumnIndex("__i"));
                            String string2 = cursor.getString(cursor.getColumnIndex("__s"));
                            if (TextUtils.isEmpty(string) || "-1".equals(string)) {
                                if (!TextUtils.isEmpty(strM65240b)) {
                                    string = strM65240b;
                                }
                            }
                            c11874k.f67550j.add(Integer.valueOf(cursor.getInt(0)));
                            if (i10 != 2049) {
                                if (i10 == 2050 && !TextUtils.isEmpty(string2)) {
                                    JSONObject jSONObject4 = new JSONObject(m65099d(string2));
                                    if (jSONObject3.has(string)) {
                                        jSONArray = jSONObject3.optJSONArray(string);
                                    } else {
                                        jSONArray = new JSONArray();
                                    }
                                    jSONArray.put(jSONObject4);
                                    jSONObject3.put(string, jSONArray);
                                }
                            } else if (!TextUtils.isEmpty(string2)) {
                                JSONObject jSONObject5 = new JSONObject(m65099d(string2));
                                if (jSONObject2.has(string)) {
                                    jSONArray2 = jSONObject2.optJSONArray(string);
                                } else {
                                    jSONArray2 = new JSONArray();
                                }
                                jSONArray2.put(jSONObject5);
                                jSONObject2.put(string, jSONArray2);
                            }
                        }
                        if (jSONObject2.length() > 0) {
                            JSONArray jSONArray3 = new JSONArray();
                            Iterator<String> itKeys = jSONObject2.keys();
                            while (itKeys.hasNext()) {
                                JSONObject jSONObject6 = new JSONObject();
                                String next = itKeys.next();
                                jSONObject6.put(next, new JSONArray(jSONObject2.optString(next)));
                                if (jSONObject6.length() > 0) {
                                    jSONArray3.put(jSONObject6);
                                }
                            }
                            if (jSONArray3.length() > 0) {
                                jSONObject.put("ekv", jSONArray3);
                            }
                        }
                        if (jSONObject3.length() > 0) {
                            JSONArray jSONArray4 = new JSONArray();
                            Iterator<String> itKeys2 = jSONObject3.keys();
                            while (itKeys2.hasNext()) {
                                JSONObject jSONObject7 = new JSONObject();
                                String next2 = itKeys2.next();
                                jSONObject7.put(next2, new JSONArray(jSONObject3.optString(next2)));
                                if (jSONObject7.length() > 0) {
                                    jSONArray4.put(jSONObject7);
                                }
                            }
                            if (jSONArray4.length() > 0) {
                                jSONObject.put(C11869f.f67399Z, jSONArray4);
                            }
                        }
                    }
                    sQLiteDatabaseM65060a.setTransactionSuccessful();
                    if (cursor != null) {
                        cursor.close();
                    }
                } catch (SQLiteDatabaseCorruptException unused3) {
                } catch (Throwable unused4) {
                }
            } catch (Throwable th2) {
                if (jSONObject != 0) {
                    jSONObject.close();
                }
                if (sQLiteDatabaseM65060a != null) {
                    try {
                        sQLiteDatabaseM65060a.endTransaction();
                    } catch (Throwable unused5) {
                    }
                }
                C11872i.m65059a(f67544d).m65061b();
                throw th2;
            }
        } catch (SQLiteDatabaseCorruptException unused6) {
            jSONObject = 0;
            sQLiteDatabaseM65060a = null;
        } catch (Throwable unused7) {
            jSONObject = 0;
            sQLiteDatabaseM65060a = null;
        }
        try {
            sQLiteDatabaseM65060a.endTransaction();
        } catch (Throwable unused8) {
        }
        C11872i.m65059a(f67544d).m65061b();
    }

    /* JADX INFO: renamed from: a */
    public static C11874k m65073a(Context context) {
        C11874k c11874k = b.f67560a;
        if (f67544d == null && context != null) {
            f67544d = context.getApplicationContext();
            c11874k.m65083k();
        }
        return c11874k;
    }

    /* JADX INFO: renamed from: a */
    public void m65090a(boolean z10, boolean z11) {
        SQLiteDatabase sQLiteDatabaseM65060a = null;
        try {
            try {
                try {
                    sQLiteDatabaseM65060a = C11872i.m65059a(f67544d).m65060a();
                    sQLiteDatabaseM65060a.beginTransaction();
                    if (!z11) {
                        int size = this.f67552l.size();
                        int i10 = 0;
                        if (size > 0) {
                            int i11 = 0;
                            while (i10 < size) {
                                String str = this.f67552l.get(i10);
                                if (str == null) {
                                    i11 = 1;
                                }
                                sQLiteDatabaseM65060a.execSQL("delete from __is where __ii=\"" + str + "\"");
                                i10++;
                            }
                            i10 = i11;
                        }
                        if (i10 != 0) {
                            sQLiteDatabaseM65060a.execSQL("delete from __is where __ii is null");
                        }
                    } else if (z10) {
                        sQLiteDatabaseM65060a.execSQL("delete from __is");
                    }
                    sQLiteDatabaseM65060a.setTransactionSuccessful();
                } catch (Throwable th2) {
                    if (sQLiteDatabaseM65060a != null) {
                        try {
                            sQLiteDatabaseM65060a.endTransaction();
                        } catch (Throwable unused) {
                        }
                    }
                    C11872i.m65059a(f67544d).m65061b();
                    throw th2;
                }
            } catch (SQLiteDatabaseCorruptException unused2) {
                C11873j.m65065a(f67544d);
                if (sQLiteDatabaseM65060a != null) {
                }
                C11872i.m65059a(f67544d).m65061b();
            } catch (Throwable unused3) {
                C11873j.m65065a(f67544d);
                if (sQLiteDatabaseM65060a != null) {
                }
                C11872i.m65059a(f67544d).m65061b();
            }
            sQLiteDatabaseM65060a.endTransaction();
        } catch (Throwable unused4) {
        }
        C11872i.m65059a(f67544d).m65061b();
    }

    /* JADX INFO: renamed from: a */
    public void m65089a(boolean z10, String str) {
        SQLiteDatabase sQLiteDatabaseM65060a = null;
        try {
            try {
                try {
                    sQLiteDatabaseM65060a = C11872i.m65059a(f67544d).m65060a();
                    sQLiteDatabaseM65060a.beginTransaction();
                    if (!TextUtils.isEmpty(str)) {
                        sQLiteDatabaseM65060a.execSQL("delete from __er where __i=\"" + str + "\"");
                        sQLiteDatabaseM65060a.execSQL("delete from __et where __i=\"" + str + "\"");
                        this.f67550j.clear();
                        sQLiteDatabaseM65060a.execSQL("delete from __sd where __ii=\"" + str + "\"");
                    }
                    sQLiteDatabaseM65060a.setTransactionSuccessful();
                } finally {
                    if (sQLiteDatabaseM65060a != null) {
                        try {
                            sQLiteDatabaseM65060a.endTransaction();
                        } catch (Throwable unused) {
                        }
                    }
                    C11872i.m65059a(f67544d).m65061b();
                }
            } catch (SQLiteDatabaseCorruptException unused2) {
                C11873j.m65065a(f67544d);
            } catch (Throwable unused3) {
                if (sQLiteDatabaseM65060a != null) {
                }
            }
        } catch (Throwable unused4) {
        }
    }
}
