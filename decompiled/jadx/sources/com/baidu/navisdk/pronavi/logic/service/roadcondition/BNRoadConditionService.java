package com.baidu.navisdk.pronavi.logic.service.roadcondition;

import android.os.Bundle;
import android.os.Message;
import com.baidu.navisdk.adapter.struct.BNRoadCondition;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4587d;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.model.datastruct.C4912r;
import com.baidu.navisdk.module.pronavi.model.C5254j;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.pronavi.data.model.C5474o;
import com.baidu.navisdk.pronavi.data.model.C5477r;
import com.baidu.navisdk.pronavi.impl.C5681b;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p562po.C17519b;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes2.dex */
public final class BNRoadConditionService<C extends C5758a> extends RGBaseLogicService<C> {

    /* JADX INFO: renamed from: q */
    private final C5477r f27988q;

    /* JADX INFO: renamed from: r */
    private final C5872c f27989r;

    /* JADX INFO: renamed from: s */
    private final InterfaceC20227i f27990s;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.roadcondition.BNRoadConditionService$a */
    public static final class C5867a extends AbstractC4584a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ BNRoadConditionService<C> f27991a;

        public C5867a(BNRoadConditionService<C> bNRoadConditionService) {
            this.f27991a = bNRoadConditionService;
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public String getName() {
            return "BNRoadConditionService";
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public void onRoutePlan(int i10, int i11, C4587d c4587d, Bundle bundle) {
            if (i10 == 2) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(((Func) this.f27991a).f22318g, "onRoutePlan " + i10 + ", " + i11 + ", " + bundle);
                }
                this.f27991a.m28564B();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.roadcondition.BNRoadConditionService$b */
    public static final class C5868b extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C f27992a;

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.roadcondition.BNRoadConditionService$b$a */
        public static final class a extends C5870a {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C f27993a;

            public a(C c10) {
                this.f27993a = c10;
            }

            @Override // com.baidu.navisdk.pronavi.logic.service.roadcondition.C5870a
            /* JADX INFO: renamed from: a */
            public boolean mo28572a() {
                return !((C5474o) this.f27993a.m25951b(C5474o.class)).m26561e();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5868b(C c10) {
            super(0);
            this.f27992a = c10;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final a invoke() {
            return new a(this.f27992a);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.roadcondition.BNRoadConditionService$c */
    public static final class C5869c extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ BNRoadConditionService<C> f27994a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5869c(BNRoadConditionService<C> bNRoadConditionService) {
            super("updateRoadConditionData");
            this.f27994a = bNRoadConditionService;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            ((BNRoadConditionService) this.f27994a).f27989r.m28580a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BNRoadConditionService(C c10) {
        super(c10);
        c10.getClass();
        this.f27990s = C20228j.m95603a(new C5868b(c10));
        C5477r c5477r = (C5477r) c10.m25951b(C5477r.class);
        this.f27988q = c5477r;
        this.f27989r = new C5872c(c5477r, m28571z());
    }

    /* JADX INFO: renamed from: A */
    private final List<BNRoadCondition> m28563A() {
        List<C4912r> value = this.f27988q.m26597f().getValue();
        ArrayList arrayList = new ArrayList();
        if (value != null) {
            for (C4912r c4912r : value) {
                BNRoadCondition bNRoadCondition = new BNRoadCondition();
                bNRoadCondition.setIndex(c4912r.f23439a);
                bNRoadCondition.setType(c4912r.f23440b);
                arrayList.add(bNRoadCondition);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public final void m28564B() {
        C7424a.m39135b(new C5869c(this));
    }

    /* JADX INFO: renamed from: C */
    private final void m28565C() {
        InterfaceC4704l interfaceC4704lM28079m = m21129l().m28079m();
        if (interfaceC4704lM28079m != null) {
            if (!(interfaceC4704lM28079m instanceof C5681b)) {
                interfaceC4704lM28079m.mo19967a(C5254j.m24998g().m24999a());
                return;
            }
            try {
                ((C5681b) interfaceC4704lM28079m).m27701a(C5254j.m24998g().m24999a(), m28563A());
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m28568c(int i10) {
        BNCommSettingManager.getInstance().setIsShowMapSwitch(i10);
        this.f27988q.m26589a(i10);
        if (i10 != 0) {
            m28564B();
        }
    }

    /* JADX INFO: renamed from: y */
    private final int m28570y() {
        int size;
        List<C4912r> value = this.f27988q.m26597f().getValue();
        int i10 = 0;
        if (value == null || (size = value.size()) < 1) {
            return 0;
        }
        double d10 = value.get(size - 1).f23441c;
        Double value2 = this.f27988q.m26591b().getValue();
        value2.getClass();
        int iM85532c = (int) C17519b.m85532c(d10 * value2.doubleValue());
        int i11 = 0;
        for (C4912r c4912r : value) {
            int i12 = c4912r.f23441c;
            if (i12 >= iM85532c) {
                if (c4912r.f23440b < 3) {
                    break;
                }
                i11 = i12;
            } else {
                i10 = i12;
            }
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onJammingRoad endJamDist: " + i11 + ", startJamDist: " + i10);
        }
        return i11 - i10;
    }

    /* JADX INFO: renamed from: z */
    private final C5870a m28571z() {
        return (C5870a) this.f27990s.getValue();
    }

    @Override // com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "execute api " + c4323a.m19143f());
        }
        int iM19143f = c4323a.m19143f();
        if (iM19143f == 1) {
            m28564B();
            return null;
        }
        if (iM19143f == 2) {
            m28568c(c4323a.m19135c("paramA"));
            return null;
        }
        if (iM19143f == 3) {
            this.f27988q.m26592b(c4323a.m19135c("paramA"));
            return null;
        }
        if (iM19143f != 4) {
            return null;
        }
        try {
            return C4330h.m19157a().m19164b("resultA", Integer.valueOf(m28570y()));
        } catch (Exception e10) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38117c()) {
                enumC7268i2.m38115c("getJammingRoadDist e: " + e10.getLocalizedMessage());
            }
            C7411b.m39083r().m39089b("3.0.4.42");
            return C4330h.m19157a().m19164b("resultA", 0);
        }
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: d */
    public void mo28067d(Message message) {
        message.getClass();
        int i10 = message.what;
        if (i10 != 4100) {
            if (i10 == 4174) {
                m28564B();
                m28565C();
                if (C6784b.m34169g0().m34241r() != null) {
                    C6784b.m34169g0().m34241r().m37408i();
                    return;
                }
                return;
            }
            if (i10 == 4432) {
                m28564B();
                return;
            }
            if (i10 != 4171) {
                if (i10 != 4172) {
                    return;
                }
                int i11 = message.arg1;
                if (i11 == 0) {
                    if (message.arg2 == 1) {
                        m28564B();
                        return;
                    }
                    return;
                } else {
                    if (i11 == 6 || i11 == 11) {
                        m28564B();
                        return;
                    }
                    return;
                }
            }
        }
        this.f27988q.m26588a(BNRouteGuider.getInstance().getCarProgress());
        C5254j.m24998g().m25011f();
        if (C6784b.m34169g0().m34241r() != null) {
            C6784b.m34169g0().m34241r().m37407h();
        }
        m28565C();
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "BNRoadConditionService";
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: t */
    public int[] mo28068t() {
        return new int[]{4174, 4100, 4171, 4172, 4432};
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: v */
    public AbstractC4584a mo27654v() {
        return new C5867a(this);
    }
}
