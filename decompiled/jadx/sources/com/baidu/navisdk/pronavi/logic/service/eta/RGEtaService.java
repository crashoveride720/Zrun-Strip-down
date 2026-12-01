package com.baidu.navisdk.pronavi.logic.service.eta;

import android.os.Bundle;
import android.os.Message;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.p159ui.routeguide.control.C6806g;
import com.baidu.navisdk.pronavi.data.model.C5464g;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;
import com.baidu.navisdk.util.common.C7270j;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.ProNaviStatItem;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;

/* JADX INFO: loaded from: classes2.dex */
public final class RGEtaService<C extends C5758a> extends RGBaseLogicService<C> {

    /* JADX INFO: renamed from: q */
    private final C5464g f27844q;

    /* JADX INFO: renamed from: r */
    private AbstractC7421f<String, String> f27845r;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.eta.RGEtaService$a */
    public static final class C5816a extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGEtaService<C> f27846a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5816a(RGEtaService<C> rGEtaService) {
            super("refreshTotalRemainDistTimeTask", null);
            this.f27846a = rGEtaService;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            Bundle bundleM28361y = this.f27846a.m28361y();
            this.f27846a.m28360b((bundleM28361y == null || !bundleM28361y.containsKey(RouteGuideParams.RGKey.SimpleGuideInfo.TotalDist)) ? C7270j.m38146a() : bundleM28361y.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.TotalDist), (bundleM28361y == null || !bundleM28361y.containsKey(RouteGuideParams.RGKey.SimpleGuideInfo.TotalTime)) ? C7270j.m38148b() : bundleM28361y.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.TotalTime));
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) ((RGEtaService) this.f27846a).f27845r, false);
            C7418c.m39119a().mo39124a(((RGEtaService) this.f27846a).f27845r, new C7420e(2, 0), 60000L);
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGEtaService(C c10) {
        super(c10);
        c10.getClass();
        this.f27844q = (C5464g) c10.m25951b(C5464g.class);
    }

    /* JADX INFO: renamed from: z */
    private final AbstractC7421f<String, String> m28359z() {
        if (this.f27845r == null) {
            this.f27845r = new C5816a(this);
        }
        return this.f27845r;
    }

    /* JADX INFO: renamed from: b */
    public final void m28360b(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "updateTotalRemainDistAndTime() nDist=" + i10 + ", nTime=" + i11);
        }
        ProNaviStatItem.m38884L().m38900a(i10);
        this.f27844q.m26451b(i10, i11);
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
                enumC7268i.m38122e(this.f22318g, "handleRouteGuideMsg: MSG_NAVI_REMAIN_INFO_UPDATE msg = " + message.arg1 + ", " + message.arg2);
            }
            m28360b(message.arg1, message.arg2);
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) m28359z(), false);
            C7418c.m39119a().mo39124a(m28359z(), new C7420e(2, 0), 60000L);
            C6806g.f32247a.m34474a(message.arg2);
            return;
        }
        if (i10 == 4425) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e(this.f22318g, "handleRouteGuideMsg: MSG_NAVI_ViaRemain_Info_Update msg = " + message);
            }
            this.f27844q.m26448a(message.arg1, message.arg2);
            return;
        }
        if (i10 != 4437) {
            return;
        }
        EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e(this.f22318g, "handleRouteGuideMsg: MSG_NAVI_Type_RemainLightsUpdate msg=" + message);
        }
        this.f27844q.m26450b(message.arg1);
        this.f27844q.m26447a(message.arg2);
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService, com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f27845r, false);
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGEtaService";
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: t */
    public int[] mo28068t() {
        return new int[]{4437, 4107, 4425};
    }

    /* JADX INFO: renamed from: y */
    public final Bundle m28361y() {
        return this.f27844q.m26453d().m36537a();
    }
}
