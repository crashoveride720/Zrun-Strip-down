package com.baidu.navisdk.p159ui.routeguide.model;

import android.os.Bundle;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.j */
/* JADX INFO: loaded from: classes3.dex */
public final class C6939j {

    /* JADX INFO: renamed from: a */
    private int f33664a = -1;

    /* JADX INFO: renamed from: b */
    private String f33665b = null;

    /* JADX INFO: renamed from: c */
    private String f33666c = null;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.j$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C6939j f33667a = new C6939j();
    }

    /* JADX INFO: renamed from: e */
    public static C6939j m36577e() {
        return a.f33667a;
    }

    /* JADX INFO: renamed from: a */
    public void m36579a(Bundle bundle) {
        if (bundle == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("ServiceArea", "updateExitFastwayData=null");
            }
            this.f33665b = null;
            this.f33664a = -1;
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("ServiceArea", "updateExitFastwayData=" + bundle.toString());
        }
        this.f33665b = bundle.getString(RouteGuideParams.RGKey.ExitFastway.ROAD_NAME);
        bundle.getInt(RouteGuideParams.RGKey.ExitFastway.REMAIN_DIST);
        this.f33666c = bundle.getString(RouteGuideParams.RGKey.ExitFastway.ROAD_ID);
        this.f33664a = bundle.getInt(RouteGuideParams.RGKey.ExitFastway.ADD_DIST);
    }

    /* JADX INFO: renamed from: b */
    public int m36580b() {
        return this.f33664a;
    }

    /* JADX INFO: renamed from: c */
    public String m36581c() {
        String str = this.f33665b;
        return str != null ? str.replace(SystemInfoUtil.COMMA, " ") : str;
    }

    /* JADX INFO: renamed from: d */
    public void m36582d() {
        this.f33665b = null;
        this.f33666c = null;
        this.f33664a = -1;
    }

    /* JADX INFO: renamed from: a */
    public String m36578a() {
        String str = this.f33666c;
        return str == null ? "" : str;
    }
}
