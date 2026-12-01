package p272d2;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: renamed from: d2.d */
/* JADX INFO: loaded from: classes.dex */
public class C12948d {
    /* JADX INFO: renamed from: a */
    public static void m69855a(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                C12946b.m69853a(autoCloseable);
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m69856b(Context context, Uri uri) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = context.getContentResolver().query(uri, new String[]{"document_id"}, null, null, null);
            return cursorQuery.getCount() > 0;
        } catch (Exception e10) {
            Log.w("DocumentFile", "Failed query: " + e10);
            return false;
        } finally {
            m69855a(cursorQuery);
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m69857c(Context context, Uri uri) {
        return m69861g(context, uri, "_display_name", null);
    }

    /* JADX INFO: renamed from: d */
    public static String m69858d(Context context, Uri uri) {
        return m69861g(context, uri, "mime_type", null);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m69859e(Context context, Uri uri) {
        return "vnd.android.document/directory".equals(m69858d(context, uri));
    }

    /* JADX INFO: renamed from: f */
    public static boolean m69860f(Context context, Uri uri) {
        String strM69858d = m69858d(context, uri);
        return ("vnd.android.document/directory".equals(strM69858d) || TextUtils.isEmpty(strM69858d)) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    public static String m69861g(Context context, Uri uri, String str, String str2) {
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursorQuery = null;
        try {
            cursorQuery = contentResolver.query(uri, new String[]{str}, null, null, null);
            return (!cursorQuery.moveToFirst() || cursorQuery.isNull(0)) ? str2 : cursorQuery.getString(0);
        } catch (Exception e10) {
            Log.w("DocumentFile", "Failed query: " + e10);
            return str2;
        } finally {
            m69855a(cursorQuery);
        }
        m69855a(cursorQuery);
    }
}
