package com.baidu.navisdk.pronavi.base.logic;

import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.logicframe.LogicFunc;
import com.baidu.navisdk.logicframe.LogicService;
import com.baidu.navisdk.pageframe.logic.BNLogicFrame;
import com.baidu.navisdk.pronavi.icar.p140ui.phonebind.RGPhoneCarBindService;
import com.baidu.navisdk.pronavi.logic.C5753a;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.func.multimap.RGMultiMapStateFunc;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.pronavi.logic.service.asr.RGAsrService;
import com.baidu.navisdk.pronavi.logic.service.common.RGCommonService;
import com.baidu.navisdk.pronavi.logic.service.currentroad.RGCurRoadService;
import com.baidu.navisdk.pronavi.logic.service.devicestate.RGDeviceStateService;
import com.baidu.navisdk.pronavi.logic.service.dialogs.RGDialogsService;
import com.baidu.navisdk.pronavi.logic.service.eta.RGEtaService;
import com.baidu.navisdk.pronavi.logic.service.guidepanel.RGRouteGuideService;
import com.baidu.navisdk.pronavi.logic.service.highway.servicearea.RGHighServicePanelService;
import com.baidu.navisdk.pronavi.logic.service.hud.RGHudService;
import com.baidu.navisdk.pronavi.logic.service.intervalspeed.BNIntervalSpeedService;
import com.baidu.navisdk.pronavi.logic.service.lane.BNLaneLineService;
import com.baidu.navisdk.pronavi.logic.service.multiroute.RGMultiRouteService;
import com.baidu.navisdk.pronavi.logic.service.p147hd.RGHDService;
import com.baidu.navisdk.pronavi.logic.service.roadcondition.BNRoadConditionService;
import com.baidu.navisdk.pronavi.logic.service.settings.RGSettingsService;
import com.baidu.navisdk.pronavi.logic.service.speed.BNSpeedService;
import com.baidu.navisdk.pronavi.logic.service.switchroute.RGSwitchRouteService;
import com.baidu.navisdk.pronavi.logic.service.vdr.RGVdrService;
import com.baidu.navisdk.pronavi.logic.service.voice.BNVoiceService;
import com.baidu.navisdk.pronavi.logic.service.yaw.RGYawService;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: loaded from: classes2.dex */
public class RGBaseLogicFrame extends BNLogicFrame<C5753a> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGBaseLogicFrame(C5753a c5753a) {
        super(c5753a);
        c5753a.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.pageframe.logic.BNLogicFrame
    /* JADX INFO: renamed from: t */
    public void mo19468t() {
        C cM21129l = m21129l();
        cM21129l.getClass();
        m21967a((LogicFunc) new RGRoutePlanFunc((C5758a) cM21129l));
        C cM21129l2 = m21129l();
        cM21129l2.getClass();
        m21967a((LogicFunc) new RGMultiMapStateFunc((C5758a) cM21129l2));
    }

    @Override // com.baidu.navisdk.pageframe.logic.BNLogicFrame
    /* JADX INFO: renamed from: u */
    public void mo19469u() {
        mo26211v();
        if (((C5753a) this.f22320i).m28083q()) {
            mo26212w();
        } else {
            mo26213x();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: v */
    public void mo26211v() {
        C cM21129l = m21129l();
        cM21129l.getClass();
        m21968a((LogicService) new RGRouteGuideService((C5758a) cM21129l));
        m21968a((LogicService) new BNRoadConditionService((C5758a) m21129l()));
        m21968a((LogicService) new BNVoiceService((C5758a) m21129l()));
        C cM21129l2 = m21129l();
        cM21129l2.getClass();
        m21968a((LogicService) new RGDeviceStateService((C5758a) cM21129l2));
        C cM21129l3 = m21129l();
        cM21129l3.getClass();
        m21968a((LogicService) new BNSpeedService((C5758a) cM21129l3));
        C cM21129l4 = m21129l();
        cM21129l4.getClass();
        m21968a((LogicService) new BNIntervalSpeedService((C5758a) cM21129l4));
        C cM21129l5 = m21129l();
        cM21129l5.getClass();
        m21968a((LogicService) new RGEtaService((C5758a) cM21129l5));
        if (C4820j.m21710e()) {
            C cM21129l6 = m21129l();
            cM21129l6.getClass();
            m21968a((LogicService) new RGAsrService((C5758a) cM21129l6));
        }
        C cM21129l7 = m21129l();
        cM21129l7.getClass();
        m21968a((LogicService) new RGHighServicePanelService((C5758a) cM21129l7));
        C cM21129l8 = m21129l();
        cM21129l8.getClass();
        m21968a((LogicService) new RGCurRoadService((C5758a) cM21129l8));
        C cM21129l9 = m21129l();
        cM21129l9.getClass();
        m21968a((LogicService) new BNLaneLineService((C5758a) cM21129l9));
        C cM21129l10 = m21129l();
        cM21129l10.getClass();
        m21968a((LogicService) new RGSettingsService((C5758a) cM21129l10));
        C cM21129l11 = m21129l();
        cM21129l11.getClass();
        m21968a((LogicService) new RGHDService((C5758a) cM21129l11));
        C cM21129l12 = m21129l();
        cM21129l12.getClass();
        m21968a((LogicService) new RGPhoneCarBindService((C5758a) cM21129l12));
        C cM21129l13 = m21129l();
        cM21129l13.getClass();
        m21968a((LogicService) new RGMultiRouteService((C5758a) cM21129l13));
        C cM21129l14 = m21129l();
        cM21129l14.getClass();
        m21968a((LogicService) new RGCommonService((C5758a) cM21129l14));
        C cM21129l15 = m21129l();
        cM21129l15.getClass();
        m21968a((LogicService) new RGYawService((C5758a) cM21129l15));
        C cM21129l16 = m21129l();
        cM21129l16.getClass();
        m21968a((LogicService) new RGSwitchRouteService((C5758a) cM21129l16));
        C cM21129l17 = m21129l();
        cM21129l17.getClass();
        m21968a((LogicService) new RGVdrService((C5758a) cM21129l17));
        C cM21129l18 = m21129l();
        cM21129l18.getClass();
        m21968a((LogicService) new RGDialogsService((C5758a) cM21129l18));
        C cM21129l19 = m21129l();
        cM21129l19.getClass();
        m21968a((LogicService) new RGHudService((C5758a) cM21129l19));
    }

    /* JADX INFO: renamed from: w */
    public void mo26212w() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "initOnlyICarService: ");
        }
    }

    /* JADX INFO: renamed from: x */
    public void mo26213x() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "initOnlyPhoneService: ");
        }
    }
}
