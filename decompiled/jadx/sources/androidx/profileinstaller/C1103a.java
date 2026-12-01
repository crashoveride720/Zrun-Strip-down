package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.io.File;

/* JADX INFO: renamed from: androidx.profileinstaller.a */
/* JADX INFO: loaded from: classes.dex */
public class C1103a {

    /* JADX INFO: renamed from: androidx.profileinstaller.a$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static File m5795a(Context context) {
            return context.getCodeCacheDir();
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.a$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static Context m5796a(Context context) {
            return context.createDeviceProtectedStorageContext();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5793a(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z10 = true;
        for (File file2 : fileArrListFiles) {
            z10 = m5793a(file2) && z10;
        }
        return z10;
    }

    /* JADX INFO: renamed from: b */
    public static void m5794b(Context context, ProfileInstallReceiver.C1100a c1100a) {
        if (m5793a(Build.VERSION.SDK_INT >= 34 ? b.m5796a(context).getCacheDir() : a.m5795a(b.m5796a(context)))) {
            c1100a.mo5784a(14, null);
        } else {
            c1100a.mo5784a(15, null);
        }
    }
}
