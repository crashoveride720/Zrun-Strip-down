package com.baidu.navisdk.pronavi.logic.service.hud;

import android.os.Bundle;
import android.os.Message;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4587d;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6941l;
import com.baidu.navisdk.p159ui.routeguide.model.C6954y;
import com.baidu.navisdk.pronavi.data.model.C5468k;
import com.baidu.navisdk.pronavi.logic.base.AbstractC5759b;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.util.SystemInfoUtil;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGHudService<C extends C5758a> extends RGBaseLogicService<C> {

    /* JADX INFO: renamed from: q */
    private final InterfaceC20227i f27900q;

    /* JADX INFO: renamed from: r */
    private final Bundle f27901r;

    /* JADX INFO: renamed from: s */
    private final InterfaceC20227i f27902s;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.hud.RGHudService$a */
    public static final class C5831a extends AbstractC4584a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGHudService<C> f27903a;

        public C5831a(RGHudService<C> rGHudService) {
            this.f27903a = rGHudService;
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public String getName() {
            return "RGHudService";
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public void onRoutePlan(int i10, int i11, C4587d c4587d, Bundle bundle) {
            if (i10 == 2 || i10 == 18) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(((Func) this.f27903a).f22318g, "onRoutePlan " + i10 + ", " + i11 + ", " + bundle);
                }
                C6941l.m36596d(false);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.hud.RGHudService$b */
    public static final class C5832b extends AbstractC15528u implements InterfaceC16556a<C5468k> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGHudService<C> f27904a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5832b(RGHudService<C> rGHudService) {
            super(0);
            this.f27904a = rGHudService;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C5468k invoke() {
            return (C5468k) ((C5758a) ((Func) this.f27904a).f22320i).m25951b(C5468k.class);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.hud.RGHudService$c */
    public static final class C5833c extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGHudService<C> f27905a;

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.hud.RGHudService$c$a */
        public static final class a extends AbstractC5759b {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ RGHudService<C> f27906a;

            public a(RGHudService<C> rGHudService) {
                this.f27906a = rGHudService;
            }

            @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
            /* JADX INFO: renamed from: b */
            public void mo20180b(Message message) {
                super.mo20180b(message);
                C6941l.m36596d(false);
            }

            @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
            /* JADX INFO: renamed from: f */
            public void mo20184f(Message message) {
                super.mo20184f(message);
                this.f27906a.m28451b(true, null);
            }

            @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
            /* JADX INFO: renamed from: g */
            public void mo20185g(Message message) {
                super.mo20185g(message);
                this.f27906a.m28451b(true, null);
            }

            @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
            /* JADX INFO: renamed from: h */
            public void mo20186h(Message message) {
                super.mo20186h(message);
                this.f27906a.m28451b(true, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5833c(RGHudService<C> rGHudService) {
            super(0);
            this.f27905a = rGHudService;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a(this.f27905a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGHudService(C c10) {
        super(c10);
        c10.getClass();
        this.f27900q = C20228j.m95603a(new C5832b(this));
        this.f27901r = new Bundle();
        this.f27902s = C20228j.m95603a(new C5833c(this));
    }

    /* JADX INFO: renamed from: a */
    private final void m28447a(Bundle bundle) {
        if (bundle != null) {
            this.f27901r.putInt(RouteGuideParams.RGKey.SimpleGuideInfo.RemainDist, bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.RemainDist));
            int iM36429e = C6929b0.m36405D().m36429e(bundle.getString("icon_name", null));
            if (iM36429e != 0) {
                this.f27901r.putInt("resid", iM36429e);
            }
            String string = bundle.getString("road_name");
            if (string != null) {
                if (C19614g0.m93895a0(string, SystemInfoUtil.COMMA, false, 2, null)) {
                    string = C19606c0.m93824Q(string, SystemInfoUtil.COMMA, " ", false, 4, null);
                }
                this.f27901r.putString("road_name", string);
            }
            String string2 = bundle.getString(RouteGuideParams.RGKey.SimpleGuideInfo.CurRoadName, null);
            if (string2 != null) {
                this.f27901r.putString(RouteGuideParams.RGKey.SimpleGuideInfo.CurRoadName, string2);
            }
            this.f27901r.putBoolean(RouteGuideParams.RGKey.SimpleGuideInfo.Straight, bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.Straight, 0) > 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final void m28451b(boolean z10, Bundle bundle) {
        if (m28454y().m26505c().get()) {
            m28449a(z10, bundle);
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m28452e(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleHighwayInfoUpdate: " + m28454y().m26505c().get());
        }
        Bundle bundleM28066c = m28066c(message);
        if (bundleM28066c == null || bundleM28066c.getInt(RouteGuideParams.RGKey.HighWayInfo.HideInfo, 1) != 1) {
            C6941l.m36596d(true);
        } else {
            C6941l.m36596d(false);
        }
        if (m28454y().m26505c().get()) {
            m28449a(true, C6941l.m36597f().m36600a(bundleM28066c));
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m28453f(Message message) {
        if (!m28454y().m26505c().get() || C6941l.m36598g()) {
            return;
        }
        m28447a(m28066c(message));
        m28449a(false, C6941l.m36597f().m36602b(this.f27901r));
    }

    /* JADX INFO: renamed from: y */
    private final C5468k m28454y() {
        return (C5468k) this.f27900q.getValue();
    }

    /* JADX INFO: renamed from: z */
    private final AbstractC5759b m28455z() {
        return (AbstractC5759b) this.f27902s.getValue();
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: d */
    public void mo28067d(Message message) {
        message.getClass();
        super.mo28067d(message);
        int i10 = message.what;
        if (i10 == 4100) {
            m28453f(message);
            return;
        }
        if (i10 == 4116) {
            int i11 = message.arg1;
            if (i11 == 0 || i11 == 1) {
                m28451b(true, null);
                return;
            }
            return;
        }
        if (i10 != 4172) {
            if (i10 == 4152 || i10 == 4153) {
                m28451b(true, null);
                return;
            }
            switch (i10) {
                case 4146:
                case 4147:
                    m28452e(message);
                    break;
                case 4148:
                    C6941l.m36596d(false);
                    break;
            }
            return;
        }
        int i12 = message.arg1;
        if (i12 == 0) {
            if (message.arg2 == 1) {
                C6941l.m36596d(false);
            }
        } else if (i12 != 6) {
            if (i12 != 11) {
                return;
            }
            C6941l.m36596d(false);
        } else {
            if (C6954y.m36851z().m36880q()) {
                return;
            }
            C6941l.m36596d(false);
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGHudService";
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: t */
    public int[] mo28068t() {
        return new int[]{4116, 4100, 4146, 4147, 4148, 4152, 4153, 4172};
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: u */
    public AbstractC5759b mo28069u() {
        return m28455z();
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: v */
    public AbstractC4584a mo27654v() {
        return new C5831a(this);
    }

    /* JADX INFO: renamed from: a */
    private final void m28449a(boolean z10, Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "updateHudData: " + z10 + ", " + bundle + ' ');
        }
        C5468k.a value = m28454y().m26504b().getValue();
        if (value == null) {
            value = new C5468k.a(false, null, 3, null);
        }
        value.m26508a(z10);
        value.m26507a(bundle);
        m28454y().m26504b().setValue(value);
    }

    /* JADX INFO: renamed from: d */
    public final void m28456d(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "setIsShow: " + z10);
        }
        m28454y().m26505c().set(z10);
        if (m28454y().m26505c().get()) {
            return;
        }
        m28449a(false, (Bundle) null);
    }
}
