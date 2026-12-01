package com.baidu.navisdk.module.base;

import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.module.base.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4983a {

    /* JADX INFO: renamed from: a */
    private static int f23844a = 0;

    /* JADX INFO: renamed from: b */
    private static volatile boolean f23845b = false;

    /* JADX INFO: renamed from: a */
    public static void m22811a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("NotifyGuideStatus", "notifyEndGuide: " + i10 + ",sVerifyStartEnd:" + f23844a + SystemInfoUtil.COMMA + f23845b);
        }
        if (f23845b) {
            C7411b.m39083r().m39086a("1.o", "1", i10 + "");
            BNRouteGuider.getInstance().notifyEndRouteGuide();
            f23845b = false;
            if (enumC7268i.m38114b()) {
                int i11 = f23844a - 1;
                f23844a = i11;
                if (i11 == 0 || !enumC7268i.m38117c()) {
                    return;
                }
                enumC7268i.m38108a("notifyEndGuide: exception:" + f23844a, new Exception());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m22812b(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("NotifyGuideStatus", "notifyStartGuide: " + i10 + ",sVerifyStartEnd:" + f23844a + SystemInfoUtil.COMMA + f23845b);
        }
        if (f23845b) {
            return;
        }
        C7411b.m39083r().m39086a("1.o", "0", i10 + "");
        BNRouteGuider.getInstance().notifyStartRouteGuide();
        f23845b = true;
        if (enumC7268i.m38114b()) {
            int i11 = f23844a + 1;
            f23844a = i11;
            if (i11 == 1 || !enumC7268i.m38117c()) {
                return;
            }
            enumC7268i.m38108a("notifyStartGuide: exception:" + f23844a, new Exception());
        }
    }
}
