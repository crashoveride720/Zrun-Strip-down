package com.umeng.analytics.process;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.umeng.analytics.pro.C11882s;
import com.umeng.common.C11906a;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.utils.FileLockCallback;
import com.umeng.commonsdk.utils.FileLockUtil;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class UMProcessDBHelper {
    private static UMProcessDBHelper mInstance;
    private Context mContext;
    private FileLockUtil mFileLock = new FileLockUtil();
    private InsertEventCallback ekvCallBack = new InsertEventCallback();

    /* JADX INFO: renamed from: com.umeng.analytics.process.UMProcessDBHelper$a */
    public class C11894a implements Serializable {

        /* JADX INFO: renamed from: a */
        int f67777a;

        /* JADX INFO: renamed from: b */
        String f67778b;

        /* JADX INFO: renamed from: c */
        String f67779c;

        /* JADX INFO: renamed from: d */
        String f67780d;

        /* JADX INFO: renamed from: e */
        int f67781e;

        /* JADX INFO: renamed from: f */
        String f67782f;

        /* JADX INFO: renamed from: g */
        String f67783g;

        /* JADX INFO: renamed from: h */
        String f67784h;

        private C11894a() {
        }
    }

    private UMProcessDBHelper(Context context) {
        C11906a.m65322a().m65325a(context);
    }

    private List<C11894a> datasAdapter(String str, JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i10);
                    C11894a c11894a = new C11894a();
                    c11894a.f67779c = jSONObject.optString("id");
                    c11894a.f67783g = UMUtils.getAppVersionName(this.mContext);
                    c11894a.f67784h = UMUtils.getAppVersionCode(this.mContext);
                    c11894a.f67778b = jSONObject.optString("__i");
                    c11894a.f67781e = jSONObject.optInt("__t");
                    c11894a.f67782f = str;
                    if (jSONObject.has("ds")) {
                        jSONObject.remove("ds");
                    }
                    jSONObject.put("ds", getDataSource());
                    jSONObject.remove("__i");
                    jSONObject.remove("__t");
                    c11894a.f67780d = C11906a.m65322a().m65324a(jSONObject.toString());
                    jSONObject.remove("ds");
                    arrayList.add(c11894a);
                } catch (Exception unused) {
                }
            }
        }
        return arrayList;
    }

    private boolean dbIsExists(String str) {
        try {
            return new File(C11896b.m65262b(this.mContext, str)).exists();
        } catch (Throwable unused) {
            return false;
        }
    }

    private int getDataSource() {
        return 0;
    }

    public static UMProcessDBHelper getInstance(Context context) {
        if (mInstance == null) {
            synchronized (UMProcessDBHelper.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new UMProcessDBHelper(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        UMProcessDBHelper uMProcessDBHelper = mInstance;
        uMProcessDBHelper.mContext = context;
        return uMProcessDBHelper;
    }

    private boolean insertEvents_(String str, List<C11894a> list) throws Throwable {
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            return true;
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            SQLiteDatabase sQLiteDatabaseM65265a = C11897c.m65263a(this.mContext).m65265a(str);
            try {
                try {
                    sQLiteDatabaseM65265a.beginTransaction();
                    for (C11894a c11894a : list) {
                        try {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("__i", c11894a.f67778b);
                            contentValues.put("__e", c11894a.f67779c);
                            contentValues.put("__t", Integer.valueOf(c11894a.f67781e));
                            contentValues.put(InterfaceC11895a.a.f67799f, c11894a.f67782f);
                            contentValues.put("__av", c11894a.f67783g);
                            contentValues.put("__vc", c11894a.f67784h);
                            contentValues.put("__s", c11894a.f67780d);
                            sQLiteDatabaseM65265a.insert(InterfaceC11895a.a.f67794a, null, contentValues);
                        } catch (Exception unused) {
                        }
                    }
                    sQLiteDatabaseM65265a.setTransactionSuccessful();
                    try {
                        sQLiteDatabaseM65265a.endTransaction();
                    } catch (Throwable unused2) {
                    }
                    C11897c.m65263a(this.mContext).m65266b(str);
                    return true;
                } catch (Exception unused3) {
                    sQLiteDatabase = sQLiteDatabaseM65265a;
                    if (sQLiteDatabase != null) {
                        try {
                            sQLiteDatabase.endTransaction();
                        } catch (Throwable unused4) {
                        }
                    }
                    C11897c.m65263a(this.mContext).m65266b(str);
                    return false;
                }
            } catch (Throwable th2) {
                th = th2;
                sQLiteDatabase = sQLiteDatabaseM65265a;
                if (sQLiteDatabase != null) {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Throwable unused5) {
                    }
                }
                C11897c.m65263a(this.mContext).m65266b(str);
                throw th;
            }
        } catch (Exception unused6) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private boolean processIsService(Context context) {
        try {
            return context.getPackageManager().getServiceInfo(new ComponentName(context, this.mContext.getClass()), 0) != null;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processToMain(String str) throws Throwable {
        if (dbIsExists(str)) {
            List<C11894a> eventByProcess = readEventByProcess(str);
            if (!eventByProcess.isEmpty() && insertEvents_(InterfaceC11895a.f67793h, eventByProcess)) {
                deleteEventDatas(str, null, eventByProcess);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00bf A[Catch: Exception -> 0x00c2, TRY_LEAVE, TryCatch #7 {Exception -> 0x00c2, blocks: (B:33:0x00ba, B:35:0x00bf), top: B:47:0x00ba }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.umeng.analytics.process.UMProcessDBHelper$1] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    private List<C11894a> readEventByProcess(String str) throws Throwable {
        SQLiteDatabase sQLiteDatabaseM65265a;
        ArrayList arrayList = new ArrayList();
        ?? r10 = 0;
        r10 = 0;
        r10 = 0;
        r10 = 0;
        r10 = 0;
        r10 = 0;
        try {
            try {
                try {
                    sQLiteDatabaseM65265a = C11897c.m65263a(this.mContext).m65265a(str);
                    try {
                        sQLiteDatabaseM65265a.beginTransaction();
                        Cursor cursorQuery = sQLiteDatabaseM65265a.query(InterfaceC11895a.a.f67794a, null, null, null, null, null, null);
                        if (cursorQuery != null) {
                            while (cursorQuery.moveToNext()) {
                                try {
                                    C11894a c11894a = new C11894a();
                                    c11894a.f67777a = cursorQuery.getInt(0);
                                    c11894a.f67778b = cursorQuery.getString(cursorQuery.getColumnIndex("__i"));
                                    c11894a.f67779c = cursorQuery.getString(cursorQuery.getColumnIndex("__e"));
                                    c11894a.f67780d = cursorQuery.getString(cursorQuery.getColumnIndex("__s"));
                                    c11894a.f67781e = cursorQuery.getInt(cursorQuery.getColumnIndex("__t"));
                                    c11894a.f67782f = cursorQuery.getString(cursorQuery.getColumnIndex(InterfaceC11895a.a.f67799f));
                                    c11894a.f67783g = cursorQuery.getString(cursorQuery.getColumnIndex("__av"));
                                    c11894a.f67784h = cursorQuery.getString(cursorQuery.getColumnIndex("__vc"));
                                    arrayList.add(c11894a);
                                } catch (Exception e10) {
                                    e = e10;
                                    r10 = cursorQuery;
                                    e.printStackTrace();
                                    if (r10 != 0) {
                                        r10.close();
                                    }
                                    if (sQLiteDatabaseM65265a != null) {
                                    }
                                    C11897c.m65263a(this.mContext).m65266b(str);
                                    return arrayList;
                                } catch (Throwable th2) {
                                    th = th2;
                                    r10 = cursorQuery;
                                    if (r10 != 0) {
                                        try {
                                            r10.close();
                                            if (sQLiteDatabaseM65265a != null) {
                                                sQLiteDatabaseM65265a.endTransaction();
                                            }
                                        } catch (Exception unused) {
                                            C11897c.m65263a(this.mContext).m65266b(str);
                                            throw th;
                                        }
                                    } else if (sQLiteDatabaseM65265a != null) {
                                        sQLiteDatabaseM65265a.endTransaction();
                                    }
                                    C11897c.m65263a(this.mContext).m65266b(str);
                                    throw th;
                                }
                            }
                        }
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    } catch (Exception e11) {
                        e = e11;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e12) {
                e = e12;
                sQLiteDatabaseM65265a = null;
            } catch (Throwable th4) {
                th = th4;
                sQLiteDatabaseM65265a = null;
            }
            sQLiteDatabaseM65265a.endTransaction();
        } catch (Exception unused2) {
        }
        C11897c.m65263a(this.mContext).m65266b(str);
        return arrayList;
    }

    public void createDBByProcess(String str) {
        try {
            C11897c.m65263a(this.mContext).m65265a(str);
            C11897c.m65263a(this.mContext).m65266b(str);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void deleteEventDatas(String str, String str2, List<C11894a> list) throws Throwable {
        SQLiteDatabase sQLiteDatabaseM65265a;
        Throwable th2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            sQLiteDatabaseM65265a = C11897c.m65263a(this.mContext).m65265a(str);
            try {
                sQLiteDatabaseM65265a.beginTransaction();
                int size = list.size();
                if (size > 0) {
                    for (int i10 = 0; i10 < size; i10++) {
                        sQLiteDatabaseM65265a.execSQL("delete from __et_p where rowid=" + list.get(i10).f67777a);
                    }
                } else {
                    sQLiteDatabaseM65265a.delete(InterfaceC11895a.a.f67794a, null, null);
                }
                sQLiteDatabaseM65265a.setTransactionSuccessful();
                sQLiteDatabaseM65265a.endTransaction();
            } catch (Exception unused) {
                sQLiteDatabase = sQLiteDatabaseM65265a;
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.endTransaction();
                }
            } catch (Throwable th3) {
                th2 = th3;
                if (sQLiteDatabaseM65265a != null) {
                    sQLiteDatabaseM65265a.endTransaction();
                }
                C11897c.m65263a(this.mContext).m65266b(str);
                throw th2;
            }
        } catch (Exception unused2) {
        } catch (Throwable th4) {
            sQLiteDatabaseM65265a = null;
            th2 = th4;
        }
        C11897c.m65263a(this.mContext).m65266b(str);
    }

    public void deleteMainProcessEventDatasByIds(List<Integer> list) {
        SQLiteDatabase sQLiteDatabaseM65265a = null;
        try {
            sQLiteDatabaseM65265a = C11897c.m65263a(this.mContext).m65265a(InterfaceC11895a.f67793h);
            sQLiteDatabaseM65265a.beginTransaction();
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                sQLiteDatabaseM65265a.delete(InterfaceC11895a.a.f67794a, "id=?", new String[]{String.valueOf(it.next())});
            }
            sQLiteDatabaseM65265a.setTransactionSuccessful();
        } catch (Exception unused) {
            if (sQLiteDatabaseM65265a != null) {
            }
            C11897c.m65263a(this.mContext).m65266b(InterfaceC11895a.f67793h);
        } catch (Throwable th2) {
            if (sQLiteDatabaseM65265a != null) {
                sQLiteDatabaseM65265a.endTransaction();
            }
            C11897c.m65263a(this.mContext).m65266b(InterfaceC11895a.f67793h);
            throw th2;
        }
        sQLiteDatabaseM65265a.endTransaction();
        C11897c.m65263a(this.mContext).m65266b(InterfaceC11895a.f67793h);
    }

    public void insertEvents(String str, JSONArray jSONArray) throws Throwable {
        if (AnalyticsConstants.SUB_PROCESS_EVENT && !TextUtils.isEmpty(str)) {
            insertEvents_(str, datasAdapter(str, jSONArray));
        }
    }

    public void insertEventsInSubProcess(String str, JSONArray jSONArray) throws Throwable {
        if (AnalyticsConstants.SUB_PROCESS_EVENT && !TextUtils.isEmpty(str)) {
            File file = new File(C11896b.m65262b(this.mContext, str));
            if (file.exists()) {
                this.mFileLock.doFileOperateion(file, this.ekvCallBack, jSONArray);
            } else {
                insertEvents(str, jSONArray);
            }
        }
    }

    public void processDBToMain() {
        try {
            DBFileTraversalUtil.traverseDBFiles(C11896b.m65260a(this.mContext), new ProcessToMainCallback(), new DBFileTraversalUtil.InterfaceC11891a() { // from class: com.umeng.analytics.process.UMProcessDBHelper.1
                @Override // com.umeng.analytics.process.DBFileTraversalUtil.InterfaceC11891a
                /* JADX INFO: renamed from: a */
                public void mo65258a() {
                    if (AnalyticsConstants.SUB_PROCESS_EVENT) {
                        UMWorkDispatch.sendEvent(UMProcessDBHelper.this.mContext, UMProcessDBDatasSender.UM_PROCESS_CONSTRUCTMESSAGE, UMProcessDBDatasSender.getInstance(UMProcessDBHelper.this.mContext), null);
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x017f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0184 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public JSONObject readMainEvents(long j10, List<Integer> list) throws Throwable {
        SQLiteDatabase sQLiteDatabaseM65265a;
        Cursor cursor;
        JSONObject jSONObject = new JSONObject();
        Cursor cursorQuery = null;
        cursorQuery = null;
        cursorQuery = null;
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                sQLiteDatabaseM65265a = C11897c.m65263a(this.mContext).m65265a(InterfaceC11895a.f67793h);
                try {
                    sQLiteDatabaseM65265a.beginTransaction();
                    cursorQuery = sQLiteDatabaseM65265a.query(InterfaceC11895a.a.f67794a, null, null, null, null, null, null);
                    if (cursorQuery != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        String str = "";
                        while (cursorQuery.moveToNext()) {
                            int i10 = cursorQuery.getInt(cursorQuery.getColumnIndex("id"));
                            int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("__t"));
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("__i"));
                            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("__s"));
                            String string3 = cursorQuery.getString(cursorQuery.getColumnIndex(InterfaceC11895a.a.f67799f));
                            String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("__av"));
                            if (!TextUtils.isEmpty(string)) {
                                if (TextUtils.isEmpty(str)) {
                                    str = string4;
                                }
                                if (!TextUtils.isEmpty(string2) && i11 == 2049) {
                                    JSONObject jSONObject3 = new JSONObject(C11906a.m65322a().m65326b(string2));
                                    String strOptString = jSONObject3.optString("pn");
                                    if (TextUtils.isEmpty(strOptString) || NetworkUtil.NETWORK_CLASS_UNKNOWN.equals(strOptString)) {
                                        jSONObject3.put("pn", this.mContext.getPackageName() + SystemInfoUtil.COLON + string3);
                                    }
                                    JSONArray jSONArrayOptJSONArray = jSONObject2.has(string) ? jSONObject2.optJSONArray(string) : new JSONArray();
                                    if (C11882s.m65204a(jSONObject3) + C11882s.m65203a(jSONArrayOptJSONArray) > j10 || !str.equalsIgnoreCase(string4)) {
                                        break;
                                        break;
                                    }
                                    list.add(Integer.valueOf(i10));
                                    jSONArrayOptJSONArray.put(jSONObject3);
                                    jSONObject2.put(string, jSONArrayOptJSONArray);
                                }
                            }
                        }
                        if (jSONObject2.length() > 0) {
                            JSONArray jSONArray = new JSONArray();
                            Iterator<String> itKeys = jSONObject2.keys();
                            while (itKeys.hasNext()) {
                                JSONObject jSONObject4 = new JSONObject();
                                String next = itKeys.next();
                                jSONObject4.put(next, new JSONArray(jSONObject2.optString(next)));
                                if (jSONObject4.length() > 0) {
                                    jSONArray.put(jSONObject4);
                                }
                            }
                            if (jSONArray.length() > 0) {
                                jSONObject.put("ekv", jSONArray);
                            }
                        }
                    }
                    sQLiteDatabaseM65265a.setTransactionSuccessful();
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    sQLiteDatabaseM65265a.endTransaction();
                } catch (Exception unused) {
                    cursor = cursorQuery;
                    sQLiteDatabase = sQLiteDatabaseM65265a;
                    try {
                        UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 构建子进程事件数据异常，清除数据库数据。");
                        sQLiteDatabase.execSQL("delete from __et_p");
                        sQLiteDatabase.setTransactionSuccessful();
                        if (cursor != null) {
                            cursor.close();
                        }
                        sQLiteDatabase.endTransaction();
                    } catch (Throwable th2) {
                        th = th2;
                        sQLiteDatabaseM65265a = sQLiteDatabase;
                        cursorQuery = cursor;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        if (sQLiteDatabaseM65265a != null) {
                            try {
                                sQLiteDatabaseM65265a.endTransaction();
                            } catch (Throwable unused2) {
                            }
                        }
                        C11897c.m65263a(this.mContext).m65266b(InterfaceC11895a.f67793h);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    if (sQLiteDatabaseM65265a != null) {
                        sQLiteDatabaseM65265a.endTransaction();
                    }
                    C11897c.m65263a(this.mContext).m65266b(InterfaceC11895a.f67793h);
                    throw th;
                }
            } catch (Throwable unused3) {
            }
        } catch (Exception unused4) {
            cursor = null;
        } catch (Throwable th4) {
            th = th4;
            sQLiteDatabaseM65265a = null;
        }
        C11897c.m65263a(this.mContext).m65266b(InterfaceC11895a.f67793h);
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x008a A[Catch: Exception -> 0x008d, TRY_LEAVE, TryCatch #1 {Exception -> 0x008d, blocks: (B:36:0x0085, B:38:0x008a), top: B:52:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x009f A[Catch: Exception -> 0x00a2, TRY_LEAVE, TryCatch #7 {Exception -> 0x00a2, blocks: (B:42:0x009a, B:44:0x009f), top: B:59:0x009a }] */
    public JSONObject readVersionInfoFromColumId(Integer num) throws Throwable {
        SQLiteDatabase sQLiteDatabaseM65265a;
        JSONObject jSONObject;
        Cursor cursor = null;
        jSONObject = null;
        JSONObject jSONObject2 = null;
        cursor = null;
        cursor = null;
        cursor = null;
        try {
            sQLiteDatabaseM65265a = C11897c.m65263a(this.mContext).m65265a(InterfaceC11895a.f67793h);
            try {
                try {
                    sQLiteDatabaseM65265a.beginTransaction();
                    Cursor cursorQuery = sQLiteDatabaseM65265a.query(InterfaceC11895a.a.f67794a, null, "rowid=?", new String[]{String.valueOf(num)}, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            try {
                                if (cursorQuery.moveToNext()) {
                                    jSONObject = new JSONObject();
                                    try {
                                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("__av"));
                                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("__vc"));
                                        if (!TextUtils.isEmpty(string)) {
                                            jSONObject.put("__av", string);
                                        }
                                        if (!TextUtils.isEmpty(string2)) {
                                            jSONObject.put("__vc", string2);
                                        }
                                        jSONObject2 = jSONObject;
                                    } catch (Exception e10) {
                                        e = e10;
                                        cursor = cursorQuery;
                                        e.printStackTrace();
                                        if (cursor != null) {
                                            try {
                                                cursor.close();
                                                if (sQLiteDatabaseM65265a != null) {
                                                    sQLiteDatabaseM65265a.endTransaction();
                                                }
                                            } catch (Exception unused) {
                                                C11897c.m65263a(this.mContext).m65266b(InterfaceC11895a.f67793h);
                                                return jSONObject;
                                            }
                                        } else if (sQLiteDatabaseM65265a != null) {
                                            sQLiteDatabaseM65265a.endTransaction();
                                        }
                                        C11897c.m65263a(this.mContext).m65266b(InterfaceC11895a.f67793h);
                                        return jSONObject;
                                    }
                                }
                            } catch (Exception e11) {
                                e = e11;
                                jSONObject = null;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = cursorQuery;
                            if (cursor != null) {
                                try {
                                    cursor.close();
                                    if (sQLiteDatabaseM65265a != null) {
                                        sQLiteDatabaseM65265a.endTransaction();
                                    }
                                } catch (Exception unused2) {
                                    C11897c.m65263a(this.mContext).m65266b(InterfaceC11895a.f67793h);
                                    throw th;
                                }
                            } else if (sQLiteDatabaseM65265a != null) {
                                sQLiteDatabaseM65265a.endTransaction();
                            }
                            C11897c.m65263a(this.mContext).m65266b(InterfaceC11895a.f67793h);
                            throw th;
                        }
                    }
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Exception unused3) {
                        }
                    }
                    sQLiteDatabaseM65265a.endTransaction();
                    C11897c.m65263a(this.mContext).m65266b(InterfaceC11895a.f67793h);
                    return jSONObject2;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e12) {
                e = e12;
                jSONObject = null;
            }
        } catch (Exception e13) {
            e = e13;
            jSONObject = null;
            sQLiteDatabaseM65265a = null;
        } catch (Throwable th4) {
            th = th4;
            sQLiteDatabaseM65265a = null;
        }
    }

    private UMProcessDBHelper() {
    }

    public class ProcessToMainCallback implements FileLockCallback {
        private ProcessToMainCallback() {
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        public boolean onFileLock(String str) throws Throwable {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            String str2 = InterfaceC11895a.f67788c;
            if (str.startsWith(str2)) {
                str = str.replaceFirst(str2, "");
            }
            UMProcessDBHelper.this.processToMain(str.replace(InterfaceC11895a.f67789d, ""));
            return true;
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        public boolean onFileLock(String str, Object obj) {
            return false;
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        public boolean onFileLock(File file, int i10) {
            return false;
        }
    }

    public class InsertEventCallback implements FileLockCallback {
        private InsertEventCallback() {
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        public boolean onFileLock(String str, Object obj) throws Throwable {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            String str2 = InterfaceC11895a.f67788c;
            if (str.startsWith(str2)) {
                str = str.replaceFirst(str2, "");
            }
            UMProcessDBHelper.this.insertEvents(str.replace(InterfaceC11895a.f67789d, ""), (JSONArray) obj);
            return true;
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        public boolean onFileLock(String str) {
            return false;
        }

        @Override // com.umeng.commonsdk.utils.FileLockCallback
        public boolean onFileLock(File file, int i10) {
            return false;
        }
    }
}
