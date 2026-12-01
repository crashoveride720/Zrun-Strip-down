package com.baidu.navisdk.pronavi.p154ui.ace;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Message;
import androidx.lifecycle.C1014a0;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.module.ace.C4947a;
import com.baidu.navisdk.module.ace.C4948b;
import com.baidu.navisdk.p159ui.routeguide.ace.C6726d;
import com.baidu.navisdk.p169vi.C7439b;
import com.baidu.navisdk.pronavi.data.model.C5458a;
import com.baidu.navisdk.pronavi.logic.service.ace.RGACEService;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class RGACEMapComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: s */
    private final C4947a f28195s;

    /* JADX INFO: renamed from: t */
    private boolean f28196t;

    /* JADX INFO: renamed from: u */
    private final HandlerC5972a f28197u;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.ace.RGACEMapComponent$a */
    public static final class HandlerC5972a extends AbstractHandlerC7427b {
        public HandlerC5972a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
        public void careAbout() {
            observe(4432);
        }

        @Override // com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b
        public void onMessage(Message message) {
            Integer numValueOf = message != null ? Integer.valueOf(message.what) : null;
            if (numValueOf != null && numValueOf.intValue() == 4432) {
                RGACEMapComponent.this.m29066R();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGACEMapComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
        this.f28195s = new C4947a();
        this.f28197u = new HandlerC5972a(mo19430m());
    }

    /* JADX INFO: renamed from: T */
    private final List<Bundle> m29055T() {
        return BNRouteGuider.getInstance().getDemonstrationAreaInfo();
    }

    /* JADX INFO: renamed from: a */
    private final void m29057a(List<Bundle> list) {
        int selectRouteIdx = JNIGuidanceControl.getInstance().getSelectRouteIdx();
        EnumC7268i enumC7268i = EnumC7268i.ACE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo19430m(), "drawAOI(), aoiData = " + list + " index = " + selectRouteIdx);
        }
        if (list == null || selectRouteIdx >= list.size() || selectRouteIdx < 0 || C4948b.m22660a(list.get(selectRouteIdx)).size() == 0) {
            return;
        }
        this.f28195s.m22658a(C4948b.m22660a(list.get(selectRouteIdx)));
        BNMapController.getDynamicOverlay().showAll(BNDynamicOverlay.Key.ROUTE_ACE_BUBBLE);
    }

    /* JADX INFO: renamed from: K */
    public final void m29059K() {
        EnumC7268i enumC7268i = EnumC7268i.ACE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo19430m(), "clearAOI()");
        }
        this.f28195s.m22657a();
        BNMapController.getDynamicOverlay().hideAll(BNDynamicOverlay.Key.ROUTE_ACE_BUBBLE);
    }

    /* JADX INFO: renamed from: L */
    public final void m29060L() {
        m29057a(m29055T());
    }

    /* JADX INFO: renamed from: M */
    public final boolean m29061M() {
        int selectRouteIdx = JNIGuidanceControl.getInstance().getSelectRouteIdx();
        List<Bundle> listM29055T = m29055T();
        return listM29055T != null && selectRouteIdx < listM29055T.size() && selectRouteIdx >= 0 && C4948b.m22660a(listM29055T.get(selectRouteIdx)).size() != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: N */
    public final void m29062N() {
        C1014a0<C6726d> c1014a0M26399f;
        if (m29063O()) {
            return;
        }
        C5458a c5458a = (C5458a) ((C5978b) m21129l()).m25968b(C5458a.class);
        if (c5458a != null && (c1014a0M26399f = c5458a.m26399f()) != null) {
            c1014a0M26399f.observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.ace.a
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    RGACEMapComponent.m29056a(this.f28199a, (C6726d) obj);
                }
            });
        }
        C7439b.m39156a(this.f28197u);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: O */
    public final boolean m29063O() {
        RGACEService rGACEService = (RGACEService) ((C5978b) m21129l()).m25971e("RGACEService");
        return rGACEService != null && rGACEService.m28292y();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: P */
    public final void m29064P() {
        C1014a0<C6726d> c1014a0M26399f;
        EnumC7268i enumC7268i = EnumC7268i.ACE;
        if (enumC7268i.m38120d()) {
            String strMo19430m = mo19430m();
            StringBuilder sb2 = new StringBuilder("exitArea(), mStatus = ");
            C5458a c5458a = (C5458a) ((C5978b) m21129l()).m25968b(C5458a.class);
            sb2.append((c5458a == null || (c1014a0M26399f = c5458a.m26399f()) == null) ? null : c1014a0M26399f.getValue());
            sb2.append(" isEnterArea = ");
            sb2.append(this.f28196t);
            enumC7268i.m38122e(strMo19430m, sb2.toString());
        }
        m29059K();
        this.f28196t = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Q */
    public final void m29065Q() {
        C1014a0<C6726d> c1014a0M26399f;
        C6726d value;
        C1014a0<C6726d> c1014a0M26399f2;
        EnumC7268i enumC7268i = EnumC7268i.ACE;
        if (enumC7268i.m38120d()) {
            String strMo19430m = mo19430m();
            StringBuilder sb2 = new StringBuilder("enterArea(), mStatus = ");
            C5458a c5458a = (C5458a) ((C5978b) m21129l()).m25968b(C5458a.class);
            sb2.append((c5458a == null || (c1014a0M26399f2 = c5458a.m26399f()) == null) ? null : c1014a0M26399f2.getValue());
            sb2.append(" isEnterArea = ");
            sb2.append(this.f28196t);
            enumC7268i.m38122e(strMo19430m, sb2.toString());
        }
        if (this.f28196t) {
            return;
        }
        C5458a c5458a2 = (C5458a) ((C5978b) m21129l()).m25968b(C5458a.class);
        if (c5458a2 == null || (c1014a0M26399f = c5458a2.m26399f()) == null || (value = c1014a0M26399f.getValue()) == null || !value.m33839b()) {
            if (m29061M()) {
                m29060L();
                this.f28196t = true;
            } else if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(mo19430m(), "enterArea(), emptyAoiData");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: R */
    public final void m29066R() {
        C1014a0<C6726d> c1014a0M26399f;
        C6726d value;
        C1014a0<C6726d> c1014a0M26399f2;
        EnumC7268i enumC7268i = EnumC7268i.ACE;
        if (enumC7268i.m38120d()) {
            String strMo19430m = mo19430m();
            StringBuilder sb2 = new StringBuilder("onRouteChanged(), mStatus = ");
            C5458a c5458a = (C5458a) ((C5978b) m21129l()).m25968b(C5458a.class);
            sb2.append((c5458a == null || (c1014a0M26399f2 = c5458a.m26399f()) == null) ? null : c1014a0M26399f2.getValue());
            sb2.append(" isEnterArea = ");
            sb2.append(this.f28196t);
            enumC7268i.m38122e(strMo19430m, sb2.toString());
        }
        C5458a c5458a2 = (C5458a) ((C5978b) m21129l()).m25968b(C5458a.class);
        if (c5458a2 == null || (c1014a0M26399f = c5458a2.m26399f()) == null || (value = c1014a0M26399f.getValue()) == null || value.m33839b()) {
            return;
        }
        m29059K();
        if (m29061M()) {
            m29060L();
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m29067S() {
        m29059K();
        C7439b.m39159b(this.f28197u);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m29062N();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        m29067S();
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGACEMapComponent";
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29056a(RGACEMapComponent rGACEMapComponent, C6726d c6726d) {
        rGACEMapComponent.getClass();
        if (c6726d == null) {
            return;
        }
        if (c6726d.m33839b()) {
            rGACEMapComponent.m29064P();
        } else {
            rGACEMapComponent.m29065Q();
        }
    }
}
