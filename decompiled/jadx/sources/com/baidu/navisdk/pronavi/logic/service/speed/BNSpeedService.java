package com.baidu.navisdk.pronavi.logic.service.speed;

import android.os.Bundle;
import android.os.Message;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4587d;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.pronavi.data.model.C5480u;
import com.baidu.navisdk.pronavi.logic.base.AbstractC5759b;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes2.dex */
public final class BNSpeedService extends RGBaseLogicService {

    /* JADX INFO: renamed from: q */
    private final InterfaceC20227i f27999q;

    /* JADX INFO: renamed from: r */
    private final InterfaceC20227i f28000r;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.speed.BNSpeedService$a */
    public static final class C5874a extends AbstractC4584a {
        public C5874a() {
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public String getName() {
            return "BNSpeedService";
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public void onRoutePlan(int i10, int i11, C4587d c4587d, Bundle bundle) {
            if (i10 == 2) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(((Func) BNSpeedService.this).f22318g, "onRoutePlan " + i10 + ", " + i11 + ", " + bundle);
                }
                BNSpeedService.this.m28584y().m26652b();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.speed.BNSpeedService$b */
    public static final class C5875b extends AbstractC15528u implements InterfaceC16556a<C5480u> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5758a f28002a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5875b(C5758a c5758a) {
            super(0);
            this.f28002a = c5758a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C5480u invoke() {
            return (C5480u) this.f28002a.m25951b(C5480u.class);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.speed.BNSpeedService$c */
    public static final class C5876c extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.speed.BNSpeedService$c$a */
        public static final class a extends AbstractC5759b {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ BNSpeedService f28004a;

            public a(BNSpeedService bNSpeedService) {
                this.f28004a = bNSpeedService;
            }

            @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
            /* JADX INFO: renamed from: a */
            public void mo20179a(Message message) {
                super.mo20179a(message);
                this.f28004a.m28584y().m26652b();
            }

            @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
            /* JADX INFO: renamed from: f */
            public void mo20184f(Message message) {
                super.mo20184f(message);
                this.f28004a.m28584y().m26652b();
            }

            @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
            /* JADX INFO: renamed from: g */
            public void mo20185g(Message message) {
                super.mo20185g(message);
                this.f28004a.m28584y().m26652b();
            }

            @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
            /* JADX INFO: renamed from: h */
            public void mo20186h(Message message) {
                super.mo20186h(message);
                this.f28004a.m28584y().m26652b();
            }
        }

        public C5876c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a(BNSpeedService.this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BNSpeedService(C5758a c5758a) {
        super(c5758a);
        c5758a.getClass();
        this.f27999q = C20228j.m95603a(new C5875b(c5758a));
        this.f28000r = C20228j.m95603a(new C5876c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public final C5480u m28584y() {
        return (C5480u) this.f27999q.getValue();
    }

    /* JADX INFO: renamed from: z */
    private final AbstractC5759b m28585z() {
        return (AbstractC5759b) this.f28000r.getValue();
    }

    @Override // com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        int iM19143f = c4323a.m19143f();
        if (iM19143f == 500001) {
            C5480u c5480uM28584y = m28584y();
            Object objM19127a = c4323a.m19127a("paramA");
            objM19127a.getClass();
            c5480uM28584y.m26648a(((Number) objM19127a).doubleValue());
            return null;
        }
        if (iM19143f != 500002) {
            return super.mo19154a(c4323a);
        }
        C5480u c5480uM28584y2 = m28584y();
        Object objM19127a2 = c4323a.m19127a("paramA");
        objM19127a2.getClass();
        c5480uM28584y2.m26649a(((Number) objM19127a2).floatValue());
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: d */
    public void mo28067d(Message message) {
        message.getClass();
        super.mo28067d(message);
        int i10 = message.what;
        if (i10 != 4405) {
            if (i10 != 4429) {
                if (i10 != 4473) {
                    return;
                }
                m28584y().m26654b(message.arg1 == 1);
                return;
            } else {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(this.f22318g, "handleRouteGuideMsg: MSG_NAVI_Type_SpeedValue_Hide");
                }
                m28584y().m26651a(message.arg1 == 0);
                return;
            }
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e(this.f22318g, "handleRouteGuideMsg: MSG_NAVI_TYPE_SpeedLimit_Update, " + message.arg1 + ", " + message.arg2);
            ((C5758a) m21129l()).mo19472b("当前限速：" + message.arg1 + ", 强超速限速：" + message.arg2);
        }
        m28584y().m26650a(message.arg1);
        m28584y().m26653b(message.arg2);
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService, com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        m28584y().m26652b();
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "BNSpeedService";
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: t */
    public int[] mo28068t() {
        return new int[]{4405, 4429, 4473};
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: u */
    public AbstractC5759b mo28069u() {
        return m28585z();
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: v */
    public AbstractC4584a mo27654v() {
        return new C5874a();
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService, com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
    }
}
