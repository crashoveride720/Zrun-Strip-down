package com.baidu.navisdk.pronavi.newenergy.logic.services;

import android.os.Bundle;
import android.os.Message;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4587d;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.model.datastruct.chargestation.C4878b;
import com.baidu.navisdk.model.datastruct.chargestation.C4879c;
import com.baidu.navisdk.model.datastruct.chargestation.C4880d;
import com.baidu.navisdk.model.datastruct.chargestation.C4882f;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p159ui.routeguide.model.C6932d;
import com.baidu.navisdk.pronavi.data.model.C5464g;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;
import com.baidu.navisdk.pronavi.newenergy.logic.data.C5893a;
import com.baidu.navisdk.pronavi.newenergy.logic.data.model.C5894a;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20803r;

/* JADX INFO: loaded from: classes2.dex */
public final class RGNEChargeStationService<C extends C5758a> extends RGBaseLogicService<C> {

    /* JADX INFO: renamed from: q */
    private int f28053q;

    /* JADX INFO: renamed from: r */
    private C5893a f28054r;

    /* JADX INFO: renamed from: s */
    private int f28055s;

    /* JADX INFO: renamed from: t */
    private boolean f28056t;

    /* JADX INFO: renamed from: u */
    private volatile boolean f28057u;

    /* JADX INFO: renamed from: v */
    private final InterfaceC20227i f28058v;

    /* JADX INFO: renamed from: w */
    private final InterfaceC20227i f28059w;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.newenergy.logic.services.RGNEChargeStationService$b */
    public static final class C5899b extends AbstractC15528u implements InterfaceC16556a<Integer> {

        /* JADX INFO: renamed from: a */
        public static final C5899b f28060a = new C5899b();

        public C5899b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final Integer invoke() {
            return Integer.valueOf(C5044f.m23195c().f24119c.f24322v0 * 60);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.newenergy.logic.services.RGNEChargeStationService$c */
    public static final class C5900c extends AbstractC4584a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGNEChargeStationService<C> f28061a;

        public C5900c(RGNEChargeStationService<C> rGNEChargeStationService) {
            this.f28061a = rGNEChargeStationService;
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public String getName() {
            return "ChargeStationServiceRouteListener";
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public void onRoutePlan(int i10, int i11, C4587d c4587d, Bundle bundle) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(getName(), "onRoutePlan " + i10 + ", " + i11 + ", " + bundle);
            }
            if (i10 == 2 && bundle != null && bundle.containsKey("dest_change_type")) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(((Func) this.f28061a).f22318g, "change dest success ");
                }
                ((RGNEChargeStationService) this.f28061a).f28057u = true;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.newenergy.logic.services.RGNEChargeStationService$d */
    public static final class C5901d extends AbstractC15528u implements InterfaceC16556a<C5894a> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C f28062a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5901d(C c10) {
            super(0);
            this.f28062a = c10;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C5894a invoke() {
            return (C5894a) this.f28062a.m25951b(C5894a.class);
        }
    }

    static {
        new C5898a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGNEChargeStationService(C c10) {
        super(c10);
        c10.getClass();
        this.f28053q = 100;
        this.f28058v = C20228j.m95603a(C5899b.f28060a);
        this.f28059w = C20228j.m95604b(EnumC20229k.NONE, new C5901d(c10));
    }

    /* JADX INFO: renamed from: A */
    private final C5894a m28672A() {
        return (C5894a) this.f28059w.getValue();
    }

    /* JADX INFO: renamed from: B */
    private final int m28673B() {
        return ((C5464g) ((C5758a) this.f22320i).m25951b(C5464g.class)).m26453d().f33642b;
    }

    /* JADX INFO: renamed from: a */
    private final C5893a m28676a(int i10, C4882f c4882f, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "obtainNearestCsTipData：carAddDist=" + i10 + ",remainTime=" + i11);
        }
        Object obj = null;
        int i12 = 0;
        for (Object obj2 : c4882f.m22208e()) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                C20803r.m97734u();
            }
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e(this.f22318g, "obtainNearestCsTipData --> 第" + i12 + "个: oriObject = " + obj2);
            }
            if (obj2 instanceof C4878b) {
                C4878b c4878b = (C4878b) obj2;
                if (c4878b.m22107u() && i10 <= c4878b.m22069a()) {
                    C4879c c4879cM22200a = c4882f.m22200a(c4878b.m22104r());
                    ArrayList<C4878b> arrayListM22186c = c4879cM22200a != null ? c4879cM22200a.m22186c() : null;
                    if (arrayListM22186c != null && !arrayListM22186c.isEmpty()) {
                        int i14 = 0;
                        for (Object obj3 : arrayListM22186c) {
                            int i15 = i14 + 1;
                            if (i14 < 0) {
                                C20803r.m97734u();
                            }
                            C4878b c4878b2 = (C4878b) obj3;
                            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
                            if (enumC7268i3.m38120d()) {
                                enumC7268i3.m38122e(this.f22318g, "obtainNearestCsTipData groupCsList--> 第" + i14 + " 个:" + c4878b2 + ",remainDist:" + i11);
                            }
                            if (m28682a(c4878b2, i11, this.f28053q) && m28683a((C4878b) obj, c4878b2)) {
                                obj = c4878b2;
                            }
                            i14 = i15;
                        }
                    } else if (m28682a(c4878b, i11, this.f28053q) && m28683a((C4878b) obj, c4878b)) {
                        obj = obj2;
                    }
                }
            }
            i12 = i13;
        }
        EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
        if (enumC7268i4.m38120d()) {
            enumC7268i4.m38122e(this.f22318g, "obtainNeedShowCsTipData: " + obj);
        }
        C5893a c5893a = new C5893a();
        c5893a.m28637b(m28675a(c4882f, i10));
        c5893a.m28634a(c4882f.m22201a());
        m28678a((C4878b) obj, c5893a, i10);
        if (enumC7268i4.m38120d()) {
            enumC7268i4.m38122e(this.f22318g, "obtainNearestCsTipData --> tipData = " + c5893a);
        }
        return c5893a;
    }

    /* JADX INFO: renamed from: c */
    private final int m28684c(int i10) {
        if (i10 == 4) {
            return 2;
        }
        if (i10 == 5) {
            return 3;
        }
        if (i10 != 6) {
            return i10 != 7 ? 0 : 5;
        }
        return 4;
    }

    /* JADX INFO: renamed from: y */
    private final boolean m28686y() {
        Bundle bundle = new Bundle();
        boolean zM20356c = BNRoutePlaner.getInstance().m20356c(bundle);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "getAndParseSdeLineChargeStationInfo: " + bundle + ", " + zM20356c);
        }
        if (!zM20356c) {
            return false;
        }
        if (!bundle.getBoolean("bIsValid")) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "getAndParseSdeLineChargeStationInfo: invalid");
            }
            return false;
        }
        if (this.f28054r == null) {
            this.f28054r = new C5893a();
        }
        C5893a c5893a = this.f28054r;
        if (c5893a != null) {
            C4878b c4878bM22113a = C4878b.f23093E.m22113a(bundle);
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "getAndParseSdeLineChargeStationInfo: " + c4878bM22113a);
            }
            if (c4878bM22113a != null) {
                m28678a(c4878bM22113a, c5893a, 0);
            }
            c5893a.m28641c(1);
            c5893a.m28635a(true);
            c5893a.m28631a(bundle.getInt("nDistToOut"));
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "getAndParseSdeLineChargeStationInfo: " + this.f28054r);
        }
        return true;
    }

    /* JADX INFO: renamed from: z */
    private final int m28687z() {
        return ((Number) this.f28058v.getValue()).intValue();
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: d */
    public void mo28067d(Message message) {
        message.getClass();
        super.mo28067d(message);
        int i10 = message.what;
        if (i10 == 4100) {
            if (this.f28054r == null) {
                m28680a(this, false, 0, 2, null);
                return;
            }
            return;
        }
        if (i10 != 4107) {
            if (i10 == 4174) {
                m28680a(this, true, 0, 2, null);
                return;
            }
            if (i10 == 4526) {
                m28685d(message.arg1);
                return;
            }
            if (i10 == 4431) {
                this.f28053q = message.arg1;
                m28680a(this, false, 0, 2, null);
                return;
            } else {
                if (i10 != 4432) {
                    return;
                }
                m28680a(this, true, 0, 2, null);
                return;
            }
        }
        if (this.f28057u) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "MSG_NAVI_REMAIN_INFO_UPDATE & isDestChange:" + this.f28057u + ", " + message.arg2);
            }
            this.f28057u = false;
            this.f28056t = false;
            m28681a(false, message.arg2);
        }
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService, com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        this.f28057u = false;
        this.f28056t = false;
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGNEChargeStationService";
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: t */
    public int[] mo28068t() {
        return new int[]{4100, 4432, 4174, 4431, 4526, 4107};
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: v */
    public AbstractC4584a mo27654v() {
        return new C5900c(this);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.newenergy.logic.services.RGNEChargeStationService$a */
    public static final class C5898a {
        public /* synthetic */ C5898a(C15509j c15509j) {
            this();
        }

        private C5898a() {
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m28685d(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "updateSdeLineChargeStationInfo: " + i10);
        }
        if (i10 != 0) {
            if ((i10 == 1 || i10 == 2) && m28686y()) {
                m28680a(this, i10 == 1, 0, 2, null);
                return;
            }
            return;
        }
        this.f28054r = null;
        m28680a(this, true, 0, 2, null);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m28680a(RGNEChargeStationService rGNEChargeStationService, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        if ((i11 & 2) != 0) {
            i10 = -1;
        }
        rGNEChargeStationService.m28681a(z10, i10);
    }

    /* JADX INFO: renamed from: a */
    private final void m28681a(boolean z10, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "updateChargeStationTip: " + z10 + ", remainTime:" + i10);
        }
        if (z10 || C6932d.m36467f().m36469a() == null) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "updateChargeStationTip: updateRouteCsData");
            }
            C6932d.m36467f().m36475d();
        }
        if (C6932d.f33571e && enumC7268i.m38120d() && enumC7268i.m38117c()) {
            enumC7268i.m38122e(this.f22318g, "requestCsInfoData: use test data");
            C5894a c5894aM28672A = m28672A();
            if (c5894aM28672A != null) {
                c5894aM28672A.m28646a(C6932d.m36466e());
            }
            int i11 = this.f28055s + 1;
            this.f28055s = i11;
            if (i11 >= 100000) {
                this.f28055s = 0;
                return;
            }
            return;
        }
        C5893a c5893aM28676a = this.f28054r;
        if (c5893aM28676a == null) {
            int addDist = BNRouteGuider.getInstance().getAddDist();
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "updateChargeStationTip:carAddDist=" + addDist + ", curRoadGrade=" + this.f28053q);
            }
            if (i10 < 0) {
                i10 = m28673B();
            }
            C4882f c4882fM36469a = C6932d.m36467f().m36469a();
            c4882fM36469a.getClass();
            c5893aM28676a = m28676a(addDist, c4882fM36469a, i10);
        }
        if (!this.f28056t && c5893aM28676a != null && (c5893aM28676a.m28643e() == 2 || c5893aM28676a.m28643e() == 3 || c5893aM28676a.m28643e() == 4)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "updateChargeStationTipData isMeetRemainTime = true ");
            }
            this.f28056t = true;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "updateChargeStationTipData: " + c5893aM28676a + ", " + this.f28056t);
        }
        C5894a c5894aM28672A2 = m28672A();
        if (c5894aM28672A2 != null) {
            c5894aM28672A2.m28646a(c5893aM28676a);
        }
    }

    /* JADX INFO: renamed from: a */
    private final boolean m28682a(C4878b c4878b, int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "isNeedShow: " + c4878b + ", remainDist:" + i10 + ", roadGrade:" + i11 + ",isMeetRemainTime:" + this.f28056t);
        }
        if (!C4880d.m22191a(c4878b)) {
            return false;
        }
        if (c4878b.m22088e().m22117b() == 1) {
            return true;
        }
        int iM22099m = c4878b.m22099m();
        return iM22099m == 4 || iM22099m == 5 || iM22099m == 6 ? !(i11 == 0 || (!this.f28056t && i10 > m28687z())) : !(iM22099m != 7 || i11 == 0);
    }

    /* JADX INFO: renamed from: a */
    private final boolean m28683a(C4878b c4878b, C4878b c4878b2) {
        return c4878b == null || m28674a(c4878b) < m28674a(c4878b2);
    }

    /* JADX INFO: renamed from: a */
    private final int m28674a(C4878b c4878b) {
        if (c4878b.m22088e().m22117b() == 1) {
            return 20;
        }
        int iM22099m = c4878b.m22099m();
        if (iM22099m == 4) {
            return 9;
        }
        if (iM22099m == 5) {
            return 8;
        }
        if (iM22099m != 6) {
            return iM22099m != 7 ? 0 : 10;
        }
        return 7;
    }

    /* JADX INFO: renamed from: a */
    private final int m28675a(C4882f c4882f, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "getTotalChargeStation: " + i10);
        }
        int size = 0;
        if (c4882f == null) {
            return 0;
        }
        ArrayList<Object> arrayListM22208e = c4882f.m22208e();
        if (arrayListM22208e.isEmpty()) {
            return 0;
        }
        int i11 = 0;
        for (Object obj : arrayListM22208e) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C20803r.m97734u();
            }
            if ((obj instanceof C4878b) && (i10 < 0 || i10 <= ((C4878b) obj).m22069a())) {
                C4879c c4879cM22200a = c4882f.m22200a(((C4878b) obj).m22104r());
                ArrayList<C4878b> arrayListM22186c = c4879cM22200a != null ? c4879cM22200a.m22186c() : null;
                size += (arrayListM22186c == null || arrayListM22186c.isEmpty()) ? 1 : arrayListM22186c.size();
            }
            i11 = i12;
        }
        return size;
    }

    /* JADX INFO: renamed from: a */
    private final void m28678a(C4878b c4878b, C5893a c5893a, int i10) {
        if (c4878b != null) {
            c5893a.m28641c(m28684c(c4878b.m22099m()));
            c5893a.m28631a(c4878b.m22069a() - i10);
            c5893a.m28633a(c4878b.m22098l());
            c5893a.m28638b(c4878b.m22104r());
            c5893a.m28635a(false);
            c5893a.m28639b(c4878b.m22084d());
            if (c4878b.m22088e().m22117b() == 1) {
                c5893a.m28641c(1);
            }
        }
    }
}
