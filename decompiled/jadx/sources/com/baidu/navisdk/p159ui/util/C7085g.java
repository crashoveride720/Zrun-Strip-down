package com.baidu.navisdk.p159ui.util;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.C15526s;
import p687vo.C19606c0;
import p687vo.C19614g0;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.util.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C7085g {

    /* JADX INFO: renamed from: a */
    public static final C7085g f34560a = new C7085g();

    private C7085g() {
    }

    /* JADX INFO: renamed from: d */
    private final boolean m37830d(Context context) {
        if (context == null) {
            return false;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            return packageManager != null && packageManager.hasSystemFeature("com.hihonor.hardware.sensor.posture");
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    private final boolean m37831e(Context context) {
        String str;
        PackageManager packageManager;
        return !(context == null || (packageManager = context.getPackageManager()) == null || !packageManager.hasSystemFeature("com.huawei.hardware.sensor.posture")) || ((str = Build.MODEL) != null && (C19614g0.m93895a0(str, "Mate X", false, 2, null) || C19614g0.m93895a0(str, "Mate Xs", false, 2, null) || C19614g0.m93895a0(str, "Mate X2", false, 2, null)));
    }

    /* JADX INFO: renamed from: f */
    private final boolean m37832f(Context context) {
        try {
            Class<?> cls = Class.forName("com.oplus.content.OplusFeatureConfigManager");
            Method method = cls.getMethod("getInstance", null);
            method.getClass();
            Object objInvoke = method.invoke(null, null);
            objInvoke.getClass();
            Method declaredMethod = cls.getDeclaredMethod("hasFeature", String.class);
            declaredMethod.getClass();
            Object objInvoke2 = declaredMethod.invoke(objInvoke, "oplus.hardware.type.fold");
            if (objInvoke2 instanceof Boolean) {
                return ((Boolean) objInvoke2).booleanValue();
            }
            return false;
        } catch (ClassNotFoundException e10) {
            e10.printStackTrace();
            return false;
        } catch (NoSuchMethodException e11) {
            e11.printStackTrace();
            return false;
        } catch (InvocationTargetException e12) {
            e12.printStackTrace();
            return false;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    private final boolean m37833g(Context context) {
        String str = Build.MODEL;
        return str != null && (C19614g0.m93895a0(str, "Galaxy Fold", false, 2, null) || C19614g0.m93895a0(str, "Galaxy Z Flip", false, 2, null) || C19614g0.m93895a0(str, "Galaxy Z Fold", false, 2, null) || C19614g0.m93895a0(str, "Galaxy Z Fold2", false, 2, null) || C19614g0.m93895a0(str, "Galaxy Z Fold3", false, 2, null));
    }

    /* JADX INFO: renamed from: h */
    private final boolean m37834h(Context context) {
        try {
            Class<?> cls = Class.forName("android.util.FtDeviceInfo");
            return C15526s.m79938b("foldable", cls.getMethod("getDeviceType", null).invoke(cls, null));
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    private final boolean m37835i(Context context) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            Object objInvoke = cls.getMethod("getInt", String.class, Integer.TYPE).invoke(cls, "persist.sys.muiltdisplay_type", 0);
            if (objInvoke != null) {
                return ((Integer) objInvoke).intValue() == 2;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m37836a(Context context) {
        C7269i0 c7269i0M38129a = C7269i0.m38129a(context);
        boolean zM37830d = false;
        if (C5032a.m23099b().m23105a(SettingParams.Key.IS_FOLD_ABLE_DEVICE, false)) {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGFoldableDeviceUtil", "isFoldDevice: cloud config fold device");
            }
            return true;
        }
        if (c7269i0M38129a != null && c7269i0M38129a.m38137a(SettingParams.Key.IS_FOLD_ABLE_DEVICE, false)) {
            EnumC7268i enumC7268i2 = EnumC7268i.COMMON;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGFoldableDeviceUtil", "isFoldDevice: local save is fold device");
            }
            return true;
        }
        String str = Build.MANUFACTURER;
        EnumC7268i enumC7268i3 = EnumC7268i.COMMON;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e("RGFoldableDeviceUtil", "isFoldDevice: " + str);
        }
        if (C19606c0.m93815H("HUAWEI", str, true)) {
            zM37830d = m37831e(context);
        } else if (C19606c0.m93815H("OPPO", str, true)) {
            zM37830d = m37832f(context);
        } else if (C19606c0.m93815H("Xiaomi", str, true)) {
            zM37830d = m37835i(context);
        } else if (C19606c0.m93815H("vivo", str, true)) {
            zM37830d = m37834h(context);
        } else if (C19606c0.m93815H("samsung", str, true)) {
            zM37830d = m37833g(context);
        } else if (C19606c0.m93815H("HONOR", str, true)) {
            zM37830d = m37830d(context);
        }
        if (c7269i0M38129a != null) {
            c7269i0M38129a.m38144b(SettingParams.Key.IS_FOLD_ABLE_DEVICE, zM37830d);
        }
        return zM37830d;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m37837b(Context context) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return C15526s.m79938b("car", cls.getMethod("get", String.class, String.class).invoke(cls, "ro.build.ohos.devicetype", ""));
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m37838c(Context context) {
        boolean z10 = context != null && (context.getResources().getConfiguration().screenLayout & 15) >= 3;
        if (z10) {
            return z10 && !m37836a(context);
        }
        return false;
    }
}
