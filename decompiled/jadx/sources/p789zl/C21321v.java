package p789zl;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import jo.C15099c;
import kotlin.jvm.internal.C15526s;
import p467lq.C15836a;
import p739xn.C20221e0;

/* JADX INFO: renamed from: zl.v */
/* JADX INFO: loaded from: classes5.dex */
public final class C21321v {

    /* JADX INFO: renamed from: a */
    public static final C21321v f103261a = new C21321v();

    /* JADX INFO: renamed from: a */
    public static final void m99372a(String str) {
        str.getClass();
        File file = new File(str);
        if (C15526s.m79938b(Environment.getExternalStorageState(), "mounted")) {
            C15836a.a aVar = C15836a.f84054a;
            aVar.m80962q("FileUtils").mo80959n("createSDDir: " + file.getAbsolutePath(), new Object[0]);
            aVar.m80962q("FileUtils").mo80959n("createSDDir: " + file.mkdirs(), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final String m99373b(Context context, Uri uri) {
        context.getClass();
        uri.getClass();
        String scheme = uri.getScheme();
        String path = uri.getPath();
        C15836a.a aVar = C15836a.f84054a;
        aVar.m80962q("FileUtils").mo80953a("getFileName: scheme = %s", scheme);
        aVar.m80962q("FileUtils").mo80953a("getFileName: uriPath = %s", path);
        String str = "";
        if (scheme == null || path == null) {
            aVar.m80962q("FileUtils").mo80959n("URI scheme 或 path 为空", new Object[0]);
            return "";
        }
        try {
            if (C15526s.m79938b(scheme, "content")) {
                return f103261a.m99379c(context, uri);
            }
            if (!C15526s.m79938b(scheme, "file")) {
                aVar.m80962q("FileUtils").mo80959n("不支持的URI scheme: %s", scheme);
                return "";
            }
            File file = new File(path);
            String name = file.getName();
            name.getClass();
            try {
                aVar.m80962q("FileUtils").mo80953a("getFileName: filePath = %s", file.getAbsolutePath());
                aVar.m80962q("FileUtils").mo80953a("getFileName: fileName = %s", file.getName());
                return name;
            } catch (Exception e10) {
                e = e10;
                str = name;
                C15836a.f84054a.m80962q("FileUtils").mo80955c(e, "获取文件名失败", new Object[0]);
                return str;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final File m99374d(Context context) {
        context.getClass();
        return new File(context.getExternalFilesDir(""), "/DeviceFile/Photos/");
    }

    /* JADX INFO: renamed from: e */
    public static final File m99375e(Context context) {
        context.getClass();
        return new File(context.getExternalFilesDir(""), "/Photo/");
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m99376f(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        str.getClass();
        File file = new File(str);
        return file.exists() && file.isDirectory();
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m99377g(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        str.getClass();
        File file = new File(str);
        return file.isFile() && file.exists();
    }

    /* JADX INFO: renamed from: h */
    public static final String m99378h(Bitmap bitmap, String str, String str2, int i10) throws IllegalAccessException, InvocationTargetException {
        bitmap.getClass();
        str.getClass();
        str2.getClass();
        String str3 = "";
        try {
            if (!m99376f(str)) {
                m99372a(str);
            }
            File file = new File(str, str2 + ".JPEG");
            if (!file.exists()) {
                file.createNewFile();
            }
            String absolutePath = file.getAbsolutePath();
            absolutePath.getClass();
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, i10, fileOutputStream);
                    fileOutputStream.flush();
                    C20221e0 c20221e0 = C20221e0.f100007a;
                    C15099c.m78093a(fileOutputStream, null);
                    C15836a.f84054a.m80962q("FileUtils").mo80958m("图片已保存!", new Object[0]);
                    return absolutePath;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C15099c.m78093a(fileOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (FileNotFoundException e10) {
                e = e10;
                str3 = absolutePath;
                e.printStackTrace();
                return str3;
            } catch (IOException e11) {
                e = e11;
                str3 = absolutePath;
                e.printStackTrace();
                return str3;
            }
        } catch (FileNotFoundException e12) {
            e = e12;
        } catch (IOException e13) {
            e = e13;
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m99379c(Context context, Uri uri) throws Throwable {
        Exception exc;
        Throwable th2;
        int columnIndex;
        String str = "";
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        try {
                            Cursor cursor2 = cursorQuery;
                            try {
                                Cursor cursor3 = cursor2;
                                if (cursor3.moveToFirst() && (columnIndex = cursor3.getColumnIndex("_display_name")) != -1) {
                                    String string = cursor3.getString(columnIndex);
                                    if (string != null) {
                                        str = string;
                                    }
                                    C15836a.f84054a.m80962q("FileUtils").mo80953a("从ContentResolver获取文件名: %s", str);
                                }
                                C20221e0 c20221e0 = C20221e0.f100007a;
                                C15099c.m78093a(cursor2, null);
                            } catch (Throwable th3) {
                                String str2 = str;
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    try {
                                        C15099c.m78093a(cursor2, th3);
                                        throw th4;
                                    } catch (Exception e10) {
                                        exc = e10;
                                        str = str2;
                                        cursor = cursorQuery;
                                        C15836a.f84054a.m80962q("FileUtils").mo80955c(exc, "查询ContentResolver失败", new Object[0]);
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        return str;
                                    }
                                }
                            }
                        } catch (Exception e11) {
                            exc = e11;
                        }
                    } catch (Throwable th5) {
                        th2 = th5;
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
                return str;
            } catch (Throwable th6) {
                th2 = th6;
            }
        } catch (Exception e12) {
            exc = e12;
        }
    }
}
