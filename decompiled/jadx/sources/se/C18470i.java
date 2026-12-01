package se;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.apps.common.proguard.SideEffectFree;

/* JADX INFO: renamed from: se.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C18470i {

    /* JADX INFO: renamed from: a */
    public static Boolean f94164a;

    /* JADX INFO: renamed from: b */
    public static Boolean f94165b;

    /* JADX INFO: renamed from: c */
    public static Boolean f94166c;

    /* JADX INFO: renamed from: d */
    public static Boolean f94167d;

    /* JADX INFO: renamed from: e */
    public static Boolean f94168e;

    /* JADX INFO: renamed from: f */
    public static Boolean f94169f;

    @SideEffectFree
    /* JADX INFO: renamed from: a */
    public static boolean m89637a(Context context) {
        return m89646j(context.getPackageManager());
    }

    @SideEffectFree
    /* JADX INFO: renamed from: b */
    public static boolean m89638b(Context context) {
        if (f94169f == null) {
            boolean z10 = false;
            if (C18476o.m89661f() && context.getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE")) {
                z10 = true;
            }
            f94169f = Boolean.valueOf(z10);
        }
        return f94169f.booleanValue();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m89639c(Context context) {
        if (f94166c == null) {
            PackageManager packageManager = context.getPackageManager();
            boolean z10 = false;
            if (packageManager.hasSystemFeature("com.google.android.feature.services_updater") && packageManager.hasSystemFeature("cn.google.services")) {
                z10 = true;
            }
            f94166c = Boolean.valueOf(z10);
        }
        return f94166c.booleanValue();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m89640d(Context context) {
        return m89644h(context);
    }

    @SideEffectFree
    /* JADX INFO: renamed from: e */
    public static boolean m89641e(Context context) {
        return m89643g(context.getPackageManager());
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: f */
    public static boolean m89642f(Context context) {
        if (m89641e(context) && !C18476o.m89657b()) {
            return true;
        }
        if (m89644h(context)) {
            return !C18476o.m89658c() || C18476o.m89661f();
        }
        return false;
    }

    @SideEffectFree
    /* JADX INFO: renamed from: g */
    public static boolean m89643g(PackageManager packageManager) {
        if (f94164a == null) {
            f94164a = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        return f94164a.booleanValue();
    }

    /* JADX INFO: renamed from: h */
    public static boolean m89644h(Context context) {
        if (f94165b == null) {
            f94165b = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return f94165b.booleanValue();
    }

    /* JADX INFO: renamed from: i */
    public static boolean m89645i(Context context) {
        if (f94167d == null) {
            f94167d = Boolean.valueOf(C18476o.m89658c() ? context.getPackageManager().hasSystemFeature("android.hardware.type.embedded") : context.getPackageManager().hasSystemFeature("android.hardware.type.iot"));
        }
        return f94167d.booleanValue();
    }

    @SideEffectFree
    /* JADX INFO: renamed from: j */
    public static boolean m89646j(PackageManager packageManager) {
        if (f94168e == null) {
            boolean z10 = false;
            if (C18476o.m89658c() && packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                z10 = true;
            }
            f94168e = Boolean.valueOf(z10);
        }
        return f94168e.booleanValue();
    }
}
