package com.baidu.navisdk.p159ui.routeguide.utils;

import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.ScreenUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C7049a {

    /* JADX INFO: renamed from: a */
    public static final C7049a f34325a = new C7049a();

    private C7049a() {
    }

    /* JADX INFO: renamed from: a */
    public final int m37568a() {
        return C6378a.f29433a.m31101e();
    }

    /* JADX INFO: renamed from: b */
    public final int m37569b() {
        return C6378a.f29433a.m31089a();
    }

    /* JADX INFO: renamed from: c */
    public final int m37570c() {
        return C6378a.f29433a.m31099d();
    }

    /* JADX INFO: renamed from: d */
    public final int m37571d() {
        C6378a c6378a = C6378a.f29433a;
        int iM31089a = c6378a.m31089a();
        int iM31099d = c6378a.m31099d();
        return Math.abs(iM31099d - iM31089a) > ScreenUtil.getInstance().dip2px(100) ? iM31099d : iM31089a;
    }

    /* JADX INFO: renamed from: e */
    public final int m37572e() {
        C6378a c6378a = C6378a.f29433a;
        int iM31095b = c6378a.m31095b();
        int iM31101e = c6378a.m31101e();
        return Math.abs(iM31101e - iM31095b) > ScreenUtil.getInstance().dip2px(100) ? iM31101e : iM31095b;
    }
}
