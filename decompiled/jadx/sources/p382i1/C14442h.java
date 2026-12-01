package p382i1;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import android.os.Build;

/* JADX INFO: renamed from: i1.h */
/* JADX INFO: loaded from: classes.dex */
public final class C14442h {

    /* JADX INFO: renamed from: i1.h$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static <T> T m75410a(Context context, Class<T> cls) {
            return (T) context.getSystemService(cls);
        }

        /* JADX INFO: renamed from: b */
        public static int m75411b(AppOpsManager appOpsManager, String str, String str2) {
            return appOpsManager.noteProxyOpNoThrow(str, str2);
        }

        /* JADX INFO: renamed from: c */
        public static String m75412c(String str) {
            return AppOpsManager.permissionToOp(str);
        }
    }

    /* JADX INFO: renamed from: i1.h$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static int m75413a(AppOpsManager appOpsManager, String str, int i10, String str2) {
            if (appOpsManager == null) {
                return 1;
            }
            return appOpsManager.checkOpNoThrow(str, i10, str2);
        }

        /* JADX INFO: renamed from: b */
        public static String m75414b(Context context) {
            return context.getOpPackageName();
        }

        /* JADX INFO: renamed from: c */
        public static AppOpsManager m75415c(Context context) {
            return (AppOpsManager) context.getSystemService(AppOpsManager.class);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m75407a(Context context, int i10, String str, String str2) {
        if (Build.VERSION.SDK_INT < 29) {
            return m75408b(context, str, str2);
        }
        AppOpsManager appOpsManagerM75415c = b.m75415c(context);
        int iM75413a = b.m75413a(appOpsManagerM75415c, str, Binder.getCallingUid(), str2);
        return iM75413a != 0 ? iM75413a : b.m75413a(appOpsManagerM75415c, str, i10, b.m75414b(context));
    }

    /* JADX INFO: renamed from: b */
    public static int m75408b(Context context, String str, String str2) {
        return a.m75411b((AppOpsManager) a.m75410a(context, AppOpsManager.class), str, str2);
    }

    /* JADX INFO: renamed from: c */
    public static String m75409c(String str) {
        return a.m75412c(str);
    }
}
