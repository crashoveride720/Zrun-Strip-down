package com.baidu.navisdk.pronavi.logic.service.lane;

import android.os.Bundle;
import android.os.Message;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4587d;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.p159ui.routeguide.control.C6819o;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.model.C6946q;
import com.baidu.navisdk.p159ui.routeguide.model.RGLineItem;
import com.baidu.navisdk.pronavi.data.model.C5473n;
import com.baidu.navisdk.pronavi.impl.C5681b;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class BNLaneLineService<C extends C5758a> extends RGBaseLogicService<C> {

    /* JADX INFO: renamed from: q */
    private final C5473n f27912q;

    /* JADX INFO: renamed from: r */
    private final C5838a f27913r;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.lane.BNLaneLineService$a */
    public static final class C5836a extends AbstractC4584a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ BNLaneLineService<C> f27914a;

        public C5836a(BNLaneLineService<C> bNLaneLineService) {
            this.f27914a = bNLaneLineService;
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public String getName() {
            return "BNLaneLineService";
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public void onRoutePlan(int i10, int i11, C4587d c4587d, Bundle bundle) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) this.f27914a).f22318g, "onRoutePlan " + i10 + ", " + i11 + ", " + bundle);
            }
            if (i10 == 2 || i10 == 18) {
                this.f27914a.m28467z();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.lane.BNLaneLineService$b */
    public static final class C5837b extends AbstractRunnableC7425b {
        public C5837b() {
            super("hideLaneLine");
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C6851a.m35113X1().m35243a(7, false, 2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BNLaneLineService(C c10) {
        super(c10);
        c10.getClass();
        C5473n c5473n = (C5473n) ((C5758a) this.f22320i).m25951b(C5473n.class);
        this.f27912q = c5473n;
        this.f27913r = new C5838a(c5473n);
    }

    /* JADX INFO: renamed from: A */
    private final void m28462A() {
        InterfaceC4704l interfaceC4704lM28079m = ((C5758a) this.f22320i).m28079m();
        if (interfaceC4704lM28079m != null) {
            if (!(interfaceC4704lM28079m instanceof C5681b)) {
                interfaceC4704lM28079m.mo20039z();
                return;
            }
            try {
                interfaceC4704lM28079m.mo20039z();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: B */
    private final void m28463B() {
        RGLineItem[] rGLineItemArrM28466y = m28466y();
        if (rGLineItemArrM28466y == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (RGLineItem rGLineItem : rGLineItemArrM28466y) {
            if (rGLineItem != null) {
                arrayList.add(rGLineItem);
            }
        }
        InterfaceC4704l interfaceC4704lM28079m = ((C5758a) this.f22320i).m28079m();
        if (interfaceC4704lM28079m != null) {
            if (!(interfaceC4704lM28079m instanceof C5681b)) {
                interfaceC4704lM28079m.mo19980a((List<RGLineItem>) arrayList);
                return;
            }
            try {
                interfaceC4704lM28079m.mo19980a((List<RGLineItem>) arrayList);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: y */
    private final RGLineItem[] m28466y() {
        return BNRouteGuider.getInstance().getLaneInfo().m36753e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public final void m28467z() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleSimulateHide");
        }
        this.f27912q.m26543a(false);
        this.f27912q.m26545b(false);
        this.f27913r.m28470a();
        C7424a.m39137c(new C5837b());
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: d */
    public void mo28067d(Message message) {
        message.getClass();
        super.mo28067d(message);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            String str = this.f22318g;
            StringBuilder sb2 = new StringBuilder("handleRouteGuideMsg: onMessage ");
            sb2.append(message.what - 4096);
            sb2.append(", ");
            sb2.append(message.arg1);
            sb2.append(", ");
            sb2.append(message.arg2);
            enumC7268i.m38122e(str, sb2.toString());
        }
        int i10 = message.what;
        if (i10 == 4100) {
            if (enumC7268i.m38120d() && C6819o.f32348a && this.f27913r.m28471b() <= 0) {
                m28467z();
                return;
            }
            return;
        }
        if (i10 == 4172) {
            int i11 = message.arg1;
            if (i11 == 0) {
                if (message.arg2 == 1) {
                    m28467z();
                    return;
                }
                return;
            } else {
                if (i11 == 6 || i11 == 11) {
                    m28467z();
                    return;
                }
                return;
            }
        }
        if (i10 == 4432) {
            m28467z();
            return;
        }
        if (i10 == 4388) {
            if (LogUtil.LOGGABLE && C6819o.f32348a) {
                LogUtil.m37974e(this.f22318g, "RGLaneLineController.DEBUG_LANE = true, return !");
                return;
            } else {
                this.f27913r.m28472c();
                m28463B();
                return;
            }
        }
        if (i10 != 4389) {
            return;
        }
        if (LogUtil.LOGGABLE && C6819o.f32348a) {
            LogUtil.m37974e(this.f22318g, "RGLaneLineController.DEBUG_LANE = true, return !");
            return;
        }
        LogUtil.m37974e(this.f22318g, "MSG_NAVI_TYPE_LANE_INFO_HIDE");
        m28467z();
        m28462A();
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService, com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        this.f27913r.m28470a();
        C6946q value = this.f27912q.m26550g().getValue();
        if (value != null) {
            value.m36746b(false);
            value.m36741a(false);
        }
        this.f27912q.m26545b(false);
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "BNLaneLineService";
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: t */
    public int[] mo28068t() {
        return new int[]{4388, 4389, 4172, 4432, 4100};
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: v */
    public AbstractC4584a mo27654v() {
        return new C5836a(this);
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService, com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
    }
}
