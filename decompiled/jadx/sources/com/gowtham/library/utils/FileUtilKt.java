package com.gowtham.library.utils;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.umeng.analytics.pro.C11811bx;
import java.io.File;
import java.util.List;
import p687vo.C19614g0;
import p765yn.C20771a0;

/* JADX INFO: loaded from: classes4.dex */
public final class FileUtilKt {
    public static final FileUtilKt INSTANCE = new FileUtilKt();

    private FileUtilKt() {
    }

    public static final String getActualFileUri(Context context, Uri uri) throws Throwable {
        List listM93879P0;
        context.getClass();
        uri.getClass();
        try {
            FileUtilKt fileUtilKt = INSTANCE;
            String fileUriFromContentProvider = fileUtilKt.getFileUriFromContentProvider(context, uri);
            if (fileUriFromContentProvider != null) {
                return fileUriFromContentProvider;
            }
            String path = uri.getPath();
            String str = (path == null || (listM93879P0 = C19614g0.m93879P0(path, new String[]{SystemInfoUtil.COLON}, false, 0, 6, null)) == null) ? null : (String) C20771a0.m97544j0(listM93879P0);
            if (str != null) {
                return fileUtilKt.getFileUriFromContentProviderBySplit(context, str);
            }
            return null;
        } catch (Exception e10) {
            LogMessage.m61697e(Log.getStackTraceString(e10));
            return null;
        }
    }

    private final String getFileUriFromContentProvider(Context context, Uri uri) throws Throwable {
        Throwable th2;
        Cursor cursor = null;
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
            if (cursorQuery == null) {
                return null;
            }
            try {
                int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_data");
                cursorQuery.moveToFirst();
                String string = cursorQuery.getString(columnIndexOrThrow);
                cursorQuery.close();
                return string;
            } catch (Throwable th3) {
                th2 = th3;
                cursor = cursorQuery;
                if (cursor == null) {
                    throw th2;
                }
                cursor.close();
                throw th2;
            }
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    private final String getFileUriFromContentProviderBySplit(Context context, String str) throws Throwable {
        Throwable th2;
        Cursor cursor = null;
        try {
            Cursor cursorQuery = context.getContentResolver().query(MediaStore.Files.getContentUri("external"), new String[]{C11811bx.f67178d, "_data"}, "(_id IN (?))", new String[]{str}, null);
            if (cursorQuery != null) {
                try {
                    int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_data");
                    if (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(columnIndexOrThrow);
                        cursorQuery.close();
                        return string;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    cursor = cursorQuery;
                    if (cursor == null) {
                        throw th2;
                    }
                    cursor.close();
                    throw th2;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    public static final String getValidatedFileUri(Context context, Uri uri) throws Throwable {
        context.getClass();
        uri.getClass();
        String actualFileUri = getActualFileUri(context, uri);
        return (actualFileUri == null || !new File(actualFileUri).canRead()) ? FileCacheHandler.putFileInCache(context, context.getContentResolver().openInputStream(uri)) : actualFileUri;
    }
}
