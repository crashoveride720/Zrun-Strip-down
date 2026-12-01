package com.baidu.navisdk.util.common;

import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.j */
/* JADX INFO: loaded from: classes3.dex */
public class C7270j {
    /* JADX INFO: renamed from: a */
    public static int m38146a() {
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        if (c4927f != null) {
            return c4927f.m22524p();
        }
        if (!LogUtil.LOGGABLE) {
            return 0;
        }
        LogUtil.m37974e("BNRoutePlanUtil", "getTotalDistance rpModel is null");
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static int m38148b() {
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        if (c4927f != null) {
            return c4927f.m22525q();
        }
        if (!LogUtil.LOGGABLE) {
            return 0;
        }
        LogUtil.m37974e("BNRoutePlanUtil", "getTotalTime rpModel is null");
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m38150c(int i10) {
        return i10 == 1 || i10 == 2;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m38151d(int i10) {
        return i10 == 3 || i10 == 4;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m38147a(int i10) {
        return i10 == 3 || i10 == 1;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m38149b(int i10) {
        return i10 == 2 || i10 == 4;
    }
}
