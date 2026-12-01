package com.baidu.navisdk.yellowbannerui.view;

import android.content.Context;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.yellowbannerui.view.params.C7486a;

/* JADX INFO: renamed from: com.baidu.navisdk.yellowbannerui.view.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7481c {
    /* JADX INFO: renamed from: a */
    public static AbstractC7479a m39489a(Context context, C7486a c7486a) {
        EnumC7268i enumC7268i = EnumC7268i.NAV_RESULT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteCarYBannerViewFactory", "create() --> activity = " + context + ", params = " + c7486a);
        }
        if (c7486a == null || c7486a.m39497j() == null || c7486a.m39497j().m39663c() == null || context == null || c7486a.m33398a() == null) {
            return null;
        }
        return new C7480b(context, c7486a);
    }
}
