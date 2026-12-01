package com.baidu.navisdk.lightnavi.utils;

import android.content.Context;
import android.os.Bundle;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;

/* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.utils.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4852c {
    @Deprecated
    /* JADX INFO: renamed from: a */
    public static void m21924a(boolean z10, int i10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isVertical", true);
        int iM21927a = C4853d.m21927a((Context) null) + JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_58dp);
        if (i10 == 0) {
            i10 = ScreenUtil.getInstance().getHeightPixels();
        }
        int iM21928a = C4853d.m21928a(false);
        bundle.putInt("unLeftHeight", 0);
        bundle.putInt("unTopHeight", iM21927a);
        bundle.putInt("unRightHeight", 0);
        bundle.putInt("unBottomHeight", iM21928a);
        bundle.putInt("widthP", ScreenUtil.getInstance().getWidthPixels());
        bundle.putInt("heightP", i10);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LightNaviMapHelper", "zoomToFullView topHeight=" + iM21927a + " ,bottomHeight=" + iM21928a + " ,height=" + i10 + " ,ScreenUtil.getInstance().getWidthPixels()=" + ScreenUtil.getInstance().getWidthPixels());
        }
        BNMapController.getInstance().zoomToSlightNaviFullView(bundle, true);
        BNMapController.getInstance().updateLayer(13);
    }

    /* JADX INFO: renamed from: b */
    public static void m21925b() {
        m21923a(0, 0, 0, 0, 0, 0);
    }

    /* JADX INFO: renamed from: a */
    public static void m21923a(int i10, int i11, int i12, int i13, int i14, int i15) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isVertical", true);
        if (i14 == 0) {
            i14 = ScreenUtil.getInstance().getHeightPixels();
        }
        if (i15 == 0) {
            i15 = ScreenUtil.getInstance().getWidthPixels();
        }
        if (i10 < 0) {
            i10 = 0;
        }
        if (i12 < 0) {
            i12 = 0;
        }
        if (i11 < 0) {
            i11 = 0;
        }
        if (i13 < 0) {
            i13 = 0;
        }
        bundle.putInt("unLeftHeight", i10);
        bundle.putInt("unTopHeight", i11);
        bundle.putInt("unRightHeight", i12);
        bundle.putInt("unBottomHeight", i13);
        bundle.putInt("widthP", i15);
        bundle.putInt("heightP", i14);
        BNRouteGuider.getInstance().setBrowseStatus(false);
        BNMapController.getInstance().zoomToSlightNaviFullView(bundle, true);
        BNMapController.getInstance().updateLayer(13);
        BNMapController.getInstance().setMapShowScreenRect(i10, i11, i15 - i12, i14 - i13);
    }

    /* JADX INFO: renamed from: a */
    public static void m21922a(int i10) {
        m21924a(false, i10);
    }

    /* JADX INFO: renamed from: a */
    public static void m21921a() {
        ViewOnKeyListenerC7547l mapController = BNMapController.getInstance().getMapController();
        if (mapController != null && mapController.m40116g()) {
            BNMapController.getInstance().getMapController().m40130k(false);
        }
        BNMapController.getInstance().setSlightScreenStatus(2);
        BNRoutePlaner.getInstance().m20491b(false);
        BNMapController.getInstance().setNightMode(false);
        BNRouteGuider.getInstance().setFullViewState(true);
    }
}
