package com.baidu.navisdk.pronavi.logic.service.common;

import android.bluetooth.BluetoothAdapter;
import android.os.Bundle;
import android.os.Message;
import com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4587d;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p159ui.routeguide.model.C6954y;
import com.baidu.navisdk.pbprocess.C5408a;
import com.baidu.navisdk.pronavi.data.model.C5460c;
import com.baidu.navisdk.pronavi.logic.base.AbstractC5759b;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;
import com.baidu.navisdk.util.common.C7266h;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.yellowtipdata.model.C7491d;
import com.baidu.navisdk.yellowtipdata.model.data.C7495d;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGCommonService<C extends C5758a> extends RGBaseLogicService<C> {

    /* JADX INFO: renamed from: q */
    private C5460c f27829q;

    /* JADX INFO: renamed from: r */
    private volatile ArrayList<ArrayList<C7495d>> f27830r;

    /* JADX INFO: renamed from: s */
    private final InterfaceC20227i f27831s;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.common.RGCommonService$a */
    public static final class C5806a extends AbstractC4584a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGCommonService<C> f27832a;

        public C5806a(RGCommonService<C> rGCommonService) {
            this.f27832a = rGCommonService;
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public String getName() {
            return "RGCommonService";
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public void onRoutePlan(int i10, int i11, C4587d c4587d, Bundle bundle) {
            if (i10 == 2 || i10 == 18) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(((Func) this.f27832a).f22318g, "onRoutePlan " + i10 + ", " + i11 + ", " + bundle);
                }
                C5460c c5460c = ((RGCommonService) this.f27832a).f27829q;
                C4750d<Boolean> c4750dM26409g = c5460c != null ? c5460c.m26409g() : null;
                if (c4750dM26409g == null) {
                    return;
                }
                c4750dM26409g.setValue(Boolean.TRUE);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.common.RGCommonService$b */
    public static final class C5807b extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGCommonService<C> f27833a;

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.common.RGCommonService$b$a */
        public static final class a extends AbstractC5759b {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ RGCommonService<C> f27834a;

            public a(RGCommonService<C> rGCommonService) {
                this.f27834a = rGCommonService;
            }

            @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
            /* JADX INFO: renamed from: b */
            public void mo20180b(Message message) {
                super.mo20180b(message);
                C5460c c5460c = ((RGCommonService) this.f27834a).f27829q;
                C4750d<Integer> c4750dM26407e = c5460c != null ? c5460c.m26407e() : null;
                if (c4750dM26407e != null) {
                    c4750dM26407e.setValue(message != null ? Integer.valueOf(message.arg2) : 0);
                }
                this.f27834a.m28335e(0);
            }

            @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
            /* JADX INFO: renamed from: f */
            public void mo20184f(Message message) {
                super.mo20184f(message);
                this.f27834a.m28335e(0);
            }

            @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
            /* JADX INFO: renamed from: g */
            public void mo20185g(Message message) {
                super.mo20185g(message);
                this.f27834a.m28335e(0);
            }

            @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
            /* JADX INFO: renamed from: h */
            public void mo20186h(Message message) {
                super.mo20186h(message);
                this.f27834a.m28335e(0);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5807b(RGCommonService<C> rGCommonService) {
            super(0);
            this.f27833a = rGCommonService;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a(this.f27833a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGCommonService(C c10) {
        super(c10);
        c10.getClass();
        this.f27831s = C20228j.m95603a(new C5807b(this));
    }

    /* JADX INFO: renamed from: A */
    private final boolean m28327A() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            String str = this.f22318g;
            StringBuilder sb2 = new StringBuilder("isOpenBluetooth: ");
            sb2.append(defaultAdapter != null ? Boolean.valueOf(defaultAdapter.isEnabled()) : null);
            enumC7268i.m38122e(str, sb2.toString());
        }
        return defaultAdapter == null || defaultAdapter.isEnabled();
    }

    /* JADX INFO: renamed from: B */
    private final void m28328B() {
        ArrayList<ArrayList<C7495d>> arrayList;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "parseYellowBannerData -->" + this.f27830r);
        }
        if (this.f27830r == null || (arrayList = this.f27830r) == null || !(!arrayList.isEmpty())) {
            C7491d c7491d = new C7491d();
            c7491d.m39615a(C5408a.m25982b(), C5408a.m25983c());
            this.f27830r = c7491d.m39616b();
            if (enumC7268i.m38120d()) {
                String str = this.f22318g;
                ArrayList<ArrayList<C7495d>> arrayList2 = this.f27830r;
                arrayList2.getClass();
                enumC7268i.m38106a(str, "parseYellowBannerData", "yellowTip", arrayList2);
                String str2 = this.f22318g;
                StringBuilder sb2 = new StringBuilder("parseYellowBannerData end-->");
                ArrayList<ArrayList<C7495d>> arrayList3 = this.f27830r;
                sb2.append(arrayList3 != null ? Integer.valueOf(arrayList3.size()) : null);
                enumC7268i.m38122e(str2, sb2.toString());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private final C7495d m28332c(int i10) {
        m28328B();
        ArrayList<ArrayList<C7495d>> arrayList = this.f27830r;
        if (arrayList == null) {
            return null;
        }
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            for (C7495d c7495d : (ArrayList) it.next()) {
                if (c7495d.m39654a() == i10) {
                    return c7495d;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private final void m28336e(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleBlueToothDialog: " + C7266h.m38093a(message) + ", " + C5044f.m23195c().f24124e0);
        }
        if (((C5758a) this.f22320i).m28084r()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "handleBlueToothDialog: isMockNavi");
                return;
            }
            return;
        }
        C5044f.j0 j0Var = C5044f.m23195c().f24124e0;
        if (j0Var.f24236a) {
            if (!((C5758a) this.f22320i).m28085s()) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(this.f22318g, "handleBlueToothDialog: not phone navi");
                    return;
                }
                return;
            }
            int iM28082p = m21129l().m28082p();
            if (iM28082p == 2 || iM28082p == 3) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(this.f22318g, "handleBlueToothDialog: " + iM28082p);
                    return;
                }
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() / ((long) 1000);
            long bluetoothDialogShowTime = BNSettingManager.getBluetoothDialogShowTime(0L);
            double d10 = 60;
            boolean z10 = ((double) (jCurrentTimeMillis - bluetoothDialogShowTime)) > (j0Var.f24237b * d10) * d10;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "handleBlueToothDialog: " + jCurrentTimeMillis + ", lastTime:" + bluetoothDialogShowTime + ", " + z10);
                if (message.arg2 == -100) {
                    z10 = true;
                }
            }
            if (z10) {
                if (m28327A()) {
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(this.f22318g, "handleBlueToothDialog:isOpenBluetooth ");
                        return;
                    }
                    return;
                }
                C5460c c5460c = this.f27829q;
                if (c5460c != null) {
                    C5460c.b value = c5460c.m26404b().getValue();
                    if (value == null) {
                        value = new C5460c.b(true, 1);
                    }
                    value.m26414a(true);
                    value.m26413a(1);
                    c5460c.m26404b().setValue(value);
                }
            }
        }
    }

    /* JADX INFO: renamed from: y */
    private final AbstractC5759b m28337y() {
        return (AbstractC5759b) this.f27831s.getValue();
    }

    /* JADX INFO: renamed from: z */
    private final void m28338z() {
        C5460c.b value;
        C5460c c5460c = this.f27829q;
        if (c5460c == null || (value = c5460c.m26404b().getValue()) == null || !value.m26415b()) {
            return;
        }
        value.m26414a(false);
        c5460c.m26404b().setValue(value);
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: d */
    public void mo28067d(Message message) {
        message.getClass();
        super.mo28067d(message);
        int i10 = message.what;
        if (i10 == 4107) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "handleRouteGuideMsg: MSG_NAVI_REMAIN_INFO_UPDATE");
            }
            if (message.arg1 >= 100000) {
                C5460c c5460c = this.f27829q;
                C4750d<Boolean> c4750dM26411i = c5460c != null ? c5460c.m26411i() : null;
                if (c4750dM26411i == null) {
                    return;
                }
                c4750dM26411i.setValue(Boolean.TRUE);
                return;
            }
            return;
        }
        if (i10 == 4172) {
            int i11 = message.arg1;
            if (i11 == 0) {
                if (message.arg2 == 1) {
                    m28334d(true);
                    return;
                }
                return;
            } else if (i11 != 6) {
                if (i11 != 11) {
                    return;
                }
                m28334d(true);
                return;
            } else {
                if (C6954y.m36851z().m36880q()) {
                    return;
                }
                m28334d(true);
                return;
            }
        }
        if (i10 == 4219) {
            C7411b.m39083r().mo21702a("3.v.6", String.valueOf(message.arg1));
            m28335e(message.arg1);
            return;
        }
        if (i10 == 4473) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e(this.f22318g, "handleRouteGuideMsg: Message_Type_TunnelVdrMode " + C7266h.m38093a(message));
            }
            if (message.arg1 == 0) {
                m28338z();
                return;
            }
            return;
        }
        if (i10 != 4529) {
            if (i10 != 4530) {
                return;
            }
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e(this.f22318g, "handleRouteGuideMsg: NL_UI_MESSAGE_TYPE_OPEN_BLUETOOTH");
            }
            m28336e(message);
            return;
        }
        EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
        if (enumC7268i4.m38120d()) {
            enumC7268i4.m38122e(this.f22318g, "handleRouteGuideMsg:NL_UI_Message_Type_Opening_YellowTipId:" + message.arg1);
        }
        int i12 = message.arg1;
        if (i12 > 0) {
            m28333d(i12);
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGCommonService";
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: t */
    public int[] mo28068t() {
        return new int[]{4530, 4529, 4473, 4172, 4219, 4107};
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: u */
    public AbstractC5759b mo28069u() {
        return m28337y();
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: v */
    public AbstractC4584a mo27654v() {
        return new C5806a(this);
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService, com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        this.f27829q = (C5460c) ((C5758a) this.f22320i).m25951b(C5460c.class);
        super.mo19426d();
    }

    /* JADX INFO: renamed from: d */
    private final void m28333d(int i10) {
        C7495d c7495dM28332c = m28332c(i10);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleYellowTip:yellowTip -->" + c7495dM28332c);
        }
        C5460c c5460c = this.f27829q;
        if (c5460c != null) {
            c5460c.m26408f().setValue(c7495dM28332c);
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m28334d(boolean z10) {
        C5460c c5460c = this.f27829q;
        C4750d<Boolean> c4750dM26410h = c5460c != null ? c5460c.m26410h() : null;
        if (c4750dM26410h == null) {
            return;
        }
        c4750dM26410h.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public final void m28335e(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "updateMainAuxiliaryBridgeType: " + i10);
        }
        C5460c c5460c = this.f27829q;
        C4750d<Integer> c4750dM26406d = c5460c != null ? c5460c.m26406d() : null;
        if (c4750dM26406d == null) {
            return;
        }
        c4750dM26406d.setValue(Integer.valueOf(i10));
    }
}
