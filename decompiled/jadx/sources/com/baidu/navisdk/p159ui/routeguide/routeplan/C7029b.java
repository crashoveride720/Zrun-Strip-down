package com.baidu.navisdk.p159ui.routeguide.routeplan;

import android.app.Activity;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.module.offlinedownload.InterfaceC5197a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.widget.RoutePlanObserver;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.routeplan.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7029b extends RoutePlanObserver {
    public C7029b(Activity activity, InterfaceC5197a interfaceC5197a) {
        super(activity, interfaceC5197a);
    }

    @Override // com.baidu.navisdk.p159ui.widget.RoutePlanObserver
    public void handleRoutePlanBefore() {
        if (BNRoutePlaner.getInstance().m20494d() == 16 || BNRoutePlaner.getInstance().m20494d() == 7 || C7255b0.m38006t()) {
            return;
        }
        showWaitProgressDialog(this.mActivity.get());
    }

    @Override // com.baidu.navisdk.p159ui.widget.RoutePlanObserver
    public void showReCalRouteQuitDialog() {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m20786j().m19141e("RGDialogsComponent").m19123a(10013).m19126a();
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("showReCalRouteQuitDialog: uiContext == null");
        }
    }
}
