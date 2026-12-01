package com.baidu.nplatform.comapi.map;

import android.content.Context;
import android.os.Bundle;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.nplatform.comapi.basestruct.C7505c;

/* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7527a {

    /* JADX INFO: renamed from: a */
    private static final String f36213a = "a";

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.a$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static C7527a f36214a = new C7527a();
    }

    /* JADX INFO: renamed from: c */
    public static C7527a m39924c() {
        return b.f36214a;
    }

    /* JADX INFO: renamed from: a */
    public void m39927a(int i10, Object obj) {
        String str = f36213a;
        LogUtil.m37974e(str, "onAction: actionType --> " + i10);
        switch (i10) {
            case 513:
                LogUtil.m37974e(str, " --> onDoubleTap");
                BNMapController.getInstance().handleDoubleTouch(obj);
                break;
            case 514:
                LogUtil.m37974e(str, " --> onSingleTapConfirmed");
                BNMapController.getInstance().handleSingleTouch(obj);
                break;
            case 515:
                LogUtil.m37974e(str, " --> onDown");
                BNMapController.getInstance().notifyMapObservers(2, 515, null);
                break;
            case 516:
                LogUtil.m37974e(str, " --> onFling");
                C4591b.m20535f().m20553d("td");
                BNMapController.getInstance().notifyMapObservers(2, 516, null);
                break;
            case 517:
                LogUtil.m37974e(str, " --> onLongPress");
                C4591b.m20535f().m20553d("dc");
                BNMapController.getInstance().notifyMapObservers(2, 517, obj);
                break;
            case 518:
                LogUtil.m37974e(str, " --> onScroll");
                BNMapController.getInstance().notifyMapObservers(2, 518, null);
                break;
            case 520:
                LogUtil.m37974e(str, " --> onDoubleFingerZoom");
                BNMapController.getInstance().notifyMapObservers(2, 520, null);
                break;
            case 521:
                LogUtil.m37974e(str, " --> onDoubleFingerRotate");
                BNMapController.getInstance().notifyMapObservers(2, 520, null);
                break;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m39931b() {
        LogUtil.m37974e(f36213a, "unInit: -->");
        BNMapController.destory();
    }

    private C7527a() {
    }

    /* JADX INFO: renamed from: b */
    public void m39932b(BNMapObserver bNMapObserver) {
        if (bNMapObserver != null) {
            BNMapController.getInstance().deleteObserver(bNMapObserver);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m39929a(BNMapObserver bNMapObserver) {
        if (bNMapObserver != null) {
            BNMapController.getInstance().addObserver(bNMapObserver);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m39928a(Context context, Bundle bundle) {
        LogUtil.m37974e(f36213a, "init: -->");
        BNMapController.getInstance().initMapController(context, bundle);
    }

    /* JADX INFO: renamed from: a */
    public C7505c m39925a(C7505c c7505c) {
        if (c7505c != null) {
            String str = f36213a;
            LogUtil.m37974e(str, "onTap: input --> x: " + c7505c.m39801c() + ", y: " + c7505c.m39802d());
            if (RouteGuideParams.getRouteGuideMode() == 2) {
                c7505c.m39800b((c7505c.m39802d() + ScreenUtil.getInstance().getStatusBarHeight(C4665a.m20958c().m20961b())) - ScreenUtil.getInstance().dip2px(20));
                LogUtil.m37974e(str, "onTap: output --> x: " + c7505c.m39801c() + ", y: " + c7505c.m39802d());
            }
        }
        return c7505c;
    }

    /* JADX INFO: renamed from: a */
    public boolean m39930a(String str, int i10, int i11) {
        LogUtil.m37974e(f36213a, "onItemClick: jsonStr --> " + str);
        return BNMapController.getInstance().onMapItemClick(str, i10, i11);
    }

    /* JADX INFO: renamed from: a */
    public void m39926a() {
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g(f36213a, "onMapAnimationFinish:  --> ");
        }
        BNMapController.getInstance().onMapAnimationFinish();
    }
}
