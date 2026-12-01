package com.baidu.navisdk.pronavi.newenergy.logic;

import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.logicframe.LogicService;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.logic.C5753a;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.service.ace.RGACEService;
import com.baidu.navisdk.pronavi.logic.service.asr.RGVirtualHumanService;
import com.baidu.navisdk.pronavi.logic.service.carlogooffset.BNCarLogoOffsetRegionService;
import com.baidu.navisdk.pronavi.logic.service.guidepanel.RGGuidePanelModelService;
import com.baidu.navisdk.pronavi.logic.service.highway.roadname.RGHighRoadNameService;
import com.baidu.navisdk.pronavi.logic.service.ihighspeed.RGIHighSpeedService;
import com.baidu.navisdk.pronavi.logic.service.mutilmap.RGMultiMapStateService;
import com.baidu.navisdk.pronavi.logic.service.parkrec.RGParkRecService;
import com.baidu.navisdk.pronavi.logic.service.parkrec.RGSmartSpaceParkService;
import com.baidu.navisdk.pronavi.newenergy.logic.services.RGNEChargeStationService;

/* JADX INFO: loaded from: classes2.dex */
public final class RGNewEnergyLogicFrame extends RGBaseLogicFrame {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGNewEnergyLogicFrame(C5753a c5753a) {
        super(c5753a);
        c5753a.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame
    /* JADX INFO: renamed from: v */
    public void mo26211v() {
        super.mo26211v();
        C cM21129l = m21129l();
        cM21129l.getClass();
        m21968a((LogicService) new RGIHighSpeedService((C5758a) cM21129l));
        C cM21129l2 = m21129l();
        cM21129l2.getClass();
        m21968a((LogicService) new RGACEService((C5758a) cM21129l2));
        C cM21129l3 = m21129l();
        cM21129l3.getClass();
        m21968a((LogicService) new RGGuidePanelModelService((C5758a) cM21129l3));
        m21968a((LogicService) new RGParkRecService((C5758a) m21129l()));
        m21968a((LogicService) new RGSmartSpaceParkService((C5758a) m21129l()));
        C cM21129l4 = m21129l();
        cM21129l4.getClass();
        m21968a((LogicService) new RGNEChargeStationService((C5758a) cM21129l4));
        C cM21129l5 = m21129l();
        cM21129l5.getClass();
        m21968a((LogicService) new BNCarLogoOffsetRegionService((C5758a) cM21129l5));
        if (C4820j.m21710e()) {
            C cM21129l6 = m21129l();
            cM21129l6.getClass();
            m21968a((LogicService) new RGVirtualHumanService((C5758a) cM21129l6));
        }
        C cM21129l7 = m21129l();
        cM21129l7.getClass();
        m21968a((LogicService) new RGMultiMapStateService((C5758a) cM21129l7));
        C cM21129l8 = m21129l();
        cM21129l8.getClass();
        m21968a((LogicService) new RGHighRoadNameService((C5758a) cM21129l8));
    }

    @Override // com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame
    /* JADX INFO: renamed from: w */
    public void mo26212w() {
        super.mo26212w();
    }

    @Override // com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame
    /* JADX INFO: renamed from: x */
    public void mo26213x() {
        super.mo26213x();
    }
}
