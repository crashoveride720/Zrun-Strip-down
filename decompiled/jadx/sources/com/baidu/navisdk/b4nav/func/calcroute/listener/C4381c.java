package com.baidu.navisdk.b4nav.func.calcroute.listener;

import android.os.Bundle;
import com.android.mltcode.paycertification.utils.Constant;
import com.baidu.navisdk.b4nav.C4365b;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.routeplan.C4582f;
import com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4587d;
import com.baidu.navisdk.module.routeresultbase.logic.calcroute.model.EnumC5279a;
import com.baidu.navisdk.module.routeresultbase.logic.calcroute.model.EnumC5280b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.C7409u;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;

/* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.calcroute.listener.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4381c extends AbstractC4584a {

    /* JADX INFO: renamed from: a */
    private InterfaceC4379a f21421a;

    /* JADX INFO: renamed from: b */
    private final C4365b f21422b;

    /* JADX INFO: renamed from: c */
    private volatile boolean f21423c = false;

    /* JADX INFO: renamed from: d */
    private volatile boolean f21424d = false;

    /* JADX INFO: renamed from: e */
    private volatile boolean f21425e = false;

    /* JADX INFO: renamed from: f */
    private volatile boolean f21426f = true;

    /* JADX INFO: renamed from: g */
    private final AbstractRunnableC7425b f21427g = new a(this, "ResultPersistentRPListener::SimSecondPieceRunnable");

    /* JADX INFO: renamed from: h */
    private final AbstractRunnableC7425b f21428h = new b("ResultPersistentRPListener::weatherUpdateRunnable");

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.calcroute.listener.c$a */
    public class a extends AbstractRunnableC7425b {
        public a(C4381c c4381c, String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C4582f.m20417c(null, 18);
            BNRoutePlaner.getInstance().m20486a((C4587d) null, 18, -1);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.calcroute.listener.c$b */
    public class b extends AbstractRunnableC7425b {
        public b(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            InterfaceC4379a interfaceC4379a = C4381c.this.f21421a;
            EnumC7268i enumC7268i = EnumC7268i.B4NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(AbstractCallableC7422g.TAG, "weatherUpdateRunnable --> isParseFirstCars = " + C4381c.this.f21425e + ", isReceiveWeatherMsg = " + C4381c.this.f21423c + ", isWeatherUpdateSuccess = " + C4381c.this.f21424d + ", listener = " + interfaceC4379a);
            }
            if (interfaceC4379a != null && C4381c.this.f21425e && C4381c.this.f21423c) {
                if (!C4381c.this.f21424d) {
                    interfaceC4379a.m19521a(1053);
                } else {
                    interfaceC4379a.m19521a(1052);
                    C4381c.this.f21422b.m19441c();
                    throw null;
                }
            }
        }
    }

    public C4381c(C4365b c4365b) {
        this.f21422b = c4365b;
    }

    /* JADX INFO: renamed from: a */
    private void m19526a() {
        EnumC7268i enumC7268i = EnumC7268i.B4NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ResultPersistentRPListener", "tryToSendWeatherUpdateMsg --> isParseFirstCars = " + this.f21425e + ", isReceiveWeatherMsg = " + this.f21423c + ", isWeatherUpdateSuccess = " + this.f21424d);
        }
        C7424a.m39130a(this.f21428h);
        C7424a.m39133a(this.f21428h, 10002, 1000L);
    }

    @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
    public String getName() {
        return "ResultPersistentRPListener";
    }

    @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
    public boolean isPersist() {
        return true;
    }

    @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
    public void onRoutePlan(int i10, int i11, C4587d c4587d, Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.B4NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ResultPersistentRPListener", "route result page: onRoutePlan --> \n        resultType = " + i10 + "\n        subType = " + i11 + "\n        session = " + c4587d + "\n        extraData = " + bundle);
        }
        if (c4587d != null && c4587d.m20449e() != null) {
            int i12 = c4587d.m20449e().f21873f;
            int i13 = c4587d.m20449e().f21875h;
            this.f21422b.m19449i();
            throw null;
        }
        InterfaceC4379a interfaceC4379a = this.f21421a;
        if (interfaceC4379a == null) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("ResultPersistentRPListener", "onRoutePlan --> listener is null!!!");
                return;
            }
            return;
        }
        if (i10 == 1) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("ResultPersistentRPListener", "onRoutePlan --> RP_BEFORE_START!!!");
            }
            this.f21425e = false;
            this.f21423c = false;
            this.f21424d = false;
            this.f21426f = true;
            C7424a.m39130a(this.f21427g);
            C7424a.m39130a(this.f21428h);
            this.f21422b.m19437a(EnumC5280b.CALC_ROUTE_LOADING);
            throw null;
        }
        if (i10 == 2) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("ResultPersistentRPListener", "onRoutePlan --> RP_NORMAL_SUCCESS!!!");
                enumC7268i.m38122e("ResultPersistentRPListener", "onRoutePlan --> entry = 4, intent = 0");
            }
            this.f21425e = false;
            this.f21423c = false;
            this.f21424d = false;
            C7424a.m39130a(this.f21428h);
            C7409u.m39052u().f35516J = true;
            this.f21422b.m19437a(EnumC5280b.CALC_ROUTE_SUCCESS);
            throw null;
        }
        if (i10 == 3 || i10 == 4) {
            if (enumC7268i.m38120d()) {
                StringBuilder sb2 = new StringBuilder("onRoutePlan --> ");
                sb2.append(i10 == 3 ? "RP_NORMAL_GENERAL_FAILED" : "RP_NORMAL_ENGINE_FAILED");
                sb2.append("!!!");
                enumC7268i.m38122e("ResultPersistentRPListener", sb2.toString());
                enumC7268i.m38122e("ResultPersistentRPListener", "onRoutePlan --> failType = " + i11);
            }
            C7424a.m39130a(this.f21428h);
            this.f21422b.m19437a(EnumC5280b.CALC_ROUTE_FAIL);
            throw null;
        }
        if (i10 == 5) {
            interfaceC4379a.m19521a(1001);
            return;
        }
        if (i10 == 18) {
            this.f21422b.m19441c();
            throw null;
        }
        if (i10 == 19) {
            this.f21422b.m19487b("build_route_state", EnumC5279a.BUILD_ROUTE_FAILED);
            interfaceC4379a.m19523a(1005, bundle);
            return;
        }
        if (i10 == 49) {
            interfaceC4379a.m19523a(1020, bundle);
            return;
        }
        if (i10 == 145) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("ResultPersistentRPListener", "onRoutePlan --> SYNC_OPERATION --> subType = " + i11);
            }
            if (i11 != 3) {
                return;
            }
            this.f21422b.m19458r();
            throw null;
        }
        if (i10 == 67) {
            this.f21425e = false;
            this.f21423c = false;
            this.f21424d = false;
            C7424a.m39130a(this.f21428h);
            this.f21422b.m19437a(EnumC5280b.CALC_ROUTE_SUCCESS);
            throw null;
        }
        if (i10 == 68) {
            this.f21422b.m19437a(EnumC5280b.CALC_ROUTE_FAIL);
            throw null;
        }
        if (i10 == 177) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("ResultPersistentRPListener", "onRoutePlan --> isFirstReceiveWeatherMsg = " + this.f21426f);
            }
            this.f21423c = true;
            this.f21424d = true;
            m19526a();
            return;
        }
        if (i10 == 178) {
            this.f21423c = true;
            this.f21424d = false;
            m19526a();
            return;
        }
        if (i10 == 4103) {
            interfaceC4379a.m19523a(Constant.RESULT_CODE_4007, bundle);
            this.f21425e = true;
            m19526a();
            return;
        }
        if (i10 == 4104) {
            interfaceC4379a.m19523a(4008, bundle);
            return;
        }
        switch (i10) {
            case 4097:
                this.f21422b.m19442c(true);
                throw null;
            case 4098:
                this.f21422b.m19437a(EnumC5280b.CALC_ROUTE_FAIL);
                throw null;
            case 4099:
                this.f21422b.m19441c();
                throw null;
            case 4100:
                interfaceC4379a.m19523a(4004, bundle);
                return;
            default:
                switch (i10) {
                    case 4107:
                        interfaceC4379a.m19523a(4011, bundle);
                        return;
                    case 4108:
                        this.f21422b.m19437a(EnumC5280b.CALC_ROUTE_FAIL);
                        throw null;
                    case 4109:
                        interfaceC4379a.m19523a(4014, bundle);
                        return;
                    case 4110:
                        interfaceC4379a.m19523a(4015, bundle);
                        return;
                    default:
                        return;
                }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m19531a(InterfaceC4379a interfaceC4379a) {
        this.f21421a = interfaceC4379a;
    }
}
