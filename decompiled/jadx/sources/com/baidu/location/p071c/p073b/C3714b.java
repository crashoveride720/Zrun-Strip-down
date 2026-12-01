package com.baidu.location.p071c.p073b;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import java.io.File;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.baidu.location.c.b.b */
/* JADX INFO: loaded from: classes2.dex */
public class C3714b implements InterfaceC3713a {
    /* JADX INFO: renamed from: a */
    public static int m16221a(Object obj, String str) throws Exception {
        Method declaredMethod = obj.getClass().getDeclaredMethod(str, null);
        if (!declaredMethod.isAccessible()) {
            declaredMethod.setAccessible(true);
        }
        return ((Integer) declaredMethod.invoke(obj, null)).intValue();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX INFO: renamed from: b */
    private static String m16224b(Context context) {
        String path;
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                if (Environment.getExternalStorageState().equals("mounted")) {
                    path = Environment.getExternalStorageDirectory().getPath();
                } else {
                    path = null;
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        } else {
            path = null;
        }
        if (path == null && Build.VERSION.SDK_INT > 28 && context != null) {
            try {
                path = context.getExternalFilesDir(Environment.DIRECTORY_MOVIES).getAbsolutePath();
            } catch (Exception unused) {
                path = null;
            }
        }
        if (path != null) {
            try {
                File file = new File(path.concat("/baidu/tempdata"));
                if (!file.exists()) {
                    file.mkdirs();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                return null;
            }
        }
        return path;
    }

    /* JADX INFO: renamed from: a */
    public static String m16222a(Context context) {
        String strM16224b = m16224b(context);
        if (strM16224b == null) {
            return null;
        }
        return strM16224b.concat("/baidu/tempdata");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m16223a(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (Throwable th2) {
            if (!InterfaceC3713a.f17469c) {
                return false;
            }
            th2.printStackTrace();
            return false;
        }
    }
}
