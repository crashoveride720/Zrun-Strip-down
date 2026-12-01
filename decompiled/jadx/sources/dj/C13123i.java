package dj;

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
import androidx.core.content.FileProvider;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.jieli.component.audio.AudioConfig;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.nio.channels.FileChannel;
import java.util.Locale;
import p383i2.C14461a;
import p520oi.C16867a;
import p614rp.C18219e0;
import p614rp.InterfaceC18233k;
import p614rp.InterfaceC18235l;
import p614rp.InterfaceC18262y0;

/* JADX INFO: renamed from: dj.i */
/* JADX INFO: loaded from: classes2.dex */
public class C13123i {
    /* JADX INFO: renamed from: a */
    public static boolean m70532a(File file, OutputStream outputStream) throws Throwable {
        InterfaceC18233k interfaceC18233k;
        InterfaceC18233k interfaceC18233kM88560c = null;
        try {
            InterfaceC18262y0 interfaceC18262y0M88561d = C18219e0.m88561d(C18219e0.m88569l(file));
            try {
                interfaceC18233kM88560c = C18219e0.m88560c(C18219e0.m88566i(outputStream));
                interfaceC18233kM88560c.mo88658r0(interfaceC18262y0M88561d);
                interfaceC18233kM88560c.flush();
                m70535d(interfaceC18262y0M88561d);
                m70535d(outputStream);
                m70535d(interfaceC18233kM88560c);
                return true;
            } catch (Exception e10) {
                e = e10;
                InterfaceC18233k interfaceC18233k2 = interfaceC18233kM88560c;
                interfaceC18233kM88560c = interfaceC18262y0M88561d;
                interfaceC18233k = interfaceC18233k2;
                try {
                    e.printStackTrace();
                    m70535d(interfaceC18233kM88560c);
                    m70535d(outputStream);
                    m70535d(interfaceC18233k);
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    m70535d(interfaceC18233kM88560c);
                    m70535d(outputStream);
                    m70535d(interfaceC18233k);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                InterfaceC18233k interfaceC18233k3 = interfaceC18233kM88560c;
                interfaceC18233kM88560c = interfaceC18262y0M88561d;
                interfaceC18233k = interfaceC18233k3;
                m70535d(interfaceC18233kM88560c);
                m70535d(outputStream);
                m70535d(interfaceC18233k);
                throw th;
            }
        } catch (Exception e11) {
            e = e11;
            interfaceC18233k = null;
        } catch (Throwable th4) {
            th = th4;
            interfaceC18233k = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m70533b(InterfaceC18235l interfaceC18235l, File file) {
        InterfaceC18233k interfaceC18233kM88560c = null;
        try {
            interfaceC18233kM88560c = C18219e0.m88560c(C18219e0.m88564g(file));
            interfaceC18233kM88560c.mo88658r0(interfaceC18235l);
            interfaceC18233kM88560c.flush();
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        } finally {
            m70535d(interfaceC18235l);
            m70535d(interfaceC18233kM88560c);
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m70534c(InterfaceC18235l interfaceC18235l, OutputStream outputStream) {
        InterfaceC18233k interfaceC18233kM88560c = null;
        try {
            interfaceC18233kM88560c = C18219e0.m88560c(C18219e0.m88566i(outputStream));
            interfaceC18233kM88560c.mo88658r0(interfaceC18235l);
            interfaceC18233kM88560c.flush();
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        } finally {
            m70535d(interfaceC18235l);
            m70535d(interfaceC18233kM88560c);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m70535d(Closeable closeable) {
        if (closeable == null || !(closeable instanceof Closeable)) {
            return;
        }
        try {
            closeable.close();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m70536e(String str, String str2) throws Throwable {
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

    /* JADX INFO: renamed from: f */
    public static File m70537f(Context context, int i10, String str, String str2, String str3) {
        return m70539h(context, i10, str, str2, str3);
    }

    /* JADX INFO: renamed from: g */
    public static String m70538g(Context context, String str, String str2, String str3) {
        String strM84258b = C16867a.m84258b(str2);
        if (C16867a.m84266j(str2)) {
            String str4 = m70547p(context) + File.separator;
            if (TextUtils.isEmpty(str)) {
                if (TextUtils.isEmpty(str3)) {
                    str3 = C13119e.m70502d("VID_") + strM84258b;
                }
                return str4 + str3;
            }
            if (TextUtils.isEmpty(str3)) {
                str3 = "VID_" + str.toUpperCase() + strM84258b;
            }
            return str4 + str3;
        }
        if (C16867a.m84263g(str2)) {
            String str5 = m70541j(context) + File.separator;
            if (TextUtils.isEmpty(str)) {
                if (TextUtils.isEmpty(str3)) {
                    str3 = C13119e.m70502d("AUD_") + strM84258b;
                }
                return str5 + str3;
            }
            if (TextUtils.isEmpty(str3)) {
                str3 = "AUD_" + str.toUpperCase() + strM84258b;
            }
            return str5 + str3;
        }
        String str6 = m70544m(context) + File.separator;
        if (TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(str3)) {
                str3 = C13119e.m70502d("IMG_") + strM84258b;
            }
            return str6 + str3;
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = "IMG_" + str.toUpperCase() + strM84258b;
        }
        return str6 + str3;
    }

    /* JADX INFO: renamed from: h */
    public static File m70539h(Context context, int i10, String str, String str2, String str3) {
        return m70540i(context, i10, str, str2, str3);
    }

    /* JADX INFO: renamed from: i */
    public static File m70540i(Context context, int i10, String str, String str2, String str3) {
        File file;
        File fileM70546o;
        Context applicationContext = context.getApplicationContext();
        if (TextUtils.isEmpty(str3)) {
            if (TextUtils.equals("mounted", Environment.getExternalStorageState())) {
                fileM70546o = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(fileM70546o.getAbsolutePath());
                String str4 = File.separator;
                sb2.append(str4);
                sb2.append("Camera");
                sb2.append(str4);
                file = new File(sb2.toString());
            } else {
                fileM70546o = m70546o(applicationContext, i10);
                file = new File(fileM70546o.getAbsolutePath() + File.separator);
            }
            if (!fileM70546o.exists()) {
                fileM70546o.mkdirs();
            }
        } else {
            file = new File(str3);
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        if (i10 == 2) {
            if (zIsEmpty) {
                str = C13119e.m70502d("VID_") + ".mp4";
            }
            return new File(file, str);
        }
        if (i10 == 3) {
            if (zIsEmpty) {
                str = C13119e.m70502d("AUD_") + ".mp3";
            }
            return new File(file, str);
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = ".jpeg";
        }
        if (zIsEmpty) {
            str = C13119e.m70502d("IMG_") + str2;
        }
        return new File(file, str);
    }

    /* JADX INFO: renamed from: j */
    public static String m70541j(Context context) {
        File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_MUSIC);
        return externalFilesDir == null ? "" : externalFilesDir.getPath();
    }

    /* JADX INFO: renamed from: k */
    public static String m70542k() {
        try {
            return "%" + Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() + "/Camera";
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
    /* JADX WARN: Code duplicated, block: B:31:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX INFO: renamed from: l */
    public static String m70543l(Context context, Uri uri, String str, String[] strArr) throws Throwable {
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
                        Log.i("PictureFileUtils", String.format(Locale.getDefault(), "getDataColumn: _data - [%s]", illegalArgumentException.getMessage()));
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

    /* JADX INFO: renamed from: m */
    public static String m70544m(Context context) {
        File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        return externalFilesDir == null ? "" : externalFilesDir.getPath();
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: n */
    public static String m70545n(Context context, Uri uri) {
        Context applicationContext = context.getApplicationContext();
        Uri uri2 = null;
        if (DocumentsContract.isDocumentUri(applicationContext, uri)) {
            if (m70549r(uri)) {
                String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(SystemInfoUtil.COLON);
                if ("primary".equalsIgnoreCase(strArrSplit[0])) {
                    if (C13126l.m70566a()) {
                        return applicationContext.getExternalFilesDir(Environment.DIRECTORY_PICTURES) + WatchConstant.FAT_FS_ROOT + strArrSplit[1];
                    }
                    return Environment.getExternalStorageDirectory() + WatchConstant.FAT_FS_ROOT + strArrSplit[1];
                }
            } else {
                if (m70548q(uri)) {
                    return m70543l(applicationContext, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(DocumentsContract.getDocumentId(uri)).longValue()), null, null);
                }
                if (m70552u(uri)) {
                    String[] strArrSplit2 = DocumentsContract.getDocumentId(uri).split(SystemInfoUtil.COLON);
                    String str = strArrSplit2[0];
                    if ("image".equals(str)) {
                        uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    } else if ("video".equals(str)) {
                        uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    } else if (AudioConfig.DIR_AUDIO.equals(str)) {
                        uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                    }
                    return m70543l(applicationContext, uri2, "_id=?", new String[]{strArrSplit2[1]});
                }
            }
        } else {
            if ("content".equalsIgnoreCase(uri.getScheme())) {
                return m70551t(uri) ? uri.getLastPathSegment() : m70543l(applicationContext, uri, null, null);
            }
            if ("file".equalsIgnoreCase(uri.getScheme())) {
                return uri.getPath();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static File m70546o(Context context, int i10) {
        if (i10 != 2) {
            return i10 != 3 ? context.getExternalFilesDir(Environment.DIRECTORY_PICTURES) : context.getExternalFilesDir(Environment.DIRECTORY_MUSIC);
        }
        return context.getExternalFilesDir(Environment.DIRECTORY_MOVIES);
    }

    /* JADX INFO: renamed from: p */
    public static String m70547p(Context context) {
        File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_MOVIES);
        return externalFilesDir == null ? "" : externalFilesDir.getPath();
    }

    /* JADX INFO: renamed from: q */
    public static boolean m70548q(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    /* JADX INFO: renamed from: r */
    public static boolean m70549r(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    /* JADX INFO: renamed from: s */
    public static boolean m70550s(String str) {
        return TextUtils.isEmpty(str) || new File(str).exists();
    }

    /* JADX INFO: renamed from: t */
    public static boolean m70551t(Uri uri) {
        return "com.google.android.apps.photos.content".equals(uri.getAuthority());
    }

    /* JADX INFO: renamed from: u */
    public static boolean m70552u(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    /* JADX INFO: renamed from: v */
    public static Uri m70553v(Context context, File file) {
        return FileProvider.getUriForFile(context, context.getPackageName() + ".provider", file);
    }

    /* JADX INFO: renamed from: w */
    public static int m70554w(Context context, String str) {
        try {
            int iM75640m = ((C13126l.m70566a() && C16867a.m84261e(str)) ? new C14461a(context.getContentResolver().openFileDescriptor(Uri.parse(str), "r").getFileDescriptor()) : new C14461a(str)).m75640m("Orientation", 1);
            if (iM75640m == 3) {
                return 180;
            }
            if (iM75640m != 6) {
                return iM75640m != 8 ? 0 : 270;
            }
            return 90;
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0;
        }
    }
}
