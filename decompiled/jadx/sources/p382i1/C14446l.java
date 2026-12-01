package p382i1;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: renamed from: i1.l */
/* JADX INFO: loaded from: classes.dex */
public final class C14446l {
    /* JADX INFO: renamed from: a */
    public static Intent m75419a(Activity activity) {
        Intent parentActivityIntent = activity.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        String strM75421c = m75421c(activity);
        if (strM75421c == null) {
            return null;
        }
        ComponentName componentName = new ComponentName(activity, strM75421c);
        try {
            return m75422d(activity, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("NavUtils", "getParentActivityIntent: bad parentActivityName '" + strM75421c + "' in manifest");
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Intent m75420b(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String strM75422d = m75422d(context, componentName);
        if (strM75422d == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strM75422d);
        return m75422d(context, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    /* JADX INFO: renamed from: c */
    public static String m75421c(Activity activity) {
        try {
            return m75422d(activity, activity.getComponentName());
        } catch (PackageManager.NameNotFoundException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m75422d(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, Build.VERSION.SDK_INT >= 29 ? 269222528 : 787072);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    @Deprecated
    /* JADX INFO: renamed from: e */
    public static void m75423e(Activity activity, Intent intent) {
        activity.navigateUpTo(intent);
    }

    @Deprecated
    /* JADX INFO: renamed from: f */
    public static boolean m75424f(Activity activity, Intent intent) {
        return activity.shouldUpRecreateTask(intent);
    }
}
