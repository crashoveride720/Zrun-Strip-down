package com.efs.sdk.base.core.util;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import java.io.File;
import java.util.UUID;

/* JADX INFO: renamed from: com.efs.sdk.base.core.util.c */
/* JADX INFO: loaded from: classes3.dex */
public class C8317c {

    /* JADX INFO: renamed from: a */
    private static volatile String f40246a = "";

    /* JADX INFO: renamed from: a */
    public static String m44065a(Context context) {
        if (TextUtils.isEmpty(f40246a)) {
            synchronized (C8317c.class) {
                try {
                    if (TextUtils.isEmpty(f40246a)) {
                        String strM44066b = m44066b(context);
                        f40246a = strM44066b;
                        if (TextUtils.isEmpty(strM44066b)) {
                            f40246a = m44067c(context);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f40246a;
    }

    /* JADX INFO: renamed from: b */
    private static String m44066b(Context context) {
        try {
            File file = new File(C8311a.m44040a(context), "efsid");
            if (file.exists()) {
                return FileUtil.read(file);
            }
            return null;
        } catch (Exception e10) {
            Log.m44026e("efs.base", "get uuid error", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private static String m44067c(Context context) {
        String string = "";
        for (int i10 = 0; i10 < 3; i10++) {
            try {
                string = UUID.randomUUID().toString();
                if (!TextUtils.isEmpty(string)) {
                    break;
                }
            } catch (Throwable unused) {
            }
        }
        try {
            File fileM44040a = C8311a.m44040a(context);
            File file = new File(fileM44040a, "efsid" + Process.myPid());
            if (file.exists()) {
                file.delete();
            }
            file.createNewFile();
            FileUtil.write(file, string);
            if (file.renameTo(new File(fileM44040a, "efsid"))) {
                file.delete();
            }
        } catch (Exception e10) {
            Log.m44026e("efs.base", "save uuid '" + string + "' error", e10);
        }
        return string;
    }
}
