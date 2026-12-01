package p402j1;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import com.hjq.permissions.Permission;
import java.io.File;
import java.util.concurrent.Executor;
import p382i1.C14452r;
import p426k1.C15182h;
import p566q1.C17539i;
import p630t1.C18589c;

/* JADX INFO: renamed from: j1.a */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public class C14715a {

    /* JADX INFO: renamed from: a */
    public static final Object f80323a = new Object();

    /* JADX INFO: renamed from: j1.a$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static Drawable m76431a(Context context, int i10) {
            return context.getDrawable(i10);
        }
    }

    /* JADX INFO: renamed from: j1.a$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static int m76432a(Context context, int i10) {
            return context.getColor(i10);
        }

        /* JADX INFO: renamed from: b */
        public static <T> T m76433b(Context context, Class<T> cls) {
            return (T) context.getSystemService(cls);
        }
    }

    /* JADX INFO: renamed from: j1.a$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static ComponentName m76434a(Context context, Intent intent) {
            return context.startForegroundService(intent);
        }
    }

    /* JADX INFO: renamed from: j1.a$d */
    public static class d {
        /* JADX INFO: renamed from: a */
        public static Executor m76435a(Context context) {
            return context.getMainExecutor();
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m76420a(Context context, String str) {
        C18589c.m89996d(str, "permission must be non-null");
        if (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals(Permission.POST_NOTIFICATIONS, str)) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        return C14452r.m75546b(context).m75547a() ? 0 : -1;
    }

    /* JADX INFO: renamed from: b */
    public static int m76421b(Context context, int i10) {
        return b.m76432a(context, i10);
    }

    /* JADX INFO: renamed from: c */
    public static ColorStateList m76422c(Context context, int i10) {
        return C15182h.m78400e(context.getResources(), i10, context.getTheme());
    }

    /* JADX INFO: renamed from: d */
    public static Drawable m76423d(Context context, int i10) {
        return a.m76431a(context, i10);
    }

    @Deprecated
    /* JADX INFO: renamed from: e */
    public static File[] m76424e(Context context) {
        return context.getExternalCacheDirs();
    }

    @Deprecated
    /* JADX INFO: renamed from: f */
    public static File[] m76425f(Context context, String str) {
        return context.getExternalFilesDirs(str);
    }

    /* JADX INFO: renamed from: g */
    public static Executor m76426g(Context context) {
        return Build.VERSION.SDK_INT >= 28 ? d.m76435a(context) : C17539i.m85578a(new Handler(context.getMainLooper()));
    }

    /* JADX INFO: renamed from: h */
    public static <T> T m76427h(Context context, Class<T> cls) {
        return (T) b.m76433b(context, cls);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m76428i(Context context, Intent[] intentArr, Bundle bundle) {
        context.startActivities(intentArr, bundle);
        return true;
    }

    @Deprecated
    /* JADX INFO: renamed from: j */
    public static void m76429j(Context context, Intent intent, Bundle bundle) {
        context.startActivity(intent, bundle);
    }

    /* JADX INFO: renamed from: k */
    public static void m76430k(Context context, Intent intent) {
        c.m76434a(context, intent);
    }
}
