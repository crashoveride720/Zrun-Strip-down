package za;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.hjq.permissions.Permission;
import java.io.File;
import java.io.InputStream;

/* JADX INFO: renamed from: za.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C21123c {
    /* JADX INFO: renamed from: a */
    public static Intent m98641a(Context context) {
        Uri uriM98642b = m98642b(context);
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", m98646f(context, uriM98642b));
        return intent;
    }

    /* JADX INFO: renamed from: b */
    public static Uri m98642b(Context context) {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir != null) {
            return Uri.fromFile(new File(externalCacheDir.getPath(), "pickImageResult.jpeg"));
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static Intent m98643c(String str) {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType(str);
        return intent;
    }

    /* JADX INFO: renamed from: d */
    public static Uri m98644d(Context context, Uri uri) {
        return FileProvider.getUriForFile(context, context.getApplicationContext().getPackageName() + ".imagepicker.provider", new File(uri.getPath()));
    }

    /* JADX INFO: renamed from: e */
    public static Intent m98645e() {
        return m98643c("image/*");
    }

    /* JADX INFO: renamed from: f */
    public static Uri m98646f(Context context, Uri uri) {
        return m98644d(context, uri);
    }

    /* JADX INFO: renamed from: g */
    public static Uri m98647g(Context context, Intent intent) {
        String action;
        return (intent == null || intent.getData() == null || ((action = intent.getAction()) != null && action.equals("android.media.action.IMAGE_CAPTURE")) || intent.getData() == null) ? m98642b(context) : intent.getData();
    }

    /* JADX INFO: renamed from: h */
    public static String m98648h(Context context, Uri uri) {
        Cursor cursor = null;
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
            if (cursorQuery == null) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return "";
            }
            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_data");
            cursorQuery.moveToFirst();
            String string = cursorQuery.getString(columnIndexOrThrow);
            cursorQuery.close();
            return string;
        } catch (IllegalStateException unused) {
            if (0 != 0) {
                cursor.close();
            }
            return "";
        } catch (Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            cursor.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m98649i(Context context, String str) {
        try {
            String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
            if (strArr != null && strArr.length > 0) {
                for (String str2 : strArr) {
                    if (str2.equalsIgnoreCase(str)) {
                        return true;
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m98650j(Context context) {
        return m98649i(context, Permission.CAMERA) && context.checkSelfPermission(Permission.CAMERA) != 0;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m98651k(Context context, Uri uri) {
        return m98649i(context, Permission.READ_EXTERNAL_STORAGE) && context.checkSelfPermission(Permission.READ_EXTERNAL_STORAGE) != 0 && m98652l(context, uri);
    }

    /* JADX INFO: renamed from: l */
    public static boolean m98652l(Context context, Uri uri) {
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                return false;
            }
            inputStreamOpenInputStream.close();
            return false;
        } catch (Exception unused) {
            return true;
        }
    }
}
