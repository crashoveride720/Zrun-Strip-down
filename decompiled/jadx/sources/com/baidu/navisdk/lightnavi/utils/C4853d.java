package com.baidu.navisdk.lightnavi.utils;

import android.content.Context;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.lightnavi.controller.C4839f;
import com.baidu.navisdk.util.common.C7256c;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.utils.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4853d {
    /* JADX INFO: renamed from: a */
    public static int m21927a(Context context) {
        return C7256c.m38011b() ? m21926a() : m21930c();
    }

    /* JADX INFO: renamed from: b */
    public static final int m21929b() {
        return ScreenUtil.getInstance().getStatusBarHeight(C4839f.m21826n().m21833b());
    }

    /* JADX INFO: renamed from: c */
    public static int m21930c() {
        return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_54dp);
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static int m21926a() {
        return m21930c() + m21929b();
    }

    /* JADX INFO: renamed from: a */
    public static int m21928a(boolean z10) {
        return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_light_navi_map_bottom_margin);
    }
}
