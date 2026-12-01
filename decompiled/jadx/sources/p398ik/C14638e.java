package p398ik;

import android.annotation.SuppressLint;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.jieli.component.audio.AudioConfig;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: renamed from: ik.e */
/* JADX INFO: loaded from: classes5.dex */
public class C14638e {

    /* JADX INFO: renamed from: a */
    public static SimpleDateFormat f80114a = new SimpleDateFormat("yyyyMMdd_HHmmssSS");

    /* JADX INFO: renamed from: a */
    public static void m76195a(String str, String str2) throws Throwable {
        Throwable th2;
        FileChannel channel;
        if (str.equalsIgnoreCase(str2)) {
            return;
        }
        FileChannel fileChannel = null;
        try {
            FileChannel channel2 = new FileInputStream(new File(str)).getChannel();
            try {
                channel = new FileOutputStream(new File(str2)).getChannel();
                try {
                    channel2.transferTo(0L, channel2.size(), channel);
                    channel2.close();
                    channel2.close();
                    if (channel != null) {
                        channel.close();
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    fileChannel = channel2;
                    if (fileChannel != null) {
                        fileChannel.close();
                    }
                    if (channel == null) {
                        throw th2;
                    }
                    channel.close();
                    throw th2;
                }
            } catch (Throwable th4) {
                th2 = th4;
                channel = null;
            }
        } catch (Throwable th5) {
            th2 = th5;
            channel = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m76196b(FileInputStream fileInputStream, String str) throws Throwable {
        Throwable th2;
        FileChannel channel;
        if (fileInputStream == null) {
            return false;
        }
        FileChannel fileChannel = null;
        try {
            FileChannel channel2 = fileInputStream.getChannel();
            try {
                channel = new FileOutputStream(new File(str)).getChannel();
                try {
                    channel2.transferTo(0L, channel2.size(), channel);
                    channel2.close();
                    fileInputStream.close();
                    channel2.close();
                    if (channel != null) {
                        channel.close();
                    }
                    return true;
                } catch (Exception unused) {
                    fileChannel = channel2;
                    fileInputStream.close();
                    if (fileChannel != null) {
                        fileChannel.close();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    return false;
                } catch (Throwable th3) {
                    th2 = th3;
                    fileChannel = channel2;
                    fileInputStream.close();
                    if (fileChannel != null) {
                        fileChannel.close();
                    }
                    if (channel == null) {
                        throw th2;
                    }
                    channel.close();
                    throw th2;
                }
            } catch (Exception unused2) {
                channel = null;
            } catch (Throwable th4) {
                th2 = th4;
                channel = null;
            }
        } catch (Exception unused3) {
            channel = null;
        } catch (Throwable th5) {
            th2 = th5;
            channel = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m76197c() {
        return f80114a.format(Long.valueOf(System.currentTimeMillis()));
    }

    /* JADX INFO: renamed from: d */
    public static String m76198d(String str) {
        return str + f80114a.format(Long.valueOf(System.currentTimeMillis()));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
    /* JADX WARN: Code duplicated, block: B:31:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX INFO: renamed from: e */
    public static String m76199e(Context context, Uri uri, String str, String[] strArr) throws Throwable {
        Throwable th2;
        IllegalArgumentException illegalArgumentException;
        Cursor cursorQuery;
        ?? r10 = 0;
        try {
            try {
                cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, str, strArr, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                            cursorQuery.close();
                            return string;
                        }
                    } catch (IllegalArgumentException e10) {
                        illegalArgumentException = e10;
                        Log.i("FileUtils", String.format(Locale.getDefault(), "getDataColumn: _data - [%s]", illegalArgumentException.getMessage()));
                        if (cursorQuery != null) {
                        }
                        return null;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable th3) {
                th2 = th3;
                r10 = context;
                if (r10 != 0) {
                    throw th2;
                }
                r10.close();
                throw th2;
            }
        } catch (IllegalArgumentException e11) {
            illegalArgumentException = e11;
            cursorQuery = null;
        } catch (Throwable th4) {
            th2 = th4;
            if (r10 != 0) {
                throw th2;
            }
            r10.close();
            throw th2;
        }
        return null;
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: f */
    public static String m76200f(Context context, Uri uri) {
        Uri uri2 = null;
        if (DocumentsContract.isDocumentUri(context, uri)) {
            if (m76202h(uri)) {
                String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(SystemInfoUtil.COLON);
                if ("primary".equalsIgnoreCase(strArrSplit[0])) {
                    return Environment.getExternalStorageDirectory() + WatchConstant.FAT_FS_ROOT + strArrSplit[1];
                }
            } else if (m76201g(uri)) {
                String documentId = DocumentsContract.getDocumentId(uri);
                if (!TextUtils.isEmpty(documentId)) {
                    try {
                        return m76199e(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(documentId).longValue()), null, null);
                    } catch (NumberFormatException e10) {
                        Log.i("FileUtils", e10.getMessage());
                        return null;
                    }
                }
            } else if (m76204j(uri)) {
                String[] strArrSplit2 = DocumentsContract.getDocumentId(uri).split(SystemInfoUtil.COLON);
                String str = strArrSplit2[0];
                if ("image".equals(str)) {
                    uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                } else if ("video".equals(str)) {
                    uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                } else if (AudioConfig.DIR_AUDIO.equals(str)) {
                    uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                }
                return m76199e(context, uri2, "_id=?", new String[]{strArrSplit2[1]});
            }
        } else {
            if ("content".equalsIgnoreCase(uri.getScheme())) {
                return m76203i(uri) ? uri.getLastPathSegment() : m76199e(context, uri, null, null);
            }
            if ("file".equalsIgnoreCase(uri.getScheme())) {
                return uri.getPath();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m76201g(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    /* JADX INFO: renamed from: h */
    public static boolean m76202h(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    /* JADX INFO: renamed from: i */
    public static boolean m76203i(Uri uri) {
        return "com.google.android.apps.photos.content".equals(uri.getAuthority());
    }

    /* JADX INFO: renamed from: j */
    public static boolean m76204j(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    /* JADX INFO: renamed from: k */
    public static String m76205k(String str) {
        String strSubstring = str.substring(0, str.lastIndexOf("."));
        String strSubstring2 = str.substring(str.lastIndexOf("."));
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(strSubstring);
        stringBuffer.append(JNISearchConst.LAYER_ID_DIVIDER);
        stringBuffer.append(m76197c());
        stringBuffer.append(strSubstring2);
        return stringBuffer.toString();
    }
}
