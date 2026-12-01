package com.baidu.navisdk.p159ui.routeguide.routeplan;

import android.os.Bundle;
import android.os.Message;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4719g;
import com.baidu.navisdk.module.vehiclemanager.C5368a;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p169vi.C7439b;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.routeplan.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7028a {

    /* JADX INFO: renamed from: a */
    private int f34196a = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.routeplan.a$a */
    public class a extends AbstractHandlerC7427b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC4719g f34197a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f34198b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, InterfaceC4719g interfaceC4719g, int i10) {
            super(str);
            this.f34197a = interfaceC4719g;
            this.f34198b = i10;
        }

        @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
        public void careAbout() {
            observe(4099);
        }

        @Override // com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b
        public void onMessage(Message message) {
            if (message.what == 4099) {
                if (message.arg1 == 0) {
                    Bundle bundle = new Bundle();
                    BNRoutePlaner.getInstance().m20338a(new ArrayList<>(), bundle);
                    if (bundle.containsKey("unRoutePlanID")) {
                        if (C7028a.this.f34196a == bundle.getInt("unRoutePlanID")) {
                            InterfaceC4719g interfaceC4719g = this.f34197a;
                            if (interfaceC4719g != null) {
                                interfaceC4719g.mo21256a(0, this.f34198b);
                            }
                            C5368a.m25764a(bundle, C5369b.m25766i().mo21370c());
                        }
                    }
                } else {
                    InterfaceC4719g interfaceC4719g2 = this.f34197a;
                    if (interfaceC4719g2 != null) {
                        interfaceC4719g2.mo21256a(-1, this.f34198b);
                    }
                }
                C7439b.m39159b(this);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m37437a(int i10, InterfaceC4719g interfaceC4719g) {
        RGRoutePlanFunc rGRoutePlanFunc;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNPreferenceRoute", "changePrefer -> preferType = " + i10);
        }
        if (BNRoutePlaner.getInstance().m20332B() || !C7257c0.m38017d(C4665a.m20958c().m20959a())) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNPreferenceRoute", "changePrefer -> ERROR_IS_OFF_LINE");
            }
            if (interfaceC4719g != null) {
                interfaceC4719g.mo21256a(2, i10);
                return;
            }
            return;
        }
        if ((C6784b.m34169g0().m34229f().m37354d() & i10) != 0) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNPreferenceRoute", "changePrefer -> ERROR_PREFER_NOT_CHANGED");
            }
            if (interfaceC4719g != null) {
                interfaceC4719g.mo21256a(1, i10);
                return;
            }
            return;
        }
        C6784b.m34169g0().m34229f().m37353c(i10);
        C6929b0.f33537E = 7;
        RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
        boolean zM28226C = (rGBaseLogicFrameM34234k == null || (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) == null) ? false : rGRoutePlanFunc.m28226C();
        C6823s.m34780f0().m34862a(false, false, false);
        if (interfaceC4719g != null) {
            if (!zM28226C) {
                interfaceC4719g.mo21256a(3, i10);
            } else {
                C7439b.m39156a(new a("PRoute", interfaceC4719g, i10));
                this.f34196a = BNRoutePlaner.getInstance().m20375v();
            }
        }
    }
}
