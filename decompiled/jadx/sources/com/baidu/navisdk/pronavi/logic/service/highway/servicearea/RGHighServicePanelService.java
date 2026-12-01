package com.baidu.navisdk.pronavi.logic.service.highway.servicearea;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4587d;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.model.datastruct.chargestation.C4878b;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.module.pronavi.model.C5253i;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6932d;
import com.baidu.navisdk.pronavi.data.model.C5466i;
import com.baidu.navisdk.pronavi.logic.base.AbstractC5759b;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import org.json.JSONObject;
import p687vo.C19626o;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGHighServicePanelService<C extends C5758a> extends RGBaseLogicService<C> {

    /* JADX INFO: renamed from: q */
    private final C5466i f27861q;

    /* JADX INFO: renamed from: r */
    private final C5830b f27862r;

    /* JADX INFO: renamed from: s */
    private final C5829a f27863s;

    /* JADX INFO: renamed from: t */
    private final HandlerC7426a f27864t;

    /* JADX INFO: renamed from: u */
    private final int f27865u;

    /* JADX INFO: renamed from: v */
    private final C5824b f27866v;

    /* JADX INFO: renamed from: w */
    private final InterfaceC20227i f27867w;

    /* JADX INFO: renamed from: x */
    private final InterfaceC20227i f27868x;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.highway.servicearea.RGHighServicePanelService$a */
    public static final class HandlerC5823a extends HandlerC7426a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGHighServicePanelService<C> f27869a;

        public HandlerC5823a(RGHighServicePanelService<C> rGHighServicePanelService) {
            this.f27869a = rGHighServicePanelService;
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            message.getClass();
            if (message.what == this.f27869a.m28411z()) {
                this.f27869a.m28389L();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.highway.servicearea.RGHighServicePanelService$b */
    public static final class C5824b implements C5830b.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGHighServicePanelService<C> f27870a;

        public C5824b(RGHighServicePanelService<C> rGHighServicePanelService) {
            this.f27870a = rGHighServicePanelService;
        }

        @Override // com.baidu.navisdk.pronavi.logic.service.highway.servicearea.C5830b.b
        /* JADX INFO: renamed from: a */
        public void mo28412a() {
            this.f27870a.m28386I();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.highway.servicearea.RGHighServicePanelService$c */
    public static final class C5825c extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGHighServicePanelService<C> f27871a;

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.highway.servicearea.RGHighServicePanelService$c$a */
        public static final class a extends AbstractC4584a {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ RGHighServicePanelService<C> f27872a;

            public a(RGHighServicePanelService<C> rGHighServicePanelService) {
                this.f27872a = rGHighServicePanelService;
            }

            @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
            public String getName() {
                String str = ((Func) this.f27872a).f22318g;
                str.getClass();
                return str;
            }

            @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
            public boolean mustOnMainThread() {
                return false;
            }

            @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
            public void onRoutePlan(int i10, int i11, C4587d c4587d, Bundle bundle) {
                int i12 = C6929b0.f33537E;
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(((Func) this.f27872a).f22318g + ':', "resultMsg = " + i10 + ", calcRouteType = " + i12 + ", subType = " + i11 + ", extraData = " + bundle);
                }
                if (i10 == 81) {
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(((Func) this.f27872a).f22318g, "RC_UPDATE_SUCCESS");
                    }
                    this.f27872a.m28409E();
                    this.f27872a.m28395a(true, (C5830b.b) null);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5825c(RGHighServicePanelService<C> rGHighServicePanelService) {
            super(0);
            this.f27871a = rGHighServicePanelService;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a(this.f27871a);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.highway.servicearea.RGHighServicePanelService$d */
    public static final class C5826d extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGHighServicePanelService<C> f27873a;

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.highway.servicearea.RGHighServicePanelService$d$a */
        public static final class a extends AbstractC5759b {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ RGHighServicePanelService<C> f27874a;

            public a(RGHighServicePanelService<C> rGHighServicePanelService) {
                this.f27874a = rGHighServicePanelService;
            }

            @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
            /* JADX INFO: renamed from: f */
            public void mo20184f(Message message) {
                super.mo20184f(message);
                if (C5044f.m23195c().f24119c.f24300k0) {
                    return;
                }
                this.f27874a.m28410y();
            }

            @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
            /* JADX INFO: renamed from: g */
            public void mo20185g(Message message) {
                super.mo20185g(message);
                if (C5044f.m23195c().f24119c.f24300k0) {
                    this.f27874a.m28410y();
                }
            }

            @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
            /* JADX INFO: renamed from: h */
            public void mo20186h(Message message) {
                super.mo20186h(message);
                if (C5044f.m23195c().f24119c.f24300k0) {
                    return;
                }
                this.f27874a.m28410y();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5826d(RGHighServicePanelService<C> rGHighServicePanelService) {
            super(0);
            this.f27873a = rGHighServicePanelService;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a(this.f27873a);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.highway.servicearea.RGHighServicePanelService$e */
    public static final class C5827e extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGHighServicePanelService<C> f27875a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f27876b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C5830b.b f27877c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5827e(RGHighServicePanelService<C> rGHighServicePanelService, boolean z10, C5830b.b bVar) {
            super("pullServiceAreaDatas");
            this.f27875a = rGHighServicePanelService;
            this.f27876b = z10;
            this.f27877c = bVar;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            ((RGHighServicePanelService) this.f27875a).f27862r.m28445a(this.f27876b, this.f27877c);
            this.f27875a.m28387J();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.highway.servicearea.RGHighServicePanelService$f */
    public static final class C5828f extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGHighServicePanelService<C> f27878a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5828f(RGHighServicePanelService<C> rGHighServicePanelService) {
            super("requestEmptyParkSpaceInfo");
            this.f27878a = rGHighServicePanelService;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            ((RGHighServicePanelService) this.f27878a).f27863s.m28424b();
            this.f27878a.m28387J();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGHighServicePanelService(C c10) {
        super(c10);
        c10.getClass();
        this.f27865u = 1020;
        C5466i c5466i = (C5466i) c10.m25951b(C5466i.class);
        this.f27861q = c5466i;
        this.f27862r = new C5830b(c5466i);
        HandlerC5823a handlerC5823a = new HandlerC5823a(this);
        this.f27864t = handlerC5823a;
        this.f27863s = new C5829a(c5466i, handlerC5823a);
        this.f27866v = new C5824b(this);
        this.f27867w = C20228j.m95603a(new C5826d(this));
        this.f27868x = C20228j.m95603a(new C5825c(this));
    }

    /* JADX INFO: renamed from: F */
    private final C5825c.a m28383F() {
        return (C5825c.a) this.f27868x.getValue();
    }

    /* JADX INFO: renamed from: G */
    private final AbstractC5759b m28384G() {
        return (AbstractC5759b) this.f27867w.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00b6  */
    /* JADX INFO: renamed from: H */
    private final boolean m28385H() {
        ArrayList<C5249e> arrayListM26485e = this.f27861q.m26485e();
        if (arrayListM26485e != null && !arrayListM26485e.isEmpty()) {
            C5249e c5249e = arrayListM26485e.get(0);
            c5249e.getClass();
            C5249e c5249e2 = c5249e;
            c5249e2.m24850a(this.f27861q.m26482d());
            if (c5249e2.m24883m() <= 0) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(this.f22318g, "handlePassedServiceArea-> 该站点已经过:" + c5249e2 + ", 当前剩余距离：" + c5249e2.m24883m() + ", 实际距离差：" + (c5249e2.m24847a() - this.f27861q.m26482d()));
                }
                arrayListM26485e.remove(0);
                int iM24889s = c5249e2.m24889s();
                if (iM24889s == 1) {
                    C5253i c5253iM26491k = this.f27861q.m26491k();
                    c5253iM26491k.m24996e(c5253iM26491k.m24997f() - 1);
                } else if (iM24889s == 3) {
                    C5253i c5253iM26491k2 = this.f27861q.m26491k();
                    c5253iM26491k2.m24992c(c5253iM26491k2.m24991c() - 1);
                } else if (iM24889s == 4) {
                    C5253i c5253iM26491k3 = this.f27861q.m26491k();
                    c5253iM26491k3.m24994d(c5253iM26491k3.m24993d() - 1);
                } else if (iM24889s == 5) {
                    C5253i c5253iM26491k4 = this.f27861q.m26491k();
                    c5253iM26491k4.m24992c(c5253iM26491k4.m24991c() - 1);
                } else if (iM24889s == 6) {
                    C5253i c5253iM26491k5 = this.f27861q.m26491k();
                    c5253iM26491k5.m24987a(c5253iM26491k5.m24986a() - 1);
                } else if (iM24889s == 7) {
                    C5253i c5253iM26491k6 = this.f27861q.m26491k();
                    c5253iM26491k6.m24994d(c5253iM26491k6.m24993d() - 1);
                    C5253i c5253iM26491k7 = this.f27861q.m26491k();
                    c5253iM26491k7.m24987a(c5253iM26491k7.m24986a() - 1);
                }
                String strM24878i = c5249e2.m24878i();
                this.f27861q.m26491k().m24995e().remove(strM24878i);
                if (!arrayListM26485e.isEmpty() && C15526s.m79938b(arrayListM26485e.get(0).m24878i(), strM24878i)) {
                    arrayListM26485e.remove(0);
                }
                if (this.f27861q.m26493m() != null) {
                    C5249e c5249eM26493m = this.f27861q.m26493m();
                    c5249eM26493m.getClass();
                    if (C15526s.m79938b(c5249eM26493m.m24878i(), strM24878i)) {
                        this.f27861q.m26480c((C5249e) null);
                    }
                }
                if (this.f27861q.m26494n() != null) {
                    C5249e c5249eM26494n = this.f27861q.m26494n();
                    c5249eM26494n.getClass();
                    if (C15526s.m79938b(c5249eM26494n.m24878i(), strM24878i)) {
                        this.f27861q.m26483d((C5249e) null);
                    }
                }
                if (this.f27861q.m26492l() != null) {
                    C5249e c5249eM26492l = this.f27861q.m26492l();
                    c5249eM26492l.getClass();
                    if (C15526s.m79938b(c5249eM26492l.m24878i(), strM24878i)) {
                        this.f27861q.m26475b((C5249e) null);
                    }
                }
                this.f27861q.m26477b(arrayListM26485e);
                m28385H();
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public final void m28386I() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleServiceAreaVisible-> isServiceAreaCanShow= " + Boolean.valueOf(this.f27861q.m26498r()) + ", getServiceAreaData= " + Integer.valueOf(this.f27861q.m26496p().size()));
        }
        if (this.f27861q.m26498r()) {
            m28406B();
        } else if (this.f27861q.m26496p().isEmpty()) {
            m28410y();
        } else {
            m28408D();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public final void m28387J() {
        int size = this.f27861q.m26487g().size();
        for (int i10 = 0; i10 < size; i10++) {
            C5249e c5249e = this.f27861q.m26487g().get(i10);
            c5249e.getClass();
            C5249e c5249e2 = c5249e;
            String strM24881k = c5249e2.m24881k();
            if (TextUtils.isEmpty(strM24881k) || !c5249e2.m24892v()) {
                c5249e2.m24857b("parking_lot_info", null);
            } else {
                c5249e2.m24857b("parking_lot_info", this.f27861q.m26488h().get(strM24881k));
                C5466i c5466i = this.f27861q;
                c5466i.m25961a(c5466i.m26473b(), this.f27861q.m26468a(false));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0082  */
    /* JADX WARN: Code duplicated, block: B:36:0x0088  */
    /* JADX WARN: Code duplicated, block: B:38:0x008e  */
    /* JADX INFO: renamed from: K */
    private final void m28388K() {
        if (this.f27861q.m26485e() == null) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "refreshLocalStation->");
        }
        ArrayList arrayList = new ArrayList();
        this.f27861q.m26480c((C5249e) null);
        ArrayList<C5249e> arrayListM26485e = this.f27861q.m26485e();
        arrayListM26485e.getClass();
        for (C5249e c5249e : arrayListM26485e) {
            int iM24889s = c5249e.m24889s();
            if (iM24889s == 1) {
                if (arrayList.size() < 2) {
                    arrayList.add(c5249e);
                }
            } else if (iM24889s == 3) {
                if (this.f27861q.m26494n() == null) {
                    this.f27861q.m26483d(c5249e);
                }
            } else if (iM24889s != 4) {
                if (iM24889s != 5) {
                    if (iM24889s != 6) {
                        if (iM24889s == 7) {
                            if (this.f27861q.m26492l() == null) {
                                this.f27861q.m26475b(c5249e);
                            }
                            if (arrayList.size() < 2) {
                                arrayList.add(c5249e);
                            }
                        }
                    } else if (this.f27861q.m26492l() == null) {
                        this.f27861q.m26475b(c5249e);
                    }
                } else if (this.f27861q.m26494n() == null) {
                    this.f27861q.m26483d(c5249e);
                }
            } else if (arrayList.size() < 2) {
                arrayList.add(c5249e);
            }
            if (arrayList.size() >= 2 && this.f27861q.m26494n() != null && this.f27861q.m26492l() != null) {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public final void m28389L() {
        C7424a.m39135b(new C5828f(this));
    }

    /* JADX INFO: renamed from: b */
    private final void m28397b(C5249e c5249e) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "subscribeServiceArea-> " + c5249e);
        }
        String strM24878i = c5249e.m24878i();
        if (c5249e.m24893w()) {
            c5249e.m24863c(false);
            this.f27861q.m26491k().m24995e().remove(strM24878i);
            C7411b.m39083r().m39087a("3.p.3.2", "1", null, null);
        } else {
            c5249e.m24863c(true);
            this.f27861q.m26491k().m24995e().add(String.valueOf(strM24878i));
            C7411b.m39083r().m39087a("3.p.3.2", "0", null, null);
        }
        JNIGuidanceControl.getInstance().setServiceSubscribedInfo(c5249e.m24878i(), c5249e.m24893w());
        ArrayList<C5249e> value = this.f27861q.m26473b().getValue();
        if (value != null) {
            this.f27861q.m26472a(value);
            InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
            if (interfaceC4704lM21161k != null) {
                interfaceC4704lM21161k.mo19999f(value);
            }
        }
        this.f27861q.m26477b(this.f27861q.m26496p());
        this.f27861q.m26471a(this.f27861q.m26491k());
    }

    /* JADX INFO: renamed from: c */
    private final void m28399c(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "calcCacheStationRemainDist-> curList = " + this.f27861q.m26485e());
        }
        ArrayList<C5249e> arrayListM26485e = this.f27861q.m26485e();
        if (arrayListM26485e == null || arrayListM26485e.isEmpty()) {
            return;
        }
        C5249e c5249eM26494n = this.f27861q.m26494n();
        if (c5249eM26494n != null) {
            c5249eM26494n.m24850a(i10);
        }
        C5249e c5249eM26493m = this.f27861q.m26493m();
        if (c5249eM26493m != null) {
            c5249eM26493m.m24850a(i10);
        }
        C5249e c5249eM26492l = this.f27861q.m26492l();
        if (c5249eM26492l != null) {
            c5249eM26492l.m24850a(i10);
        }
        ArrayList<C5249e> arrayListM26485e2 = this.f27861q.m26485e();
        arrayListM26485e2.getClass();
        Iterator<C5249e> it = arrayListM26485e2.iterator();
        while (it.hasNext()) {
            it.next().m24850a(i10);
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m28402e(int i10) {
        this.f27861q.m26469a(i10);
        m28399c(i10);
        boolean zM28385H = m28385H();
        C5466i c5466i = this.f27861q;
        if (zM28385H) {
            if (c5466i.m26489i()) {
                m28388K();
                return;
            } else {
                this.f27862r.m28444a(false);
                return;
            }
        }
        ArrayList<C5249e> arrayListM26485e = c5466i.m26485e();
        if (arrayListM26485e != null) {
            this.f27861q.m26477b(arrayListM26485e);
        }
        C5466i c5466i2 = this.f27861q;
        c5466i2.m26472a(c5466i2.m26468a(false));
    }

    /* JADX INFO: renamed from: A */
    public final boolean m28405A() {
        boolean z10 = C5369b.m25766i().mo21373f() && C5369b.m25766i().mo21367a() == 0;
        boolean zM21675b = EnumC4802b.FUNC_SERVICE_AREA_EMPTY_PARKING_SPACE_INFO.m21675b();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "isShowEmptyParkingSpaceInfoScene--> isCar-->" + z10 + ", FUNC_SERVICE_AREA_EMPTY_PARKING_SPACE_INFO is -->" + zM21675b);
        }
        return z10 && zM21675b;
    }

    /* JADX INFO: renamed from: B */
    public final void m28406B() {
        boolean zM28405A = m28405A();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "loopEmptyParkingSpace--> isLoopEmptyParkingSpaceInfo:" + this.f27861q.m26497q() + ", showEmptyParkingSpaceInfoScene-->" + zM28405A + ", mEmptyParkSpaceServiceAreaList-->" + this.f27861q.m26487g().size());
        }
        if (!zM28405A || this.f27861q.m26497q() || this.f27861q.m26487g().isEmpty()) {
            return;
        }
        this.f27861q.m26481c(true);
        this.f27864t.sendEmptyMessage(this.f27865u);
    }

    /* JADX INFO: renamed from: C */
    public final void m28407C() {
        ArrayList<C5249e> arrayList = new ArrayList<>();
        int i10 = 0;
        while (arrayList.size() < 2 && i10 < this.f27861q.m26496p().size()) {
            C5249e c5249e = this.f27861q.m26496p().get(i10);
            c5249e.getClass();
            C5249e c5249e2 = c5249e;
            i10++;
            if (c5249e2.m24889s() != 3 && c5249e2.m24889s() != 5) {
                arrayList.add(c5249e2);
            }
        }
        this.f27861q.m26477b(arrayList);
        this.f27861q.m26478b(false);
    }

    /* JADX INFO: renamed from: D */
    public final void m28408D() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "stopLoopEmptyParkingSpace");
        }
        this.f27864t.removeCallbacksAndMessages(null);
        synchronized (this) {
            this.f27861q.m26488h().clear();
            this.f27861q.m26481c(false);
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m28409E() {
        try {
            if (this.f27861q.m26496p().size() > 0) {
                for (C5249e c5249e : this.f27861q.m26496p()) {
                    if (c5249e.m24883m() > 0 && (c5249e.m24889s() == 7 || c5249e.m24889s() == 6)) {
                        m28392a(c5249e);
                    }
                }
            }
            C5466i c5466i = this.f27861q;
            c5466i.m26477b(c5466i.m26496p());
        } catch (Exception e10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c(this.f22318g, "updateChangeStationInfo-> exception: " + e10);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        Object next;
        c4323a.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "execute api " + c4323a.m19143f());
        }
        int iM19143f = c4323a.m19143f();
        C5249e c5249e = null;
        if (iM19143f != 1) {
            switch (iM19143f) {
                case 800001:
                    m28395a(c4323a.m19134b("paramA"), (C5830b.b) c4323a.m19127a("paramB"));
                    return null;
                case 800002:
                    m28402e(c4323a.m19135c("paramA"));
                    return null;
                case 800003:
                    m28387J();
                    return null;
                case 800004:
                    m28400d(c4323a.m19135c("paramA"));
                    return null;
                case 800005:
                    m28410y();
                    return null;
                case 800006:
                    m28407C();
                    return null;
                case 800007:
                    m28406B();
                    return null;
                case 800008:
                    m28408D();
                    return null;
                case 800009:
                    m28409E();
                    return null;
                default:
                    return null;
            }
        }
        C5249e c5249eM24894a = C5249e.f25609x.m24894a(new JSONObject(c4323a.m19140d("paramA").toString()));
        ArrayList<C5249e> value = this.f27861q.m26473b().getValue();
        if (value != null) {
            Iterator<T> it = value.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                C5249e c5249e2 = (C5249e) next;
                if (TextUtils.equals(c5249e2.m24878i(), c5249eM24894a.m24878i()) && TextUtils.equals(c5249e2.m24890t(), c5249eM24894a.m24890t())) {
                    break;
                }
            }
            C5249e c5249e3 = (C5249e) next;
            if (c5249e3 != null) {
                c5249e = c5249e3;
            }
        }
        if (c5249e != null && (c5249e.m24889s() == 6 || c5249e.m24889s() == 7)) {
            if (c5249e.m24893w()) {
                C7411b.m39083r().mo21702a("3.17.1.3", "1");
            } else {
                C7411b.m39083r().mo21702a("3.17.1.3", "0");
            }
        }
        if (c5249e == null) {
            return C4330h.m19157a().m19159a(Boolean.FALSE);
        }
        m28397b(c5249e);
        return C4330h.m19157a().m19159a(Boolean.TRUE);
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: d */
    public void mo28067d(Message message) {
        message.getClass();
        super.mo28067d(message);
        int i10 = message.what;
        if (i10 == 4100) {
            int addDist = BNRouteGuider.getInstance().getAddDist();
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "MSG_NAVI_SIMPLE_MAP_UPDATE, currentAddDist=" + addDist);
            }
            m28402e(addDist);
            return;
        }
        if (i10 == 4431) {
            this.f27861q.m26474b(message.arg1);
            m28395a(false, (C5830b.b) this.f27866v);
            return;
        }
        if (i10 == 4432) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e(this.f22318g, "MSG_NAVI_Type_DrivingRouteChange");
            }
            m28410y();
            return;
        }
        switch (i10) {
            case 4441:
                EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
                if (enumC7268i3.m38120d()) {
                    enumC7268i3.m38122e(this.f22318g, "Message_Type_ExitDirectionBoardShow msg=" + message);
                }
                m28391a(m28066c(message));
                break;
            case 4442:
                EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
                if (enumC7268i4.m38120d()) {
                    enumC7268i4.m38122e(this.f22318g, "Message_Type_ExitDirectionBoardUpdate msg=" + message);
                }
                m28391a(m28066c(message));
                break;
            case 4443:
                EnumC7268i enumC7268i5 = EnumC7268i.PRO_NAV;
                if (enumC7268i5.m38120d()) {
                    enumC7268i5.m38122e(this.f22318g, "Message_Type_ExitDirectionBoardHide");
                }
                m28391a(m28066c((Message) null));
                break;
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGHighwayPanelService";
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: t */
    public int[] mo28068t() {
        return new int[]{4431, 4441, 4442, 4443, 4100, 4432};
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: u */
    public AbstractC5759b mo28069u() {
        return m28384G();
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: v */
    public AbstractC4584a mo27654v() {
        return m28383F();
    }

    /* JADX INFO: renamed from: y */
    public final void m28410y() {
        this.f27861q.m26477b(new ArrayList<>());
        this.f27861q.m26484d(false);
        this.f27861q.m26471a(new C5253i());
        this.f27861q.m26474b(-1);
        this.f27861q.m26472a(new ArrayList<>());
        this.f27861q.m26476b("");
        this.f27861q.m26469a(0);
        this.f27861q.m26478b(false);
        this.f27861q.m26480c((C5249e) null);
        this.f27861q.m26483d((C5249e) null);
        this.f27861q.m26475b((C5249e) null);
        this.f27861q.m26470a((C5249e) null);
        synchronized (this) {
            this.f27861q.m26487g().clear();
            this.f27861q.m26488h().clear();
            m28408D();
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: z */
    public final int m28411z() {
        return this.f27865u;
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService, com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        m28408D();
        BNMapController.getDynamicOverlay().hideAll(1005);
    }

    /* JADX INFO: renamed from: d */
    private final void m28400d(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "subscribeServiceArea-> index= " + i10 + ", mServiceAreaList.size()= " + this.f27861q.m26468a(true).size());
        }
        ArrayList<C5249e> arrayListM26468a = this.f27861q.m26468a(true);
        if (arrayListM26468a.size() > i10) {
            C5249e c5249e = arrayListM26468a.get(i10);
            c5249e.getClass();
            m28397b(c5249e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m28395a(boolean z10, C5830b.b bVar) {
        C7424a.m39135b(new C5827e(this, z10, bVar));
    }

    /* JADX INFO: renamed from: a */
    private final void m28392a(C5249e c5249e) {
        C4878b c4878bM36465c = C6932d.m36465c(c5249e.m24878i());
        if (c4878bM36465c == null) {
            return;
        }
        c5249e.m24857b("charge_station_info", c4878bM36465c);
        if (c5249e.m24889s() == 6) {
            if (c4878bM36465c.m22090f() == 3) {
                c5249e.m24865d(1);
            } else if (c4878bM36465c.m22090f() == 5) {
                c5249e.m24865d(2);
            } else {
                c5249e.m24865d(0);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m28391a(Bundle bundle) {
        if (bundle == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "postDirectionBoardInfo-> bundle == null,return false");
            }
            this.f27861q.m26470a((C5249e) null);
            return;
        }
        String string = bundle.getString(RouteGuideParams.RGKey.DirectionInfo.NAME, "");
        String string2 = bundle.getString(RouteGuideParams.RGKey.DirectionInfo.CODE, "");
        int i10 = bundle.getInt(RouteGuideParams.RGKey.DirectionInfo.START_DIST, 0);
        int i11 = bundle.getInt(RouteGuideParams.RGKey.DirectionInfo.REMAIN_DIST, 0);
        int i12 = bundle.getInt(RouteGuideParams.RGKey.DirectionInfo.ADD_DIST, 0);
        if (!C7283p0.m38228d(string)) {
            string.getClass();
            string = new C19626o(SystemInfoUtil.COMMA).m93976h(string, " ");
        }
        String str = string;
        str.getClass();
        string2.getClass();
        m28394a(str, string2, i10, i11, i12);
    }

    /* JADX INFO: renamed from: a */
    private final void m28394a(String str, String str2, int i10, int i11, int i12) {
        C5249e c5249e = new C5249e();
        c5249e.m24872f(str + str2 + i12);
        c5249e.m24874g(1000);
        c5249e.m24875g(str);
        c5249e.m24866d(str2);
        c5249e.m24868e(i11);
        c5249e.m24861c(i12);
        this.f27861q.m26470a(c5249e);
    }
}
