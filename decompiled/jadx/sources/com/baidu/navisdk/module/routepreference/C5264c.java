package com.baidu.navisdk.module.routepreference;

import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.module.motorbike.logic.calcroute.C5110a;
import com.baidu.navisdk.module.trucknavi.logic.calcroute.C5348a;
import com.baidu.navisdk.module.trucknavi.logic.plate.C5350b;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routepreference.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5264c {
    /* JADX INFO: renamed from: a */
    public static boolean m25053a(int i10, int i11) {
        if (i10 == 2) {
            return C5110a.m23478i().m25045c(i11);
        }
        return i10 == 3 ? C5348a.m25526i().m25045c(i11) : C5265d.m25064i().m25045c(i11);
    }

    /* JADX INFO: renamed from: b */
    public static int m25054b(int i10) {
        if (i10 == 2) {
            return C5110a.m23478i().mo23479a();
        }
        return i10 == 3 ? C5348a.m25526i().mo23479a() : C5265d.m25064i().mo23479a();
    }

    /* JADX INFO: renamed from: c */
    public static String m25056c(int i10) {
        if (i10 == 2) {
            return C5110a.m23478i().mo23485d();
        }
        return i10 == 3 ? C5348a.m25526i().mo23485d() : C5265d.m25064i().mo23485d();
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC5262a m25058d(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNPreferControllerUtil", "getPreferenceController vehicle: " + i10);
        }
        if (i10 == 2) {
            return C5110a.m23478i();
        }
        return i10 == 3 ? C5348a.m25526i() : C5265d.m25064i();
    }

    /* JADX INFO: renamed from: e */
    public static int m25059e(int i10) {
        if (i10 == 2) {
            return C5110a.m23478i().m25046e();
        }
        return i10 == 3 ? C5348a.m25526i().m25046e() : C5265d.m25064i().m25046e();
    }

    /* JADX INFO: renamed from: f */
    public static int m25060f(int i10) {
        if (i10 == 2) {
            return C5110a.m23478i().m25048f();
        }
        return i10 == 3 ? C5348a.m25526i().m25048f() : C5265d.m25064i().m25048f();
    }

    /* JADX INFO: renamed from: g */
    public static int m25061g(int i10) {
        int i11 = (i10 & 1) != 0 ? 1 : 0;
        if ((i10 & 256) != 0) {
            i11++;
        }
        if ((i10 & 8) != 0) {
            i11++;
        }
        if ((i10 & 16) != 0) {
            i11++;
        }
        if ((i10 & 4) != 0) {
            i11++;
        }
        if ((i10 & 512) != 0) {
            i11++;
        }
        return (i10 & 1024) != 0 ? i11 + 1 : i11;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m25062h(int i10) {
        if (i10 == 2) {
            return C5110a.m23478i().mo23487g();
        }
        return i10 == 3 ? C5350b.m25536f().mo25534d() : C5265d.m25064i().mo23487g();
    }

    /* JADX INFO: renamed from: i */
    public static void m25063i(int i10) {
        if (i10 == 2) {
            C5110a.m23478i().m25050h();
        } else if (i10 == 3) {
            C5348a.m25526i().m25050h();
        } else {
            C5265d.m25064i().m25050h();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m25052a(int i10, boolean z10) {
        if (i10 == 2) {
            C5110a.m23478i().m23483b(z10);
        } else if (i10 == 3) {
            C5348a.m25526i().m25527b(z10);
        } else {
            C5265d.m25064i().m25065b(z10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m25055b(int i10, int i11) {
        if (i10 == 2) {
            C5110a.m23478i().m25047e(i11);
        } else if (i10 == 3) {
            C5348a.m25526i().m25047e(i11);
        } else {
            C5265d.m25064i().m25047e(i11);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m25057c(int i10, int i11) {
        if (i10 == 2) {
            C5110a.m23478i().m25049f(i11);
        } else if (i10 == 3) {
            C5348a.m25526i().m25049f(i11);
        } else {
            C5265d.m25064i().m25049f(i11);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m25051a(int i10) {
        return BNRoutePlaner.getInstance().m20476a(i10);
    }
}
