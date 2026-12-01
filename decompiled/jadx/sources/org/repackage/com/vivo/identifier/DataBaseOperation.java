package org.repackage.com.vivo.identifier;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.util.Log;

/* JADX INFO: loaded from: classes6.dex */
public class DataBaseOperation {

    /* JADX INFO: renamed from: a */
    private static final String f88653a = "VMS_SDK_DB";

    /* JADX INFO: renamed from: b */
    private static final String f88654b = "content://com.vivo.vms.IdProvider/IdentifierId";

    /* JADX INFO: renamed from: c */
    private static final String f88655c = "content://com.vivo.abe.exidentifier/guid";

    /* JADX INFO: renamed from: d */
    private static final String f88656d = "value";

    /* JADX INFO: renamed from: e */
    private static final String f88657e = "OAID";

    /* JADX INFO: renamed from: f */
    private static final String f88658f = "AAID";

    /* JADX INFO: renamed from: g */
    private static final String f88659g = "VAID";

    /* JADX INFO: renamed from: h */
    private static final String f88660h = "OAIDBLACK";

    /* JADX INFO: renamed from: i */
    private static final String f88661i = "OAIDSTATUS";

    /* JADX INFO: renamed from: j */
    private static final String f88662j = "STATISTICS";

    /* JADX INFO: renamed from: k */
    private static final int f88663k = 0;

    /* JADX INFO: renamed from: l */
    private static final int f88664l = 1;

    /* JADX INFO: renamed from: m */
    private static final int f88665m = 2;

    /* JADX INFO: renamed from: n */
    private static final int f88666n = 3;

    /* JADX INFO: renamed from: o */
    private static final int f88667o = 4;

    /* JADX INFO: renamed from: p */
    private static final int f88668p = 5;

    /* JADX INFO: renamed from: q */
    private static final int f88669q = 6;

    /* JADX INFO: renamed from: r */
    private static final int f88670r = 7;

    /* JADX INFO: renamed from: s */
    private static final String f88671s = "UDID";

    /* JADX INFO: renamed from: t */
    private Context f88672t;

    public DataBaseOperation(Context context) {
        this.f88672t = context;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0067 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0078 A[Catch: all -> 0x0089, Exception -> 0x009c, TRY_ENTER, TryCatch #0 {Exception -> 0x009c, blocks: (B:26:0x0078, B:28:0x007e, B:31:0x008d), top: B:46:0x0076 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x007e A[Catch: all -> 0x0089, Exception -> 0x009c, TryCatch #0 {Exception -> 0x009c, blocks: (B:26:0x0078, B:28:0x007e, B:31:0x008d), top: B:46:0x0076 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x008d A[Catch: all -> 0x0089, Exception -> 0x009c, TRY_LEAVE, TryCatch #0 {Exception -> 0x009c, blocks: (B:26:0x0078, B:28:0x007e, B:31:0x008d), top: B:46:0x0076 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0094  */
    /* JADX WARN: Code duplicated, block: B:50:0x0068 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r9v9, types: [android.database.Cursor] */
    /* JADX INFO: renamed from: a */
    public String m84860a(int i10, String str) throws Throwable {
        Uri uri;
        Uri uri2;
        ?? Query;
        Throwable th2;
        ?? r10 = 0;
        string = null;
        string = null;
        string = null;
        String string = null;
        try {
            if (i10 == 0) {
                uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID");
            } else if (i10 == 1) {
                uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/VAID_" + str);
            } else if (i10 == 2) {
                uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/AAID_" + str);
            } else if (i10 == 3) {
                uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/UDID");
            } else if (i10 != 4) {
                if (i10 != 5) {
                    uri2 = null;
                    Query = i10;
                } else {
                    uri = Uri.parse(f88655c);
                }
                if (uri2 == null) {
                    return null;
                }
                try {
                    Query = this.f88672t.getContentResolver().query(uri2, null, null, null, null);
                    try {
                        if (Query != 0) {
                            Log.d(f88653a, "return cursor is null,return");
                        } else if (Query.moveToNext()) {
                            string = Query.getString(Query.getColumnIndex(f88656d));
                        }
                        if (Query != 0) {
                            Query.close();
                        }
                        return string;
                    } catch (Exception unused) {
                        Log.e(f88653a, "return cursor is error");
                        if (Query != 0) {
                            Query.close();
                        }
                        return string;
                    }
                } catch (Exception unused2) {
                    Query = 0;
                } catch (Throwable th3) {
                    th2 = th3;
                }
            } else {
                uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAIDSTATUS_" + str);
            }
            if (uri2 == null) {
                return null;
            }
            Query = this.f88672t.getContentResolver().query(uri2, null, null, null, null);
            if (Query != 0) {
                Log.d(f88653a, "return cursor is null,return");
            } else if (Query.moveToNext()) {
                string = Query.getString(Query.getColumnIndex(f88656d));
            }
            if (Query != 0) {
                Query.close();
            }
            return string;
        } catch (Throwable th4) {
            th2 = th4;
            r10 = Query;
        }
        uri2 = uri;
        Query = uri;
        if (r10 == 0) {
            throw th2;
        }
        r10.close();
        throw th2;
    }

    /* JADX INFO: renamed from: a */
    public boolean m84862a(int i10, String str, ContentValues[] contentValuesArr) {
        Uri uri;
        if (i10 == 6) {
            uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAIDBLACK_" + str);
        } else if (i10 != 7) {
            uri = null;
        } else {
            uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/STATISTICS_" + str);
        }
        if (uri == null) {
            return false;
        }
        try {
            int iBulkInsert = this.f88672t.getContentResolver().bulkInsert(uri, contentValuesArr);
            Log.d(f88653a, "insert:" + iBulkInsert);
            return iBulkInsert != 0;
        } catch (Exception unused) {
            Log.e(f88653a, "return insert is error");
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m84861a(int i10, String str, String str2, String str3) {
        Uri uri;
        if (i10 != 6) {
            uri = null;
        } else {
            uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAIDBLACK_" + str);
        }
        if (uri == null) {
            return false;
        }
        try {
            int iDelete = this.f88672t.getContentResolver().delete(uri, "packageName=? and uid=?", new String[]{str2, str3});
            Log.d(f88653a, "delete:" + iDelete);
            return iDelete != 0;
        } catch (Exception unused) {
            Log.e(f88653a, "return delete is error");
        }
    }
}
