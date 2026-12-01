package com.baidu.navisdk.module.routeresultbase.logic.calcroute.msgreceiver;

import android.app.Activity;
import android.os.SystemClock;
import com.baidu.navisdk.comapi.base.C4543c;
import com.baidu.navisdk.comapi.routeplan.InterfaceC4581e;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.module.offlinedownload.InterfaceC5197a;
import com.baidu.navisdk.p159ui.widget.RoutePlanObserver;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.logic.calcroute.msgreceiver.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5286a extends RoutePlanObserver {
    public C5286a(Activity activity, InterfaceC5197a interfaceC5197a) {
        super(activity, interfaceC5197a);
    }

    @Override // com.baidu.navisdk.p159ui.widget.RoutePlanObserver, com.baidu.navisdk.comapi.base.InterfaceC4542b
    public void update(C4543c c4543c, int i10, int i11, Object obj) {
        if (i10 == 1) {
            if (i11 == 3) {
                LogUtil.m37974e("BNRRRoutePlanObserver", "update()  EVENT_RP_FAIL");
                C4666b.m21003a(SystemClock.elapsedRealtime());
                LogUtil.m37974e("route_plan_time", "failed.navi_time=" + (C4666b.m20964B() - C4666b.m20965C()) + "ms");
                if (obj instanceof InterfaceC4581e.c) {
                    C4666b.m21074j(((InterfaceC4581e.c) obj).f21857a);
                    return;
                }
                return;
            }
            if (i11 == 18) {
                C4666b.m21003a(SystemClock.elapsedRealtime());
                LogUtil.m37974e("route_plan_time", "failed.navi_time=" + (C4666b.m20964B() - C4666b.m20965C()) + "ms");
                return;
            }
            if (i11 == 6) {
                LogUtil.m37974e("BNRRRoutePlanObserver", "update()  EVENT_GENERAL_FAIL");
                C4666b.m21003a(SystemClock.elapsedRealtime());
            } else {
                if (i11 != 7) {
                    return;
                }
                LogUtil.m37974e("BNRRRoutePlanObserver", "update()  EVENT_ENGINE_FAIL");
                C4666b.m21003a(SystemClock.elapsedRealtime());
            }
        }
    }
}
