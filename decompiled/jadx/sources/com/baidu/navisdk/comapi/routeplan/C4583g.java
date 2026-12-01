package com.baidu.navisdk.comapi.routeplan;

import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.module.vehiclemanager.C5368a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.Locale;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.routeplan.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C4583g {
    /* JADX INFO: renamed from: a */
    public static void m20419a(int i10, int i11) {
        if (i10 != 1 && i10 != 2 && i10 != 3) {
            LogUtil.printException("BNTripModeManager", new Throwable(String.format(Locale.getDefault(), "setTripMode() vehicle value(%d) exception, source(%d)", Integer.valueOf(i10), Integer.valueOf(i11))));
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNTripModeManager", "setTripMode vehicle:" + m20418a(i10) + ", source:" + C5368a.m25763a(i11));
        }
        boolean tripMode = JNIGuidanceControl.getInstance().setTripMode(i10);
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_PLAN;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNTripModeManager", "setTripMode result: " + tripMode);
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m20418a(int i10) {
        if (i10 == 1) {
            return "小轿车";
        }
        if (i10 != 2) {
            return i10 != 3 ? "未知车辆" : "货车";
        }
        return "摩托车";
    }
}
