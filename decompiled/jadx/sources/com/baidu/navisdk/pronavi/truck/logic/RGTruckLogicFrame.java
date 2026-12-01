package com.baidu.navisdk.pronavi.truck.logic;

import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.logicframe.LogicService;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.logic.C5753a;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.service.ace.RGACEService;
import com.baidu.navisdk.pronavi.logic.service.asr.RGVirtualHumanService;
import com.baidu.navisdk.pronavi.logic.service.carlogooffset.BNCarLogoOffsetRegionService;
import com.baidu.navisdk.pronavi.logic.service.guidepanel.RGGuidePanelModelService;
import com.baidu.navisdk.pronavi.logic.service.ihighspeed.RGIHighSpeedService;

/* JADX INFO: loaded from: classes2.dex */
public final class RGTruckLogicFrame extends RGBaseLogicFrame {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGTruckLogicFrame(C5753a c5753a) {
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
        C cM21129l4 = m21129l();
        cM21129l4.getClass();
        m21968a((LogicService) new BNCarLogoOffsetRegionService((C5758a) cM21129l4));
        if (C4820j.m21710e()) {
            C cM21129l5 = m21129l();
            cM21129l5.getClass();
            m21968a((LogicService) new RGVirtualHumanService((C5758a) cM21129l5));
        }
    }
}
