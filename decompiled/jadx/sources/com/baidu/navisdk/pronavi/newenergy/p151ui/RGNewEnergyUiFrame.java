package com.baidu.navisdk.pronavi.newenergy.p151ui;

import android.view.View;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.pronavi.base.RGDefaultBaseUiFrame;
import com.baidu.navisdk.pronavi.car.p136ui.bubble.RGCarBubbleComponent;
import com.baidu.navisdk.pronavi.car.p136ui.multimap.RGCarMultiMapComponent;
import com.baidu.navisdk.pronavi.car.p136ui.notification.RGNotificationComponent;
import com.baidu.navisdk.pronavi.icar.p140ui.multimap.RGICarMultiMapComponent;
import com.baidu.navisdk.pronavi.jmode.p144ui.bottom.RGJMessageComponent;
import com.baidu.navisdk.pronavi.jmode.p144ui.bottom.RGXDVoiceComponent;
import com.baidu.navisdk.pronavi.newenergy.C5892a;
import com.baidu.navisdk.pronavi.newenergy.p151ui.bucket.component.RGNewEnergyBucketModuleGroup;
import com.baidu.navisdk.pronavi.newenergy.p151ui.bucket.component.RGNewEnergyLeftBuckComponent;
import com.baidu.navisdk.pronavi.newenergy.p151ui.bucket.component.RGNewEnergyRightBuckComponent;
import com.baidu.navisdk.pronavi.newenergy.p151ui.charge.RGChargeStationListComponent;
import com.baidu.navisdk.pronavi.newenergy.p151ui.charge.RGChargeStationListTalosComponent;
import com.baidu.navisdk.pronavi.p154ui.ace.RGACEMapComponent;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.RGLandGuideBelowBucketComponent;
import com.baidu.navisdk.pronavi.p154ui.entertips.RGEnterTipsComponent;
import com.baidu.navisdk.pronavi.p154ui.guidepanel.component.RGGuidePanel3DComponent;
import com.baidu.navisdk.pronavi.p154ui.guidepanel.lottie.RGGuidePanelLottieComponent;
import com.baidu.navisdk.pronavi.p154ui.lane.RG3DLaneComponent;
import com.baidu.navisdk.pronavi.p154ui.multiRoute.MultiRoute3TabComponent;
import com.baidu.navisdk.pronavi.p154ui.newnavi.component.RGBottomBarStatusComponent;
import com.baidu.navisdk.pronavi.p154ui.newnavi.component.RGNewBottomComponent;
import com.baidu.navisdk.pronavi.p154ui.newnavi.component.RGNewContinueComponent;
import com.baidu.navisdk.pronavi.p154ui.newnavi.component.RGNewEtaComponent;
import com.baidu.navisdk.pronavi.p154ui.newnavi.component.RGNewQuitNaviComponent;
import com.baidu.navisdk.pronavi.p154ui.newnavi.component.RGNewRoadConditionComponent;
import com.baidu.navisdk.pronavi.p154ui.newnavi.component.RGNewRoadNameComponent;
import com.baidu.navisdk.pronavi.p154ui.newnavi.component.RGNewSimpleContinueComponent;
import com.baidu.navisdk.pronavi.p154ui.newnavi.component.RGNewSimpleEtaComponent;
import com.baidu.navisdk.pronavi.p154ui.newnavi.component.RGNewXDBtnComponent;
import com.baidu.navisdk.pronavi.p154ui.park.component.RGParkingLotListComponent;
import com.baidu.navisdk.pronavi.p154ui.park.component.RGParkingTipComponent;
import com.baidu.navisdk.pronavi.p154ui.park.component.RGSaveParkComponent;
import com.baidu.navisdk.pronavi.p154ui.speed.RG3DSpeedComponent;
import com.baidu.navisdk.pronavi.p154ui.ugc.RGUgcComponent;
import com.baidu.navisdk.pronavi.p154ui.ugc.RGUgcGroupComponent;
import com.baidu.navisdk.pronavi.p154ui.ugc.RGUgcReportPanelTalosComponent;
import com.baidu.navisdk.uiframe.UiModule;

/* JADX INFO: loaded from: classes2.dex */
public class RGNewEnergyUiFrame extends RGDefaultBaseUiFrame<C5892a> {

    /* JADX INFO: renamed from: y */
    private RGChargeStationListComponent f28063y;

    public RGNewEnergyUiFrame(C5892a c5892a, View view) {
        super(c5892a, view);
    }

    @Override // com.baidu.navisdk.pronavi.base.RGDefaultBaseUiFrame
    /* JADX INFO: renamed from: H */
    public void mo26128H() {
        super.mo26128H();
        UiModule rGNewEnergyBucketModuleGroup = new RGNewEnergyBucketModuleGroup((C5892a) this.f34623f);
        m37906a(rGNewEnergyBucketModuleGroup);
        m37907a(new RGNewEnergyLeftBuckComponent((C5978b) this.f34623f), rGNewEnergyBucketModuleGroup);
        m37907a(new RGNewEnergyRightBuckComponent((C5978b) this.f34623f), rGNewEnergyBucketModuleGroup);
        m37907a(new RGLandGuideBelowBucketComponent((C5978b) this.f34623f), rGNewEnergyBucketModuleGroup);
        m37906a(new RGCarBubbleComponent((C5978b) this.f34623f));
        m37906a(new RGNotificationComponent((C5978b) this.f34623f));
        if (((C5892a) this.f34623f).m29100V()) {
            m37906a(new RGChargeStationListTalosComponent((C5892a) this.f34623f));
        } else {
            RGChargeStationListComponent rGChargeStationListComponent = new RGChargeStationListComponent((C5892a) this.f34623f);
            this.f28063y = rGChargeStationListComponent;
            m37906a(rGChargeStationListComponent);
        }
        m37906a(new RGEnterTipsComponent((C5978b) this.f34623f));
        m37906a(new RGNewRoadNameComponent((C5978b) this.f34623f));
        if (C4820j.m21710e()) {
            UiModule rGXDVoiceComponent = new RGXDVoiceComponent((C5978b) this.f34623f);
            m37906a(rGXDVoiceComponent);
            m37907a(new RGJMessageComponent((C5978b) this.f34623f), rGXDVoiceComponent);
        }
        if (((C5892a) mo26138d()).m26184I()) {
            return;
        }
        m37906a(new RGNewBottomComponent((C5978b) this.f34623f));
        m37906a(new RGNewEtaComponent((C5978b) this.f34623f));
        m37906a(new RGBottomBarStatusComponent((C5978b) this.f34623f));
        m37906a(new RGNewQuitNaviComponent((C5978b) this.f34623f));
        m37906a(new RGNewRoadConditionComponent((C5978b) this.f34623f));
        m37906a(new RGNewXDBtnComponent((C5978b) this.f34623f));
        m37906a(new RGNewContinueComponent((C5978b) this.f34623f));
        m37906a(new RGSaveParkComponent((C5978b) this.f34623f));
        m37906a(new RGParkingLotListComponent((C5978b) this.f34623f));
        m37906a(new RGACEMapComponent((C5978b) this.f34623f));
        m37906a(new RGParkingTipComponent((C5978b) this.f34623f));
        m37906a(new MultiRoute3TabComponent((C5978b) this.f34623f));
        UiModule rGGuidePanel3DComponent = new RGGuidePanel3DComponent((C5978b) this.f34623f);
        m37906a(rGGuidePanel3DComponent);
        m37907a(new RG3DSpeedComponent((C5978b) this.f34623f), rGGuidePanel3DComponent);
        m37907a(new RG3DLaneComponent((C5978b) this.f34623f), rGGuidePanel3DComponent);
        m37906a(new RGGuidePanelLottieComponent((C5978b) this.f34623f));
        UiModule rGUgcGroupComponent = new RGUgcGroupComponent((C5978b) this.f34623f);
        m37906a(rGUgcGroupComponent);
        m37907a(new RGUgcComponent((C5978b) this.f34623f), rGUgcGroupComponent);
        if (C4820j.m21710e()) {
            m37907a(new RGUgcReportPanelTalosComponent((C5978b) this.f34623f), rGUgcGroupComponent);
        }
    }

    @Override // com.baidu.navisdk.pronavi.base.RGDefaultBaseUiFrame
    /* JADX INFO: renamed from: I */
    public void mo26129I() {
        super.mo26129I();
        m37906a(new RGICarMultiMapComponent((C5978b) this.f34623f));
    }

    @Override // com.baidu.navisdk.pronavi.base.RGDefaultBaseUiFrame
    /* JADX INFO: renamed from: J */
    public void mo26130J() {
        super.mo26130J();
        RGNewSimpleEtaComponent rGNewSimpleEtaComponent = new RGNewSimpleEtaComponent((C5978b) this.f34623f);
        m37906a(rGNewSimpleEtaComponent);
        m37907a(new RGNewSimpleContinueComponent((C5978b) this.f34623f), rGNewSimpleEtaComponent);
        m37906a(new RGCarMultiMapComponent((C5978b) this.f34623f));
    }
}
