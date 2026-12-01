package com.baidu.navisdk.pronavi.car.p136ui;

import android.view.View;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.pronavi.base.RGDefaultBaseUiFrame;
import com.baidu.navisdk.pronavi.car.C5430a;
import com.baidu.navisdk.pronavi.car.p136ui.bubble.RGCarBubbleComponent;
import com.baidu.navisdk.pronavi.car.p136ui.multimap.RGCarMultiMapComponent;
import com.baidu.navisdk.pronavi.car.p136ui.notification.RGNotificationComponent;
import com.baidu.navisdk.pronavi.icar.p140ui.multimap.RGICarMultiMapComponent;
import com.baidu.navisdk.pronavi.jmode.p144ui.bottom.RGJMessageComponent;
import com.baidu.navisdk.pronavi.jmode.p144ui.bottom.RGXDVoiceComponent;
import com.baidu.navisdk.pronavi.p154ui.ace.RGACEMapComponent;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.RGLandGuideBelowBucketComponent;
import com.baidu.navisdk.pronavi.p154ui.bucket.RGLeftBucketComponent;
import com.baidu.navisdk.pronavi.p154ui.bucket.RGRightBucketComponent;
import com.baidu.navisdk.pronavi.p154ui.bucket.component.RGBucketGroupComponent;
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

/* JADX INFO: loaded from: classes2.dex */
public class RGCarUiFrame extends RGDefaultBaseUiFrame<C5430a> {
    public RGCarUiFrame(C5430a c5430a, View view) {
        super(c5430a, view);
    }

    @Override // com.baidu.navisdk.pronavi.base.RGDefaultBaseUiFrame
    /* JADX INFO: renamed from: H */
    public void mo26128H() {
        super.mo26128H();
        RGBucketGroupComponent rGBucketGroupComponent = new RGBucketGroupComponent((C5978b) this.f34623f);
        m37906a(rGBucketGroupComponent);
        m37907a(new RGLeftBucketComponent((C5978b) this.f34623f), rGBucketGroupComponent);
        m37907a(new RGRightBucketComponent((C5978b) this.f34623f), rGBucketGroupComponent);
        m37907a(new RGLandGuideBelowBucketComponent((C5978b) this.f34623f), rGBucketGroupComponent);
        m37906a(new RGCarBubbleComponent((C5978b) this.f34623f));
        m37906a(new RGNotificationComponent((C5978b) this.f34623f));
        m37906a(new RGEnterTipsComponent((C5978b) this.f34623f));
        m37906a(new RGNewRoadNameComponent((C5978b) this.f34623f));
        if (C4820j.m21710e()) {
            RGXDVoiceComponent rGXDVoiceComponent = new RGXDVoiceComponent((C5978b) this.f34623f);
            m37906a(rGXDVoiceComponent);
            m37907a(new RGJMessageComponent((C5978b) this.f34623f), rGXDVoiceComponent);
        }
        if (mo26138d().m26184I()) {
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
        RGGuidePanel3DComponent rGGuidePanel3DComponent = new RGGuidePanel3DComponent((C5978b) this.f34623f);
        m37906a(rGGuidePanel3DComponent);
        m37907a(new RG3DSpeedComponent((C5978b) this.f34623f), rGGuidePanel3DComponent);
        m37907a(new RG3DLaneComponent((C5978b) this.f34623f), rGGuidePanel3DComponent);
        m37906a(new RGGuidePanelLottieComponent((C5978b) this.f34623f));
        RGUgcGroupComponent rGUgcGroupComponent = new RGUgcGroupComponent((C5978b) this.f34623f);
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
